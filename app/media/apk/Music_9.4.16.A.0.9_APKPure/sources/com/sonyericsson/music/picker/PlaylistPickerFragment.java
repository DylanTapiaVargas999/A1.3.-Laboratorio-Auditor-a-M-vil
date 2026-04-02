package com.sonyericsson.music.picker;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Pair;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CursorAdapter;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.content.CursorLoader;
import androidx.loader.content.Loader;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.PlaylistsLoader;
import com.sonyericsson.music.common.UIUtils;
import com.sonyericsson.music.library.LibraryListFragment;
import com.sonyericsson.music.library.PlaylistsAdapter;
import com.sonyericsson.music.library.PlaylistsCursorWrapper;
import com.sonyericsson.music.library.SystemUIConfig;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.playlist.provider.PlaylistArtStore;
import com.sonymobile.music.common.ThreadingUtils;
import java.lang.ref.WeakReference;
import java.util.List;
/* loaded from: classes.dex */
public class PlaylistPickerFragment extends LibraryListFragment {
    private static final int LOADER_LOCAL_PLAYLIST_ART = 1;
    private static final int LOADER_PLAYLISTS = 0;
    private ArtDecoder mArtDecoder;

    /* loaded from: classes.dex */
    private static class SetPickedResult extends AsyncTask<Void, Void, Intent> {
        private final String SHORTCUT_ID_PLAYLIST_PREFIX = "music-shortcut-playlist-";
        private final WeakReference<Activity> mActivity;
        private final int mInternalId;
        private final String mPickAction;

        SetPickedResult(Activity activity, int i) {
            this.mActivity = new WeakReference<>(activity);
            this.mPickAction = activity != null ? activity.getIntent().getAction() : null;
            this.mInternalId = i;
        }

        private Intent createPickUri(Context context, int i) {
            ThreadingUtils.throwIfMainDebug();
            Cursor cursor = null;
            try {
                Cursor query = context.getContentResolver().query(MusicInfoStore.Playlists.getContentUri(i), new String[]{"mediastore_id"}, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            Uri withAppendedPath = Uri.withAppendedPath(MusicInfoStore.Audio.Playlists.EXTERNAL_CONTENT_URI, String.valueOf(query.getInt(query.getColumnIndex("mediastore_id"))));
                            Intent intent = new Intent();
                            intent.setData(withAppendedPath);
                            query.close();
                            return intent;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = query;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (query != null) {
                    query.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }

        private Intent createShortcutIntent(Context context, int i) {
            Intent intent;
            ThreadingUtils.throwIfMainDebug();
            ContentResolver contentResolver = context.getContentResolver();
            Cursor cursor = null;
            try {
                int i2 = 0;
                Cursor query = contentResolver.query(MusicInfoStore.Playlists.getContentUri(i), new String[]{"name", "mediastore_id"}, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            int i3 = query.getInt(query.getColumnIndex("mediastore_id"));
                            String string = query.getString(query.getColumnIndex("name"));
                            Intent intent2 = new Intent(context, MusicActivity.class);
                            intent2.setAction("android.intent.action.VIEW");
                            intent2.setType(MusicInfoStore.Audio.Playlists.CONTENT_TYPE);
                            intent2.putExtra("playlist", String.valueOf(i3));
                            Cursor myPlaylistTracksCursor = DBUtils.getMyPlaylistTracksCursor(contentResolver, DBUtils.getMyPlaylistProjection(false), i);
                            List<Pair<String, String>> unique2by2Images = AlbumArtUtils.getUnique2by2Images(myPlaylistTracksCursor, "artist", "album", "album_id");
                            Uri[] uriArr = new Uri[unique2by2Images.size()];
                            for (Pair<String, String> pair : unique2by2Images) {
                                uriArr[i2] = AlbumArtUtils.getAlbumArtUri((String) pair.first, (String) pair.second);
                                i2++;
                            }
                            Bitmap createPlaylistBitmap = AlbumArtUtils.createPlaylistBitmap(context, uriArr, (int) context.getResources().getDimension(R.dimen.icon_image_size));
                            if (myPlaylistTracksCursor != null) {
                                myPlaylistTracksCursor.close();
                            }
                            if (MusicUtils.SUPPORT_SDK_Q_API) {
                                intent = LibraryListFragment.createShortcutIntentResult(context, string, "music-shortcut-playlist-" + i, createPlaylistBitmap, intent2, R.drawable.musicplayer_library_default_album);
                            } else {
                                Intent intent3 = new Intent();
                                if (createPlaylistBitmap != null) {
                                    intent3.putExtra("android.intent.extra.shortcut.ICON", createPlaylistBitmap);
                                } else {
                                    intent3.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(context, R.drawable.musicplayer_library_default_album));
                                }
                                intent = intent3;
                            }
                            intent.putExtra("android.intent.extra.shortcut.INTENT", intent2);
                            intent.putExtra("android.intent.extra.shortcut.NAME", string);
                            query.close();
                            return intent;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = query;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                if (query != null) {
                    query.close();
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Intent doInBackground(Void... voidArr) {
            String str;
            Activity activity = this.mActivity.get();
            if (activity == null || (str = this.mPickAction) == null) {
                return null;
            }
            return "android.intent.action.CREATE_SHORTCUT".equals(str) ? createShortcutIntent(activity, this.mInternalId) : createPickUri(activity, this.mInternalId);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Intent intent) {
            Activity activity = this.mActivity.get();
            if (activity != null) {
                activity.setResult(intent != null ? -1 : 0, intent);
                activity.finish();
            }
        }
    }

    public static PlaylistPickerFragment newInstance() {
        return new PlaylistPickerFragment();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.library.LibraryListFragment
    public CursorAdapter getAdapter() {
        FragmentActivity activity = getActivity();
        if (this.mArtDecoder == null) {
            this.mArtDecoder = new ArtDecoder(activity);
        }
        return new PlaylistsAdapter(activity, this.mArtDecoder, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.library.LibraryListFragment, com.sonyericsson.music.library.LibraryBaseFragment
    public View getHeaderView() {
        return null;
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment
    protected int[] getLoaderIds() {
        return new int[]{0, 1};
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.library.BaseFragment
    public MusicActivity getMusicActivity() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.library.LibraryListFragment
    public String getNoContentText() {
        return getString(R.string.music_strings_nocontent_txt);
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected SystemUIConfig getSystemUIConfig() {
        return SystemUIConfig.noActionBar(getContext());
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.loader.app.LoaderManager.LoaderCallbacks
    public Loader onCreateLoader(int i, Bundle bundle) {
        if (i == 0) {
            return new PlaylistsLoader(getActivity(), PlaylistsLoader.Mode.LOCAL_NON_SMART, null, false);
        }
        if (i == 1) {
            return new CursorLoader(getActivity(), PlaylistArtStore.LocalPlaylistArtUri.getUri(getActivity()), null, null, null, null);
        }
        return null;
    }

    @Override // com.sonyericsson.music.library.LibraryBaseFragment, androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        ArtDecoder artDecoder = this.mArtDecoder;
        if (artDecoder != null) {
            artDecoder.destroy();
            this.mArtDecoder = null;
        }
        super.onDestroy();
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        FragmentActivity activity = getActivity();
        if (j != -1) {
            new SetPickedResult(getActivity(), (int) j).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
            return;
        }
        activity.setResult(0);
        activity.finish();
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader loader, Cursor cursor) {
        int id = loader.getId();
        if (id == 1) {
            ((PlaylistsAdapter) this.mAdapter.getWrappedAdapter()).loadPlaylistArtUriToAdapter(cursor, false);
        } else if (id == 0) {
            if ((cursor == null || cursor.getCount() == 0) && !this.mViewDestroyed) {
                showNoContentHeaderView();
            }
            super.onLoadFinished(loader, (Cursor) new PlaylistsCursorWrapper(cursor));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        UIUtils.setEtePaddingForOverflowViews(this.mListView);
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment
    protected boolean usesStoragePermission() {
        return false;
    }
}
