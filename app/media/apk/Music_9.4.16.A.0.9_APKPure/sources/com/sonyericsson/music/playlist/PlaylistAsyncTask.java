package com.sonyericsson.music.playlist;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.AsyncTask;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.MusicToast;
import com.sonyericsson.music.common.MusicUtils;
import com.sonyericsson.music.common.PermissionUtils;
import com.sonyericsson.music.common.RefreshPlaylistArtWorker;
import com.sonyericsson.music.landingpage.LandingPageFragment;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.playlist.PlaylistOperation;
import java.lang.ref.WeakReference;
import java.util.List;
/* loaded from: classes.dex */
public class PlaylistAsyncTask extends AsyncTask<Object, Void, Object> {
    private WeakReference<Activity> mActivity;
    private Context mAppContext;
    private boolean mOperationSuccessful;
    private PlaylistOperation mPlaylistOperation;
    private OnPlaylistTaskCompleted mPlaylistTaskListener;
    private Object mTaskResult;

    /* loaded from: classes.dex */
    public interface OnPlaylistTaskCompleted {
        void onTaskCompleted(Object obj);
    }

    public PlaylistAsyncTask(Activity activity) {
        this(activity, null);
    }

    public PlaylistAsyncTask(Activity activity, OnPlaylistTaskCompleted onPlaylistTaskCompleted) {
        this.mPlaylistOperation = null;
        this.mAppContext = null;
        this.mActivity = null;
        this.mOperationSuccessful = false;
        if (activity == null) {
            throw new IllegalArgumentException("Activity context is not allowed to be null.");
        }
        this.mPlaylistTaskListener = onPlaylistTaskCompleted;
        this.mAppContext = activity.getApplicationContext();
        this.mActivity = new WeakReference<>(activity);
        this.mPlaylistOperation = new PlaylistOperation(activity);
    }

    private void addAlbumToPlaylistInBackground(PlaylistAsyncDataAddAlbum playlistAsyncDataAddAlbum) {
        long albumId = playlistAsyncDataAddAlbum.getAlbumId();
        if (albumId > -1) {
            boolean addAlbumToPlaylist = this.mPlaylistOperation.addAlbumToPlaylist(playlistAsyncDataAddAlbum.getPlaylistId(), albumId);
            this.mOperationSuccessful = addAlbumToPlaylist;
            if (addAlbumToPlaylist) {
                int playlistId = playlistAsyncDataAddAlbum.getPlaylistId();
                ContentResolver contentResolver = this.mAppContext.getContentResolver();
                playlistAsyncDataAddAlbum.setPlaylistName(DBUtils.getPlaylistName(contentResolver, playlistId));
                playlistAsyncDataAddAlbum.setAlbumName(DBUtils.getAlbumName(contentResolver, albumId));
            }
        }
    }

    private void addFolderToPlaylistInBackground(PlaylistAsyncDataAddFolder playlistAsyncDataAddFolder) {
        long folderId = playlistAsyncDataAddFolder.getFolderId();
        int playlistId = playlistAsyncDataAddFolder.getPlaylistId();
        if (playlistId > -1) {
            if (MusicUtils.SUPPORT_SDK_R_API || folderId > -1) {
                boolean addFolderToPlaylist = this.mPlaylistOperation.addFolderToPlaylist(playlistId, folderId);
                this.mOperationSuccessful = addFolderToPlaylist;
                if (addFolderToPlaylist) {
                    playlistAsyncDataAddFolder.setPlaylistName(DBUtils.getPlaylistName(this.mAppContext.getContentResolver(), playlistId));
                }
            }
        }
    }

    private void addGenreToPlaylistInBackground(PlaylistAsyncDataAddGenre playlistAsyncDataAddGenre) {
        long genreId = playlistAsyncDataAddGenre.getGenreId();
        int playlistId = playlistAsyncDataAddGenre.getPlaylistId();
        if (playlistId <= -1 || genreId <= -1) {
            return;
        }
        boolean addGenreToPlaylist = this.mPlaylistOperation.addGenreToPlaylist(playlistId, genreId);
        this.mOperationSuccessful = addGenreToPlaylist;
        if (addGenreToPlaylist) {
            playlistAsyncDataAddGenre.setPlaylistName(DBUtils.getPlaylistName(this.mAppContext.getContentResolver(), playlistId));
        }
    }

    private void addTracksToPlaylistInBackground(PlaylistAsyncDataAddTracks playlistAsyncDataAddTracks) {
        int playlistId;
        List<Long> itemsToAdd = playlistAsyncDataAddTracks.getItemsToAdd();
        ContentResolver contentResolver = this.mAppContext.getContentResolver();
        if (itemsToAdd == null || itemsToAdd.size() <= 0) {
            return;
        }
        if (itemsToAdd.size() == 1) {
            playlistId = playlistAsyncDataAddTracks.getPlaylistId();
            int longValue = (int) playlistAsyncDataAddTracks.getItemsToAdd().get(0).longValue();
            boolean addTrackToPlaylist = this.mPlaylistOperation.addTrackToPlaylist(playlistId, longValue);
            this.mOperationSuccessful = addTrackToPlaylist;
            if (addTrackToPlaylist) {
                playlistAsyncDataAddTracks.setTrackName(DBUtils.getTrackName(contentResolver, longValue));
            }
        } else {
            playlistId = playlistAsyncDataAddTracks.getPlaylistId();
            this.mOperationSuccessful = this.mPlaylistOperation.addTracksToPlaylist(playlistId, playlistAsyncDataAddTracks.getItemsToAdd());
        }
        playlistAsyncDataAddTracks.setPlaylistName(DBUtils.getPlaylistName(contentResolver, playlistId));
    }

    private void createPlaylist(PlaylistAsyncDataCreatePlaylist playlistAsyncDataCreatePlaylist) {
        String origPlaylistName = playlistAsyncDataCreatePlaylist.getOrigPlaylistName();
        List<Long> itemsToAdd = playlistAsyncDataCreatePlaylist.getItemsToAdd();
        String uniquePlaylistName = this.mPlaylistOperation.getUniquePlaylistName(origPlaylistName);
        playlistAsyncDataCreatePlaylist.setResultPlaylistName(uniquePlaylistName);
        if (uniquePlaylistName != null) {
            long longValue = ((Long) this.mPlaylistOperation.createPlaylistWithUniqueNameWithResult(uniquePlaylistName, itemsToAdd).first).longValue();
            playlistAsyncDataCreatePlaylist.setResultPlaylistId(longValue);
            if (longValue != -1) {
                this.mOperationSuccessful = true;
            }
        }
    }

    private void moveTrack(PlaylistAsyncDataMoveTrack playlistAsyncDataMoveTrack) {
        this.mPlaylistOperation.moveTrackInPlaylist(playlistAsyncDataMoveTrack.getPlaylistId(), playlistAsyncDataMoveTrack.getFromIndex(), playlistAsyncDataMoveTrack.getToIndex());
    }

    private void postAddAlbumToPlaylist(Context context, PlaylistAsyncDataAddAlbum playlistAsyncDataAddAlbum) {
        if (this.mOperationSuccessful) {
            PlaylistOperation.showAddedToast(context, playlistAsyncDataAddAlbum.getPlaylistName(), PlaylistOperation.ObjectType.ALBUM);
        }
    }

    private void postAddFolderToPlaylist(Context context, PlaylistAsyncDataAddFolder playlistAsyncDataAddFolder) {
        if (this.mOperationSuccessful) {
            PlaylistOperation.showAddedToast(context, playlistAsyncDataAddFolder.getPlaylistName(), PlaylistOperation.ObjectType.FOLDER);
        }
    }

    private void postAddGenreToPlaylist(Context context, PlaylistAsyncDataAddGenre playlistAsyncDataAddGenre) {
        if (this.mOperationSuccessful) {
            PlaylistOperation.showAddedToast(context, playlistAsyncDataAddGenre.getPlaylistName(), PlaylistOperation.ObjectType.GENRE);
        }
    }

    private void postAddTracksToPlaylist(Context context, PlaylistAsyncDataAddTracks playlistAsyncDataAddTracks) {
        List<Long> itemsToAdd = playlistAsyncDataAddTracks.getItemsToAdd();
        if (this.mOperationSuccessful && itemsToAdd != null && itemsToAdd.size() == 1) {
            String playlistName = playlistAsyncDataAddTracks.getPlaylistName();
            if (playlistAsyncDataAddTracks.showAddedToast()) {
                PlaylistOperation.showAddedToast(context, playlistName, PlaylistOperation.ObjectType.TRACK);
            }
        }
    }

    private void postCreatePlaylist(Context context, PlaylistAsyncDataCreatePlaylist playlistAsyncDataCreatePlaylist) {
        String string;
        if (this.mOperationSuccessful) {
            String resultPlaylistName = playlistAsyncDataCreatePlaylist.getResultPlaylistName();
            String additionalMessage = playlistAsyncDataCreatePlaylist.getAdditionalMessage();
            if (resultPlaylistName == null || resultPlaylistName.equalsIgnoreCase(playlistAsyncDataCreatePlaylist.getOrigPlaylistName())) {
                string = context.getResources().getString(additionalMessage != null ? R.string.music_playlist_created_additional_message : R.string.music_playlist_created);
            } else {
                Resources resources = context.getResources();
                string = additionalMessage != null ? resources.getString(R.string.music_playlist_created_as_additional_message, resultPlaylistName) : resources.getString(R.string.music_playlist_created_as, resultPlaylistName);
            }
            MusicToast.show(context, string, additionalMessage == null ? 0 : 1);
        }
    }

    private void removeTracksFromPlaylist(PlaylistAsyncDataRemoveFromPlaylist playlistAsyncDataRemoveFromPlaylist) {
        this.mPlaylistOperation.removeFromPlaylist(playlistAsyncDataRemoveFromPlaylist.getPlaylistId(), playlistAsyncDataRemoveFromPlaylist.getItemsToRemove());
    }

    private void renamePlaylist(PlaylistAsyncDataRenamePlaylist playlistAsyncDataRenamePlaylist) {
        if (DBUtils.isMusicInfoStoreUri(Uri.parse(playlistAsyncDataRenamePlaylist.getPlaylistUri()))) {
            this.mPlaylistOperation.renameLocalPlaylist(MusicInfoStore.Playlists.getPlaylistIdParam(Uri.parse(playlistAsyncDataRenamePlaylist.getPlaylistUri())), playlistAsyncDataRenamePlaylist.getName());
        }
    }

    @Override // android.os.AsyncTask
    protected Object doInBackground(Object... objArr) {
        if (!PermissionUtils.isStoragePermissionGranted(this.mAppContext) || objArr == null || objArr.length <= 0) {
            return null;
        }
        Object obj = objArr[0];
        if (obj instanceof PlaylistAsyncDataAddAlbum) {
            addAlbumToPlaylistInBackground((PlaylistAsyncDataAddAlbum) obj);
        } else if (obj instanceof PlaylistAsyncDataAddTracks) {
            addTracksToPlaylistInBackground((PlaylistAsyncDataAddTracks) obj);
        } else if (obj instanceof PlaylistAsyncDataRemoveFromPlaylist) {
            removeTracksFromPlaylist((PlaylistAsyncDataRemoveFromPlaylist) obj);
        } else if (obj instanceof PlaylistAsyncDataCreatePlaylist) {
            boolean z = MusicUtils.SUPPORT_SDK_R_API;
            boolean ifNotExistPlaylist = z ? DBUtils.ifNotExistPlaylist(this.mAppContext) : true;
            createPlaylist((PlaylistAsyncDataCreatePlaylist) objArr[0]);
            if (ifNotExistPlaylist && z) {
                RefreshPlaylistArtWorker.updatePlaylistArt(this.mAppContext, (int) ((PlaylistAsyncDataCreatePlaylist) objArr[0]).getResultPlaylistId());
            }
        } else if (obj instanceof PlaylistAsyncDataRenamePlaylist) {
            renamePlaylist((PlaylistAsyncDataRenamePlaylist) obj);
        } else if (obj instanceof PlaylistAsyncDataMoveTrack) {
            moveTrack((PlaylistAsyncDataMoveTrack) obj);
        } else if (obj instanceof PlaylistAsyncDataAddFolder) {
            addFolderToPlaylistInBackground((PlaylistAsyncDataAddFolder) obj);
        } else if (obj instanceof PlaylistAsyncDataAddGenre) {
            addGenreToPlaylistInBackground((PlaylistAsyncDataAddGenre) obj);
        }
        return objArr[0];
    }

    @Override // android.os.AsyncTask
    protected void onPostExecute(Object obj) {
        this.mTaskResult = obj;
        processResult();
    }

    public void processResult() {
        MusicActivity musicActivity;
        int resultPlaylistId;
        Object obj = this.mTaskResult;
        Activity activity = this.mActivity.get();
        if (this.mPlaylistOperation != null && activity != null && !activity.isFinishing() && obj != null) {
            boolean z = true;
            if (obj instanceof PlaylistAsyncDataAddAlbum) {
                PlaylistAsyncDataAddAlbum playlistAsyncDataAddAlbum = (PlaylistAsyncDataAddAlbum) obj;
                postAddAlbumToPlaylist(activity, playlistAsyncDataAddAlbum);
                if (MusicUtils.SUPPORT_SDK_R_API && (activity instanceof MusicActivity)) {
                    musicActivity = (MusicActivity) activity;
                    if (musicActivity.getMusicFragmentManager().getTopFragmentTag().equals(LandingPageFragment.TAG)) {
                        resultPlaylistId = playlistAsyncDataAddAlbum.getPlaylistId();
                        musicActivity.updatePlaylistArt(resultPlaylistId, z);
                    }
                }
            } else if (obj instanceof PlaylistAsyncDataAddTracks) {
                PlaylistAsyncDataAddTracks playlistAsyncDataAddTracks = (PlaylistAsyncDataAddTracks) obj;
                postAddTracksToPlaylist(activity, playlistAsyncDataAddTracks);
                if (MusicUtils.SUPPORT_SDK_R_API && (activity instanceof MusicActivity)) {
                    musicActivity = (MusicActivity) activity;
                    if (musicActivity.getMusicFragmentManager().getTopFragmentTag().equals(LandingPageFragment.TAG)) {
                        resultPlaylistId = playlistAsyncDataAddTracks.getPlaylistId();
                        musicActivity.updatePlaylistArt(resultPlaylistId, z);
                    }
                }
            } else if (obj instanceof PlaylistAsyncDataCreatePlaylist) {
                PlaylistAsyncDataCreatePlaylist playlistAsyncDataCreatePlaylist = (PlaylistAsyncDataCreatePlaylist) obj;
                postCreatePlaylist(activity, playlistAsyncDataCreatePlaylist);
                if (MusicUtils.SUPPORT_SDK_R_API && (activity instanceof MusicActivity)) {
                    musicActivity = (MusicActivity) activity;
                    if (musicActivity.getMusicFragmentManager().getTopFragmentTag().equals(LandingPageFragment.TAG)) {
                        resultPlaylistId = (int) playlistAsyncDataCreatePlaylist.getResultPlaylistId();
                        z = false;
                        musicActivity.updatePlaylistArt(resultPlaylistId, z);
                    }
                }
            } else if (obj instanceof PlaylistAsyncDataAddFolder) {
                postAddFolderToPlaylist(activity, (PlaylistAsyncDataAddFolder) obj);
            } else if (obj instanceof PlaylistAsyncDataAddGenre) {
                postAddGenreToPlaylist(activity, (PlaylistAsyncDataAddGenre) obj);
            }
        }
        OnPlaylistTaskCompleted onPlaylistTaskCompleted = this.mPlaylistTaskListener;
        if (onPlaylistTaskCompleted != null) {
            onPlaylistTaskCompleted.onTaskCompleted(obj);
        }
    }
}
