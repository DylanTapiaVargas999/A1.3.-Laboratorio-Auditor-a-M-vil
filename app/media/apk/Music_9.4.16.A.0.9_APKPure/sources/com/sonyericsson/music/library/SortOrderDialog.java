package com.sonyericsson.music.library;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.DBUtils;
import com.sonymobile.music.common.FragmentUtil;
/* loaded from: classes.dex */
public class SortOrderDialog extends DialogFragment {
    private static final String INDEX = "key_index";
    private static final String TAG = "sort_order_dlg";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface OnSortOrderSelected {
        void onSortOrderSelected(int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OnSortOrderSelected getListener() {
        try {
            return (OnSortOrderSelected) getTargetFragment();
        } catch (ClassCastException unused) {
            return null;
        }
    }

    private static SortOrderDialog newInstance(int i) {
        SortOrderDialog sortOrderDialog = new SortOrderDialog();
        DBUtils.PlaylistSortOrder[] values = DBUtils.PlaylistSortOrder.values();
        if (values == null || values.length == 0 || i < values[0].getIndex() || i > values[values.length - 1].getIndex()) {
            throw new IllegalArgumentException();
        }
        Bundle bundle = new Bundle();
        bundle.putInt(INDEX, i);
        sortOrderDialog.setArguments(bundle);
        return sortOrderDialog;
    }

    public static void show(FragmentManager fragmentManager, Fragment fragment, int i) {
        if (FragmentUtil.isFragmentTransactionAllowed(fragmentManager)) {
            SortOrderDialog newInstance = newInstance(i);
            newInstance.setTargetFragment(fragment, 0);
            newInstance.show(fragmentManager, TAG);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        CharSequence[] charSequenceArr = new CharSequence[2];
        DBUtils.PlaylistSortOrder playlistSortOrder = DBUtils.PlaylistSortOrder.ALPHABETICAL;
        charSequenceArr[playlistSortOrder.getIndex()] = getContext().getString(playlistSortOrder.getTextResId());
        DBUtils.PlaylistSortOrder playlistSortOrder2 = DBUtils.PlaylistSortOrder.RECENT;
        charSequenceArr[playlistSortOrder2.getIndex()] = getContext().getString(playlistSortOrder2.getTextResId());
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(R.string.sort_order_dialog_title);
        builder.setSingleChoiceItems(charSequenceArr, getArguments().getInt(INDEX), new DialogInterface.OnClickListener() { // from class: com.sonyericsson.music.library.SortOrderDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
                OnSortOrderSelected listener = SortOrderDialog.this.getListener();
                if (listener != null) {
                    listener.onSortOrderSelected(i);
                }
            }
        });
        return builder.create();
    }
}
