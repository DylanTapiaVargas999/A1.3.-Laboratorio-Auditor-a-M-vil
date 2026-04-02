package com.sonyericsson.music.playqueue;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.UIUtils;
/* loaded from: classes.dex */
public class PlayIndicatorView extends RelativeLayout {
    private ProgressBar mBufferingSpinner;
    private ImageView mPlayIndicator;

    public PlayIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initialize(context);
    }

    private void initialize(Context context) {
        LayoutInflater.from(context).inflate(R.layout.playindicator, this);
        ImageView imageView = (ImageView) findViewById(R.id.playindicator);
        this.mPlayIndicator = imageView;
        imageView.setVisibility(8);
        ProgressBar progressBar = (ProgressBar) findViewById(R.id.playindicator_spinner);
        this.mBufferingSpinner = progressBar;
        progressBar.setIndeterminate(true);
        this.mBufferingSpinner.setVisibility(8);
    }

    public void setPlayIndicator(int i) {
        this.mPlayIndicator.setImageDrawable(UIUtils.getTintedDrawable(getContext(), i));
        this.mPlayIndicator.setVisibility(0);
        this.mBufferingSpinner.setVisibility(8);
    }

    public void showBuffering() {
        this.mBufferingSpinner.setVisibility(0);
        this.mPlayIndicator.setVisibility(8);
    }
}
