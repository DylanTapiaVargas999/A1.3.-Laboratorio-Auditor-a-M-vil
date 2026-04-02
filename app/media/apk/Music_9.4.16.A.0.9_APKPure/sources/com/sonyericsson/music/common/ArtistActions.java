package com.sonyericsson.music.common;

import android.content.ContentUris;
import android.net.Uri;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.delete.DeleteActivity;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.player.PlayerController;
/* loaded from: classes.dex */
public class ArtistActions {
    private ArtistActions() {
    }

    public static void deleteArtist(MusicActivity musicActivity, long j, String str) {
        if (j == -1 || !PermissionUtils.isStoragePermissionGranted(musicActivity)) {
            return;
        }
        musicActivity.startActivity(DeleteActivity.createDeleteArtistIntent(musicActivity, str, ContentUris.withAppendedId(MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI, j)));
    }

    public static void enqueueArtist(PlayerController playerController, long j, boolean z) {
        if (playerController == null || !playerController.isServiceSet()) {
            return;
        }
        playerController.enqueue(Uri.withAppendedPath(MusicInfoStore.Audio.Artists.EXTERNAL_CONTENT_URI, String.valueOf(j)), 2, z);
    }

    public static void sendArtist(MusicActivity musicActivity, long j) {
        Sender.sendArtistTracks(musicActivity, j);
    }
}
