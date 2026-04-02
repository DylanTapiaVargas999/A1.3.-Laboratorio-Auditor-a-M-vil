package com.sonyericsson.music.picker;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.content.Loader;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.IntentConstants;
import com.sonyericsson.music.common.MenuUtils;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.common.UIUtils;
import com.sonyericsson.music.library.AlbumsAdapter;
import com.sonyericsson.music.library.AlbumsFragment;
import com.sonyericsson.music.library.LibraryListFragment;
import com.sonyericsson.music.library.SystemUIConfig;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
/* loaded from: classes.dex */
public class AlbumShortcutFragment extends AlbumsFragment {
    private final String SHORTCUT_ID_ALBUM_PREFIX = "music-shortcut-album-";

    public static AlbumShortcutFragment newInstance() {
        return new AlbumShortcutFragment();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.library.AlbumsFragment, com.sonyericsson.music.library.LibraryListFragment
    public AlbumsAdapter getAdapter() {
        if (this.mArtDecoder == null) {
            this.mArtDecoder = new ArtDecoder(getActivity());
        }
        return new AlbumsAdapter(getActivity(), this.mArtDecoder, false, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.library.LibraryListFragment, com.sonyericsson.music.library.LibraryBaseFragment
    public View getHeaderView() {
        return null;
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

    @Override // com.sonyericsson.music.library.AlbumsFragment
    protected boolean isAlbumsShownAsGrid(Context context) {
        return false;
    }

    @Override // com.sonyericsson.music.library.AlbumsFragment, androidx.fragment.app.Fragment
    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    @Override // com.sonyericsson.music.library.AlbumsFragment, androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
    }

    @Override // com.sonyericsson.music.library.AlbumsFragment, com.sonyericsson.music.library.LibraryBaseFragment, androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    @Override // com.sonyericsson.music.library.AlbumsFragment, com.sonyericsson.music.library.LibraryListFragment, android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        Intent intent;
        FragmentActivity activity = getActivity();
        if (j == -1) {
            activity.setResult(0);
            activity.finish();
            return;
        }
        MenuUtils.AlbumData albumData = (MenuUtils.AlbumData) this.mAdapter.getItem(i);
        if (albumData != null) {
            Intent intent2 = new Intent(activity, MusicActivity.class);
            intent2.setAction("android.intent.action.VIEW");
            intent2.setType(MusicInfoStore.Audio.Albums.CONTENT_TYPE);
            intent2.putExtra(IntentConstants.EXTRA_ALBUM_ID, j);
            String replaceUnknownAlbumWithLocalizedString = StringUtils.replaceUnknownAlbumWithLocalizedString(activity, albumData.getAlbumName());
            intent2.putExtra("ALBUM_NAME", replaceUnknownAlbumWithLocalizedString);
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(R.dimen.icon_image_size);
            Bitmap decodeAlbumArt = AlbumArtUtils.getDecodeAlbumArt(activity.getApplicationContext(), albumData.getArtistName(), albumData.getAlbumName(), dimensionPixelSize, Bitmap.Config.RGB_565);
            Bitmap scaleBitmap = decodeAlbumArt != null ? AlbumArtUtils.scaleBitmap(decodeAlbumArt, dimensionPixelSize, decodeAlbumArt.getWidth()) : null;
            if (decodeAlbumArt != null && scaleBitmap != decodeAlbumArt) {
                decodeAlbumArt.recycle();
            }
            if (MusicUtils.SUPPORT_SDK_Q_API) {
                intent = LibraryListFragment.createShortcutIntentResult(activity, replaceUnknownAlbumWithLocalizedString, "music-shortcut-album-" + j, scaleBitmap, intent2, R.drawable.musicplayer_library_default_album);
            } else {
                intent = new Intent();
                if (scaleBitmap == null) {
                    intent.putExtra("android.intent.extra.shortcut.ICON_RESOURCE", Intent.ShortcutIconResource.fromContext(activity, R.drawable.musicplayer_library_default_album));
                } else {
                    intent.putExtra("android.intent.extra.shortcut.ICON", scaleBitmap);
                }
            }
            intent.putExtra("android.intent.extra.shortcut.INTENT", intent2);
            intent.putExtra("android.intent.extra.shortcut.NAME", replaceUnknownAlbumWithLocalizedString);
            activity.setResult(-1, intent);
        } else {
            activity.setResult(0);
        }
        activity.finish();
    }

    @Override // com.sonyericsson.music.library.AlbumsFragment, com.sonyericsson.music.library.LibraryListFragment, androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader loader, Cursor cursor) {
        if ((cursor == null || cursor.getCount() == 0) && !this.mViewDestroyed) {
            showNoContentHeaderView();
        }
        super.onLoadFinished(loader, cursor);
    }

    @Override // com.sonyericsson.music.library.AlbumsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        UIUtils.setEtePaddingForOverflowViews(this.mListView);
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment
    protected boolean usesStoragePermission() {
        return false;
    }
}
