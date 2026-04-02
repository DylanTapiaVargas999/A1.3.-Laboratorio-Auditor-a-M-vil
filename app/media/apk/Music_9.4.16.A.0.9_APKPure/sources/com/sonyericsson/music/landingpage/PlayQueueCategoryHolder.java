package com.sonyericsson.music.landingpage;

import android.annotation.SuppressLint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.sonyericsson.music.R;
/* loaded from: classes.dex */
class PlayQueueCategoryHolder extends CategoryWithTitleViewHolder {
    private final RecyclerView mPlayQueueItems;

    /* JADX INFO: Access modifiers changed from: package-private */
    @SuppressLint({"NewApi"})
    public PlayQueueCategoryHolder(View view) {
        super(view);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pq_items);
        this.mPlayQueueItems = recyclerView;
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setFocusableInTouchMode(false);
    }

    public RecyclerView getPlayQueueItemsView() {
        return this.mPlayQueueItems;
    }
}
