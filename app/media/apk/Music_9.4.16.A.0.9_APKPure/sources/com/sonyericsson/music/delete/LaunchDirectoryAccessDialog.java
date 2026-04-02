package com.sonyericsson.music.delete;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.sonyericsson.music.R;
/* loaded from: classes.dex */
public class LaunchDirectoryAccessDialog extends DialogFragment {
    private static final String TAG = "launch_directory_access_dialog";

    /* JADX INFO: Access modifiers changed from: private */
    public void launchDirectoryAccess() {
        startActivity(new Intent("android.settings.STORAGE_VOLUME_ACCESS_SETTINGS"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void show(FragmentActivity fragmentActivity) {
        new LaunchDirectoryAccessDialog().show(fragmentActivity.getSupportFragmentManager(), TAG);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage(getString(R.string.music_permission_delete_from_sdcard, getString(R.string.music_app_name_txt)));
        builder.setPositiveButton(R.string.gui_go_there_txt, new DialogInterface.OnClickListener() { // from class: com.sonyericsson.music.delete.LaunchDirectoryAccessDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                LaunchDirectoryAccessDialog.this.launchDirectoryAccess();
                dialogInterface.dismiss();
            }
        }).setNegativeButton(R.string.gui_cancel_txt, new DialogInterface.OnClickListener() { // from class: com.sonyericsson.music.delete.LaunchDirectoryAccessDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        return builder.create();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
