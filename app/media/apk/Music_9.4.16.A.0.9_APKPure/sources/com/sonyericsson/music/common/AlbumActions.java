package com.sonyericsson.music.common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import androidx.fragment.app.FragmentManager;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.delete.DeleteActivity;
import com.sonyericsson.music.dialogs.AddToDialog;
import com.sonyericsson.music.metadata.EditMusicInfoActivity;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.player.PlayerController;
/* loaded from: classes.dex */
public class AlbumActions {

    /* loaded from: classes.dex */
    public static class CreatePlaylistFromAlbumData {
        String mAlbum;
        String mArtist;
        String mId;

        public CreatePlaylistFromAlbumData(String str, String str2, String str3) {
            this.mId = str;
            this.mAlbum = str3;
            this.mArtist = str2;
        }
    }

    private AlbumActions() {
    }

    public static void addToDialog(MusicActivity musicActivity, FragmentManager fragmentManager, CreatePlaylistFromAlbumData createPlaylistFromAlbumData) {
        StringBuilder sb;
        String str;
        if (musicActivity.isFragmentTransactionAllowed() && createPlaylistFromAlbumData.mId != null && PermissionUtils.isStoragePermissionGranted(musicActivity)) {
            Uri withAppendedPath = Uri.withAppendedPath(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, createPlaylistFromAlbumData.mId);
            if (UIUtils.isRTL(musicActivity.getApplicationContext())) {
                sb = new StringBuilder();
                sb.append(createPlaylistFromAlbumData.mAlbum);
                sb.append(" - ");
                str = createPlaylistFromAlbumData.mArtist;
            } else {
                sb = new StringBuilder();
                sb.append(createPlaylistFromAlbumData.mArtist);
                sb.append(" - ");
                str = createPlaylistFromAlbumData.mAlbum;
            }
            sb.append(str);
            String sb2 = sb.toString();
            if (withAppendedPath != null) {
                AddToDialog.newInstance(withAppendedPath, sb2).show(fragmentManager, AddToDialog.TAG);
            }
        }
    }

    public static void deleteAlbum(MusicActivity musicActivity, Uri uri, String str) {
        if (uri == null || !PermissionUtils.isStoragePermissionGranted(musicActivity)) {
            return;
        }
        musicActivity.startActivity(DeleteActivity.createDeleteAlbumIntent(musicActivity, str, uri));
    }

    public static void enqueueLocalAlbum(PlayerController playerController, long j, boolean z) {
        if (playerController == null || !playerController.getPlayerState().isInPlayQueueMode()) {
            return;
        }
        playerController.enqueue(Uri.withAppendedPath(MusicInfoStore.Audio.Albums.EXTERNAL_CONTENT_URI, String.valueOf(j)), 1, z);
    }

    public static void launchEditMusicInfo(Activity activity, long j) {
        Intent intent = new Intent();
        intent.setClass(activity, EditMusicInfoActivity.class);
        intent.putExtra("album_id", j);
        activity.startActivity(intent);
    }

    public static void sendLocalAlbum(MusicActivity musicActivity, final long j) {
        if (musicActivity == null || musicActivity.isFinishing() || j <= -1 || !PermissionUtils.isReadStoragePermissionGranted(musicActivity)) {
            return;
        }
        final Context applicationContext = musicActivity.getApplicationContext();
        musicActivity.doAsync(new Runnable() { // from class: com.sonyericsson.music.common.AlbumActions.1
            @Override // java.lang.Runnable
            public void run() {
                Cursor albumTracksCursor = DBUtils.getAlbumTracksCursor(applicationContext.getContentResolver(), j);
                if (albumTracksCursor != null) {
                    try {
                        Sender.sendFromCursor(applicationContext, albumTracksCursor, "_id");
                    } finally {
                        albumTracksCursor.close();
                    }
                }
            }
        });
    }
}
