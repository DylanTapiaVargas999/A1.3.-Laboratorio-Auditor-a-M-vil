package com.sonyericsson.music.common;

import android.database.Cursor;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.AlbumActions;
import com.sonyericsson.music.common.SmartPlaylistUtils;
import com.sonyericsson.music.library.AlbumFragment;
import com.sonyericsson.music.library.FolderFragment;
import com.sonyericsson.music.library.GenreFragment;
import com.sonyericsson.music.library.GoogleAnalyticsDataAggregator;
import com.sonyericsson.music.library.PlaylistFragment;
import com.sonyericsson.music.library.PlaylistsCursorWrapper;
import com.sonyericsson.music.library.SmartPlaylistFragment;
import com.sonyericsson.music.library.artist.ArtistFragment;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.player.PlayerController;
/* loaded from: classes.dex */
public final class MenuUtils {
    public static final int CONTEXT_OPTION_ADD_TO = 7;
    public static final int CONTEXT_OPTION_ADD_TO_FAVOURITES = 15;
    public static final int CONTEXT_OPTION_DELETE = 22;
    public static final int CONTEXT_OPTION_DELETE_FROM_STORAGE = 8;
    public static final int CONTEXT_OPTION_EDIT = 9;
    public static final int CONTEXT_OPTION_EDIT_MUSIC_INFO = 20;
    public static final int CONTEXT_OPTION_ENQUEUE = 12;
    public static final int CONTEXT_OPTION_ENQUEUE_LAST = 21;
    public static final int CONTEXT_OPTION_GO_TO_ALBUM = 17;
    public static final int CONTEXT_OPTION_GO_TO_ARTIST = 16;
    public static final int CONTEXT_OPTION_OPEN = 18;
    public static final int CONTEXT_OPTION_REMOVE_FROM_FAVORITES = 19;
    public static final int CONTEXT_OPTION_REMOVE_FROM_PLAYLIST = 11;
    public static final int CONTEXT_OPTION_REMOVE_FROM_PLAYQUEUE = 14;
    public static final int CONTEXT_OPTION_RENAME_PLAYLIST = 13;
    public static final int CONTEXT_OPTION_SEND = 10;

    /* loaded from: classes.dex */
    public static class AlbumData {
        private final long mAlbumId;
        private final String mAlbumName;
        private final String mArtistName;
        private final Uri mArtistUri;
        private final Uri mImageUri;

        public AlbumData(long j, String str, String str2, Uri uri, Uri uri2) {
            this.mAlbumId = j;
            this.mAlbumName = str;
            this.mArtistName = str2;
            this.mImageUri = uri2;
            this.mArtistUri = uri;
        }

        public long getAlbumId() {
            return this.mAlbumId;
        }

        public String getAlbumName() {
            return this.mAlbumName;
        }

        public String getArtistName() {
            return this.mArtistName;
        }

        public Uri getArtistUri() {
            return this.mArtistUri;
        }

        public Uri getImageUri() {
            return this.mImageUri;
        }
    }

    /* loaded from: classes.dex */
    public static class ArtistData {
        private final String mArtistArtUri;
        private final String mArtistName;
        private final long mId;

        public ArtistData(long j, String str, String str2) {
            this.mId = j;
            this.mArtistName = str;
            this.mArtistArtUri = str2;
        }

        public String getArtistArtUri() {
            return this.mArtistArtUri;
        }

        public String getArtistName() {
            return this.mArtistName;
        }

        public long getId() {
            return this.mId;
        }
    }

    /* loaded from: classes.dex */
    public static class FolderData {
        private final Uri mFolderArtUri;
        private final String mFolderName;
        private final long mId;
        private final String mPathDisplayName;

        public FolderData(long j, String str, String str2, Uri uri) {
            this.mId = j;
            this.mFolderName = str;
            this.mPathDisplayName = str2;
            this.mFolderArtUri = uri;
        }

        public Uri getFolderArtUri() {
            return this.mFolderArtUri;
        }

        public String getFolderName() {
            return this.mFolderName;
        }

        public long getId() {
            return this.mId;
        }

        public String getPathDisplayName() {
            return this.mPathDisplayName;
        }
    }

    /* loaded from: classes.dex */
    public static class GenreData {
        private final Uri mArtUri;
        private final long mGenreId;
        private final String mGenreName;
        private final int mTrackCount;

        public GenreData(long j, String str, int i, Uri uri) {
            this.mGenreId = j;
            this.mGenreName = str;
            this.mTrackCount = i;
            this.mArtUri = uri;
        }

        public Uri getArtUri() {
            return this.mArtUri;
        }

        public long getGenreId() {
            return this.mGenreId;
        }

        public String getGenreName() {
            return this.mGenreName;
        }

        public int getTrackCount() {
            return this.mTrackCount;
        }
    }

    /* loaded from: classes.dex */
    public static class PlaylistData {
        private final String mId;
        private final int mMediaStorePlaylistId;
        private final long mModifiedDate;
        private final String mName;
        private final String mPath;
        private final Uri mTracksUri;
        private final SmartPlaylistUtils.SmartPlaylistType mType;

        public PlaylistData(SmartPlaylistUtils.SmartPlaylistType smartPlaylistType, String str, Uri uri, String str2, long j, String str3, int i) {
            this.mType = smartPlaylistType;
            this.mTracksUri = uri;
            this.mName = str2;
            this.mPath = str;
            this.mModifiedDate = j;
            this.mId = str3;
            this.mMediaStorePlaylistId = i;
        }

        public String getId() {
            return this.mId;
        }

        public int getMediaStorePlaylistId() {
            return this.mMediaStorePlaylistId;
        }

        public long getModifiedDate() {
            return this.mModifiedDate;
        }

        public String getName() {
            return this.mName;
        }

        public String getPlaylistPath() {
            return this.mPath;
        }

        public Uri getPlaylistUri() {
            return MusicInfoStore.Playlists.getContentUri(Integer.parseInt(this.mId));
        }

        public Uri getTracksUri() {
            return this.mTracksUri;
        }

        public SmartPlaylistUtils.SmartPlaylistType getType() {
            return this.mType;
        }
    }

    /* loaded from: classes.dex */
    public static class TrackData {
        private final Uri mAlbumArtUri;
        private final String mAlbumName;
        private final Uri mAlbumUri;
        private final String mArtistName;
        private final Uri mArtistUri;
        private final boolean mIsLocal;
        private final String mTrackName;
        private final Uri mTrackUri;

        public TrackData(Uri uri, Uri uri2, Uri uri3, Uri uri4, String str, String str2, String str3, boolean z) {
            this.mAlbumArtUri = uri;
            this.mTrackUri = uri2;
            this.mArtistUri = uri3;
            this.mAlbumUri = uri4;
            this.mTrackName = str;
            this.mArtistName = str2;
            this.mAlbumName = str3;
            this.mIsLocal = z;
        }

        public Uri getAlbumArtUri() {
            return this.mAlbumArtUri;
        }

        public String getAlbumName() {
            return this.mAlbumName;
        }

        public Uri getAlbumUri() {
            return this.mAlbumUri;
        }

        public String getArtistName() {
            return this.mArtistName;
        }

        public Uri getArtistUri() {
            return this.mArtistUri;
        }

        public String getTrackName() {
            return this.mTrackName;
        }

        public Uri getTrackUri() {
            return this.mTrackUri;
        }

        public boolean isLocal() {
            return this.mIsLocal;
        }
    }

    private MenuUtils() {
    }

    public static ContextMenuBuilder getAlbumContextMenuBuilder(MusicActivity musicActivity, AlbumData albumData, boolean z) {
        ContextMenuBuilder contextMenuBuilder = new ContextMenuBuilder();
        if (albumData != null && musicActivity != null) {
            PlayerController playerController = musicActivity.getPlayerController();
            contextMenuBuilder.setTitle(albumData.getAlbumName()).setAddTo(true).setEnqueue(playerController.getPlayerState().isInPlayQueueMode()).setDeleteFromStorage(z && playerController.isServiceSet()).setSend(true).setGoToArtist(true).setOpenText(R.string.option_view);
        }
        return contextMenuBuilder;
    }

    public static ContextMenuBuilder getArtistMenuBuilder(MusicActivity musicActivity, ArtistData artistData, boolean z) {
        ContextMenuBuilder contextMenuBuilder = new ContextMenuBuilder();
        if (artistData != null && musicActivity != null) {
            contextMenuBuilder.setTitle(artistData.getArtistName()).setSend(true).setDeleteFromStorage(z).setEnqueue(musicActivity.getPlayerController().getPlayerState().isInPlayQueueMode()).setOpenText(R.string.option_view);
        }
        return contextMenuBuilder;
    }

    public static ContextMenuBuilder getFolderMenuBuilder(MusicActivity musicActivity, FolderData folderData) {
        if (musicActivity == null || folderData == null) {
            return new ContextMenuBuilder();
        }
        boolean isInPlayQueueMode = musicActivity.getPlayerController().getPlayerState().isInPlayQueueMode();
        ContextMenuBuilder contextMenuBuilder = new ContextMenuBuilder();
        contextMenuBuilder.setTitle(folderData.getFolderName()).setEnqueue(isInPlayQueueMode).setAddTo(true).setOpenText(R.string.option_view);
        return contextMenuBuilder;
    }

    public static ContextMenuBuilder getGenreMenuBuilder(MusicActivity musicActivity, GenreData genreData) {
        ContextMenuBuilder contextMenuBuilder = new ContextMenuBuilder();
        if (genreData != null && musicActivity != null) {
            contextMenuBuilder.setTitle(genreData.getGenreName()).setAddTo(true).setEnqueue(musicActivity.getPlayerController().getPlayerState().isInPlayQueueMode()).setOpenText(R.string.option_view);
        }
        return contextMenuBuilder;
    }

    public static ContextMenuBuilder getLandingpagePlayqueueTrackMenuBuilder(MusicActivity musicActivity, TrackData trackData) {
        if (trackData == null || musicActivity == null) {
            return new ContextMenuBuilder();
        }
        ContextMenuBuilder contextMenuBuilder = new ContextMenuBuilder();
        Track currentTrack = musicActivity.getPlayerController().getPlayerState().getCurrentTrack();
        Uri uri = currentTrack != null ? currentTrack.getUri() : null;
        boolean isMediaStoreUri = DBUtils.isMediaStoreUri(trackData.getTrackUri());
        contextMenuBuilder.setGoToAlbum(isMediaStoreUri).setGoToArtist(isMediaStoreUri).setAddTo(isMediaStoreUri).setTitle(trackData.getTrackName()).setSend(isMediaStoreUri).setDequeue((uri == null || trackData.getTrackUri().equals(uri)) ? false : true).setEditMusicInfo(isMediaStoreUri).setAddToFavorites(isMediaStoreUri);
        return contextMenuBuilder;
    }

    public static PlaylistData getPlaylistData(MusicActivity musicActivity, SmartPlaylistUtils.SmartPlaylistType smartPlaylistType, Cursor cursor) {
        long j;
        String str;
        int i;
        String str2;
        Uri uri;
        if (smartPlaylistType != null) {
            String string = musicActivity.getString(smartPlaylistType.getNameResourceId());
            j = ~smartPlaylistType.getMediaPlaybackConstant();
            str = string;
            i = -1;
            str2 = null;
            uri = null;
        } else if (cursor == null) {
            return null;
        } else {
            String string2 = cursor.getString(cursor.getColumnIndex(PlaylistsCursorWrapper.PLAYLIST_NAME_COLUMN));
            String string3 = cursor.getString(cursor.getColumnIndex("path"));
            j = cursor.getLong(cursor.getColumnIndex("_id"));
            Uri contentUri = MusicInfoStore.Playlists.Members.getContentUri((int) j);
            str = string2;
            i = cursor.getInt(cursor.getColumnIndex("mediastore_id"));
            str2 = string3;
            uri = contentUri;
        }
        return new PlaylistData(smartPlaylistType, str2, uri, str, 0L, Long.toString(j), i);
    }

    public static ContextMenuBuilder getPlaylistMenuBuilder(MusicActivity musicActivity, PlaylistData playlistData, boolean z) {
        if (musicActivity == null || playlistData == null) {
            return new ContextMenuBuilder();
        }
        ContextMenuBuilder contextMenuBuilder = new ContextMenuBuilder();
        boolean isInPlayQueueMode = musicActivity.getPlayerController().getPlayerState().isInPlayQueueMode();
        if (playlistData.getType() == null) {
            if (DBUtils.isPlaylistUserCreated(playlistData.getPlaylistPath())) {
                contextMenuBuilder.setDelete(z).setEditPlaylist(z).setRenamePlaylist(z);
            }
            contextMenuBuilder.setSend(true);
        }
        contextMenuBuilder.setTitle(playlistData.getName()).setEnqueue(isInPlayQueueMode).setOpenText(R.string.option_view);
        return contextMenuBuilder;
    }

    public static ContextMenuBuilder getTrackContextMenuBuilder(MusicActivity musicActivity, TrackData trackData) {
        ContextMenuBuilder contextMenuBuilder = new ContextMenuBuilder();
        if (trackData != null && musicActivity != null) {
            PlayerController playerController = musicActivity.getPlayerController();
            Track currentTrack = playerController.getPlayerState().getCurrentTrack();
            if (Integer.parseInt(trackData.getTrackUri().getLastPathSegment()) != (currentTrack != null ? currentTrack.getId() : -1L)) {
                contextMenuBuilder.setDeleteFromStorage(true);
            }
            contextMenuBuilder.setTitle(trackData.getTrackName()).setEnqueue(playerController.getPlayerState().isInPlayQueueMode()).setAddTo(true).setSend(true).setGoToAlbum(true).setGoToArtist(true).setEditMusicInfo(true).setAddToFavorites(true);
        }
        return contextMenuBuilder;
    }

    public static boolean onAlbumContextMenuSelected(MusicActivity musicActivity, int i, AlbumData albumData, GoogleAnalyticsDataAggregator googleAnalyticsDataAggregator) {
        if (musicActivity == null || albumData == null) {
            return false;
        }
        PlayerController playerController = musicActivity.getPlayerController();
        boolean z = playerController != null && playerController.isServiceSet();
        long albumId = albumData.getAlbumId();
        String valueOf = String.valueOf(albumId);
        if (i == 7) {
            AlbumActions.addToDialog(musicActivity, musicActivity.getSupportFragmentManager(), new AlbumActions.CreatePlaylistFromAlbumData(valueOf, albumData.getArtistName(), albumData.getAlbumName()));
            return true;
        } else if (i == 8) {
            AlbumActions.deleteAlbum(musicActivity, Uri.withAppendedPath(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, valueOf), albumData.getAlbumName());
            return true;
        } else if (i == 10) {
            AlbumActions.sendLocalAlbum(musicActivity, albumId);
            return true;
        } else {
            if (i != 12) {
                if (i == 16) {
                    if (albumData.getArtistUri() != null) {
                        musicActivity.getMusicFragmentManager().openFragment(ArtistFragment.newInstance(ArtistFragment.ArtistFragmentLoadType.ARTIST_ID, albumData.getArtistUri(), albumData.getArtistName(), null, googleAnalyticsDataAggregator), "artist", false, true);
                    }
                    return true;
                } else if (i == 18) {
                    musicActivity.getMusicFragmentManager().openFragment(AlbumFragment.newInstance(Uri.withAppendedPath(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, valueOf), albumData.getAlbumName(), albumData.getArtistName(), albumData.getImageUri(), null, albumData.getArtistUri(), googleAnalyticsDataAggregator), "album", false, true);
                    return true;
                } else if (i != 21) {
                    return false;
                }
            }
            boolean z2 = i == 21;
            if (z) {
                AlbumActions.enqueueLocalAlbum(playerController, albumId, z2);
            }
            return true;
        }
    }

    public static boolean onArtistContextItemSelected(MusicActivity musicActivity, int i, ArtistData artistData, GoogleAnalyticsDataAggregator googleAnalyticsDataAggregator) {
        if (musicActivity == null || artistData == null) {
            return false;
        }
        PlayerController playerController = musicActivity.getPlayerController();
        boolean z = playerController != null && playerController.isServiceSet();
        long id = artistData.getId();
        if (i == 8) {
            ArtistActions.deleteArtist(musicActivity, id, artistData.getArtistName());
            return true;
        } else if (i == 10) {
            ArtistActions.sendArtist(musicActivity, id);
            return true;
        } else {
            if (i != 12) {
                if (i == 18) {
                    musicActivity.getMusicFragmentManager().openFragment(ArtistFragment.newInstance(ArtistFragment.ArtistFragmentLoadType.ARTIST_ID, Uri.withAppendedPath(MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI, String.valueOf(artistData.getId())), artistData.getArtistName(), Uri.parse(artistData.getArtistArtUri()), googleAnalyticsDataAggregator), "artist", false, true);
                    return true;
                } else if (i != 21) {
                    return false;
                }
            }
            boolean z2 = i == 21;
            if (z) {
                ArtistActions.enqueueArtist(playerController, id, z2);
            }
            return true;
        }
    }

    public static boolean onFolderContextItemSelected(MusicActivity musicActivity, int i, FolderData folderData, GoogleAnalyticsDataAggregator googleAnalyticsDataAggregator) {
        if (folderData == null || musicActivity == null) {
            return false;
        }
        PlayerController playerController = musicActivity.getPlayerController();
        boolean z = playerController != null && playerController.isServiceSet();
        Uri contentUri = MusicInfoStore.Files.getContentUri(DBUtils.EXTERNAL_MEDIA, folderData.getId());
        if (i == 7) {
            FolderActions.addFolderToDialog(musicActivity, musicActivity.getSupportFragmentManager(), contentUri, folderData.getFolderName(), false);
            return true;
        }
        if (i != 12) {
            if (i == 18) {
                musicActivity.getMusicFragmentManager().openFragment(FolderFragment.newInstance(String.valueOf(folderData.getId()), folderData.getPathDisplayName(), folderData.getFolderName(), folderData.getFolderArtUri(), googleAnalyticsDataAggregator), "folder", false, true);
                return true;
            } else if (i != 21) {
                return false;
            }
        }
        boolean z2 = i == 21;
        if (z) {
            FolderActions.enqueueFolder(playerController, contentUri, z2);
        }
        return true;
    }

    public static boolean onGenreContextItemSelected(MusicActivity musicActivity, int i, GenreData genreData, GoogleAnalyticsDataAggregator googleAnalyticsDataAggregator) {
        if (genreData == null || musicActivity == null) {
            return false;
        }
        PlayerController playerController = musicActivity.getPlayerController();
        boolean z = playerController != null && playerController.isServiceSet();
        if (i == 7) {
            GenreActions.addToDialog(musicActivity, musicActivity.getSupportFragmentManager(), genreData);
            return true;
        }
        if (i != 12) {
            if (i == 18) {
                musicActivity.getMusicFragmentManager().openFragment(GenreFragment.newInstance(genreData.getGenreId(), genreData.getGenreName(), genreData.getTrackCount(), genreData.getArtUri(), googleAnalyticsDataAggregator), "genre", false, true);
                return true;
            } else if (i != 21) {
                return false;
            }
        }
        if (z) {
            GenreActions.enqueueGenre(playerController, genreData, i == 21);
        }
        return true;
    }

    public static boolean onPlaylistContextItemSelected(MusicActivity musicActivity, int i, PlaylistData playlistData, GoogleAnalyticsDataAggregator googleAnalyticsDataAggregator) {
        Fragment newInstance;
        String str;
        if (playlistData == null || musicActivity == null) {
            return false;
        }
        PlayerController playerController = musicActivity.getPlayerController();
        boolean z = playerController != null && playerController.isServiceSet();
        long parseLong = Long.parseLong(playlistData.getId());
        if (i == 9) {
            PlaylistActions.editPlaylist(musicActivity, musicActivity.getSupportFragmentManager(), playlistData.getName(), playlistData.getTracksUri().toString(), playlistData.getModifiedDate());
            return true;
        } else if (i == 10) {
            PlaylistActions.sendPlaylist(musicActivity, parseLong);
            return true;
        } else {
            if (i != 12) {
                if (i == 13) {
                    PlaylistActions.renameLocalPlaylist(musicActivity, musicActivity.getSupportFragmentManager(), parseLong);
                    return true;
                }
                if (i == 18) {
                    SmartPlaylistUtils.SmartPlaylistType type = playlistData.getType();
                    if (type != null) {
                        newInstance = SmartPlaylistFragment.newInstance(type, googleAnalyticsDataAggregator, null, playlistData.getId());
                        str = SmartPlaylistFragment.TAG;
                    } else {
                        newInstance = PlaylistFragment.newInstance(playlistData.getPlaylistUri(), null, playlistData.getMediaStorePlaylistId(), playlistData.getName(), DBUtils.isPlaylistUserCreated(playlistData.getPlaylistPath()), googleAnalyticsDataAggregator);
                        str = "playlist";
                    }
                    musicActivity.getMusicFragmentManager().openFragment(newInstance, str, false, true);
                } else if (i != 21) {
                    if (i == 22) {
                        PlaylistActions.deleteLocalPlaylist(musicActivity, parseLong);
                        return true;
                    }
                }
                return false;
            }
            boolean z2 = i == 21;
            if (z) {
                PlaylistActions.enqueueLocalOrPermanentPlaylist(playerController, parseLong, z2);
            }
            return true;
        }
    }

    public static boolean onTrackContextItemSelected(MusicActivity musicActivity, int i, TrackData trackData, int i2, GoogleAnalyticsDataAggregator googleAnalyticsDataAggregator) {
        if (musicActivity == null || trackData == null) {
            return false;
        }
        PlayerController playerController = musicActivity.getPlayerController();
        boolean z = playerController != null && playerController.isServiceSet();
        boolean isLocal = trackData.isLocal();
        long parseLong = isLocal ? Long.parseLong(trackData.getTrackUri().getLastPathSegment()) : -1L;
        switch (i) {
            case 7:
                TrackActions.addToDialog(musicActivity, isLocal, trackData.getTrackUri().getLastPathSegment(), null);
                return true;
            case 8:
                String trackName = trackData.getTrackName();
                Uri withAppendedPath = isLocal ? Uri.withAppendedPath(MusicInfoStore.Audio.Media.EXTERNAL_CONTENT_URI, trackData.getTrackUri().getLastPathSegment()) : null;
                if (withAppendedPath != null) {
                    TrackActions.deleteTrack(musicActivity, withAppendedPath, trackName);
                }
                return true;
            case 9:
            case 11:
            case 13:
            case 18:
            case 19:
            default:
                return false;
            case 10:
                if (isLocal) {
                    Sender.sendSingleFile(musicActivity.getApplicationContext(), (int) parseLong);
                }
                return true;
            case 12:
            case 21:
                boolean z2 = i == 21;
                if (isLocal && z) {
                    TrackActions.enqueueTrack(playerController, parseLong, z2);
                }
                return true;
            case 14:
                if (z && i2 >= 0) {
                    playerController.removeTrack(i2);
                }
                return true;
            case 15:
                if (isLocal) {
                    TrackActions.addToFavourites(musicActivity, parseLong);
                }
                return true;
            case 16:
                musicActivity.getMusicFragmentManager().openFragment(ArtistFragment.newInstance(ArtistFragment.ArtistFragmentLoadType.ARTIST_ID, trackData.getArtistUri(), trackData.getArtistName(), null, googleAnalyticsDataAggregator), "artist", false, true);
                return true;
            case 17:
                musicActivity.getMusicFragmentManager().openFragment(AlbumFragment.newInstance(trackData.getAlbumUri(), trackData.getAlbumName(), trackData.getArtistName(), trackData.getAlbumArtUri(), trackData.getTrackUri(), trackData.getArtistUri(), googleAnalyticsDataAggregator), "album", false, true);
                return true;
            case 20:
                if (isLocal) {
                    TrackActions.launchEditMusicInfo(musicActivity, parseLong);
                }
                return true;
        }
    }
}
