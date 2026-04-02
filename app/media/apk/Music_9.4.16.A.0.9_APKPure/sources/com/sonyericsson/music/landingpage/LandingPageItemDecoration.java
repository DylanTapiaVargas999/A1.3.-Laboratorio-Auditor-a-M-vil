package com.sonyericsson.music.landingpage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.sonyericsson.music.R;
/* loaded from: classes.dex */
class LandingPageItemDecoration extends RecyclerView.ItemDecoration {
    private final int mTopPadding;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LandingPageItemDecoration(Resources resources) {
        this.mTopPadding = resources.getDimensionPixelSize(R.dimen.landing_page_card_item_padding);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getAdapter().getItemViewType(recyclerView.getChildAdapterPosition(view)) == 4 && recyclerView.getChildLayoutPosition(view) != 1) {
            rect.top = this.mTopPadding;
        }
    }
}
