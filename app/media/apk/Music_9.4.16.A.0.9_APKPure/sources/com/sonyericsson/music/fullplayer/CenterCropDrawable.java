package com.sonyericsson.music.fullplayer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
public class CenterCropDrawable extends Drawable {
    private final Bitmap mBitmap;
    private final Matrix mMatrix;
    private final Paint mPaint;

    public CenterCropDrawable(Bitmap bitmap) {
        Paint paint = new Paint();
        this.mPaint = paint;
        this.mMatrix = new Matrix();
        this.mBitmap = bitmap;
        paint.setFilterBitmap(true);
    }

    private void computeCenterCrop(Rect rect, Bitmap bitmap, Matrix matrix) {
        float width = (rect.width() * 1.0f) / bitmap.getWidth();
        float height = (rect.height() * 1.0f) / bitmap.getHeight();
        float max = Math.max(width, height);
        matrix.setScale(max, max);
        if (width > height) {
            matrix.postTranslate(0.0f, ((height - width) * bitmap.getHeight()) / 2.0f);
        } else {
            matrix.postTranslate(((width - height) * bitmap.getWidth()) / 2.0f, 0.0f);
        }
        matrix.postTranslate(rect.left, rect.top);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(getBounds());
        canvas.drawBitmap(this.mBitmap, this.mMatrix, this.mPaint);
        canvas.restore();
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap = this.mBitmap;
        return (bitmap == null || bitmap.hasAlpha() || this.mPaint.getAlpha() < 255) ? -3 : -1;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        computeCenterCrop(rect, this.mBitmap, this.mMatrix);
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
