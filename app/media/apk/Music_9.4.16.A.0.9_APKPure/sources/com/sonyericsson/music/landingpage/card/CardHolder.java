package com.sonyericsson.music.landingpage.card;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.UIUtils;
/* loaded from: classes.dex */
public class CardHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
    private final FrameLayout mCardImageBackground;
    private final ImageView mCardImageView;
    private CardActionClickListener mCardListener;
    private final Button mCardNegativeButton;
    private final Button mCardPositiveButton;
    private final TextView mCardText;
    private final TextView mCardTitle;
    private String mTag;

    public CardHolder(View view) {
        super(view);
        this.mCardImageBackground = (FrameLayout) view.findViewById(R.id.card_image_background);
        this.mCardImageView = (ImageView) view.findViewById(R.id.card_img);
        this.mCardTitle = (TextView) view.findViewById(R.id.card_title);
        this.mCardText = (TextView) view.findViewById(R.id.card_text);
        this.mCardPositiveButton = (Button) view.findViewById(R.id.card_positive_button);
        this.mCardNegativeButton = (Button) view.findViewById(R.id.card_negative_button);
    }

    String getTag() {
        return this.mTag;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void hidePositiveButton() {
        Button button = this.mCardPositiveButton;
        if (button != null) {
            button.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.mCardListener != null) {
            if (view.equals(this.mCardPositiveButton)) {
                this.mCardListener.onCardPositiveActionClicked(this);
            } else if (view.equals(this.mCardNegativeButton)) {
                this.mCardListener.onCardNegativeActionClicked(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void resetViewHolder() {
        setImageGravity(17);
        this.mCardImageView.setScaleX(1.0f);
        this.mCardPositiveButton.setOnClickListener(null);
        this.mCardNegativeButton.setOnClickListener(null);
        if (this.mCardPositiveButton.getVisibility() == 8) {
            this.mCardPositiveButton.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setImage(int i) {
        this.mCardImageView.setImageResource(i);
    }

    void setImage(Bitmap bitmap) {
        this.mCardImageView.setImageBitmap(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setImageBackgroundColor(int i) {
        this.mCardImageBackground.setBackgroundColor(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setImageFlipped(Context context) {
        if (UIUtils.isRTL(context)) {
            this.mCardImageView.setScaleX(-1.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setImageGravity(int i) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = i;
        this.mCardImageView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setListener(CardActionClickListener cardActionClickListener) {
        this.mCardListener = cardActionClickListener;
    }

    void setTag(String str) {
        this.mTag = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setText(int i) {
        this.mCardText.setText(i);
    }

    void setText(String str) {
        this.mCardText.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setTitle(int i) {
        this.mCardTitle.setText(i);
    }

    void setTitle(String str) {
        this.mCardTitle.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setupNegativeAction(int i) {
        Button button = this.mCardNegativeButton;
        if (button != null) {
            button.setText(i);
            this.mCardNegativeButton.setOnClickListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setupPositiveAction(int i) {
        Button button = this.mCardPositiveButton;
        if (button != null) {
            button.setText(i);
            this.mCardPositiveButton.setOnClickListener(this);
        }
    }
}
