package com.sonyericsson.music.picker;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import com.sonyericsson.music.R;
/* loaded from: classes.dex */
public final class SoundPickerAdapter extends SimpleCursorAdapter {

    /* loaded from: classes.dex */
    static class ViewHolder {
        TextView text1;
        TextView text2;

        ViewHolder() {
        }
    }

    public SoundPickerAdapter(Context context) {
        super(context, R.layout.listitem_two_textlines, null, new String[]{"title", "artist"}, new int[]{R.id.text1, R.id.text2}, 0);
    }

    @Override // android.widget.SimpleCursorAdapter, android.widget.CursorAdapter
    public void bindView(View view, Context context, Cursor cursor) {
        ((ViewHolder) view.getTag()).text1.setText(cursor.getString(cursor.getColumnIndex("title")));
        ((ViewHolder) view.getTag()).text2.setText(cursor.getString(cursor.getColumnIndex("artist")));
    }

    @Override // android.widget.ResourceCursorAdapter, android.widget.CursorAdapter
    public View newView(Context context, Cursor cursor, ViewGroup viewGroup) {
        View inflate = View.inflate(context, R.layout.listitem_two_textlines, null);
        ViewHolder viewHolder = new ViewHolder();
        viewHolder.text1 = (TextView) inflate.findViewById(R.id.text1);
        viewHolder.text2 = (TextView) inflate.findViewById(R.id.text2);
        inflate.setTag(viewHolder);
        return inflate;
    }
}
