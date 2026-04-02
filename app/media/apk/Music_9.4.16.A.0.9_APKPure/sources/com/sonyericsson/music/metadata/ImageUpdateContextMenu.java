package com.sonyericsson.music.metadata;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.sonyericsson.music.R;
import com.sonyericsson.music.metadata.EditMusicInfoBaseFragment;
import com.sonyericsson.music.metadata.EditMusicInfoUtils;
import com.sonymobile.music.common.FragmentUtil;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class ImageUpdateContextMenu extends DialogFragment {
    private static final String ART_ACTIONS = "key_art_actions";
    private static final String IMAGE_TYPE = "key_image_type";
    private static final String TAG = "image_update_context_menu";
    private ContextListAdapter mContextAdapter;

    /* loaded from: classes.dex */
    private static class ContextListAdapter extends ArrayAdapter<EditMusicInfoBaseFragment.ArtAction> {
        ContextListAdapter(Context context, int i, int i2, ArrayList<EditMusicInfoBaseFragment.ArtAction> arrayList) {
            super(context, i, i2, arrayList);
        }

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            return false;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = super.getView(i, view, viewGroup);
            ((TextView) view2.findViewById(R.id.text)).setText(getContext().getResources().getString(((EditMusicInfoBaseFragment.ArtAction) getItem(i)).mStringId));
            return view2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface OnActionSelected {
        void onActionSelected(EditMusicInfoBaseFragment.ArtAction artAction, EditMusicInfoUtils.ImageType imageType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OnActionSelected getListener() {
        try {
            return (OnActionSelected) getTargetFragment();
        } catch (ClassCastException unused) {
            return null;
        }
    }

    private static ImageUpdateContextMenu newInstance(ArrayList<EditMusicInfoBaseFragment.ArtAction> arrayList, EditMusicInfoUtils.ImageType imageType) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(ART_ACTIONS, arrayList);
        bundle.putSerializable(IMAGE_TYPE, imageType);
        ImageUpdateContextMenu imageUpdateContextMenu = new ImageUpdateContextMenu();
        imageUpdateContextMenu.setArguments(bundle);
        return imageUpdateContextMenu;
    }

    public static void show(FragmentManager fragmentManager, Fragment fragment, ArrayList<EditMusicInfoBaseFragment.ArtAction> arrayList, EditMusicInfoUtils.ImageType imageType) {
        if (FragmentUtil.isFragmentTransactionAllowed(fragmentManager)) {
            ImageUpdateContextMenu newInstance = newInstance(arrayList, imageType);
            newInstance.setTargetFragment(fragment, 0);
            newInstance.show(fragmentManager, TAG);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final EditMusicInfoUtils.ImageType imageType = (EditMusicInfoUtils.ImageType) getArguments().getSerializable(IMAGE_TYPE);
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        ContextListAdapter contextListAdapter = new ContextListAdapter(getActivity(), R.layout.edit_music_info_drop_down_listitem, R.id.text, (ArrayList) getArguments().getSerializable(ART_ACTIONS));
        this.mContextAdapter = contextListAdapter;
        builder.setAdapter(contextListAdapter, new DialogInterface.OnClickListener() { // from class: com.sonyericsson.music.metadata.ImageUpdateContextMenu.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                FragmentActivity activity = ImageUpdateContextMenu.this.getActivity();
                if (activity == null || activity.isFinishing()) {
                    dialogInterface.dismiss();
                    return;
                }
                OnActionSelected listener = ImageUpdateContextMenu.this.getListener();
                if (listener != null) {
                    listener.onActionSelected((EditMusicInfoBaseFragment.ArtAction) ImageUpdateContextMenu.this.mContextAdapter.getItem(i), imageType);
                }
                dialogInterface.dismiss();
            }
        });
        return builder.create();
    }
}
