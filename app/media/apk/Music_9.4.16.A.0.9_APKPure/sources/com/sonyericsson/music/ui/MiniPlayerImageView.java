package com.sonyericsson.music.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.AppCompatImageView;
import com.sonyericsson.music.player.PlayerState;
/* loaded from: classes.dex */
public class MiniPlayerImageView extends AppCompatImageView implements ValueAnimator.AnimatorUpdateListener {
    private static final long DURATION = 200;
    private static final float SCALE = 0.5f;
    private static final float TRANSLATE = 1.0f;
    private final ValueAnimator mAnimator;
    private PlayerState.SkipDirection mDirection;
    private final Paint mLayerPaint;
    private float mPosition;
    private Bitmap mSnapshot;
    private final Paint mSnapshotPaint;

    /* renamed from: com.sonyericsson.music.ui.MiniPlayerImageView$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$sonyericsson$music$player$PlayerState$SkipDirection;

        static {
            int[] iArr = new int[PlayerState.SkipDirection.values().length];
            $SwitchMap$com$sonyericsson$music$player$PlayerState$SkipDirection = iArr;
            try {
                iArr[PlayerState.SkipDirection.FORWARD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$sonyericsson$music$player$PlayerState$SkipDirection[PlayerState.SkipDirection.BACKWARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public MiniPlayerImageView(Context context) {
        this(context, null);
    }

    public MiniPlayerImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MiniPlayerImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mLayerPaint = new Paint();
        this.mSnapshotPaint = new Paint();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, TRANSLATE);
        this.mAnimator = ofFloat;
        ofFloat.addUpdateListener(this);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.setDuration(DURATION);
        this.mDirection = PlayerState.SkipDirection.NONE;
        this.mPosition = TRANSLATE;
    }

    private int appear(Canvas canvas, float f) {
        float lerp = lerp(SCALE, TRANSLATE, f);
        int save = canvas.save();
        canvas.scale(lerp, lerp, getWidth() * appearScalePivot(f), getHeight() / 2.0f);
        return save;
    }

    private float appearScalePivot(float f) {
        boolean z = getLayoutDirection() == 1;
        float sin = (float) Math.sin(f * 3.141592653589793d * 0.5d);
        return z ? TRANSLATE - sin : sin;
    }

    private void cancelAnimation() {
        this.mAnimator.cancel();
        this.mSnapshot = null;
        setPosition(TRANSLATE);
    }

    private void createSnapshot() {
        this.mSnapshot = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.ARGB_8888);
        draw(new Canvas(this.mSnapshot));
    }

    private void drawSnapshot(Canvas canvas) {
        Bitmap bitmap = this.mSnapshot;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.mSnapshotPaint);
        }
    }

    private void invalidateDrawingArea() {
        int translationLength = (int) translationLength();
        if (getLayoutDirection() == 0) {
            invalidate(translationLength, 0, getWidth(), getHeight());
        } else {
            invalidate(0, 0, getWidth() + translationLength, getHeight());
        }
    }

    private static final float lerp(float f, float f2, float f3) {
        return (f * (TRANSLATE - f3)) + (f2 * f3);
    }

    private void setPosition(float f) {
        int i;
        Paint paint;
        this.mPosition = f;
        if (this.mDirection == PlayerState.SkipDirection.NONE) {
            this.mLayerPaint.setAlpha((int) (f * 255.0f));
            paint = this.mSnapshotPaint;
            i = (int) ((TRANSLATE - this.mPosition) * 255.0f);
        } else {
            i = 255;
            this.mLayerPaint.setAlpha(255);
            paint = this.mSnapshotPaint;
        }
        paint.setAlpha(i);
        invalidateDrawingArea();
    }

    private void startAnimation(PlayerState.SkipDirection skipDirection) {
        this.mDirection = skipDirection;
        this.mAnimator.start();
    }

    private int translate(Canvas canvas, float f) {
        int save = canvas.save();
        canvas.translate(translationLength() * f, 0.0f);
        return save;
    }

    private float translationLength() {
        return (getLayoutDirection() == 0 ? -1 : 1) * getWidth() * TRANSLATE;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        setPosition(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        int translate;
        if (this.mPosition == TRANSLATE) {
            super.onDraw(canvas);
            return;
        }
        int i = AnonymousClass1.$SwitchMap$com$sonyericsson$music$player$PlayerState$SkipDirection[this.mDirection.ordinal()];
        if (i != 1) {
            if (i != 2) {
                drawSnapshot(canvas);
                float f = 0;
                translate = canvas.saveLayer(f, f, getWidth(), getHeight(), this.mLayerPaint);
            } else {
                int appear = appear(canvas, TRANSLATE - this.mPosition);
                drawSnapshot(canvas);
                canvas.restoreToCount(appear);
                translate = translate(canvas, TRANSLATE - this.mPosition);
            }
            super.onDraw(canvas);
        } else {
            int appear2 = appear(canvas, this.mPosition);
            super.onDraw(canvas);
            canvas.restoreToCount(appear2);
            translate = translate(canvas, this.mPosition);
            drawSnapshot(canvas);
        }
        canvas.restoreToCount(translate);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
    }

    public void setImageDrawableWithAnimation(Drawable drawable, PlayerState.SkipDirection skipDirection) {
        cancelAnimation();
        boolean z = (getWidth() == 0 || getHeight() == 0) ? false : true;
        if (z) {
            createSnapshot();
        }
        setImageDrawable(drawable);
        if (z) {
            startAnimation(skipDirection);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        super.setImageResource(i);
    }
}
