package com.sonyericsson.music.library.artist;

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
import androidx.fragment.app.FragmentActivity;
import androidx.loader.content.Loader;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.MusicFragmentManager;
import com.sonyericsson.music.NowPlayingUpdater;
import com.sonyericsson.music.R;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.common.AlbumActions;
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.AnimationHelper;
import com.sonyericsson.music.common.ArtistImageUtils;
import com.sonyericsson.music.common.ContextMenuBuilder;
import com.sonyericsson.music.common.HighResAwarePermissionCursorLoader;
import com.sonyericsson.music.common.LibraryArtistAlbumsQueryParams;
import com.sonyericsson.music.common.LibraryArtistTracksQueryParams;
import com.sonyericsson.music.common.MenuUtils;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.PaletteUtils;
import com.sonyericsson.music.common.PermissionCursorLoader;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.library.AlbumFragment;
import com.sonyericsson.music.library.ArtistAlbumsAdapter;
import com.sonyericsson.music.library.BaseFragment;
import com.sonyericsson.music.library.GoogleAnalyticsDataAggregator;
import com.sonyericsson.music.library.LibraryListAdapter;
import com.sonyericsson.music.library.LibraryListFragment;
import com.sonyericsson.music.metadata.EditMusicInfoActivity;
import com.sonyericsson.music.metadata.EditMusicInfoUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.player.PlayerController;
import com.sonyericsson.music.ui.LibraryImageHeaderLayout;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class ArtistFragment extends LibraryListFragment {
    private static final int FADE_IN_FADE_OUT_DURATION = 200;
    private static final String KEY_AGGREGATOR = "artist-aggregator";
    private static final String KEY_ARTIST_ART_URI = "artist-art-uri";
    private static final String KEY_ARTIST_NAME = "artist-name";
    private static final String KEY_LOAD_TYPE = "load-type";
    private static final String KEY_LOAD_URI = "load-uri";
    private static final int LOAD_ARTIST_DATA = 2;
    private static final int LOAD_ARTIST_OBSERVER = 4;
    private static final int LOAD_ARTIST_TRACK_COUNT = 3;
    private static final int LOAD_LOCAL_ALBUMS = 1;
    private static final int REQUEST_CODE_METADATA = 1;
    public static final String TAG = "artist";
    private MusicActivity mActivity;
    private GoogleAnalyticsDataAggregator mAggregator;
    private int mAllTracksHeaderPosition;
    private ArtDecoder mArtDecoder;
    private TextView mArtistAlbumCount;
    private View mArtistAllTracksHeader;
    private ImageView mArtistArtDefaultImage;
    private ImageView mArtistArtImage;
    private Uri mArtistArtUri;
    private MenuUtils.ArtistData mArtistData;
    private String mArtistName;
    private TextView mArtistTracksCount;
    private Uri mArtistUri;
    private int mDefaultArtSize;
    private TextView mDiscographyHeader;
    private boolean mLoadedAlbum;
    private static final String[] LOCAL_TRACK_COLUMNS = {"_id", "artist_id", "artist", "album_id"};
    private static final String[] LOCAL_ALBUM_COLUMNS = {"_id", "artist_id", "artist"};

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
            if (bitmap == null) {
                imageView2.setVisibility(0);
                imageView.setVisibility(4);
                return;
            }
            imageView.setImageBitmap(bitmap);
            AnimationHelper.crossFadeInFadeOut(activity, imageView, imageView2, 200, null, null);
            imageView2.setVisibility(4);
            imageView.setVisibility(0);
        }
    }

    /* loaded from: classes.dex */
    public enum ArtistFragmentLoadType {
        ARTIST_ID,
        TRACK_ID,
        ALBUM_ID
    }

    /* loaded from: classes.dex */
    private static class ContextMenuData {
        final long mLocalId;
        final String mName;
        final int mSelectedPosition;

        ContextMenuData(long j, String str, int i) {
            this.mLocalId = j;
            this.mName = str;
            this.mSelectedPosition = i;
        }
    }

    private View getArtistAllTracksHeader() {
        MusicActivity musicActivity;
        if (this.mArtistAllTracksHeader == null && (musicActivity = this.mActivity) != null && !musicActivity.isFinishing()) {
            this.mArtistAllTracksHeader = View.inflate(this.mActivity, R.layout.frag_artist_all_tracks_header, null);
        }
        return this.mArtistAllTracksHeader;
    }

    private Uri getArtistArtUri() {
        if (this.mArtistArtUri == null) {
            this.mArtistArtUri = (Uri) getArguments().getParcelable(KEY_ARTIST_ART_URI);
        }
        return this.mArtistArtUri;
    }

    private TextView getArtistDiscographyHeader() {
        MusicActivity musicActivity;
        if (this.mDiscographyHeader == null && (musicActivity = this.mActivity) != null && !musicActivity.isFinishing()) {
            this.mDiscographyHeader = (TextView) View.inflate(this.mActivity, R.layout.listitem_divider_text, null);
            this.mDiscographyHeader.setText(this.mActivity.getString(R.string.music_artist_albums));
        }
        return this.mDiscographyHeader;
    }

    private long getArtistId() {
        Uri artistUri = getArtistUri();
        if (artistUri != null) {
            return Long.parseLong(artistUri.getLastPathSegment());
        }
        return -1L;
    }

    private String getArtistName() {
        if (this.mArtistName == null) {
            String string = getArguments().getString(KEY_ARTIST_NAME, GoogleAnalyticsConstants.EMPTY_LABEL);
            this.mArtistName = string;
            this.mArtistName = StringUtils.replaceUnknownArtistWithLocalizedString(this.mActivity, string);
        }
        return this.mArtistName;
    }

    private ArtistFragmentLoadType getLoadType() {
        return (ArtistFragmentLoadType) getArguments().getSerializable(KEY_LOAD_TYPE);
    }

    private Uri getLoadUri() {
        if (getLoadType() == ArtistFragmentLoadType.ALBUM_ID || getLoadType() == ArtistFragmentLoadType.TRACK_ID) {
            return (Uri) getArguments().getParcelable(KEY_LOAD_URI);
        }
        return null;
    }

    private void getLocalDataFromCursor(Cursor cursor) {
        long j = cursor.getLong(cursor.getColumnIndex("artist_id"));
        this.mArtistUri = ContentUris.withAppendedId(MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI, j);
        String string = cursor.getString(cursor.getColumnIndex("artist"));
        this.mArtistName = string;
        Uri artistArtUri = ArtistImageUtils.getArtistArtUri(string);
        this.mArtistName = StringUtils.replaceUnknownArtistWithLocalizedString(this.mActivity, this.mArtistName);
        setArtistArt(artistArtUri);
        if (setArtistData(j, this.mArtistName, artistArtUri)) {
            getActivity().invalidateOptionsMenu();
        }
    }

    public static ArtistFragment newInstance(ArtistFragmentLoadType artistFragmentLoadType, Uri uri, String str, Uri uri2, GoogleAnalyticsDataAggregator googleAnalyticsDataAggregator) {
        ArtistFragment artistFragment = new ArtistFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(KEY_LOAD_TYPE, artistFragmentLoadType);
        if (uri != null) {
            bundle.putParcelable(KEY_LOAD_URI, uri);
        }
        if (str != null) {
            bundle.putString(KEY_ARTIST_NAME, str);
        }
        if (uri2 != null) {
            bundle.putParcelable(KEY_ARTIST_ART_URI, uri2);
            Integer colorPick = PaletteUtils.getColorPick(uri2, str != null ? str.hashCode() : 0);
            if (colorPick != null) {
                bundle.putInt(BaseFragment.KEY_CACHED_BACKGROUND_COLOR, colorPick.intValue());
            }
        }
        if (googleAnalyticsDataAggregator != null) {
            googleAnalyticsDataAggregator.add("artist");
            bundle.putParcelable(KEY_AGGREGATOR, googleAnalyticsDataAggregator);
        }
        artistFragment.setArguments(bundle);
        return artistFragment;
    }

    private void openLocalAlbum(int i, long j) {
        LibraryListAdapter libraryListAdapter;
        Cursor cursor;
        if (j < 0 || (libraryListAdapter = this.mAdapter) == null || (cursor = (Cursor) libraryListAdapter.getItem(i)) == null) {
            return;
        }
        Uri withAppendedId = ContentUris.withAppendedId(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, j);
        String artistName = getArtistName();
        int columnIndex = cursor.getColumnIndex("album");
        String string = columnIndex != -1 ? cursor.getString(columnIndex) : null;
        ((MusicActivity) getActivity()).getMusicFragmentManager().openFragment(AlbumFragment.newInstance(withAppendedId, string, artistName, AlbumArtUtils.getAlbumArtUri(getArguments().getString(KEY_ARTIST_NAME, GoogleAnalyticsConstants.EMPTY_LABEL), string), getArtistUri(), null, this.mAggregator), "album", false, true);
    }

    private void resetCursors() {
        this.mLoadedAlbum = false;
    }

    private void setArtistArt(Uri uri) {
        if (uri == null) {
            this.mArtistArtDefaultImage.setVisibility(0);
            this.mArtistArtImage.setVisibility(4);
            return;
        }
        String uri2 = uri.toString();
        if (!TextUtils.isEmpty(uri2) && this.mArtDecoder != null) {
            String artistName = getArtistName();
            if (!TextUtils.isEmpty(artistName)) {
                int hashCode = artistName.hashCode();
                ArtDecoderListener artDecoderListener = new ArtDecoderListener(this.mActivity, this.mArtistArtImage, this.mArtistArtDefaultImage);
                ArtDecoder artDecoder = this.mArtDecoder;
                int i = this.mDefaultArtSize;
                artDecoder.load(uri2, hashCode, i, i, artistName, artDecoderListener);
                return;
            }
        }
        this.mArtistArtDefaultImage.setVisibility(0);
        this.mArtistArtImage.setVisibility(4);
    }

    private boolean setArtistData(long j, String str, Uri uri) {
        if (this.mArtistData != null || j <= -1 || TextUtils.isEmpty(str)) {
            return false;
        }
        this.mArtistData = new MenuUtils.ArtistData(j, str, uri != null ? uri.toString() : null);
        return true;
    }

    private void setArtistTracksCount(int i) {
        TextView textView = this.mArtistTracksCount;
        if (textView != null) {
            if (i <= 0) {
                textView.setVisibility(8);
                return;
            }
            textView.setVisibility(0);
            this.mArtistTracksCount.setText(getString(R.string.music_library_nbr_of_tracks_txt, Integer.valueOf(i)));
        }
    }

    private void setLocalData(Cursor cursor) {
        int count = cursor != null ? cursor.getCount() : 0;
        if (count == 0) {
            removeHeader(this.mArtistAllTracksHeader);
            removeHeader(this.mDiscographyHeader);
            showNoContentHeaderView();
            return;
        }
        removeNoContentHeaderView();
        this.mArtistAlbumCount.setText(count != 1 ? getString(R.string.artistview_album_count, Integer.valueOf(count)) : getString(R.string.artistview_one_album));
        removeHeader(this.mArtistAllTracksHeader);
        removeHeader(this.mDiscographyHeader);
        this.mAllTracksHeaderPosition = this.mAdapter.getHeaderCount();
        View artistAllTracksHeader = getArtistAllTracksHeader();
        if (artistAllTracksHeader != null) {
            addHeader(artistAllTracksHeader);
        }
        TextView artistDiscographyHeader = getArtistDiscographyHeader();
        if (artistDiscographyHeader != null) {
            addHeader(artistDiscographyHeader, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.library.LibraryListFragment
    public CursorAdapter getAdapter() {
        if (this.mArtDecoder == null) {
            this.mArtDecoder = new ArtDecoder(this.mActivity);
        }
        return new ArtistAlbumsAdapter(this.mActivity, this.mArtDecoder);
    }

    public Uri getArtistUri() {
        if (this.mArtistUri == null && getLoadType() == ArtistFragmentLoadType.ARTIST_ID) {
            this.mArtistUri = (Uri) getArguments().getParcelable(KEY_LOAD_URI);
        }
        return this.mArtistUri;
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment
    protected int[] getLoaderIds() {
        ArtistFragmentLoadType loadType = getLoadType();
        return (getArtistUri() != null || !(loadType == ArtistFragmentLoadType.TRACK_ID || loadType == ArtistFragmentLoadType.ALBUM_ID) || getLoadUri() == null) ? new int[]{1, 4, 3} : new int[]{2};
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected BaseFragment.MatcherData[] getMatcherUris() {
        BaseFragment.MatcherData[] matcherDataArr = new BaseFragment.MatcherData[1];
        matcherDataArr[0] = new BaseFragment.MatcherData(1, MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI.getEncodedPath().substring(1) + "/#", MusicUtils.SUPPORT_SDK_R_API ? MusicInfoStore.AUTHORITY : "media");
        return matcherDataArr;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1 && i2 == -1) {
            long longExtra = intent.getLongExtra("id", -1L);
            String stringExtra = intent.getStringExtra("name");
            Uri uri = (Uri) intent.getParcelableExtra(EditMusicInfoUtils.ART_URI);
            if (longExtra != -1) {
                EditMusicInfoUtils.clearCaches(getMusicActivity());
                Uri withAppendedId = ContentUris.withAppendedId(MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI, longExtra);
                MusicFragmentManager musicFragmentManager = this.mActivity.getMusicFragmentManager();
                musicFragmentManager.popBackStack(this.mActivity);
                musicFragmentManager.openFragment(newInstance(ArtistFragmentLoadType.ARTIST_ID, withAppendedId, stringExtra, uri, this.mAggregator), "artist", false, true);
            }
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
        if (contextMenuData == null) {
            return false;
        }
        PlayerController playerController = this.mPlayerController;
        boolean z = playerController != null && playerController.isServiceSet();
        long j = contextMenuData.mLocalId;
        int itemId = menuItem.getItemId();
        if (itemId == 7) {
            AlbumActions.addToDialog((MusicActivity) getActivity(), getFragmentManager(), new AlbumActions.CreatePlaylistFromAlbumData(String.valueOf(j), getArtistName(), contextMenuData.mName));
            return true;
        } else if (itemId == 8) {
            AlbumActions.deleteAlbum(this.mActivity, Uri.withAppendedPath(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, String.valueOf(j)), contextMenuData.mName);
            return true;
        } else if (itemId == 10) {
            AlbumActions.sendLocalAlbum(this.mActivity, j);
            return true;
        } else {
            if (itemId != 12) {
                if (itemId == 20) {
                    AlbumActions.launchEditMusicInfo(this.mActivity, j);
                    return true;
                } else if (itemId != 21) {
                    return false;
                }
            }
            boolean z2 = menuItem.getItemId() == 21;
            if (z) {
                AlbumActions.enqueueLocalAlbum(this.mPlayerController, j, z2);
            }
            return true;
        }
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, com.sonyericsson.music.library.LibraryBaseFragment, com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mAggregator = (GoogleAnalyticsDataAggregator) getArguments().getParcelable(KEY_AGGREGATOR);
        this.mArtistArtUri = bundle != null ? (Uri) bundle.getParcelable(KEY_ARTIST_ART_URI) : getArtistArtUri();
        this.mArtDecoder = new ArtDecoder(this.mActivity);
        this.mDefaultArtSize = getResources().getInteger(R.integer.artist_art_default_size);
        setArtistData(getArtistId(), getArtistName(), getArtistArtUri());
    }

    @Override // androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        Cursor cursor;
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        int headerCount = this.mAdapter.getHeaderCount();
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        int i = adapterContextMenuInfo.position;
        if ((i >= headerCount || i != this.mAllTracksHeaderPosition) && (cursor = (Cursor) this.mAdapter.getItem(i)) != null) {
            String replaceUnknownAlbumWithLocalizedString = StringUtils.replaceUnknownAlbumWithLocalizedString(getActivity(), cursor.getString(cursor.getColumnIndex("album")));
            setContextMenuData(new ContextMenuData(adapterContextMenuInfo.id, replaceUnknownAlbumWithLocalizedString, i - headerCount));
            PlayerController playerController = this.mPlayerController;
            boolean z = false;
            boolean isInPlayQueueMode = playerController != null ? playerController.getPlayerState().isInPlayQueueMode() : false;
            PlayerController playerController2 = this.mPlayerController;
            if (playerController2 != null && playerController2.isServiceSet()) {
                z = true;
            }
            new ContextMenuBuilder().setTitle(replaceUnknownAlbumWithLocalizedString).setEnqueue(isInPlayQueueMode).setSend(true).setDeleteFromStorage(z).setAddTo(true).setEditMusicInfoAlbum(true).build(contextMenu);
        }
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.loader.app.LoaderManager.LoaderCallbacks
    public Loader onCreateLoader(int i, Bundle bundle) {
        String[] strArr;
        String[] strArr2;
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return null;
        }
        if (i == 1) {
            this.mLoadedAlbum = false;
            long artistId = getArtistId();
            if (artistId != -1) {
                return new HighResAwarePermissionCursorLoader(activity, LibraryArtistAlbumsQueryParams.getUri(artistId), LibraryArtistAlbumsQueryParams.getColumns(activity), LibraryArtistAlbumsQueryParams.getSelection(), LibraryArtistAlbumsQueryParams.getSelectionArgs(), LibraryArtistAlbumsQueryParams.getSortOrder(), PermissionUtils.getStoragePermissionString(false), MusicInfoStore.HighResMedia.Type.ALBUM);
            }
            return null;
        } else if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return null;
                }
                return new PermissionCursorLoader(activity, getArtistUri(), null, null, null, null, PermissionUtils.getStoragePermissionString(false));
            }
            long artistId2 = getArtistId();
            if (artistId2 != -1) {
                return new PermissionCursorLoader(activity, LibraryArtistTracksQueryParams.getUri(), LibraryArtistTracksQueryParams.getColumns(false), LibraryArtistTracksQueryParams.getSelection(artistId2), null, null, PermissionUtils.getStoragePermissionString(false));
            }
            return null;
        } else {
            Uri loadUri = getLoadUri();
            ArtistFragmentLoadType loadType = getLoadType();
            if (loadType == ArtistFragmentLoadType.TRACK_ID) {
                strArr2 = LOCAL_TRACK_COLUMNS;
            } else if (loadType != ArtistFragmentLoadType.ALBUM_ID) {
                strArr = null;
                this.mArtistName = null;
                this.mArtistUri = null;
                return new PermissionCursorLoader(activity, loadUri, strArr, null, null, null, PermissionUtils.getStoragePermissionString(false));
            } else {
                strArr2 = LOCAL_ALBUM_COLUMNS;
            }
            strArr = strArr2;
            this.mArtistName = null;
            this.mArtistUri = null;
            return new PermissionCursorLoader(activity, loadUri, strArr, null, null, null, PermissionUtils.getStoragePermissionString(false));
        }
    }

    @Override // com.sonyericsson.music.library.LibraryBaseFragment, androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (this.mArtistData != null) {
            menuInflater.inflate(R.menu.options_artist_menu, menu);
        }
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, com.sonyericsson.music.library.LibraryBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        LibraryImageHeaderLayout libraryImageHeaderLayout = (LibraryImageHeaderLayout) layoutInflater.inflate(R.layout.frag_library_image_header, (ViewGroup) null);
        this.mTitleHeaderView = libraryImageHeaderLayout;
        this.mArtistArtImage = (ImageView) libraryImageHeaderLayout.findViewById(R.id.image);
        ImageView imageView = (ImageView) this.mTitleHeaderView.findViewById(R.id.defaultImage);
        this.mArtistArtDefaultImage = imageView;
        imageView.setImageDrawable(getActivity().getResources().getDrawable(R.drawable.music_default_artist_icon));
        this.mArtistAlbumCount = (TextView) this.mTitleHeaderView.findViewById(R.id.subtitle1);
        this.mArtistTracksCount = (TextView) this.mTitleHeaderView.findViewById(R.id.subtitle2);
        Uri artistArtUri = getArtistArtUri();
        if (artistArtUri == null) {
            String artistName = getArtistName();
            if (!TextUtils.isEmpty(artistName)) {
                artistArtUri = ArtistImageUtils.getArtistArtUri(artistName);
                this.mArtistArtUri = artistArtUri;
            }
            setHeaderViewWithTitle(StringUtils.replaceUnknownArtistWithLocalizedString(getActivity(), getArtistName()));
            return onCreateView;
        }
        setArtistArt(artistArtUri);
        setHeaderViewWithTitle(StringUtils.replaceUnknownArtistWithLocalizedString(getActivity(), getArtistName()));
        return onCreateView;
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

    @Override // com.sonyericsson.music.library.LibraryListFragment, com.sonyericsson.music.library.LibraryBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.mArtistAllTracksHeader = null;
        this.mDiscographyHeader = null;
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
        MusicActivity musicActivity = this.mActivity;
        if (musicActivity == null || !musicActivity.isFragmentTransactionAllowed()) {
            return;
        }
        int headerCount = this.mAdapter.getHeaderCount();
        if (i >= headerCount && !z) {
            openLocalAlbum(i, j);
        } else if (i >= headerCount || i != this.mAllTracksHeaderPosition) {
        } else {
            this.mActivity.getMusicFragmentManager().openFragment(ArtistTracksFragment.newInstance(getArtistUri(), getArtistArtUri(), getArtistName(), this.mAggregator), ArtistTracksFragment.TAG, false, true);
        }
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader loader, Cursor cursor) {
        if (this.mViewDestroyed) {
            return;
        }
        int id = loader.getId();
        if (id == 1) {
            this.mLoadedAlbum = true;
            setLocalData(cursor);
            super.onLoadFinished(loader, cursor);
        } else if (id == 2) {
            if (cursor == null || !cursor.moveToFirst()) {
                return;
            }
            getLocalDataFromCursor(cursor);
            if (this.mLoadedAlbum) {
                return;
            }
            initLoader();
        } else if (id == 3) {
            if (cursor != null) {
                setArtistTracksCount(cursor.getCount());
            }
        } else if (id != 4) {
        } else {
            if (cursor == null || cursor.getCount() == 0) {
                popBackStack();
            }
        }
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader loader) {
        resetCursors();
        super.onLoaderReset(loader);
    }

    @Override // com.sonyericsson.music.library.BaseFragment, com.sonyericsson.music.NowPlayingUpdater.NowPlayingInfoListener
    public void onNowPlayingInfoChanged(NowPlayingUpdater.NowPlayingInfo nowPlayingInfo) {
        ArtistAlbumsAdapter artistAlbumsAdapter = (ArtistAlbumsAdapter) this.mAdapter.getWrappedAdapter();
        artistAlbumsAdapter.setNowPlayingInfo((nowPlayingInfo == null || matchUri(nowPlayingInfo.getSourceUri()) != 1) ? null : null);
        artistAlbumsAdapter.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int i;
        int itemId = menuItem.getItemId();
        if (itemId == R.id.menu_option_enqueue) {
            i = 12;
        } else if (itemId == R.id.menu_option_enqueue_last) {
            i = 21;
        } else if (itemId == R.id.menu_option_share) {
            i = 10;
        } else if (itemId == R.id.menu_option_delete_from_storage) {
            i = 8;
        } else if (itemId == 20) {
            if (this.mArtistUri != null) {
                Intent intent = new Intent();
                intent.setClass(this.mActivity, EditMusicInfoActivity.class);
                intent.putExtra("artist_id", Long.parseLong(this.mArtistUri.getLastPathSegment()));
                startActivityForResult(intent, 1);
            }
            return true;
        } else {
            i = -1;
        }
        if (i <= -1 || !MenuUtils.onArtistContextItemSelected(getMusicActivity(), i, this.mArtistData, this.mAggregator)) {
            return super.onOptionsItemSelected(menuItem);
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        resetCursors();
        ((MusicActivity) getActivity()).getNowPlayingUpdater().removeListener(this);
        super.onPause();
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        MusicActivity musicActivity = this.mActivity;
        if (musicActivity == null || musicActivity.isFinishing() || menu.findItem(20) != null) {
            return;
        }
        menu.add(0, 20, 0, R.string.edit_music_info_context_artist);
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((MusicActivity) getActivity()).getNowPlayingUpdater().addListener(this);
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Uri uri = this.mArtistArtUri;
        if (uri != null) {
            bundle.putParcelable(KEY_ARTIST_ART_URI, uri);
        }
        if (this.mArtistUri != null) {
            bundle.putSerializable(KEY_LOAD_TYPE, ArtistFragmentLoadType.ARTIST_ID);
            bundle.putParcelable(KEY_LOAD_URI, this.mArtistUri);
        }
        super.onSaveInstanceState(bundle);
    }
}
