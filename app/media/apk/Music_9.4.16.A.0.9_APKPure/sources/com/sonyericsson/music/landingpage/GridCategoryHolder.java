package com.sonyericsson.music.landingpage;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.sonyericsson.music.R;
/* loaded from: classes.dex */
class GridCategoryHolder extends CategoryWithTitleViewHolder {
    private final RecyclerView mGridItems;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"NewApi"})
    public GridCategoryHolder(View view) {
        super(view);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.grid_items);
        this.mGridItems = recyclerView;
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setFocusableInTouchMode(false);
    }

    public RecyclerView getGridItemsView() {
        return this.mGridItems;
    }
}
