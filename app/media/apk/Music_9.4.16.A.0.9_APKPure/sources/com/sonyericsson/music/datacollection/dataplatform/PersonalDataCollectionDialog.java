package com.sonyericsson.music.datacollection.dataplatform;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.ThemeColor;
/* loaded from: classes.dex */
public class PersonalDataCollectionDialog extends DialogFragment {
    public static final String TAG = "personal_data_collection_dialog";

    public static PersonalDataCollectionDialog newInstance() {
        return new PersonalDataCollectionDialog();
    }

    private void setIconToText(Context context, TextView textView, int i) {
        Drawable wrap = DrawableCompat.wrap(ContextCompat.getDrawable(context, i));
        DrawableCompat.setTint(wrap, ThemeColor.icons(context));
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(wrap, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        FragmentActivity activity = getActivity();
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        View inflate = activity.getLayoutInflater().inflate(R.layout.personal_data_collection_dialog, (ViewGroup) null);
        setIconToText(activity, (TextView) inflate.findViewById(R.id.device_id), R.drawable.ic_legal_device_id);
        setIconToText(activity, (TextView) inflate.findViewById(R.id.metadata), R.drawable.ic_legal_metadata);
        setIconToText(activity, (TextView) inflate.findViewById(R.id.listening), R.drawable.ic_legal_listening_activities);
        setIconToText(activity, (TextView) inflate.findViewById(R.id.crash), R.drawable.ic_legal_crash_report);
        setIconToText(activity, (TextView) inflate.findViewById(R.id.location), R.drawable.ic_legal_location);
        setIconToText(activity, (TextView) inflate.findViewById(R.id.shared_device_id), R.drawable.ic_legal_device_id);
        setIconToText(activity, (TextView) inflate.findViewById(R.id.shared_crash), R.drawable.ic_legal_crash_report);
        builder.setView(inflate);
        builder.setCancelable(true);
        builder.setTitle(R.string.personal_data_collection_dialog_title);
        builder.setPositiveButton(R.string.personal_data_collection_dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.sonyericsson.music.datacollection.dataplatform.PersonalDataCollectionDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        return builder.create();
    }
}
