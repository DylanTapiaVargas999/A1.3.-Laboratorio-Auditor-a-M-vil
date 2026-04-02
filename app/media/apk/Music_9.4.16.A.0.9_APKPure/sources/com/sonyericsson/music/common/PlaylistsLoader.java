package com.sonyericsson.music.common;

import android.content.Context;
import androidx.loader.content.CursorLoader;
import androidx.loader.content.Loader;
import androidx.loader.content.Loader.ForceLoadContentObserver;
import com.sonyericsson.music.common.DBUtils;
/* loaded from: classes.dex */
public class PlaylistsLoader extends CursorLoader {
    private final ForceLoadContentObserver mContentObserver;
    private final boolean mIsManageMode;
    private final Mode mMode;
    private DBUtils.PlaylistSortOrder mPlaylistSortOrder;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.sonyericsson.music.common.PlaylistsLoader$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$common$PlaylistsLoader$Mode;

        static {
            int[] iArr = new int[Mode.values().length];
            $SwitchMap$com$sonyericsson$music$common$PlaylistsLoader$Mode = iArr;
            try {
                iArr[Mode.LOCAL_ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$PlaylistsLoader$Mode[Mode.LOCAL_NON_SMART.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$PlaylistsLoader$Mode[Mode.LOCAL_EDITABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum Mode {
        LOCAL_ALL,
        LOCAL_NON_SMART,
        LOCAL_EDITABLE
    }

    public PlaylistsLoader(Context context, Mode mode, DBUtils.PlaylistSortOrder playlistSortOrder, boolean z) {
        super(context);
        this.mContentObserver = new Loader.ForceLoadContentObserver();
        this.mMode = mode;
        this.mPlaylistSortOrder = playlistSortOrder;
        this.mIsManageMode = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051  */
    @Override // androidx.loader.content.CursorLoader, androidx.loader.content.AsyncTaskLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.database.Cursor loadInBackground() {
        /*
            r5 = this;
            android.content.Context r0 = r5.getContext()
            boolean r1 = com.sonyericsson.music.common.PermissionUtils.isReadStoragePermissionGranted(r0)
            r2 = 0
            if (r1 == 0) goto L56
            com.sonyericsson.music.common.DBUtils$PlaylistSortOrder r1 = r5.mPlaylistSortOrder
            if (r1 != 0) goto L25
            android.content.Context r1 = r5.getContext()
            com.sonyericsson.music.common.DBUtils$PlaylistSortOrder r3 = com.sonyericsson.music.common.DBUtils.PlaylistSortOrder.ALPHABETICAL
            int r3 = r3.getIndex()
            java.lang.String r4 = "pref_key_playlist_sort_order"
            int r1 = com.sonyericsson.music.common.SettingsProviderWrapper.get(r1, r4, r3)
            com.sonyericsson.music.common.DBUtils$PlaylistSortOrder r1 = com.sonyericsson.music.common.DBUtils.PlaylistSortOrder.indexToSortOrder(r1)
            r5.mPlaylistSortOrder = r1
        L25:
            int[] r1 = com.sonyericsson.music.common.PlaylistsLoader.AnonymousClass1.$SwitchMap$com$sonyericsson$music$common$PlaylistsLoader$Mode
            com.sonyericsson.music.common.PlaylistsLoader$Mode r3 = r5.mMode
            int r3 = r3.ordinal()
            r1 = r1[r3]
            r3 = 1
            if (r1 == r3) goto L45
            r3 = 2
            if (r1 == r3) goto L42
            r3 = 3
            if (r1 == r3) goto L39
            goto L4f
        L39:
            com.sonyericsson.music.common.DBUtils$PlaylistsFilter r1 = com.sonyericsson.music.common.DBUtils.PlaylistsFilter.NON_HIDDEN_EDITABLE
        L3b:
            com.sonyericsson.music.common.DBUtils$PlaylistSortOrder r2 = r5.mPlaylistSortOrder
            android.database.Cursor r2 = com.sonyericsson.music.common.DBUtils.getLocalPlaylists(r0, r1, r2)
            goto L4f
        L42:
            com.sonyericsson.music.common.DBUtils$PlaylistsFilter r1 = com.sonyericsson.music.common.DBUtils.PlaylistsFilter.NON_HIDDEN_NON_SMART
            goto L3b
        L45:
            boolean r1 = r5.mIsManageMode
            if (r1 == 0) goto L4c
            com.sonyericsson.music.common.DBUtils$PlaylistsFilter r1 = com.sonyericsson.music.common.DBUtils.PlaylistsFilter.ALL_INCLUDING_HIDDEN
            goto L3b
        L4c:
            com.sonyericsson.music.common.DBUtils$PlaylistsFilter r1 = com.sonyericsson.music.common.DBUtils.PlaylistsFilter.ALL_NON_HIDDEN
            goto L3b
        L4f:
            if (r2 == 0) goto L56
            androidx.loader.content.Loader.ForceLoadContentObserver r0 = r5.mContentObserver
            r2.registerContentObserver(r0)
        L56:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.common.PlaylistsLoader.loadInBackground():android.database.Cursor");
    }
}
