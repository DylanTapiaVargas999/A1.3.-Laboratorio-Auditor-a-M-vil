package com.sonyericsson.music.common;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.SQLException;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import androidx.loader.content.Loader;
import com.sonyericsson.music.playlist.provider.PlaylistArtStore;
import java.util.Arrays;
/* loaded from: classes.dex */
public class ArtObservingBackgroundLoader extends BackgroundLoader<Cursor> {
    protected final Context mAppContext;
    private final String mOrderBy;
    String mPermission;
    private Boolean mPermissionForLatestLoad;
    private final ContentObserver mPlaylistArtObserver;
    private boolean mPlaylistArtObserverRegistered;
    private final String[] mProjection;
    private final boolean mRegisterPlaylistArtObserver;
    private final String mSelection;
    private final String[] mSelectionArgs;
    private Uri mUri;
    private final ContentObserver mUriObserver;
    private boolean mUriObserverRegistered;

    public ArtObservingBackgroundLoader(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2, boolean z, String str3) {
        super(context);
        this.mUriObserver = new Loader.ForceLoadContentObserver();
        this.mPermissionForLatestLoad = null;
        this.mPlaylistArtObserver = new ContentObserver(new Handler()) { // from class: com.sonyericsson.music.common.ArtObservingBackgroundLoader.1
            @Override // android.database.ContentObserver
            public void onChange(boolean z2) {
                onChange(z2, null);
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z2, Uri uri2) {
                if (uri2 != null) {
                    ArtObservingBackgroundLoader.this.playlistArtChanged(uri2);
                    ArtObservingBackgroundLoader.this.forceLoad();
                }
            }
        };
        this.mPermission = str3;
        this.mAppContext = context.getApplicationContext();
        this.mRegisterPlaylistArtObserver = z;
        this.mUri = uri;
        this.mProjection = strArr != null ? (String[]) Arrays.copyOf(strArr, strArr.length) : null;
        this.mSelection = str;
        this.mSelectionArgs = strArr2 != null ? (String[]) Arrays.copyOf(strArr2, strArr2.length) : null;
        this.mOrderBy = str2;
    }

    @Override // com.sonyericsson.music.common.BackgroundLoader
    public void close(Cursor cursor) {
        if (cursor != null) {
            cursor.close();
        }
    }

    public Uri getUri() {
        return this.mUri;
    }

    public boolean isPermissionGranted() {
        return TextUtils.isEmpty(this.mPermission) || PermissionUtils.isPermissionGranted(getContext(), this.mPermission);
    }

    @Override // com.sonyericsson.music.common.BackgroundLoader, androidx.loader.content.AsyncTaskLoader
    public Cursor loadInBackground() {
        loadPermissionForLatestLoad();
        if (this.mPermissionForLatestLoad.booleanValue() && this.mUri != null) {
            try {
                return getContext().getContentResolver().query(this.mUri, this.mProjection, this.mSelection, this.mSelectionArgs, this.mOrderBy);
            } catch (SQLException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void loadPermissionForLatestLoad() {
        this.mPermissionForLatestLoad = Boolean.valueOf(isPermissionGranted());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.common.BackgroundLoader, androidx.loader.content.Loader
    public void onReset() {
        if (isPermissionGranted()) {
            synchronized (this) {
                try {
                    if (this.mRegisterPlaylistArtObserver && this.mPlaylistArtObserverRegistered) {
                        this.mPlaylistArtObserverRegistered = false;
                        this.mAppContext.getContentResolver().unregisterContentObserver(this.mPlaylistArtObserver);
                    }
                    if (this.mUriObserverRegistered) {
                        this.mUriObserverRegistered = false;
                        this.mAppContext.getContentResolver().unregisterContentObserver(this.mUriObserver);
                    }
                } finally {
                }
            }
        }
        super.onReset();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.common.BackgroundLoader, androidx.loader.content.Loader
    public void onStartLoading() {
        if (isPermissionGranted()) {
            synchronized (this) {
                try {
                    if (this.mRegisterPlaylistArtObserver && !this.mPlaylistArtObserverRegistered) {
                        this.mPlaylistArtObserverRegistered = true;
                        this.mAppContext.getContentResolver().registerContentObserver(PlaylistArtStore.getBaseUri(this.mAppContext), true, this.mPlaylistArtObserver);
                    }
                    if (this.mUri != null) {
                        this.mAppContext.getContentResolver().registerContentObserver(this.mUri, true, this.mUriObserver);
                        this.mUriObserverRegistered = true;
                    }
                } finally {
                }
            }
        }
        super.onStartLoading();
    }

    public void playlistArtChanged(Uri uri) {
    }

    public void setUri(Uri uri) {
        this.mUri = uri;
    }

    public boolean shouldLoaderBeRestarted() {
        Boolean bool;
        return !TextUtils.isEmpty(this.mPermission) && ((bool = this.mPermissionForLatestLoad) == null || isPermissionGranted() != bool.booleanValue());
    }
}
