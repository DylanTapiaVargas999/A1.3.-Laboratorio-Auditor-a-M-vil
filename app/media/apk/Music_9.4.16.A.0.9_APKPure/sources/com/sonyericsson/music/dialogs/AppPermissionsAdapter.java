package com.sonyericsson.music.dialogs;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckedTextView;
import com.sonyericsson.music.R;
import com.sonyericsson.music.settings.AppPermission;
/* loaded from: classes.dex */
class AppPermissionsAdapter extends ArrayAdapter<AppPermission> {
    public AppPermissionsAdapter(Context context, AppPermission[] appPermissionArr) {
        super(context, R.layout.china_type_approval_permission_view, R.id.permission_text, appPermissionArr);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        CheckedTextView checkedTextView = (CheckedTextView) super.getView(i, view, viewGroup);
        checkedTextView.setChecked(((AppPermission) getItem(i)).isEnabled());
        return checkedTextView;
    }
}
