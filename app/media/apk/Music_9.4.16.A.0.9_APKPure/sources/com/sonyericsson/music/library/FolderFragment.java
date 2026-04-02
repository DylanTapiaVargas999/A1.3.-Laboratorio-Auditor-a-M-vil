package com.sonyericsson.music.library;

import android.app.Activity;
import android.content.ContentUris;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.CursorAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.loader.content.Loader;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.MusicFragmentManager;
import com.sonyericsson.music.NowPlayingUpdater;
import com.sonyericsson.music.R;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.AnimationHelper;
import com.sonyericsson.music.common.ContextMenuBuilder;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.FolderActions;
import com.sonyericsson.music.common.MenuUtils;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.OpenAndPlayConditions;
import com.sonyericsson.music.common.PaletteUtils;
import com.sonyericsson.music.common.RefreshPlaylistArtService;
import com.sonyericsson.music.common.Sender;
import com.sonyericsson.music.common.Track;
import com.sonyericsson.music.common.TrackActions;
import com.sonyericsson.music.library.BaseFragment;
import com.sonyericsson.music.metadata.EditMusicInfoUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.player.PlayerController;
import com.sonyericsson.music.ui.LibraryImageHeaderLayout;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class FolderFragment extends LibraryListFragment {
    private static final int FADE_IN_FADE_OUT_DURATION = 200;
    private static final String KEY_AGGREGATOR = "aggregator";
    private static final String KEY_FOLDER_ART_URI = "folder-art-uri";
    private static final String KEY_FOLDER_ID = "folder-id";
    private static final String KEY_FOLDER_NAME = "folder-name";
    private static final String KEY_FOLDER_PATH = "folder-path";
    private static final int LOAD_FILES = 1;
    private static final int REQUEST_CODE_METADATA = 0;
    public static final String TAG = "folder";
    private MusicActivity mActivity;
    private GoogleAnalyticsDataAggregator mAggregator;
    private ArtDecoder mArtDecoder;
    private int mDefaultArtSize;
    private ImageView mFolderArtDefaultImage;
    private ImageView mFolderArtImage;
    private Uri mFolderArtUri;
    private MenuUtils.FolderData mFolderData;
    private String mFolderId;
    private String mFolderName;
    private String mFolderPath;
    private Uri mFolderUri;
    private boolean mNotFirstLoad;
    private TextView mNumberOfTracks;
    private View mShuffleView;
    private boolean mTrackListEmpty;
    private Uri mTracksUri;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class ArtDecoderListener extends ArtDecoder.OnDecodedListener {
        private final WeakReference<Activity> mActivityRef;
        private final WeakReference<ImageView> mArtImageRef;
        private final WeakReference<ImageView> mDefaultArtImageRef;

        ArtDecoderListener(Activity activity, ImageView imageView, ImageView imageView2) {
            this.mActivityRef = new WeakReference<>(activity);
            this.mArtImageRef = new WeakReference<>(imageView);
            this.mDefaultArtImageRef = new WeakReference<>(imageView2);
        }

        @Override // com.sonyericsson.music.artdecoder.ArtDecoder.OnDecodedListener
        public void onDecoded(Bitmap bitmap) {
            Activity activity = this.mActivityRef.get();
            ImageView imageView = this.mArtImageRef.get();
            ImageView imageView2 = this.mDefaultArtImageRef.get();
            if (activity == null || imageView == null || imageView2 == null) {
                return;
            }
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
                AnimationHelper.crossFadeInFadeOut(activity, imageView, imageView2, 200, null, null);
                imageView2.setVisibility(4);
                return;
            }
            imageView2.setImageDrawable(activity.getResources().getDrawable(R.drawable.folder_default));
            imageView2.setVisibility(0);
            imageView.setVisibility(4);
        }
    }

    /* loaded from: classes.dex */
    static class ContextMenuData {
        final Cursor mCursor;
        final int mSelectedPosition;

        ContextMenuData(Cursor cursor, int i) {
            this.mCursor = cursor;
            this.mSelectedPosition = i;
        }
    }

    private Uri getFolderArtUri() {
        if (this.mFolderArtUri == null) {
            this.mFolderArtUri = (Uri) getArguments().getParcelable(KEY_FOLDER_ART_URI);
        }
        return this.mFolderArtUri;
    }

    private String getFolderId() {
        if (this.mFolderId == null) {
            this.mFolderId = getArguments().getString(KEY_FOLDER_ID, GoogleAnalyticsConstants.EMPTY_LABEL);
        }
        return this.mFolderId;
    }

    private String getFolderName() {
        if (this.mFolderName == null) {
            this.mFolderName = getArguments().getString(KEY_FOLDER_NAME, GoogleAnalyticsConstants.EMPTY_LABEL);
        }
        return this.mFolderName;
    }

    private String getFolderPath() {
        if (this.mFolderPath == null) {
            this.mFolderPath = getArguments().getString(KEY_FOLDER_PATH, GoogleAnalyticsConstants.EMPTY_LABEL);
        }
        return this.mFolderPath;
    }

    private Uri getFolderUri() {
        if (this.mFolderUri == null) {
            this.mFolderUri = MusicInfoStore.Files.getContentUri(DBUtils.EXTERNAL_MEDIA, Long.parseLong(getFolderId()));
        }
        return this.mFolderUri;
    }

    private int getNbrOfTracksFromCursor(Cursor cursor) {
        if (cursor != null) {
            return cursor.getCount();
        }
        return 0;
    }

    private View getShuffleView() {
        if (this.mShuffleView == null) {
            this.mShuffleView = View.inflate(getActivity(), R.layout.listitem_shuffle, null);
        }
        return this.mShuffleView;
    }

    public static FolderFragment newInstance(String str, String str2, String str3, Uri uri, GoogleAnalyticsDataAggregator googleAnalyticsDataAggregator) {
        FolderFragment folderFragment = new FolderFragment();
        Bundle bundle = new Bundle();
        if (googleAnalyticsDataAggregator != null) {
            googleAnalyticsDataAggregator.add("folder");
            bundle.putParcelable(KEY_AGGREGATOR, googleAnalyticsDataAggregator);
        }
        if (str3 != null) {
            bundle.putString(KEY_FOLDER_NAME, str3);
        }
        if (str2 != null) {
            bundle.putString(KEY_FOLDER_PATH, str2);
        }
        if (str != null) {
            bundle.putString(KEY_FOLDER_ID, str);
        }
        if (uri != null) {
            bundle.putParcelable(KEY_FOLDER_ART_URI, uri);
            Integer colorPick = PaletteUtils.getColorPick(uri, str3 != null ? str3.hashCode() : 0);
            if (colorPick != null) {
                bundle.putInt(BaseFragment.KEY_CACHED_BACKGROUND_COLOR, colorPick.intValue());
            }
        }
        folderFragment.setArguments(bundle);
        return folderFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshFolderTracks() {
        getLoaderManager();
        getLoaderManager().restartLoader(1, null, this);
    }

    private boolean setFolderData(int i, String str, String str2, Uri uri) {
        if (this.mFolderData != null || i == 0 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        this.mFolderData = new MenuUtils.FolderData(i, str, str2, uri);
        return true;
    }

    private void setHeaderInfoFolderPath(String str) {
        TextView textView = (TextView) this.mTitleHeaderView.findViewById(R.id.subtitle1);
        textView.setMaxLines(2);
        textView.setText(str);
    }

    private void setHeaderInfoNbrOfTracks(Cursor cursor) {
        int nbrOfTracksFromCursor = getNbrOfTracksFromCursor(cursor);
        this.mNumberOfTracks.setText(nbrOfTracksFromCursor != 1 ? getString(R.string.music_library_nbr_of_tracks_txt, Integer.valueOf(nbrOfTracksFromCursor)) : getString(R.string.music_library_one_track_txt));
    }

    private boolean validatePlaybackRights(int i, MusicActivity musicActivity) {
        Cursor cursor = (Cursor) this.mAdapter.getItem(i);
        if (cursor != null) {
            return MusicUtils.validatePlaybackRights(ContentUris.withAppendedId(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, cursor.getInt(cursor.getColumnIndex("_id"))), musicActivity);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.library.LibraryListFragment
    public CursorAdapter getAdapter() {
        return new FolderAdapter(getActivity());
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment
    protected int[] getLoaderIds() {
        return new int[]{1};
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected BaseFragment.MatcherData[] getMatcherUris() {
        StringBuilder sb;
        String str;
        boolean z = MusicUtils.SUPPORT_SDK_R_API;
        if (z) {
            sb = new StringBuilder();
            sb.append(MusicInfoStore.Files.getContentUri(DBUtils.EXTERNAL_MEDIA).getEncodedPath().substring(1));
            str = "/*";
        } else {
            sb = new StringBuilder();
            sb.append(MusicInfoStore.Files.getContentUri(DBUtils.EXTERNAL_MEDIA).getEncodedPath().substring(1));
            str = "/#";
        }
        sb.append(str);
        String sb2 = sb.toString();
        BaseFragment.MatcherData[] matcherDataArr = new BaseFragment.MatcherData[1];
        matcherDataArr[0] = new BaseFragment.MatcherData(1, sb2, z ? MusicInfoStore.AUTHORITY : "media");
        return matcherDataArr;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Uri uri;
        if (i == 0 && i2 == -1 && (uri = (Uri) intent.getParcelableExtra(EditMusicInfoUtils.ART_URI)) != null) {
            EditMusicInfoUtils.clearCaches(this.mActivity);
            MusicFragmentManager musicFragmentManager = this.mActivity.getMusicFragmentManager();
            musicFragmentManager.popBackStack(this.mActivity);
            musicFragmentManager.openFragment(newInstance(this.mFolderId, this.mFolderPath, this.mFolderName, uri, this.mAggregator), "folder", false, true);
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.mActivity = (MusicActivity) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onContextItemSelected(MenuItem menuItem) {
        super.onContextItemSelected(menuItem);
        ContextMenuData contextMenuData = (ContextMenuData) getContextMenuData();
        if (contextMenuData == null || contextMenuData.mCursor == null) {
            return false;
        }
        PlayerController playerController = this.mPlayerController;
        boolean z = playerController != null && playerController.isServiceSet();
        Cursor cursor = contextMenuData.mCursor;
        try {
            long j = cursor.getLong(cursor.getColumnIndex("_id"));
            String valueOf = String.valueOf(j);
            int itemId = menuItem.getItemId();
            if (itemId == 7) {
                FolderActions.addFolderTrackToDialog(this.mActivity, getFragmentManager(), valueOf, getFolderName(), false);
                return true;
            } else if (itemId == 8) {
                FolderActions.deleteFolderTrack(this.mActivity, Uri.withAppendedPath(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, valueOf), cursor.getString(cursor.getColumnIndex("_display_name")), this.mFolderId, new FolderActions.DeleteFolderTrackCallback() { // from class: com.sonyericsson.music.library.FolderFragment.1
                    @Override // com.sonyericsson.music.common.FolderActions.DeleteFolderTrackCallback
                    public void deleteTrackComplete() {
                        FolderFragment.this.refreshFolderTracks();
                    }
                });
                return true;
            } else if (itemId == 10) {
                Sender.sendSingleFile(this.mActivity.getApplicationContext(), j);
                return true;
            } else {
                if (itemId != 12) {
                    if (itemId == 15) {
                        TrackActions.addToFavourites(this.mActivity, j);
                        return true;
                    } else if (itemId == 20) {
                        TrackActions.launchEditMusicInfoWithResult(this, j, 0);
                        return true;
                    } else if (itemId != 21) {
                        return false;
                    }
                }
                boolean z2 = menuItem.getItemId() == 21;
                if (z) {
                    FolderActions.enqueueFolderTrack(this.mPlayerController, j, getFolderUri(), contextMenuData.mSelectedPosition, z2);
                }
                return true;
            }
        } finally {
            cursor.close();
        }
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, com.sonyericsson.music.library.LibraryBaseFragment, com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mAggregator = (GoogleAnalyticsDataAggregator) getArguments().getParcelable(KEY_AGGREGATOR);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.mFolderArtUri = (Uri) bundle.getParcelable(KEY_FOLDER_ART_URI);
        this.mDefaultArtSize = getResources().getDimensionPixelSize(R.dimen.header_view_art_size);
        this.mArtDecoder = new ArtDecoder(this.mActivity);
        try {
            setFolderData(Integer.parseInt(getFolderId()), getFolderName(), getFolderPath(), getFolderArtUri());
        } catch (NumberFormatException unused) {
        }
    }

    @Override // androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        int i = adapterContextMenuInfo.position;
        Cursor cursor = this.mAdapter.getCursor();
        if (this.mAdapter.getItemViewType(i) == -2) {
            return;
        }
        ContextMenuBuilder contextMenuBuilder = new ContextMenuBuilder();
        PlayerController playerController = this.mPlayerController;
        boolean isInPlayQueueMode = playerController != null ? playerController.getPlayerState().isInPlayQueueMode() : false;
        setContextMenuData(new ContextMenuData(DBUtils.copySingleRow(cursor), i - this.mAdapter.getHeaderCount()));
        String string = cursor.getString(cursor.getColumnIndex("_display_name"));
        PlayerController playerController2 = this.mPlayerController;
        if (playerController2 != null) {
            Track currentTrack = playerController2.getPlayerState().getCurrentTrack();
            if (adapterContextMenuInfo.id != (currentTrack != null ? currentTrack.getId() : -1L)) {
                contextMenuBuilder.setDeleteFromStorage(true);
            }
        }
        contextMenuBuilder.setTitle(string).setEnqueue(isInPlayQueueMode).setSend(true).setAddTo(true).setEditMusicInfo(true).setAddToFavorites(true).build(contextMenu);
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.loader.app.LoaderManager.LoaderCallbacks
    public Loader onCreateLoader(int i, Bundle bundle) {
        if (i == 1) {
            this.mTracksUri = getFolderUri();
            return new FolderLoader(getActivity(), getFolderId());
        }
        return null;
    }

    @Override // com.sonyericsson.music.library.LibraryBaseFragment, androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (this.mFolderData != null) {
            menuInflater.inflate(R.menu.options_folder_menu, menu);
        }
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, com.sonyericsson.music.library.LibraryBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        LibraryImageHeaderLayout libraryImageHeaderLayout = (LibraryImageHeaderLayout) layoutInflater.inflate(R.layout.frag_library_image_header, (ViewGroup) null);
        this.mTitleHeaderView = libraryImageHeaderLayout;
        this.mFolderArtImage = (ImageView) libraryImageHeaderLayout.findViewById(R.id.image);
        this.mFolderArtDefaultImage = (ImageView) this.mTitleHeaderView.findViewById(R.id.defaultImage);
        TextView textView = (TextView) this.mTitleHeaderView.findViewById(R.id.subtitle2);
        this.mNumberOfTracks = textView;
        textView.setVisibility(0);
        Uri folderArtUri = getFolderArtUri();
        if (folderArtUri != null) {
            setAlbumArt(folderArtUri);
        }
        setHeaderInfoFolderPath(getFolderPath());
        setHeaderViewWithTitle(getFolderName());
        return onCreateView;
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        ArtDecoder artDecoder = this.mArtDecoder;
        if (artDecoder != null) {
            artDecoder.destroy();
            this.mArtDecoder = null;
        }
        FolderActions.clearDeleteFolderTrackCallback();
        super.onDestroy();
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, com.sonyericsson.music.library.LibraryBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.mShuffleView = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.mActivity = null;
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        boolean z = this.mAdapter.getItemViewType(i) == -2;
        if (this.mTrackListEmpty || this.mTracksUri == null) {
            return;
        }
        MusicActivity musicActivity = (MusicActivity) getActivity();
        int headerCount = this.mAdapter.getHeaderCount();
        boolean z2 = i == headerCount + (-1);
        if (musicActivity == null || musicActivity.isFinishing()) {
            return;
        }
        if (z2 || validatePlaybackRights(i, musicActivity)) {
            if (!z || z2) {
                musicActivity.openAndPlayContent(this.mTracksUri, new OpenAndPlayConditions().setTracksPosition(i - headerCount).setShuffle(z2));
                GoogleAnalyticsDataAggregator googleAnalyticsDataAggregator = this.mAggregator;
                if (googleAnalyticsDataAggregator != null) {
                    googleAnalyticsDataAggregator.sendPlay(musicActivity);
                }
            }
        }
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader loader, Cursor cursor) {
        MusicActivity musicActivity;
        if (this.mViewDestroyed || (musicActivity = this.mActivity) == null || musicActivity.isFinishing() || loader.getId() != 1) {
            return;
        }
        if (cursor == null || cursor.getCount() == 0) {
            removeHeader(this.mShuffleView);
            showNoContentHeaderView();
            this.mTrackListEmpty = true;
            setHeaderInfoNbrOfTracks(cursor);
            setAlbumArt(null);
            if (this.mNotFirstLoad) {
                popBackStack();
            }
        } else {
            removeNoContentHeaderView();
            addHeader(getShuffleView());
            setHeaderInfoNbrOfTracks(cursor);
            Uri folderArtUri = AlbumArtUtils.getFolderArtUri(this.mActivity, cursor, "artist", "album", "album_id");
            if (folderArtUri != null && !folderArtUri.equals(this.mFolderArtUri)) {
                RefreshPlaylistArtService.update(this.mActivity, getFolderUri());
                this.mFolderArtUri = folderArtUri;
                setAlbumArt(folderArtUri);
            }
        }
        super.onLoadFinished(loader, cursor);
        this.mNotFirstLoad = true;
    }

    @Override // com.sonyericsson.music.library.BaseFragment, com.sonyericsson.music.NowPlayingUpdater.NowPlayingInfoListener
    public void onNowPlayingInfoChanged(NowPlayingUpdater.NowPlayingInfo nowPlayingInfo) {
        FolderAdapter folderAdapter = (FolderAdapter) this.mAdapter.getWrappedAdapter();
        folderAdapter.setNowPlayingInfo((nowPlayingInfo == null || matchUri(nowPlayingInfo.getSourceUri()) == -1) ? null : null);
        folderAdapter.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        int i = itemId == R.id.menu_option_add_to_playlist ? 7 : itemId == R.id.menu_option_enqueue ? 12 : itemId == R.id.menu_option_enqueue_last ? 21 : -1;
        if (i <= -1 || !MenuUtils.onFolderContextItemSelected(getMusicActivity(), i, this.mFolderData, this.mAggregator)) {
            return super.onOptionsItemSelected(menuItem);
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ((MusicActivity) getActivity()).getNowPlayingUpdater().removeListener(this);
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((MusicActivity) getActivity()).getNowPlayingUpdater().addListener(this);
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelable(KEY_FOLDER_ART_URI, this.mFolderArtUri);
        super.onSaveInstanceState(bundle);
    }

    void setAlbumArt(Uri uri) {
        if (uri == null) {
            this.mFolderArtDefaultImage.setVisibility(0);
            this.mFolderArtImage.setVisibility(4);
            return;
        }
        String uri2 = uri.toString();
        String folderName = getFolderName();
        if (TextUtils.isEmpty(uri2) || TextUtils.isEmpty(folderName)) {
            this.mFolderArtDefaultImage.setImageDrawable(this.mActivity.getResources().getDrawable(R.drawable.folder_default));
            this.mFolderArtDefaultImage.setVisibility(0);
            this.mFolderArtImage.setVisibility(4);
            return;
        }
        ArtDecoderListener artDecoderListener = new ArtDecoderListener(this.mActivity, this.mFolderArtImage, this.mFolderArtDefaultImage);
        ArtDecoder artDecoder = this.mArtDecoder;
        int hashCode = folderName.hashCode();
        int i = this.mDefaultArtSize;
        artDecoder.load(uri2, hashCode, i, i, folderName, artDecoderListener);
    }
}
