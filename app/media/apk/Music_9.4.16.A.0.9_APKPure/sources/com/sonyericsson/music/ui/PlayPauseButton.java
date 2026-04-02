package com.sonyericsson.music.ui;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageButton;
import com.sonyericsson.music.R;
import com.sonyericsson.music.playqueue.provider.PlayqueueStoreInternal;
/* loaded from: classes.dex */
public class PlayPauseButton extends AppCompatImageButton {
    private static final long ANIM_DURATION_MS = 350;
    private ObjectAnimator mAnimator;
    private final PlayPauseDrawable mDrawable;
    private boolean mPlaying;

    public PlayPauseButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        PlayPauseDrawable playPauseDrawable = new PlayPauseDrawable(context);
        this.mDrawable = playPauseDrawable;
        playPauseDrawable.setStateful(getBackground() == null);
        setImageDrawable(playPauseDrawable);
        setWillNotCacheDrawing(false);
        updateContentDescription(this.mPlaying);
    }

    private void updateContentDescription(boolean z) {
        setContentDescription(getResources().getString(z ? R.string.description_pause_button : R.string.description_play_button));
    }

    public void setPlaying(boolean z, boolean z2) {
        if (this.mPlaying == z) {
            return;
        }
        this.mPlaying = z;
        if (z2) {
            ObjectAnimator objectAnimator = this.mAnimator;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                this.mAnimator = null;
            }
            PlayPauseDrawable playPauseDrawable = this.mDrawable;
            float[] fArr = new float[1];
            fArr[0] = z ? 1.0f : 0.0f;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(playPauseDrawable, PlayqueueStoreInternal.QUERY_PARAMETER_POSITION, fArr);
            this.mAnimator = ofFloat;
            ofFloat.setDuration(ANIM_DURATION_MS);
            this.mAnimator.start();
        } else {
            this.mDrawable.setPosition(z ? 1.0f : 0.0f);
        }
        updateContentDescription(z);
    }
}
