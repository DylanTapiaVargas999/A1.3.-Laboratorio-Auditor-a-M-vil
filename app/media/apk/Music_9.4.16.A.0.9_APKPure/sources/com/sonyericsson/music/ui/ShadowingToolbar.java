package com.sonyericsson.music.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.appcompat.R$attr;
import androidx.appcompat.R$style;
import androidx.appcompat.widget.Toolbar;
import com.sonyericsson.music.common.UIUtils;
/* loaded from: classes.dex */
public class ShadowingToolbar extends Toolbar {
    private static final float DARKEN = 0.3f;
    private static final float RADIUS = 5.0f;
    private static final float SCALE = 0.5f;
    private ScriptIntrinsicBlur mBlurIntrinsic;
    private Bitmap[] mBuffer;
    private final Paint mPaint;
    private RenderScript mRenderScript;
    private boolean mShadowsEnabled;
    private Allocation mTmpIn;
    private Allocation mTmpOut;

    public ShadowingToolbar(Context context) {
        this(context, null);
    }

    public ShadowingToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.toolbarStyle);
    }

    public ShadowingToolbar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPaint = new Paint();
        if (UIUtils.isUseDarkTheme(context)) {
            setPopupTheme(R$style.ThemeOverlay_AppCompat);
        }
    }

    @TargetApi(21)
    private RenderScript createRenderScript(Context context) {
        return RenderScript.create(context, RenderScript.ContextType.NORMAL, 2);
    }

    private void releaseAllocations() {
        Allocation allocation = this.mTmpIn;
        if (allocation != null) {
            allocation.destroy();
            this.mTmpIn = null;
        }
        Allocation allocation2 = this.mTmpOut;
        if (allocation2 != null) {
            allocation2.destroy();
            this.mTmpOut = null;
        }
    }

    private Bitmap updateShadow() {
        Bitmap[] bitmapArr = this.mBuffer;
        if (bitmapArr == null) {
            this.mBuffer = new Bitmap[2];
            int width = (int) (getWidth() * SCALE);
            int height = (int) (getHeight() * SCALE);
            Bitmap[] bitmapArr2 = this.mBuffer;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            bitmapArr2[0] = Bitmap.createBitmap(width, height, config);
            this.mBuffer[1] = Bitmap.createBitmap(width, height, config);
            releaseAllocations();
            this.mTmpIn = Allocation.createFromBitmap(this.mRenderScript, this.mBuffer[1]);
            this.mTmpOut = Allocation.createFromBitmap(this.mRenderScript, this.mBuffer[0]);
        } else {
            bitmapArr[0].eraseColor(0);
            this.mBuffer[1].eraseColor(0);
        }
        Canvas canvas = new Canvas(this.mBuffer[0]);
        canvas.scale(SCALE, SCALE);
        super.dispatchDraw(canvas);
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(1.0f);
        ColorMatrix colorMatrix2 = new ColorMatrix();
        colorMatrix2.setScale(DARKEN, DARKEN, DARKEN, 1.0f);
        ColorMatrix colorMatrix3 = new ColorMatrix();
        colorMatrix3.setConcat(colorMatrix2, colorMatrix);
        this.mPaint.setColorFilter(new ColorMatrixColorFilter(colorMatrix3));
        new Canvas(this.mBuffer[1]).drawBitmap(this.mBuffer[0], 0.0f, 0.0f, this.mPaint);
        this.mPaint.setColorFilter(null);
        this.mTmpIn.copyFrom(this.mBuffer[1]);
        this.mBlurIntrinsic.setInput(this.mTmpIn);
        this.mBlurIntrinsic.forEach(this.mTmpOut);
        this.mTmpOut.copyTo(this.mBuffer[0]);
        return this.mBuffer[0];
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (this.mShadowsEnabled && !hasFocus()) {
            Bitmap updateShadow = updateShadow();
            Matrix matrix = new Matrix();
            matrix.setScale(2.0f, 2.0f);
            this.mPaint.setFilterBitmap(true);
            canvas.drawBitmap(updateShadow, matrix, this.mPaint);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        if (this.mShadowsEnabled) {
            invalidate();
        }
        return super.invalidateChildInParent(iArr, rect);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        RenderScript createRenderScript = createRenderScript(getContext());
        this.mRenderScript = createRenderScript;
        ScriptIntrinsicBlur create = ScriptIntrinsicBlur.create(createRenderScript, Element.U8_4(createRenderScript));
        this.mBlurIntrinsic = create;
        create.setRadius(RADIUS);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RenderScript renderScript = this.mRenderScript;
        if (renderScript != null) {
            renderScript.destroy();
            this.mRenderScript = null;
        }
        ScriptIntrinsicBlur scriptIntrinsicBlur = this.mBlurIntrinsic;
        if (scriptIntrinsicBlur != null) {
            scriptIntrinsicBlur.destroy();
            this.mBlurIntrinsic = null;
        }
        releaseAllocations();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        this.mBuffer = null;
    }

    public void setShadowEnabled(boolean z) {
        if (z != this.mShadowsEnabled) {
            this.mShadowsEnabled = z;
            if (!z && this.mBuffer != null) {
                this.mBuffer = null;
                releaseAllocations();
            }
            invalidate();
        }
    }
}
