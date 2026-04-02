package com.sonyericsson.music.delete;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.MusicUtils;
/* loaded from: classes.dex */
public class LaunchSdcardAccessDialog extends DialogFragment {
    static final int DIALOG_TYPE_DEFAULT = 1;
    static final int DIALOG_TYPE_RETRY = 2;
    private static final String SAVE_STATE_TYPE = "save_state_type";
    private static final String TAG = "launch_sdcard_access_dialog";
    private int mBodyText;
    private ConfirmationListener mListener;
    private int mPositiveButtonText;
    private OnBackInvokedCallback mPressCallback;
    private int mTitleText;
    private int mType;

    /* loaded from: classes.dex */
    public interface ConfirmationListener {
        void onLaunchingSdcardAccessCanceled();

        void onLaunchingSdcardAccessConfirmed();
    }

    public LaunchSdcardAccessDialog() {
    }

    private LaunchSdcardAccessDialog(int i, ConfirmationListener confirmationListener) {
        this.mType = i;
        this.mListener = confirmationListener;
    }

    private void createDialogMessage(int i) {
        int i2;
        if (i != 2) {
            this.mPositiveButtonText = R.string.music_dialog_button_next_txt;
            this.mTitleText = R.string.music_dialog_title_sd_permission_access_txt;
            i2 = R.string.music_dialog_body_sd_permission_access_txt;
        } else {
            this.mPositiveButtonText = R.string.retry_button_text;
            this.mTitleText = R.string.music_dialog_title_sd_permission_retry_txt;
            i2 = R.string.music_dialog_body_sd_permission_retry_txt;
        }
        this.mBodyText = i2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static LaunchSdcardAccessDialog find(FragmentActivity fragmentActivity) {
        Fragment findFragmentByTag = fragmentActivity.getSupportFragmentManager().findFragmentByTag(TAG);
        if (findFragmentByTag instanceof LaunchSdcardAccessDialog) {
            return (LaunchSdcardAccessDialog) findFragmentByTag;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStart$0() {
        this.mListener.onLaunchingSdcardAccessCanceled();
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void show(FragmentActivity fragmentActivity, int i, ConfirmationListener confirmationListener) {
        new LaunchSdcardAccessDialog(i, confirmationListener).show(fragmentActivity.getSupportFragmentManager(), TAG);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        setCancelable(false);
        if (bundle != null) {
            this.mType = bundle.getInt(SAVE_STATE_TYPE);
        }
        createDialogMessage(this.mType);
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(this.mTitleText);
        builder.setMessage(this.mBodyText);
        builder.setPositiveButton(this.mPositiveButtonText, new DialogInterface.OnClickListener() { // from class: com.sonyericsson.music.delete.LaunchSdcardAccessDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                LaunchSdcardAccessDialog.this.mListener.onLaunchingSdcardAccessConfirmed();
                dialogInterface.dismiss();
            }
        }).setNegativeButton(R.string.gui_cancel_txt, new DialogInterface.OnClickListener() { // from class: com.sonyericsson.music.delete.LaunchSdcardAccessDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                LaunchSdcardAccessDialog.this.mListener.onLaunchingSdcardAccessCanceled();
                dialogInterface.dismiss();
            }
        });
        if (!MusicUtils.SUPPORT_SDK_W_API) {
            builder.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.sonyericsson.music.delete.LaunchSdcardAccessDialog.3
                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4) {
                        LaunchSdcardAccessDialog.this.mListener.onLaunchingSdcardAccessCanceled();
                        LaunchSdcardAccessDialog.this.dismiss();
                        return false;
                    }
                    return false;
                }
            });
        }
        return builder.create();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onDestroyView();
        if (!MusicUtils.SUPPORT_SDK_W_API || this.mPressCallback == null) {
            return;
        }
        onBackInvokedDispatcher = requireActivity().getOnBackInvokedDispatcher();
        onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.mPressCallback);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt(SAVE_STATE_TYPE, this.mType);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Dialog dialog;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onStart();
        if (!MusicUtils.SUPPORT_SDK_W_API || (dialog = getDialog()) == null) {
            return;
        }
        this.mPressCallback = new OnBackInvokedCallback() { // from class: com.sonyericsson.music.delete.LaunchSdcardAccessDialog$$ExternalSyntheticLambda2
            public final void onBackInvoked() {
                LaunchSdcardAccessDialog.this.lambda$onStart$0();
            }
        };
        onBackInvokedDispatcher = dialog.getOnBackInvokedDispatcher();
        onBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, this.mPressCallback);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setListener(ConfirmationListener confirmationListener) {
        this.mListener = confirmationListener;
    }
}
