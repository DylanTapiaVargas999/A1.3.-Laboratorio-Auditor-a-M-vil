package com.sonyericsson.music.common;

import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.ArraySet;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.sonyericsson.music.MusicActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.SmartPlaylistUtils;
import com.sonyericsson.music.delete.DeletePlaylistActivity;
import com.sonyericsson.music.dialogs.PlaylistNameDialog;
import com.sonyericsson.music.dialogs.RenamePlaylistDialog;
import com.sonyericsson.music.library.PlaylistOperationFragment;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonyericsson.music.player.PlayerController;
/* loaded from: classes.dex */
public class PlaylistActions {
    private PlaylistActions() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void deleteLocalPlaylist(MusicActivity musicActivity, long j) {
        if (PermissionUtils.isStoragePermissionGranted(musicActivity)) {
            int i = (int) j;
            musicActivity.startActivity(DeletePlaylistActivity.createDeletePlaylistIntent(musicActivity, DBUtils.getPlaylistName(musicActivity.getContentResolver(), i), MusicInfoStore.Playlists.getContentUri(i)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void editPlaylist(MusicActivity musicActivity, FragmentManager fragmentManager, String str, String str2, long j) {
        if (musicActivity.isFragmentTransactionAllowed() && PermissionUtils.isStoragePermissionGranted(musicActivity)) {
            FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            if (str2 != null) {
                str2 = str2 + "?date_updated=" + String.valueOf(j);
            }
            PlaylistOperationFragment newInstance = PlaylistOperationFragment.newInstance(1, str, str2);
            String tag = PlaylistOperationFragment.getTag(1);
            beginTransaction.addToBackStack(tag);
            int i = R.anim.fragment_open;
            int i2 = R.anim.fadeout;
            beginTransaction.setCustomAnimations(i, i2, R.anim.fragment_open_back, i2);
            musicActivity.getMusicFragmentManager().placeContent(beginTransaction, newInstance, tag);
            beginTransaction.commit();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void enqueueLocalOrPermanentPlaylist(PlayerController playerController, long j, boolean z) {
        enqueueLocalPlaylist(playerController, j, z);
    }

    public static void enqueueLocalPlaylist(PlayerController playerController, long j, boolean z) {
        Uri uri;
        SmartPlaylistUtils.SmartPlaylistType smartPlaylistType;
        if (playerController == null || !playerController.isServiceSet()) {
            return;
        }
        if (j > -1) {
            uri = MusicInfoStore.Playlists.Members.getContentUri((int) j);
        } else {
            int i = (int) (~j);
            if (i >= -1) {
                if (i == 4) {
                    smartPlaylistType = SmartPlaylistUtils.SmartPlaylistType.FAVOURITES;
                } else if (i == 5) {
                    smartPlaylistType = SmartPlaylistUtils.SmartPlaylistType.RECENTLY_PLAYED;
                } else if (i == 6) {
                    smartPlaylistType = SmartPlaylistUtils.SmartPlaylistType.NEWLY_ADDED;
                } else if (i == 7) {
                    smartPlaylistType = SmartPlaylistUtils.SmartPlaylistType.MOST_PLAYED;
                }
                uri = smartPlaylistType.getContainerUri();
            }
            uri = null;
        }
        if (uri != null) {
            playerController.enqueue(uri, 3, z);
        }
    }

    public static void launchCreatePlaylistDialog(MusicActivity musicActivity) {
        if (PermissionUtils.isStoragePermissionGranted(musicActivity)) {
            ((PlaylistNameDialog) PlaylistNameDialog.newUnknownInstance(null)).show(musicActivity.getSupportFragmentManager(), PlaylistNameDialog.TAG_INPUT_DIALOG);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void renameLocalPlaylist(MusicActivity musicActivity, FragmentManager fragmentManager, long j) {
        if (musicActivity.isFragmentTransactionAllowed() && PermissionUtils.isStoragePermissionGranted(musicActivity)) {
            ContentResolver contentResolver = musicActivity.getContentResolver();
            RenamePlaylistDialog.newInstance(DBUtils.getPlaylistName(contentResolver, (int) j), Uri.withAppendedPath(MusicInfoStore.Playlists.getContentUri(), String.valueOf(j)), j).show(fragmentManager, RenamePlaylistDialog.TAG_INPUT_DIALOG);
        }
    }

    public static boolean requestWritePermission(Fragment fragment, int i, long j) {
        PendingIntent createWriteRequest;
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && MusicUtils.SUPPORT_SDK_R_API) {
            try {
                ContentResolver contentResolver = activity.getContentResolver();
                Uri build = MediaStore.Audio.Playlists.getContentUri("external_primary").buildUpon().appendEncodedPath(String.valueOf(DBUtils.getPlaylistMediaStoreId(contentResolver, j))).build();
                ArraySet arraySet = new ArraySet();
                arraySet.add(build);
                createWriteRequest = MediaStore.createWriteRequest(contentResolver, arraySet);
                fragment.startIntentSenderForResult(createWriteRequest.getIntentSender(), i, null, 0, 0, 0, null);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void sendPlaylist(final MusicActivity musicActivity, final long j) {
        if (PermissionUtils.isReadStoragePermissionGranted(musicActivity)) {
            final Context applicationContext = musicActivity.getApplicationContext();
            musicActivity.doAsync(new Runnable() { // from class: com.sonyericsson.music.common.PlaylistActions.1
                @Override // java.lang.Runnable
                public void run() {
                    Context context = applicationContext;
                    if (context == null || j <= -1) {
                        return;
                    }
                    Cursor cursor = null;
                    try {
                        cursor = DBUtils.getMyPlaylistTracksCursor(context.getContentResolver(), DBUtils.getMyPlaylistProjection(false), (int) j);
                        if (cursor != null) {
                            Sender.sendFromCursor(musicActivity.getApplicationContext(), cursor, "audio_id");
                        }
                    } finally {
                        if (cursor != null) {
                            cursor.close();
                        }
                    }
                }
            });
        }
    }
}
