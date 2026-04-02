package com.sonyericsson.music.library;

import android.app.Activity;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Pair;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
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
import com.sonyericsson.music.common.AlbumArtUtils;
import com.sonyericsson.music.common.AnimationHelper;
import com.sonyericsson.music.common.ContextMenuBuilder;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.MenuUtils;
import com.sonyericsson.music.common.MusicToast;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.OpenAndPlayConditions;
import com.sonyericsson.music.common.PlaylistActions;
import com.sonyericsson.music.common.ScalingUtilities;
import com.sonyericsson.music.common.Sender;
import com.sonyericsson.music.common.StringUtils;
import com.sonyericsson.music.common.Track;
import com.sonyericsson.music.common.TrackActions;
import com.sonyericsson.music.library.artist.ArtistFragment;
import com.sonyericsson.music.metadata.EditMusicInfoUtils;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.player.PlayerController;
import com.sonyericsson.music.playlist.PlaylistAsyncDataRemoveFromPlaylist;
import com.sonyericsson.music.playlist.PlaylistAsyncTask;
import com.sonyericsson.music.playlist.provider.PlaylistArtStore;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes.dex */
public abstract class PlaylistBaseFragment extends LibraryListFragment {
    protected static final int FADE_IN_FADE_OUT_DURATION = 200;
    private static final long FRAGMENT_ALPHA_TRANSITION_MILLIS = 400;
    protected static final String KEY_AGGREGATOR = "aggregator";
    protected static final String KEY_PLAYLIST_USER_CREATED = "user_created";
    protected static final String KEY_TITLE_RESOURCE_ID = "title_resource_id";
    protected static final int REQUEST_CODE_METADATA = 0;
    protected MusicActivity mActivity;
    protected ArtDecoder mArtDecoder;
    protected ImageView mPlaylistArtDefaultImage;
    protected ImageView mPlaylistArtImage;
    protected boolean mPlaylistEmpty;
    private PlaylistAsyncDataRemoveFromPlaylist mRemovePlaylistData;
    protected View mShuffleView;
    protected Uri mTracksUri;
    protected int mNbrOfTracks = -1;
    protected String mAudioColumnId = "audio_id";
    protected boolean mIsWriteGranted = false;

    /* loaded from: classes.dex */
    static class ContextMenuData {
        ContentValues mContentValues;
        int mSelectedItemPosition;

        public ContextMenuData(ContentValues contentValues, int i) {
            this.mContentValues = contentValues;
            this.mSelectedItemPosition = i;
        }

        public ContentValues getContentValues() {
            return this.mContentValues;
        }

        public int getSelectedItemPosition() {
            return this.mSelectedItemPosition;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class PlaylistArtDecodedListener extends ArtDecoder.OnDecodedListener {
        private final WeakReference<Activity> mActivityRef;
        private final WeakReference<ImageView> mArtImageView;
        private final long mDecodeStartTime = AnimationUtils.currentAnimationTimeMillis();
        private final WeakReference<ImageView> mDefaultArtImageView;
        private final int mDefaultImageResource;

        PlaylistArtDecodedListener(Activity activity, ImageView imageView, ImageView imageView2, int i) {
            this.mActivityRef = new WeakReference<>(activity);
            this.mArtImageView = new WeakReference<>(imageView);
            this.mDefaultArtImageView = new WeakReference<>(imageView2);
            this.mDefaultImageResource = i;
        }

        @Override // com.sonyericsson.music.artdecoder.ArtDecoder.OnDecodedListener
        public void onDecoded(Bitmap bitmap) {
            Activity activity = this.mActivityRef.get();
            ImageView imageView = this.mArtImageView.get();
            ImageView imageView2 = this.mDefaultArtImageView.get();
            if (activity == null || imageView == null || imageView2 == null) {
                return;
            }
            if (bitmap == null && this.mDefaultImageResource != 0) {
                Resources resources = activity.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.header_view_art_size);
                bitmap = ScalingUtilities.createScaledBitmap(resources, this.mDefaultImageResource, dimensionPixelSize, dimensionPixelSize, ScalingUtilities.ScalingLogic.FIT);
            }
            if (bitmap != null) {
                imageView.setImageBitmap(bitmap);
                if (PlaylistBaseFragment.doCrossFade(this.mDecodeStartTime)) {
                    AnimationHelper.crossFadeInFadeOut(activity, imageView, imageView2, 200, null, null);
                    return;
                }
                imageView.setVisibility(0);
                imageView2.setVisibility(4);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class UpdatePlaylistArtTask extends AsyncTask<Void, Void, Void> {
        private final String mArtUri;
        private final Context mContext;
        private final Uri mPlaylistArtStoreUri;

        public UpdatePlaylistArtTask(Context context, Uri uri, String str) {
            this.mContext = context;
            this.mArtUri = str;
            this.mPlaylistArtStoreUri = uri;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
        @Override // android.os.AsyncTask
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Void doInBackground(java.lang.Void... r8) {
            /*
                r7 = this;
                android.net.Uri r8 = r7.mPlaylistArtStoreUri
                r0 = 0
                if (r8 == 0) goto L84
                java.lang.String r8 = r7.mArtUri
                if (r8 == 0) goto L79
                android.content.Context r8 = r7.mContext
                android.content.ContentResolver r1 = r8.getContentResolver()
                android.net.Uri r2 = r7.mPlaylistArtStoreUri
                r5 = 0
                r6 = 0
                r3 = 0
                r4 = 0
                android.database.Cursor r8 = r1.query(r2, r3, r4, r5, r6)
                java.lang.String r1 = "playlist_art_uri"
                if (r8 == 0) goto L5a
                int r2 = r8.getCount()     // Catch: java.lang.Throwable -> L58
                if (r2 != 0) goto L24
                goto L5a
            L24:
                int r2 = r8.getCount()     // Catch: java.lang.Throwable -> L58
                if (r2 <= 0) goto L6d
                boolean r2 = r8.moveToFirst()     // Catch: java.lang.Throwable -> L58
                if (r2 == 0) goto L6d
                int r2 = r8.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L58
                java.lang.String r2 = r8.getString(r2)     // Catch: java.lang.Throwable -> L58
                if (r2 == 0) goto L6d
                java.lang.String r3 = r7.mArtUri     // Catch: java.lang.Throwable -> L58
                boolean r2 = r3.equals(r2)     // Catch: java.lang.Throwable -> L58
                if (r2 != 0) goto L6d
                android.content.ContentValues r2 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L58
                r2.<init>()     // Catch: java.lang.Throwable -> L58
                java.lang.String r3 = r7.mArtUri     // Catch: java.lang.Throwable -> L58
                r2.put(r1, r3)     // Catch: java.lang.Throwable -> L58
                android.content.Context r1 = r7.mContext     // Catch: java.lang.Throwable -> L58
                android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.lang.Throwable -> L58
                android.net.Uri r3 = r7.mPlaylistArtStoreUri     // Catch: java.lang.Throwable -> L58
            L54:
                r1.update(r3, r2, r0, r0)     // Catch: java.lang.Throwable -> L58
                goto L6d
            L58:
                r0 = move-exception
                goto L73
            L5a:
                android.content.ContentValues r2 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L58
                r2.<init>()     // Catch: java.lang.Throwable -> L58
                java.lang.String r3 = r7.mArtUri     // Catch: java.lang.Throwable -> L58
                r2.put(r1, r3)     // Catch: java.lang.Throwable -> L58
                android.content.Context r1 = r7.mContext     // Catch: java.lang.Throwable -> L58
                android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.lang.Throwable -> L58
                android.net.Uri r3 = r7.mPlaylistArtStoreUri     // Catch: java.lang.Throwable -> L58
                goto L54
            L6d:
                if (r8 == 0) goto L84
                r8.close()
                goto L84
            L73:
                if (r8 == 0) goto L78
                r8.close()
            L78:
                throw r0
            L79:
                android.content.Context r8 = r7.mContext
                android.content.ContentResolver r8 = r8.getContentResolver()
                android.net.Uri r1 = r7.mPlaylistArtStoreUri
                r8.delete(r1, r0, r0)
            L84:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.library.PlaylistBaseFragment.UpdatePlaylistArtTask.doInBackground(java.lang.Void[]):java.lang.Void");
        }
    }

    protected static boolean doCrossFade(long j) {
        return AnimationUtils.currentAnimationTimeMillis() - j > FRAGMENT_ALPHA_TRANSITION_MILLIS;
    }

    private boolean validatePlaybackRights(int i, MusicActivity musicActivity) {
        Cursor cursor;
        LibraryListAdapter libraryListAdapter = this.mAdapter;
        if (libraryListAdapter == null || (cursor = (Cursor) libraryListAdapter.getWrappedAdapter().getItem(i)) == null) {
            return false;
        }
        return MusicUtils.validatePlaybackRights(ContentUris.withAppendedId(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, cursor.getInt(cursor.getColumnIndex("audio_id"))), musicActivity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.sonyericsson.music.library.LibraryListFragment
    public abstract CursorAdapter getAdapter();

    protected abstract GoogleAnalyticsDataAggregator getAggregator();

    protected abstract PlaylistBaseFragment getEditMusicInfoReloadFragment();

    protected abstract String getFragmentTag();

    protected long getLocalPlaylistId() {
        throw new UnsupportedOperationException();
    }

    protected View getShuffleView() {
        if (this.mShuffleView == null) {
            this.mShuffleView = View.inflate(getActivity(), R.layout.listitem_shuffle, null);
        }
        return this.mShuffleView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean loadImageFromProvider(Context context, Cursor cursor, String str, String str2, String str3, Uri uri, int i) {
        return loadImageFromProvider(context, cursor, str, str2, str3, uri, null, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean loadImageFromProvider(Context context, Cursor cursor, String str, String str2, String str3, Uri uri, String str4, int i) {
        if (uri != null && cursor != null) {
            List<Pair<String, String>> unique2by2Images = AlbumArtUtils.getUnique2by2Images(cursor, str, str2, str3);
            if (unique2by2Images.size() != 0) {
                updateAndLoadImagesFromProvider(uri, PlaylistArtStore.PlaylistArt.getPlaylistArtUri(context, unique2by2Images), str4, i);
                return true;
            }
            removeImageFromProvider(uri);
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 0 && i2 == -1 && intent.getLongExtra("id", -1L) != -1) {
            EditMusicInfoUtils.clearCaches(this.mActivity);
            MusicFragmentManager musicFragmentManager = this.mActivity.getMusicFragmentManager();
            musicFragmentManager.popBackStack(this.mActivity);
            PlaylistBaseFragment editMusicInfoReloadFragment = getEditMusicInfoReloadFragment();
            if (editMusicInfoReloadFragment != null) {
                musicFragmentManager.openFragment(editMusicInfoReloadFragment, editMusicInfoReloadFragment.getFragmentTag(), false, true);
            }
        }
        if (i == 321 && this.mRemovePlaylistData != null) {
            if (i2 == -1) {
                new PlaylistAsyncTask(getActivity()).execute(this.mRemovePlaylistData);
                this.mIsWriteGranted = true;
            }
            this.mRemovePlaylistData = null;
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
        ContextMenuData contextMenuData = (ContextMenuData) getContextMenuData();
        if (contextMenuData != null) {
            ContentValues contentValues = contextMenuData.getContentValues();
            int selectedItemPosition = contextMenuData.getSelectedItemPosition();
            long longValue = contentValues.getAsLong(this.mAudioColumnId).longValue();
            String asString = contentValues.getAsString("title");
            Long asLong = contentValues.getAsLong("artist_id");
            String asString2 = contentValues.getAsString("album");
            String asString3 = contentValues.getAsString("artist");
            Uri withAppendedId = ContentUris.withAppendedId(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, longValue);
            Long asLong2 = contentValues.getAsLong("album_id");
            if (asLong2 == null) {
                return false;
            }
            return onLocalContextItemSelected(menuItem, selectedItemPosition, new MenuUtils.TrackData(AlbumArtUtils.getAlbumArtUri(asString3, asString2), withAppendedId, Uri.withAppendedPath(MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI, Long.toString(asLong.longValue())), Uri.withAppendedPath(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, Long.toString(asLong2.longValue())), asString, asString3, asString2, true), this.mTracksUri);
        }
        return false;
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, com.sonyericsson.music.library.LibraryBaseFragment, com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mArtDecoder = new ArtDecoder(this.mActivity);
    }

    @Override // androidx.fragment.app.Fragment, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        if (adapterContextMenuInfo.position < this.mAdapter.getHeaderCount()) {
            return;
        }
        Cursor cursor = this.mAdapter.getCursor();
        ContextMenuBuilder contextMenuBuilder = new ContextMenuBuilder();
        ContentValues copySingleRowValues = DBUtils.copySingleRowValues(cursor);
        setContextMenuData(new ContextMenuData(copySingleRowValues, adapterContextMenuInfo.position - this.mAdapter.getHeaderCount()));
        onPopulateContextMenu(contextMenuBuilder, copySingleRowValues);
        PlayerController playerController = this.mPlayerController;
        contextMenuBuilder.setEnqueue(playerController != null ? playerController.getPlayerState().isInPlayQueueMode() : false);
        contextMenuBuilder.build(contextMenu);
    }

    @Override // com.sonyericsson.music.library.LibraryListFragment, com.sonyericsson.music.library.LibraryBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View onCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        if (bundle != null) {
            showHeaderInfo(false);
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
        if (this.mPlaylistEmpty) {
            return;
        }
        int headerCount = this.mAdapter.getHeaderCount();
        int i2 = headerCount - 1;
        if (!z || i == i2) {
            boolean z2 = i == i2;
            playLocalPlaylist(this.mTracksUri, z2 ? 0 : i - headerCount, z2);
            getAggregator().sendPlay(this.mActivity, this.mNbrOfTracks);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onLoadFinishedTracks(Loader loader, Cursor cursor) {
        FragmentActivity activity;
        boolean z = this.mPlaylistEmpty;
        if (!this.mViewDestroyed) {
            showHeaderInfo(true);
            if (cursor == null || cursor.getCount() == 0) {
                removeHeader(this.mShuffleView);
                showNoContentHeaderView();
                updateHeaderInfo(cursor);
                this.mPlaylistEmpty = true;
                super.onLoadFinished(loader, cursor);
            } else {
                this.mPlaylistEmpty = false;
                removeNoContentHeaderView();
                addHeader(getShuffleView());
                super.onLoadFinished(loader, cursor);
                updateHeaderInfo(cursor);
            }
        }
        if (z == this.mPlaylistEmpty || (activity = getActivity()) == null) {
            return;
        }
        activity.invalidateOptionsMenu();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean onLocalContextItemSelected(MenuItem menuItem, int i, final MenuUtils.TrackData trackData, Uri uri) {
        String lastPathSegment = trackData.getTrackUri().getLastPathSegment();
        long parseLong = Long.parseLong(lastPathSegment);
        final MusicActivity musicActivity = (MusicActivity) getActivity();
        PlayerController playerController = this.mPlayerController;
        boolean z = playerController != null && playerController.isServiceSet();
        switch (menuItem.getItemId()) {
            case 7:
                TrackActions.addToDialog(musicActivity, true, lastPathSegment, null);
                return true;
            case 8:
                TrackActions.deleteTrack(musicActivity, trackData.getTrackUri(), trackData.getTrackName());
                return true;
            case 10:
                Sender.sendSingleFile(musicActivity.getApplicationContext(), (int) parseLong);
                return true;
            case 11:
                if (uri != null && uri.getAuthority().equals(MusicInfoStore.AUTHORITY)) {
                    long localPlaylistId = getLocalPlaylistId();
                    if (!MusicUtils.SUPPORT_SDK_R_API || this.mIsWriteGranted) {
                        new PlaylistAsyncTask(getActivity()).execute(new PlaylistAsyncDataRemoveFromPlaylist((int) localPlaylistId, Arrays.asList(Long.valueOf(((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).id))));
                        return true;
                    }
                    if (PlaylistActions.requestWritePermission(this, 321, localPlaylistId)) {
                        this.mRemovePlaylistData = new PlaylistAsyncDataRemoveFromPlaylist((int) localPlaylistId, Arrays.asList(Long.valueOf(((AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo()).id)));
                    } else {
                        MusicToast.show(getMusicActivity().getApplicationContext(), R.string.metadatacleanup_download_failed_unknown, 1);
                    }
                    return false;
                }
                break;
            case 12:
            case 21:
                boolean z2 = menuItem.getItemId() == 21;
                if (z) {
                    TrackActions.enqueueTrack(this.mPlayerController, parseLong, uri, i, z2);
                }
                return true;
            case 15:
                TrackActions.addToFavourites(this.mActivity, parseLong);
                return true;
            case 16:
                final Context applicationContext = musicActivity.getApplicationContext();
                new AsyncTask<Void, Void, String>() { // from class: com.sonyericsson.music.library.PlaylistBaseFragment.1
                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    public String doInBackground(Void... voidArr) {
                        String artistName = trackData.getArtistName();
                        return (trackData.getArtistName() != null || trackData.getArtistUri() == null) ? artistName : DBUtils.getArtistName(applicationContext.getContentResolver(), Long.parseLong(trackData.getArtistUri().getLastPathSegment()));
                    }

                    /* JADX INFO: Access modifiers changed from: protected */
                    @Override // android.os.AsyncTask
                    public void onPostExecute(String str) {
                        musicActivity.getMusicFragmentManager().openFragment(ArtistFragment.newInstance(ArtistFragment.ArtistFragmentLoadType.ARTIST_ID, trackData.getArtistUri(), str, null, PlaylistBaseFragment.this.getAggregator()), "artist", false, true);
                    }
                }.execute(new Void[0]);
                return true;
            case 17:
                musicActivity.getMusicFragmentManager().openFragment(AlbumFragment.newInstance(trackData.getAlbumUri(), trackData.getAlbumName(), trackData.getArtistName(), trackData.getAlbumArtUri(), trackData.getTrackUri(), trackData.getArtistUri(), getAggregator()), "album", false, true);
                return true;
            case 19:
                TrackActions.removeFromFavorites(musicActivity, parseLong);
                return true;
            case 20:
                TrackActions.launchEditMusicInfoWithResult(this, parseLong, 0);
                return true;
        }
        return false;
    }

    @Override // com.sonyericsson.music.library.BaseFragment, com.sonyericsson.music.NowPlayingUpdater.NowPlayingInfoListener
    public void onNowPlayingInfoChanged(NowPlayingUpdater.NowPlayingInfo nowPlayingInfo) {
        PlaylistAdapter playlistAdapter = (PlaylistAdapter) this.mAdapter.getWrappedAdapter();
        playlistAdapter.setNowPlayingInfo((nowPlayingInfo == null || matchUri(nowPlayingInfo.getSourceUri()) == -1) ? null : null);
        playlistAdapter.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ((MusicActivity) getActivity()).getNowPlayingUpdater().removeListener(this);
    }

    protected void onPopulateContextMenu(ContextMenuBuilder contextMenuBuilder, ContentValues contentValues) {
        onPopulateLocalContextMenu(contextMenuBuilder, ContentUris.withAppendedId(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, contentValues.getAsLong(this.mAudioColumnId).longValue()), contentValues.getAsString("title"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onPopulateLocalContextMenu(ContextMenuBuilder contextMenuBuilder, Uri uri, String str) {
        contextMenuBuilder.setTitle(str);
        long parseId = ContentUris.parseId(uri);
        PlayerController playerController = this.mPlayerController;
        if (playerController != null) {
            Track currentTrack = playerController.getPlayerState().getCurrentTrack();
            if ((currentTrack != null ? currentTrack.getId() : -1L) != parseId) {
                contextMenuBuilder.setDeleteFromStorage(true);
            }
        }
        if (getArguments().getBoolean(KEY_PLAYLIST_USER_CREATED, false)) {
            contextMenuBuilder.setRemoveFromPlaylist(true);
        }
        contextMenuBuilder.setSend(true);
        contextMenuBuilder.setAddTo(true);
        contextMenuBuilder.setGoToAlbum(true);
        contextMenuBuilder.setGoToArtist(true);
        contextMenuBuilder.setEditMusicInfo(true);
        contextMenuBuilder.setAddToFavorites(true);
    }

    @Override // com.sonyericsson.music.library.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((MusicActivity) getActivity()).getNowPlayingUpdater().addListener(this);
    }

    protected void playLocalPlaylist(Uri uri, int i, boolean z) {
        long localPlaylistId = getLocalPlaylistId();
        MusicActivity musicActivity = (MusicActivity) getActivity();
        if ((z || validatePlaybackRights(i, musicActivity)) && localPlaylistId > -1) {
            musicActivity.openAndPlayContent(MusicInfoStore.Playlists.Members.getContentUri((int) localPlaylistId), new OpenAndPlayConditions().setTracksPosition(i).setShuffle(z));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void removeImageFromProvider(Uri uri) {
        new UpdatePlaylistArtTask(this.mActivity, uri, null).execute(new Void[0]);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setHeaderInfoNbrOfTracks(Cursor cursor) {
        int count = cursor != null ? cursor.getCount() : 0;
        TextView textView = (TextView) this.mTitleHeaderView.findViewById(R.id.subtitle1);
        if (textView != null) {
            textView.setText(count != 1 ? getString(R.string.music_library_nbr_of_tracks_txt, Integer.valueOf(count)) : getString(R.string.music_library_one_track_txt));
        }
    }

    protected void setPlaylistArt(Cursor cursor) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showHeaderInfo(boolean z) {
        View headerView = getHeaderView();
        int i = z ? 0 : 4;
        if (headerView != null) {
            headerView.setVisibility(i);
        }
    }

    protected void updateAndLoadImagesFromProvider(Uri uri, Uri uri2, String str, int i) {
        new UpdatePlaylistArtTask(this.mActivity, uri, uri2.toString()).execute(new Void[0]);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.header_view_art_size);
        this.mArtDecoder.load(uri2.toString(), str != null ? str.hashCode() : 0, dimensionPixelSize, dimensionPixelSize, str, new PlaylistArtDecodedListener(this.mActivity, this.mPlaylistArtImage, this.mPlaylistArtDefaultImage, i));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void updateHeaderInfo(Cursor cursor) {
        setHeaderInfoNbrOfTracks(cursor);
        setPlaylistArt(cursor);
        this.mNbrOfTracks = cursor != null ? cursor.getCount() : 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void updateTotalDuration(Cursor cursor, String str) {
        int i;
        if (cursor != null) {
            int columnIndexOrThrow = cursor.getColumnIndexOrThrow(str);
            cursor.moveToPosition(-1);
            i = 0;
            while (cursor.moveToNext()) {
                i = (int) (i + cursor.getLong(columnIndexOrThrow));
            }
        } else {
            i = 0;
        }
        TextView textView = (TextView) this.mTitleHeaderView.findViewById(R.id.subtitle2);
        textView.setVisibility(0);
        textView.setText(StringUtils.formatDurationHHMM(getActivity(), i / 60000));
    }
}
