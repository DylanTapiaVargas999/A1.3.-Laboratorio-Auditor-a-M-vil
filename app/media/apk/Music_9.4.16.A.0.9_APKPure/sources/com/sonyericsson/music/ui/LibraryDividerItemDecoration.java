package com.sonyericsson.music.ui;

import android.content.Context;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import com.sonyericsson.music.R;
/* loaded from: classes.dex */
public class LibraryDividerItemDecoration extends DividerItemDecoration {
    public LibraryDividerItemDecoration(Context context, int i) {
        super(context, i);
        setDrawable(ContextCompat.getDrawable(context, R.drawable.listitem_divider_spacing));
    }
}
