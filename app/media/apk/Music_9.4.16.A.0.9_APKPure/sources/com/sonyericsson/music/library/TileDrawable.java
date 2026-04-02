package com.sonyericsson.music.library;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
public class TileDrawable extends Drawable {
    private final Bitmap mBitmap;
    private final float mCornerRadius;
    private int mEdgeCrop;
    private final Paint mEdgePaint;
    private final Matrix mMatrix;
    private final Paint mPaint;
    private int mPressedColor;
    private final RectF mRect;
    private final Paint mStatePaint;
    private final TileState mTileState;

    /* loaded from: classes.dex */
    private static class TileState {
        boolean mFocused;
        boolean mPressed;

        private TileState() {
        }
    }

    public TileDrawable(Bitmap bitmap, float f, float f2, int i, int i2, int i3) {
        this.mRect = new RectF();
        this.mMatrix = new Matrix();
        this.mCornerRadius = f;
        this.mBitmap = bitmap;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        if (i != -1) {
            Paint paint2 = new Paint();
            this.mEdgePaint = paint2;
            paint2.setColor(i);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setAntiAlias(true);
            paint2.setStrokeWidth(f2);
        } else {
            this.mEdgePaint = null;
        }
        TileState tileState = new TileState();
        this.mTileState = tileState;
        tileState.mFocused = false;
        tileState.mPressed = false;
        if (i3 != -1) {
            Paint paint3 = new Paint();
            this.mStatePaint = paint3;
            paint3.setAntiAlias(true);
            paint3.setColor(i3);
        } else {
            this.mStatePaint = null;
        }
        this.mEdgeCrop = i2;
        this.mPressedColor = i3;
    }

    public TileDrawable(Bitmap bitmap, float f, int i) {
        this(bitmap, f, 0.0f, -1, i, -1);
    }

    private boolean contains(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        RectF rectF = this.mRect;
        float f = this.mCornerRadius;
        canvas.drawRoundRect(rectF, f, f, this.mPaint);
        Paint paint = this.mStatePaint;
        if (paint != null && this.mTileState.mPressed) {
            paint.setColor(this.mPressedColor);
            RectF rectF2 = this.mRect;
            float f2 = this.mCornerRadius;
            canvas.drawRoundRect(rectF2, f2, f2, this.mStatePaint);
            return;
        }
        Paint paint2 = this.mEdgePaint;
        if (paint2 == null || !this.mTileState.mFocused) {
            return;
        }
        float strokeWidth = paint2.getStrokeWidth() / 2.0f;
        this.mRect.inset(strokeWidth, strokeWidth);
        RectF rectF3 = this.mRect;
        float f3 = this.mCornerRadius;
        canvas.drawRoundRect(rectF3, f3, f3, this.mEdgePaint);
        float f4 = -strokeWidth;
        this.mRect.inset(f4, f4);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.mRect.set(0.0f, 0.0f, rect.width(), rect.height());
        Matrix matrix = this.mMatrix;
        int i = this.mEdgeCrop;
        matrix.setTranslate(-i, -i);
        matrix.preScale((rect.width() + (this.mEdgeCrop * 2.0f)) / this.mBitmap.getWidth(), (rect.height() + (this.mEdgeCrop * 2.0f)) / this.mBitmap.getHeight());
        this.mPaint.getShader().setLocalMatrix(matrix);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        TileState tileState = this.mTileState;
        boolean z = tileState.mPressed;
        boolean z2 = tileState.mFocused;
        tileState.mPressed = contains(iArr, 16842919);
        this.mTileState.mFocused = contains(iArr, 16842908);
        TileState tileState2 = this.mTileState;
        boolean z3 = (z == tileState2.mPressed && z2 == tileState2.mFocused && !super.onStateChange(iArr)) ? false : true;
        if (z3) {
            invalidateSelf();
        }
        return z3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mPaint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }
}
