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
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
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
import com.sonyericsson.music.common.HighResAwarePermissionCursorLoader;
import com.sonyericsson.music.common.LibraryAlbumTracksQueryParams;
import com.sonyericsson.music.common.MenuUtils;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.OpenAndPlayConditions;
import com.sonyericsson.music.common.PaletteUtils;
import com.sonyericsson.music.common.PermissionCursorLoader;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.Sender;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.common.Track;
import com.sonyericsson.music.common.TrackActions;
import com.sonyericsson.music.library.AlbumTracksAdapter;
import com.sonyericsson.music.library.BaseFragment;
import com.sonyericsson.music.library.artist.ArtistFragment;
import com.sonyericsson.music.metadata.EditMusicInfoActivity;
import com.sonyericsson.music.metadata.EditMusicInfoUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.player.PlayerController;
import com.sonyericsson.music.ui.LibraryImageHeaderLayout;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class AlbumFragment extends LibraryListFragment {
    private static final int FADE_IN_FADE_OUT_DURATION = 200;
    private static final String KEY_AGGREGATOR = "aggregator";
    private static final String KEY_ALBUM_ART_URI = "album-art-uri-string";
    private static final String KEY_ALBUM_NAME = "album-name-string";
    private static final String KEY_ALBUM_URI = "album-uri";
    private static final String KEY_ARTIST_NAME = "artist-name-string";
    private static final String KEY_ARTIST_URI = "artist-uri";
    private static final String KEY_TRACK_URI = "track-uri";
    private static final int LOAD_ALBUM_DATA = 1;
    private static final int LOAD_ALBUM_TRACKS = 2;
    private static final int LOAD_ALBUM_URI_FROM_TRACK = 3;
    private static final int REQUEST_CODE_METADATA = 1;
    public static final String TAG = "album";
    private MusicActivity mActivity;
    private GoogleAnalyticsDataAggregator mAggregator;
    private ImageView mAlbumArtDefaultImage;
    private ImageView mAlbumArtImage;
    private Uri mAlbumArtUri;
    private MenuUtils.AlbumData mAlbumData;
    private String mAlbumName;
    private Uri mAlbumUri;
    private ArtDecoder mArtDecoder;
    private String mArtistName;
    private Uri mArtistUri;
    private int mDefaultArtSize;
    private TextView mNumberOfTracks;
    private View mShuffleView;
    private boolean mTrackListEmpty;
    private Uri mTracksUri;
    private static final String[] LOCAL_TRACK_COLUMNS = {"album_id", "album", "artist", "artist_id"};
    private static final String[] LOCAL_ALBUM_COLUMNS = {"_id", "album", "artist", "artist_id"};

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
            imageView2.setImageResource(R.drawable.album_default);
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

    private Uri getAlbumArtUri() {
        if (this.mAlbumArtUri == null) {
            this.mAlbumArtUri = (Uri) getArguments().getParcelable(KEY_ALBUM_ART_URI);
        }
        return this.mAlbumArtUri;
    }

    private long getAlbumId() {
        Uri albumUri = getAlbumUri();
        if (albumUri != null) {
            return Long.parseLong(albumUri.getLastPathSegment());
        }
        return -1L;
    }

    private String getAlbumName() {
        if (this.mAlbumName == null) {
            this.mAlbumName = getArguments().getString(KEY_ALBUM_NAME, GoogleAnalyticsConstants.EMPTY_LABEL);
        }
        return this.mAlbumName;
    }

    private String getArtistName() {
        if (this.mArtistName == null) {
            this.mArtistName = getArguments().getString(KEY_ARTIST_NAME, GoogleAnalyticsConstants.EMPTY_LABEL);
        }
        return this.mArtistName;
    }

    private Uri getArtistUri() {
        if (this.mArtistUri == null) {
            this.mArtistUri = (Uri) getArguments().getParcelable(KEY_ARTIST_URI);
        }
        return this.mArtistUri;
    }

    private View getShuffleView() {
        if (this.mShuffleView == null) {
            this.mShuffleView = View.inflate(getActivity(), R.layout.listitem_shuffle_numbered, null);
        }
        return this.mShuffleView;
    }

    private Uri getTrackUri() {
        return (Uri) getArguments().getParcelable(KEY_TRACK_URI);
    }

    public static AlbumFragment newInstance(Uri uri, String str, String str2, Uri uri2, Uri uri3, Uri uri4, GoogleAnalyticsDataAggregator googleAnalyticsDataAggregator) {
        if (uri == null && uri3 == null) {
            throw new IllegalArgumentException("albumUri and trackUri can't be null");
        }
        AlbumFragment albumFragment = new AlbumFragment();
        Bundle bundle = new Bundle();
        if (uri != null) {
            bundle.putParcelable(KEY_ALBUM_URI, uri);
        }
        if (str != null) {
            bundle.putString(KEY_ALBUM_NAME, str);
        }
        if (str2 != null) {
            bundle.putString(KEY_ARTIST_NAME, str2);
        }
        if (uri2 != null) {
            bundle.putParcelable(KEY_ALBUM_ART_URI, uri2);
            Integer colorPick = PaletteUtils.getColorPick(uri2, str != null ? str.hashCode() : 0);
            if (colorPick != null) {
                bundle.putInt(BaseFragment.KEY_CACHED_BACKGROUND_COLOR, colorPick.intValue());
            }
        }
        if (googleAnalyticsDataAggregator != null) {
            googleAnalyticsDataAggregator.add("album");
            bundle.putParcelable(KEY_AGGREGATOR, googleAnalyticsDataAggregator);
        }
        if (uri3 != null) {
            bundle.putParcelable(KEY_TRACK_URI, uri3);
        }
        if (uri4 != null) {
            bundle.putParcelable(KEY_ARTIST_URI, uri4);
        }
        albumFragment.setArguments(bundle);
        return albumFragment;
    }

    private boolean setAlbumData(long j, String str, String str2, Uri uri, Uri uri2) {
        if (this.mAlbumData != null || j <= -1 || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || uri == null) {
            return false;
        }
        this.mAlbumData = new MenuUtils.AlbumData(j, str, str2, uri, uri2);
        return true;
    }

    private void setHeaderInfoAlbumName(String str) {
        setHeaderViewWithTitle(StringUtils.replaceUnknownAlbumWithLocalizedString(getActivity(), str));
    }

    private void setHeaderInfoArtistName(String str) {
        ((TextView) this.mTitleHeaderView.findViewById(R.id.subtitle1)).setText(StringUtils.replaceUnknownArtistWithLocalizedString(getActivity(), str));
    }

    private void setHeaderInfoNbrOfTracks(Cursor cursor) {
        int count = cursor != null ? cursor.getCount() : 0;
        this.mNumberOfTracks.setText(count != 1 ? getString(R.string.music_library_nbr_of_tracks_txt, Integer.valueOf(count)) : getString(R.string.music_library_one_track_txt));
    }

    private boolean validatePlaybackRights(int i, MusicActivity musicActivity) {
        if (i > -1) {
            return MusicUtils.validatePlaybackRights(ContentUris.withAppendedId(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, i), musicActivity);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.library.LibraryListFragment
    public AlbumTracksAdapter getAdapter() {
        return new AlbumTracksAdapter(getActivity());
    }

    public Uri getAlbumUri() {
        if (this.mAlbumUri == null) {
            this.mAlbumUri = (Uri) getArguments().getParcelable(KEY_ALBUM_URI);
        }
        return this.mAlbumUri;
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment
    protected int[] getLoaderIds() {
        return getAlbumUri() != null ? new int[]{2, 1} : new int[]{3};
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected BaseFragment.MatcherData[] getMatcherUris() {
        if (DBUtils.isMediaStoreUri(getAlbumUri())) {
            BaseFragment.MatcherData[] matcherDataArr = new BaseFragment.MatcherData[1];
            matcherDataArr[0] = new BaseFragment.MatcherData(1, MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI.getEncodedPath().substring(1) + "/#", MusicUtils.SUPPORT_SDK_R_API ? MusicInfoStore.AUTHORITY : "media");
            return matcherDataArr;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1 && i2 == -1) {
            long longExtra = intent.getLongExtra("id", -1L);
            String stringExtra = intent.getStringExtra("name");
            Uri uri = (Uri) intent.getParcelableExtra(EditMusicInfoUtils.ART_URI);
            if (longExtra != -1) {
                EditMusicInfoUtils.clearCaches(this.mActivity);
                MusicFragmentManager musicFragmentManager = this.mActivity.getMusicFragmentManager();
                musicFragmentManager.popBackStack(this.mActivity);
                musicFragmentManager.openFragment(newInstance(ContentUris.withAppendedId(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, longExtra), stringExtra, null, uri, null, null, this.mAggregator), "album", false, true);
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
        long j;
        super.onContextItemSelected(menuItem);
        ContextMenuData contextMenuData = (ContextMenuData) getContextMenuData();
        if (contextMenuData == null || contextMenuData.mCursor == null) {
            return false;
        }
        PlayerController playerController = this.mPlayerController;
        boolean z = playerController != null && playerController.isServiceSet();
        Cursor cursor = contextMenuData.mCursor;
        try {
            long j2 = cursor.getLong(cursor.getColumnIndex("_id"));
            String valueOf = String.valueOf(j2);
            int itemId = menuItem.getItemId();
            if (itemId == 7) {
                TrackActions.addToDialog(this.mActivity, true, valueOf, StringUtils.replaceUnknownAlbumWithLocalizedString(getActivity(), this.mAlbumName));
                return true;
            } else if (itemId == 8) {
                TrackActions.deleteTrack(this.mActivity, Uri.withAppendedPath(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, valueOf), cursor.getString(cursor.getColumnIndex("title")));
                return true;
            } else if (itemId == 10) {
                Sender.sendSingleFile(this.mActivity.getApplicationContext(), j2);
                return true;
            } else {
                if (itemId != 12) {
                    if (itemId == 15) {
                        TrackActions.addToFavourites(this.mActivity, j2);
                        return true;
                    } else if (itemId == 16) {
                        try {
                            j = cursor.getLong(cursor.getColumnIndex("artist_id"));
                        } catch (NumberFormatException unused) {
                            j = -1;
                        }
                        if (j != -1) {
                            this.mActivity.getMusicFragmentManager().openFragment(ArtistFragment.newInstance(ArtistFragment.ArtistFragmentLoadType.ARTIST_ID, Uri.withAppendedPath(MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI, Long.toString(j)), cursor.getString(cursor.getColumnIndex("artist")), null, this.mAggregator), "artist", false, true);
                        }
                        return true;
                    } else if (itemId == 20) {
                        TrackActions.launchEditMusicInfoWithResult(this, j2, 1);
                        return true;
                    } else if (itemId != 21) {
                        return false;
                    }
                }
                boolean z2 = menuItem.getItemId() == 21;
                if (z) {
                    TrackActions.enqueueTrack(this.mPlayerController, j2, getAlbumUri(), contextMenuData.mSelectedPosition, z2);
                }
                return true;
            }
        } finally {
            cursor.close();
        }
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, com.sonyericsson.music.library.LibraryBaseFragment, com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Uri albumArtUri;
        super.onCreate(bundle);
        this.mAggregator = (GoogleAnalyticsDataAggregator) getArguments().getParcelable(KEY_AGGREGATOR);
        if (bundle != null) {
            this.mAlbumName = bundle.getString(KEY_ALBUM_NAME);
            albumArtUri = (Uri) bundle.getParcelable(KEY_ALBUM_ART_URI);
        } else {
            this.mAlbumName = getAlbumName();
            albumArtUri = getAlbumArtUri();
        }
        this.mAlbumArtUri = albumArtUri;
        this.mDefaultArtSize = getResources().getDimensionPixelSize(R.dimen.header_view_art_size);
        this.mArtDecoder = new ArtDecoder(this.mActivity);
        setAlbumData(getAlbumId(), this.mAlbumName, getArtistName(), getArtistUri(), this.mAlbumArtUri);
    }

    @Override // androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        int i;
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        int i2 = adapterContextMenuInfo.position;
        Cursor cursor = this.mAdapter.getCursor();
        if (this.mAdapter.getItemViewType(i2) == -2) {
            return;
        }
        ContextMenuBuilder contextMenuBuilder = new ContextMenuBuilder();
        PlayerController playerController = this.mPlayerController;
        boolean isInPlayQueueMode = playerController != null ? playerController.getPlayerState().isInPlayQueueMode() : false;
        setContextMenuData(null);
        AlbumTracksAdapter.TrackData trackData = (AlbumTracksAdapter.TrackData) this.mAdapter.getItem(i2);
        if (trackData != null && (i = trackData.albumTracksCursorPos) >= 0) {
            setContextMenuData(new ContextMenuData(DBUtils.copySingleRow(cursor), i));
        }
        String string = cursor.getString(cursor.getColumnIndex("title"));
        PlayerController playerController2 = this.mPlayerController;
        if (playerController2 != null) {
            Track currentTrack = playerController2.getPlayerState().getCurrentTrack();
            if (adapterContextMenuInfo.id != (currentTrack != null ? currentTrack.getId() : -1L)) {
                contextMenuBuilder.setDeleteFromStorage(true);
            }
        }
        contextMenuBuilder.setTitle(string).setEnqueue(isInPlayQueueMode).setSend(true).setAddTo(true).setGoToArtist(true).setEditMusicInfo(true).setAddToFavorites(true).build(contextMenu);
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.loader.app.LoaderManager.LoaderCallbacks
    public Loader onCreateLoader(int i, Bundle bundle) {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return null;
        }
        if (i != 1) {
            if (i == 2) {
                this.mTracksUri = getAlbumUri();
                return new HighResAwarePermissionCursorLoader(activity, LibraryAlbumTracksQueryParams.getUri(), LibraryAlbumTracksQueryParams.getColumns(), LibraryAlbumTracksQueryParams.getSelection(getAlbumId()), LibraryAlbumTracksQueryParams.getSelectionArgs(), LibraryAlbumTracksQueryParams.getSortOrder(), PermissionUtils.getStoragePermissionString(false), MusicInfoStore.HighResMedia.Type.TRACK);
            } else if (i != 3) {
                return null;
            } else {
                return new PermissionCursorLoader(activity, getTrackUri(), LOCAL_TRACK_COLUMNS, null, null, null, PermissionUtils.getStoragePermissionString(false));
            }
        }
        return new PermissionCursorLoader(activity, getAlbumUri(), LOCAL_ALBUM_COLUMNS, null, null, null, PermissionUtils.getStoragePermissionString(false));
    }

    @Override // com.sonyericsson.music.library.LibraryBaseFragment, androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (this.mAlbumData != null) {
            menuInflater.inflate(R.menu.options_album_menu, menu);
        }
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, com.sonyericsson.music.library.LibraryBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        LibraryImageHeaderLayout libraryImageHeaderLayout = (LibraryImageHeaderLayout) layoutInflater.inflate(R.layout.frag_library_image_header, (ViewGroup) null);
        this.mTitleHeaderView = libraryImageHeaderLayout;
        this.mAlbumArtImage = (ImageView) libraryImageHeaderLayout.findViewById(R.id.image);
        this.mAlbumArtDefaultImage = (ImageView) this.mTitleHeaderView.findViewById(R.id.defaultImage);
        TextView textView = (TextView) this.mTitleHeaderView.findViewById(R.id.subtitle2);
        this.mNumberOfTracks = textView;
        textView.setVisibility(0);
        String albumName = getAlbumName();
        if (!TextUtils.isEmpty(albumName)) {
            setHeaderInfoAlbumName(albumName);
        }
        String artistName = getArtistName();
        if (!TextUtils.isEmpty(artistName)) {
            setHeaderInfoArtistName(artistName);
        }
        Uri albumArtUri = getAlbumArtUri();
        if (albumArtUri != null && !TextUtils.isEmpty(albumName)) {
            setAlbumArt(albumArtUri);
        }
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
        boolean z2 = i == this.mAdapter.getHeaderCount() - 1;
        if (musicActivity == null || musicActivity.isFinishing()) {
            return;
        }
        if (!z || z2) {
            AlbumTracksAdapter.TrackData trackData = (AlbumTracksAdapter.TrackData) this.mAdapter.getItem(i);
            if (z2 || trackData != null) {
                int i2 = trackData != null ? trackData.albumTracksCursorPos : -1;
                if (z2 || (i2 >= 0 && validatePlaybackRights(trackData.trackId, musicActivity))) {
                    musicActivity.openAndPlayContent(this.mTracksUri, new OpenAndPlayConditions().setTracksPosition(i2).setShuffle(z2));
                    GoogleAnalyticsDataAggregator googleAnalyticsDataAggregator = this.mAggregator;
                    if (googleAnalyticsDataAggregator != null) {
                        googleAnalyticsDataAggregator.sendPlay(musicActivity);
                    }
                }
            }
        }
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader loader, Cursor cursor) {
        boolean albumData;
        FragmentActivity activity;
        if (this.mViewDestroyed) {
            return;
        }
        boolean z = this.mTrackListEmpty;
        int id = loader.getId();
        if (id != 1) {
            if (id == 2) {
                if (cursor == null || cursor.getCount() == 0) {
                    removeHeader(this.mShuffleView);
                    showNoContentHeaderView();
                    this.mTrackListEmpty = true;
                } else {
                    if (cursor.moveToFirst()) {
                        removeNoContentHeaderView();
                        addHeader(getShuffleView());
                    }
                    super.onLoadFinished(loader, cursor);
                }
                setHeaderInfoNbrOfTracks(cursor);
                super.onLoadFinished(loader, cursor);
            } else if (id == 3 && cursor != null && cursor.moveToFirst()) {
                this.mAlbumUri = ContentUris.withAppendedId(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, cursor.getLong(cursor.getColumnIndex("album_id")));
                initLoader();
            }
        } else if (cursor != null && cursor.moveToFirst()) {
            this.mAlbumName = cursor.getString(cursor.getColumnIndex("album"));
            String string = cursor.getString(cursor.getColumnIndex("artist"));
            this.mArtistName = string;
            Uri albumArtUri = AlbumArtUtils.getAlbumArtUri(string, this.mAlbumName);
            setHeaderInfoAlbumName(getAlbumName());
            setHeaderInfoArtistName(getArtistName());
            if (albumArtUri != null) {
                this.mAlbumArtUri = albumArtUri;
                setAlbumArt(albumArtUri);
            }
            albumData = setAlbumData(getAlbumId(), this.mAlbumName, this.mArtistName, Uri.withAppendedPath(MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI, String.valueOf(cursor.getLong(cursor.getColumnIndex("artist_id")))), albumArtUri);
            if ((z == this.mTrackListEmpty && !albumData) || (activity = getActivity()) == null) {
            }
            activity.invalidateOptionsMenu();
            return;
        } else if (cursor == null || cursor.getCount() == 0) {
            popBackStack();
        }
        albumData = false;
        if (z == this.mTrackListEmpty) {
        }
    }

    @Override // com.sonyericsson.music.library.BaseFragment, com.sonyericsson.music.NowPlayingUpdater.NowPlayingInfoListener
    public void onNowPlayingInfoChanged(NowPlayingUpdater.NowPlayingInfo nowPlayingInfo) {
        AlbumTracksAdapter albumTracksAdapter = (AlbumTracksAdapter) this.mAdapter.getWrappedAdapter();
        albumTracksAdapter.setNowPlayingInfo((nowPlayingInfo == null || matchUri(nowPlayingInfo.getSourceUri()) == -1) ? null : null);
        albumTracksAdapter.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int i;
        int itemId = menuItem.getItemId();
        if (itemId == R.id.menu_option_add_to_playlist) {
            i = 7;
        } else if (itemId == R.id.menu_option_enqueue) {
            i = 12;
        } else if (itemId == R.id.menu_option_enqueue_last) {
            i = 21;
        } else if (itemId == R.id.menu_option_share) {
            i = 10;
        } else if (itemId == R.id.menu_option_delete_from_storage) {
            i = 8;
        } else if (itemId == R.id.menu_option_artist) {
            i = 16;
        } else if (itemId == 20) {
            if (this.mActivity != null && this.mAlbumUri != null) {
                Intent intent = new Intent();
                intent.setClass(this.mActivity, EditMusicInfoActivity.class);
                intent.putExtra("album_id", Long.parseLong(this.mAlbumUri.getLastPathSegment()));
                startActivityForResult(intent, 1);
            }
            return true;
        } else {
            i = -1;
        }
        if (i <= -1 || !MenuUtils.onAlbumContextMenuSelected(getMusicActivity(), i, this.mAlbumData, this.mAggregator)) {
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
    public void onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        MusicActivity musicActivity = this.mActivity;
        if (musicActivity == null || musicActivity.isFinishing() || menu.findItem(20) != null) {
            return;
        }
        menu.add(0, 20, 0, R.string.edit_music_info_context_album);
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((MusicActivity) getActivity()).getNowPlayingUpdater().addListener(this);
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str = this.mAlbumName;
        if (str != null) {
            bundle.putString(KEY_ALBUM_NAME, str);
        }
        Uri uri = this.mAlbumArtUri;
        if (uri != null) {
            bundle.putParcelable(KEY_ALBUM_ART_URI, uri);
        }
        super.onSaveInstanceState(bundle);
    }

    void setAlbumArt(Uri uri) {
        if (uri == null) {
            this.mAlbumArtDefaultImage.setVisibility(0);
            this.mAlbumArtImage.setVisibility(4);
            return;
        }
        String uri2 = uri.toString();
        if (!TextUtils.isEmpty(uri2)) {
            String albumName = getAlbumName();
            if (!TextUtils.isEmpty(albumName)) {
                String replaceUnknownAlbumWithLocalizedString = StringUtils.replaceUnknownAlbumWithLocalizedString(getActivity(), albumName);
                int hashCode = replaceUnknownAlbumWithLocalizedString.hashCode();
                ArtDecoderListener artDecoderListener = new ArtDecoderListener(this.mActivity, this.mAlbumArtImage, this.mAlbumArtDefaultImage);
                ArtDecoder artDecoder = this.mArtDecoder;
                int i = this.mDefaultArtSize;
                artDecoder.load(uri2, hashCode, i, i, replaceUnknownAlbumWithLocalizedString, artDecoderListener);
                return;
            }
        }
        this.mAlbumArtDefaultImage.setVisibility(0);
        this.mAlbumArtImage.setVisibility(4);
    }
}
