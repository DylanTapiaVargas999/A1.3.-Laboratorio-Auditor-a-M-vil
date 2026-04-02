package com.sonyericsson.music.landingpage.card;

import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes.dex */
interface CardActionClickListener {
    void onCardNegativeActionClicked(RecyclerView.ViewHolder viewHolder);

    void onCardPositiveActionClicked(RecyclerView.ViewHolder viewHolder);
}
