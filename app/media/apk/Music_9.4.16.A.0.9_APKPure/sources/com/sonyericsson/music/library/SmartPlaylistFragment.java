package com.sonyericsson.music.library;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CursorAdapter;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.content.CursorLoader;
import androidx.loader.content.Loader;
import androidx.loader.content.Loader.ForceLoadContentObserver;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.artdecoder.ArtDecoder;
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.ContextMenuBuilder;
import com.sonyericsson.music.common.HDAudioUtils;
import com.sonyericsson.music.common.HighResAttachedCursor;
import com.sonyericsson.music.common.MenuUtils;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.OpenAndPlayConditions;
import com.sonyericsson.music.common.PaletteUtils;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.SmartPlaylistUtils;
import com.sonyericsson.music.library.BaseFragment;
import com.sonyericsson.music.library.PlaylistBaseFragment;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.playlist.provider.PlaylistArtStore;
import com.sonyericsson.music.ui.LibraryImageHeaderLayout;
/* loaded from: classes.dex */
public class SmartPlaylistFragment extends PlaylistBaseFragment {
    private static final String KEY_PLAYLIST_ID = "playlist-id";
    private static final String KEY_PLAYLIST_TYPE = "playlist-type";
    public static final String TAG = "SmartPlaylist";
    private GoogleAnalyticsDataAggregator mAggregator;
    private MenuUtils.PlaylistData mPlaylistData;
    private Uri mTracksUri;

    /* renamed from: com.sonyericsson.music.library.SmartPlaylistFragment$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType;

        static {
            int[] iArr = new int[SmartPlaylistUtils.SmartPlaylistType.values().length];
            $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType = iArr;
            try {
                iArr[SmartPlaylistUtils.SmartPlaylistType.RECENTLY_PLAYED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistUtils.SmartPlaylistType.MOST_PLAYED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistUtils.SmartPlaylistType.NEWLY_ADDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[SmartPlaylistUtils.SmartPlaylistType.FAVOURITES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SmartPlaylistAdapter extends PlaylistAdapter {
        private int mAlbumColumn;
        private int mArtistColumn;
        private int mTitleColumn;
        private int mTrackIdColumn;
        private final SmartPlaylistUtils.SmartPlaylistType mType;

        SmartPlaylistAdapter(Context context, ArtDecoder artDecoder, SmartPlaylistUtils.SmartPlaylistType smartPlaylistType) {
            super(context, artDecoder);
            this.mType = smartPlaylistType;
        }

        @Override // com.sonyericsson.music.library.PlaylistAdapter
        protected String getAlbum(Cursor cursor) {
            return cursor.getString(this.mAlbumColumn);
        }

        @Override // com.sonyericsson.music.library.PlaylistAdapter
        protected String getArtist(Cursor cursor) {
            return cursor.getString(this.mArtistColumn);
        }

        @Override // com.sonyericsson.music.library.PlaylistAdapter
        protected String getTitle(Cursor cursor) {
            return cursor.getString(this.mTitleColumn);
        }

        @Override // com.sonyericsson.music.library.PlaylistAdapter
        protected String getTrackId(Cursor cursor) {
            return String.valueOf(cursor.getInt(this.mTrackIdColumn));
        }

        @Override // com.sonyericsson.music.library.PlaylistAdapter, android.widget.CursorAdapter
        public Cursor swapCursor(Cursor cursor) {
            int i;
            if (cursor != null) {
                this.mTitleColumn = cursor.getColumnIndexOrThrow(SmartPlaylistUtils.getTitleColumn(this.mType));
                this.mArtistColumn = cursor.getColumnIndexOrThrow(SmartPlaylistUtils.getArtistColumn(this.mType));
                this.mAlbumColumn = cursor.getColumnIndexOrThrow(SmartPlaylistUtils.getAlbumColumn(this.mType));
                i = cursor.getColumnIndexOrThrow(SmartPlaylistUtils.getTrackIdColumn(this.mType));
            } else {
                i = -1;
                this.mTitleColumn = -1;
                this.mArtistColumn = -1;
                this.mAlbumColumn = -1;
            }
            this.mTrackIdColumn = i;
            return super.swapCursor(cursor);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class SmartPlaylistTracksLoader extends CursorLoader {
        private ForceLoadContentObserver mObserver;
        private boolean mRegisteredObserver;
        private final SmartPlaylistUtils.SmartPlaylistType mType;

        SmartPlaylistTracksLoader(Context context, SmartPlaylistUtils.SmartPlaylistType smartPlaylistType) {
            super(context);
            this.mObserver = new Loader.ForceLoadContentObserver();
            this.mType = smartPlaylistType;
        }

        @Override // androidx.loader.content.AsyncTaskLoader
        public Cursor onLoadInBackground() {
            String orderBy;
            Context context = getContext();
            SmartPlaylistUtils.SmartPlaylistProperties smartPlaylistProperties = PermissionUtils.isReadStoragePermissionGranted(context) ? SmartPlaylistUtils.getSmartPlaylistProperties(context, this.mType) : null;
            if (smartPlaylistProperties != null) {
                setUri(smartPlaylistProperties.getTracksUri());
                setSelection(smartPlaylistProperties.getWhere());
                setSelectionArgs(smartPlaylistProperties.getWhereArgs());
                setProjection(smartPlaylistProperties.getProjection());
                if (MusicUtils.SUPPORT_SDK_R_API && this.mType == SmartPlaylistUtils.SmartPlaylistType.NEWLY_ADDED && smartPlaylistProperties.hasLimit()) {
                    orderBy = smartPlaylistProperties.getOrderBy() + " LIMIT " + smartPlaylistProperties.getLimit();
                } else {
                    orderBy = smartPlaylistProperties.getOrderBy();
                }
                setSortOrder(orderBy);
                Cursor cursor = (Cursor) super.onLoadInBackground();
                if (cursor != null) {
                    return new HighResAttachedCursor(cursor, HDAudioUtils.getHDContent(getContext(), MusicInfoStore.HighResMedia.Source.MEDIA_STORE, MusicInfoStore.HighResMedia.Type.TRACK));
                }
                return null;
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.loader.content.CursorLoader, androidx.loader.content.Loader
        public void onReset() {
            super.onReset();
            if (this.mRegisteredObserver) {
                getContext().getContentResolver().unregisterContentObserver(this.mObserver);
                this.mRegisteredObserver = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.loader.content.CursorLoader, androidx.loader.content.Loader
        public void onStartLoading() {
            super.onStartLoading();
            if (this.mRegisteredObserver) {
                return;
            }
            getContext().getContentResolver().registerContentObserver(MusicInfoStore.HighResMedia.getContentUri(), true, this.mObserver);
            this.mRegisteredObserver = true;
        }
    }

    private SmartPlaylistUtils.SmartPlaylistType getPlaylistType() {
        return (SmartPlaylistUtils.SmartPlaylistType) getArguments().getSerializable(KEY_PLAYLIST_TYPE);
    }

    public static SmartPlaylistFragment newInstance(SmartPlaylistUtils.SmartPlaylistType smartPlaylistType, GoogleAnalyticsDataAggregator googleAnalyticsDataAggregator, Uri uri, String str) {
        Integer colorPick;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Playlist id can't be null or empty.");
        }
        SmartPlaylistFragment smartPlaylistFragment = new SmartPlaylistFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable(KEY_PLAYLIST_TYPE, smartPlaylistType);
        googleAnalyticsDataAggregator.add(smartPlaylistType.getId());
        bundle.putParcelable("aggregator", googleAnalyticsDataAggregator);
        bundle.putString(KEY_PLAYLIST_ID, str);
        if (uri != null && (colorPick = PaletteUtils.getColorPick(uri, 0)) != null) {
            bundle.putInt(BaseFragment.KEY_CACHED_BACKGROUND_COLOR, colorPick.intValue());
        }
        smartPlaylistFragment.setArguments(bundle);
        return smartPlaylistFragment;
    }

    private boolean validatePlaybackRights(int i, MusicActivity musicActivity) {
        Cursor cursor;
        LibraryListAdapter libraryListAdapter = this.mAdapter;
        if (libraryListAdapter == null || (cursor = (Cursor) libraryListAdapter.getWrappedAdapter().getItem(i)) == null) {
            return false;
        }
        return MusicUtils.validatePlaybackRights(ContentUris.withAppendedId(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, cursor.getInt(cursor.getColumnIndex(SmartPlaylistUtils.getTrackIdColumn(getPlaylistType())))), musicActivity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.library.PlaylistBaseFragment, com.sonyericsson.music.library.LibraryListFragment
    public CursorAdapter getAdapter() {
        return new SmartPlaylistAdapter(getActivity(), this.mArtDecoder, getPlaylistType());
    }

    @Override // com.sonyericsson.music.library.PlaylistBaseFragment
    protected GoogleAnalyticsDataAggregator getAggregator() {
        return this.mAggregator;
    }

    @Override // com.sonyericsson.music.library.PlaylistBaseFragment
    protected PlaylistBaseFragment getEditMusicInfoReloadFragment() {
        return newInstance(getPlaylistType(), getAggregator(), null, this.mPlaylistData.getId());
    }

    @Override // com.sonyericsson.music.library.PlaylistBaseFragment
    protected String getFragmentTag() {
        return TAG;
    }

    @Override // com.sonyericsson.music.library.BaseFragment
    protected BaseFragment.MatcherData[] getMatcherUris() {
        return new BaseFragment.MatcherData[]{new BaseFragment.MatcherData(1, getPlaylistType().getId(), SmartPlaylistUtils.SMART_PLAYLIST_AUTHORITY)};
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment
    protected String getNoContentText() {
        int i;
        int i2 = AnonymousClass1.$SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[getPlaylistType().ordinal()];
        if (i2 == 1 || i2 == 2) {
            i = R.string.music_playlist_nocontent_title_recently_played;
        } else if (i2 != 3) {
            return super.getNoContentText();
        } else {
            i = R.string.music_playlist_nocontent_title_newly_added;
        }
        return getString(i);
    }

    @Override // com.sonyericsson.music.library.PlaylistBaseFragment, androidx.fragment.app.Fragment
    public boolean onContextItemSelected(MenuItem menuItem) {
        SmartPlaylistUtils.SmartPlaylistType smartPlaylistType;
        Uri containerUri;
        FragmentActivity activity = getActivity();
        PlaylistBaseFragment.ContextMenuData contextMenuData = (PlaylistBaseFragment.ContextMenuData) getContextMenuData();
        if (activity == null || this.mTracksUri == null || contextMenuData == null) {
            return false;
        }
        ContentValues contentValues = contextMenuData.getContentValues();
        int selectedItemPosition = contextMenuData.getSelectedItemPosition();
        String titleColumn = SmartPlaylistUtils.getTitleColumn(getPlaylistType());
        String trackIdColumn = SmartPlaylistUtils.getTrackIdColumn(getPlaylistType());
        String albumColumn = SmartPlaylistUtils.getAlbumColumn(getPlaylistType());
        String albumIdColumn = SmartPlaylistUtils.getAlbumIdColumn(getPlaylistType());
        String artistColumn = SmartPlaylistUtils.getArtistColumn(getPlaylistType());
        String artistIdColumn = SmartPlaylistUtils.getArtistIdColumn(getPlaylistType());
        String asString = contentValues.getAsString(titleColumn);
        Uri withAppendedId = ContentUris.withAppendedId(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, contentValues.getAsInteger(trackIdColumn).intValue());
        String asString2 = contentValues.getAsString(albumColumn);
        String asString3 = contentValues.getAsString(artistColumn);
        MenuUtils.TrackData trackData = new MenuUtils.TrackData(AlbumArtUtils.getAlbumArtUri(asString3, asString2), withAppendedId, Uri.withAppendedPath(MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI, String.valueOf(contentValues.getAsLong(artistIdColumn))), Uri.withAppendedPath(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, String.valueOf(contentValues.getAsLong(albumIdColumn))), asString, asString3, asString2, true);
        int i = AnonymousClass1.$SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[getPlaylistType().ordinal()];
        if (i == 1) {
            smartPlaylistType = SmartPlaylistUtils.SmartPlaylistType.RECENTLY_PLAYED;
        } else if (i == 2) {
            smartPlaylistType = SmartPlaylistUtils.SmartPlaylistType.MOST_PLAYED;
        } else if (i == 3) {
            smartPlaylistType = SmartPlaylistUtils.SmartPlaylistType.NEWLY_ADDED;
        } else if (i != 4) {
            containerUri = null;
            return onLocalContextItemSelected(menuItem, selectedItemPosition, trackData, containerUri);
        } else {
            smartPlaylistType = SmartPlaylistUtils.SmartPlaylistType.FAVOURITES;
        }
        containerUri = smartPlaylistType.getContainerUri();
        return onLocalContextItemSelected(menuItem, selectedItemPosition, trackData, containerUri);
    }

    @Override // com.sonyericsson.music.library.PlaylistBaseFragment, com.sonyericsson.music.library.LibraryListFragment, com.sonyericsson.music.library.LibraryBaseFragment, com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mAggregator = (GoogleAnalyticsDataAggregator) getArguments().getParcelable("aggregator");
        this.mPlaylistData = new MenuUtils.PlaylistData(getPlaylistType(), null, null, null, 0L, getArguments().getString(KEY_PLAYLIST_ID), -1);
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.loader.app.LoaderManager.LoaderCallbacks
    public Loader onCreateLoader(int i, Bundle bundle) {
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return null;
        }
        return new SmartPlaylistTracksLoader(activity, getPlaylistType());
    }

    @Override // com.sonyericsson.music.library.LibraryBaseFragment, androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (this.mPlaylistData != null) {
            menuInflater.inflate(R.menu.options_smart_playlist_menu, menu);
        }
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // com.sonyericsson.music.library.PlaylistBaseFragment, com.sonyericsson.music.library.LibraryListFragment, com.sonyericsson.music.library.LibraryBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        SmartPlaylistUtils.SmartPlaylistType playlistType = getPlaylistType();
        LibraryImageHeaderLayout libraryImageHeaderLayout = (LibraryImageHeaderLayout) layoutInflater.inflate(R.layout.frag_library_image_header, (ViewGroup) null);
        this.mTitleHeaderView = libraryImageHeaderLayout;
        ImageView imageView = (ImageView) libraryImageHeaderLayout.findViewById(R.id.image);
        this.mPlaylistArtImage = imageView;
        imageView.setVisibility(0);
        this.mPlaylistArtDefaultImage = (ImageView) this.mTitleHeaderView.findViewById(R.id.defaultImage);
        setHeaderViewWithTitle(getString(playlistType.getNameResourceId()));
        return onCreateView;
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, androidx.loader.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader loader, Cursor cursor) {
        if (cursor != null) {
            this.mTracksUri = ((SmartPlaylistTracksLoader) loader).getUri();
        }
        onLoadFinishedTracks(loader, cursor);
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        int i = itemId == R.id.menu_option_enqueue ? 12 : itemId == R.id.menu_option_enqueue_last ? 21 : -1;
        if (i <= -1 || !MenuUtils.onPlaylistContextItemSelected(getMusicActivity(), i, this.mPlaylistData, this.mAggregator)) {
            return super.onOptionsItemSelected(menuItem);
        }
        return true;
    }

    @Override // com.sonyericsson.music.library.PlaylistBaseFragment
    protected void onPopulateContextMenu(ContextMenuBuilder contextMenuBuilder, ContentValues contentValues) {
        String titleColumn = SmartPlaylistUtils.getTitleColumn(getPlaylistType());
        String trackIdColumn = SmartPlaylistUtils.getTrackIdColumn(getPlaylistType());
        onPopulateLocalContextMenu(contextMenuBuilder, ContentUris.withAppendedId(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, contentValues.getAsInteger(trackIdColumn).intValue()), contentValues.getAsString(titleColumn));
    }

    @Override // com.sonyericsson.music.library.PlaylistBaseFragment
    protected void onPopulateLocalContextMenu(ContextMenuBuilder contextMenuBuilder, Uri uri, String str) {
        super.onPopulateLocalContextMenu(contextMenuBuilder, uri, str);
        if (getPlaylistType() != SmartPlaylistUtils.SmartPlaylistType.FAVOURITES) {
            contextMenuBuilder.setRemoveFromPlaylist(false);
            contextMenuBuilder.setDeleteFromStorage(false);
            return;
        }
        contextMenuBuilder.setDeleteFromStorage(true);
        contextMenuBuilder.setRemoveFromFavorites(true);
        contextMenuBuilder.setAddToFavorites(false);
    }

    @Override // com.sonyericsson.music.library.PlaylistBaseFragment
    protected void playLocalPlaylist(Uri uri, int i, boolean z) {
        MusicActivity musicActivity = (MusicActivity) getActivity();
        if (musicActivity == null) {
            return;
        }
        if (z || validatePlaybackRights(i, musicActivity)) {
            musicActivity.openAndPlaySmartPlaylist(getPlaylistType().getMediaPlaybackConstant(), new OpenAndPlayConditions().setTracksPosition(i).setShuffle(z));
        }
    }

    @Override // com.sonyericsson.music.library.PlaylistBaseFragment
    protected void setPlaylistArt(Cursor cursor) {
        Uri recentlyPlayedUri;
        Uri recentlyPlayedUri2;
        int i;
        Uri uri;
        int i2;
        Context applicationContext = this.mActivity.getApplicationContext();
        SmartPlaylistUtils.SmartPlaylistType playlistType = getPlaylistType();
        if (cursor == null || cursor.getCount() <= 0) {
            int i3 = AnonymousClass1.$SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[playlistType.ordinal()];
            if (i3 == 1) {
                this.mPlaylistArtImage.setImageResource(R.drawable.music_lib_recently_played_playlist);
                recentlyPlayedUri = PlaylistArtStore.SmartPlaylistArtUri.getRecentlyPlayedUri(applicationContext);
            } else if (i3 == 2) {
                this.mPlaylistArtImage.setImageResource(R.drawable.music_lib_most_played_playlist);
                recentlyPlayedUri = PlaylistArtStore.SmartPlaylistArtUri.getMostPlayedUri(applicationContext);
            } else if (i3 == 3) {
                this.mPlaylistArtImage.setImageResource(R.drawable.music_lib_newly_added_playlist);
                recentlyPlayedUri = PlaylistArtStore.SmartPlaylistArtUri.getNewlyAddedUri(applicationContext);
            } else if (i3 != 4) {
                return;
            } else {
                this.mPlaylistArtImage.setImageResource(R.drawable.music_lib_playlist_favourites);
                recentlyPlayedUri = PlaylistArtStore.SmartPlaylistArtUri.getFavouritesUri(applicationContext);
            }
            removeImageFromProvider(recentlyPlayedUri);
            return;
        }
        int i4 = AnonymousClass1.$SwitchMap$com$sonyericsson$music$common$SmartPlaylistUtils$SmartPlaylistType[playlistType.ordinal()];
        if (i4 == 1) {
            recentlyPlayedUri2 = PlaylistArtStore.SmartPlaylistArtUri.getRecentlyPlayedUri(applicationContext);
            i = R.drawable.music_lib_recently_played_playlist;
        } else if (i4 == 2) {
            recentlyPlayedUri2 = PlaylistArtStore.SmartPlaylistArtUri.getMostPlayedUri(applicationContext);
            i = R.drawable.music_lib_most_played_playlist;
        } else if (i4 == 3) {
            recentlyPlayedUri2 = PlaylistArtStore.SmartPlaylistArtUri.getNewlyAddedUri(applicationContext);
            i = R.drawable.music_lib_newly_added_playlist;
        } else if (i4 != 4) {
            uri = null;
            i2 = -1;
            if (!loadImageFromProvider(applicationContext, cursor, SmartPlaylistUtils.getArtistColumn(playlistType), SmartPlaylistUtils.getAlbumColumn(playlistType), SmartPlaylistUtils.getAlbumIdColumn(playlistType), uri, i2) || i2 == -1) {
            }
            this.mPlaylistArtImage.setImageResource(i2);
            return;
        } else {
            recentlyPlayedUri2 = PlaylistArtStore.SmartPlaylistArtUri.getFavouritesUri(applicationContext);
            i = R.drawable.music_lib_playlist_favourites;
        }
        uri = recentlyPlayedUri2;
        i2 = i;
        if (loadImageFromProvider(applicationContext, cursor, SmartPlaylistUtils.getArtistColumn(playlistType), SmartPlaylistUtils.getAlbumColumn(playlistType), SmartPlaylistUtils.getAlbumIdColumn(playlistType), uri, i2)) {
        }
    }

    @Override // com.sonyericsson.music.library.PlaylistBaseFragment
    protected void updateHeaderInfo(Cursor cursor) {
        super.updateHeaderInfo(cursor);
        updateTotalDuration(cursor, SmartPlaylistUtils.getDurationColumn(getPlaylistType()));
    }
}
