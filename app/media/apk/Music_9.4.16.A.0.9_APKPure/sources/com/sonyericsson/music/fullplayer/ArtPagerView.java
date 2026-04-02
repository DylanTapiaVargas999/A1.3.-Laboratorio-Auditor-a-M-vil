package com.sonyericsson.music.fullplayer;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.sonyericsson.music.ui.ExpLinearShadow;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class ArtPagerView extends ViewGroup implements ArtPagerObserver {
    static final int CHILD_COUNT = 3;
    private static final float VIGNETTE_GRADIENT_HEIGHT = 1.0f;
    private static final float VIGNETTE_SOLID_HEIGHT = 0.2f;
    private ArtPagerAdapter mAdapter;
    private boolean mDataChanged;
    private int mLayoutPosition;
    private final Drawable mStateDrawable;
    private float mUserPosition;
    private final Drawable mVignette;
    private int mVignetteHeight;
    private final Paint mVignettePaint;
    private final Rect mVignetteSolidRect;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class LayoutParams extends ViewGroup.LayoutParams {
        final int adapterPos;
        final String id;
        final int posOffset;

        public LayoutParams(int i, int i2, String str, int i3, int i4) {
            super(i, i2);
            this.id = str;
            this.adapterPos = i3;
            this.posOffset = i4;
        }
    }

    public ArtPagerView(Context context) {
        this(context, null);
    }

    public ArtPagerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ArtPagerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mUserPosition = Float.MIN_VALUE;
        this.mVignettePaint = new Paint();
        this.mVignetteSolidRect = new Rect();
        this.mAdapter = null;
        this.mVignette = new ExpLinearShadow(2);
        Drawable resolveAttrResource = resolveAttrResource(context, 16843534);
        this.mStateDrawable = resolveAttrResource;
        resolveAttrResource.setCallback(this);
        setFocusable(true);
    }

    private View childById(List<View> list, String str) {
        for (View view : list) {
            if (lp(view).id.equals(str)) {
                return view;
            }
        }
        return null;
    }

    private View createOrReuse(List<View> list, String str, int i, boolean z) {
        View childById = childById(list, str);
        if (childById != null) {
            list.remove(childById);
        }
        return (z || childById == null) ? this.mAdapter.createView(getContext(), decodeWidth(), i, childById) : childById;
    }

    private int decodeWidth() {
        float f = getResources().getDisplayMetrics().density;
        return (int) (((int) (getWidth() / f)) * Math.min(f, 2.0f));
    }

    private void doLayout() {
        int i;
        ArtPagerAdapter artPagerAdapter = this.mAdapter;
        if (artPagerAdapter == null) {
            throw new IllegalStateException("cannot participate in layout without an adapter");
        }
        float userPosition = artPagerAdapter.getUserPosition();
        int count = this.mAdapter.getCount();
        int floor = floor(userPosition);
        this.mLayoutPosition = floor;
        if (count == 0) {
            throw new IllegalStateException("cannot handle 0 views");
        }
        int i2 = 3;
        if (count < 3) {
            i2 = count;
        } else {
            floor--;
        }
        List<View> removeViewsForLayout = removeViewsForLayout();
        ArrayList arrayList = new ArrayList();
        int i3 = floor;
        while (true) {
            i = floor + i2;
            if (i3 >= i) {
                break;
            }
            storeForReuse(((i3 % count) + count) % count, removeViewsForLayout, arrayList);
            i3++;
        }
        for (View view : removeViewsForLayout) {
            this.mAdapter.destroyView(getContext(), lp(view).adapterPos, view);
        }
        while (floor < i) {
            int i4 = ((floor % count) + count) % count;
            String id = this.mAdapter.getId(i4);
            View createOrReuse = createOrReuse(arrayList, id, i4, this.mDataChanged);
            int width = getWidth();
            int height = getHeight();
            createOrReuse.measure(View.MeasureSpec.makeMeasureSpec(width, ExpLinearShadow.BASE_COLOR), View.MeasureSpec.makeMeasureSpec(height, ExpLinearShadow.BASE_COLOR));
            createOrReuse.layout(0, 0, createOrReuse.getMeasuredWidth(), createOrReuse.getMeasuredHeight());
            addViewInLayout(createOrReuse, -1, new LayoutParams(width, height, id, i4, floor - this.mLayoutPosition));
            floor++;
        }
        if (!arrayList.isEmpty()) {
            throw new IllegalStateException("all reuse candidates were not actually used");
        }
        this.mDataChanged = false;
        setTranslationTransform();
        invalidate();
    }

    private int floor(float f) {
        return (int) Math.floor(f);
    }

    private boolean hasLayout() {
        return getWidth() > 0 && getHeight() > 0;
    }

    private static LayoutParams lp(View view) {
        return (LayoutParams) view.getLayoutParams();
    }

    private List<View> removeViewsForLayout() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < getChildCount(); i++) {
            arrayList.add(getChildAt(i));
        }
        removeAllViewsInLayout();
        return arrayList;
    }

    @TargetApi(21)
    private Drawable resolveAttrResource(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return context.getDrawable(typedValue.resourceId);
    }

    private void setTranslationTransform() {
        float f = this.mUserPosition - this.mLayoutPosition;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            childAt.setTranslationX((lp(childAt).posOffset - f) * VIGNETTE_SOLID_HEIGHT * getWidth());
        }
        invalidate();
    }

    private void setupVignette() {
        this.mVignettePaint.setColor(ExpLinearShadow.BASE_COLOR);
        int i = this.mVignetteHeight;
        int i2 = (int) (i * VIGNETTE_SOLID_HEIGHT);
        this.mVignetteSolidRect.set(0, 0, getWidth(), i2);
        this.mVignette.setBounds(0, i2, getWidth(), ((int) (i * VIGNETTE_GRADIENT_HEIGHT)) + i2);
    }

    private void storeForReuse(int i, List<View> list, List<View> list2) {
        View childById = childById(list, this.mAdapter.getId(i));
        if (childById != null) {
            list.remove(childById);
            list2.add(childById);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        this.mStateDrawable.draw(canvas);
        if (this.mVignetteHeight > 0) {
            canvas.drawRect(this.mVignetteSolidRect, this.mVignettePaint);
            this.mVignette.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j) {
        float f = this.mUserPosition - this.mLayoutPosition;
        int width = view.getWidth();
        int height = view.getHeight();
        int i = lp(view).posOffset;
        float f2 = width;
        float f3 = ((i + 1) - f) * f2;
        int save = canvas.save();
        canvas.clipRect((int) ((i - f) * f2), 0, (int) f3, height);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restoreToCount(save);
        return drawChild;
    }

    @Override // android.view.View
    @TargetApi(21)
    public void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        this.mStateDrawable.setHotspot(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.mStateDrawable.setState(getDrawableState());
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        super.getFocusedRect(rect);
        rect.top += this.mVignetteHeight;
    }

    @Override // com.sonyericsson.music.fullplayer.ArtPagerObserver
    public void onBitmapChanged(Bitmap bitmap, int i) {
    }

    @Override // com.sonyericsson.music.fullplayer.ArtPagerObserver
    public void onDataChanged() {
        this.mUserPosition = this.mAdapter.getUserPosition();
        this.mDataChanged = true;
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        doLayout();
    }

    @Override // com.sonyericsson.music.fullplayer.ArtPagerObserver
    public void onPositionChanged() {
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        setupVignette();
        this.mStateDrawable.setBounds(0, 0, i, i2);
    }

    @Override // com.sonyericsson.music.fullplayer.ArtPagerObserver
    public void onUserPositionChanged() {
        float userPosition = this.mAdapter.getUserPosition();
        this.mUserPosition = userPosition;
        if (this.mLayoutPosition == floor(userPosition)) {
            setTranslationTransform();
        } else if (hasLayout()) {
            doLayout();
        }
    }

    public void setAdapter(MyArtPagerAdapter myArtPagerAdapter) {
        ArtPagerAdapter artPagerAdapter = this.mAdapter;
        if (artPagerAdapter != null) {
            artPagerAdapter.unregisterObserver(this);
        }
        this.mAdapter = myArtPagerAdapter;
        if (myArtPagerAdapter != null) {
            myArtPagerAdapter.registerObserver(this);
            onDataChanged();
        }
    }

    public void setVignetteHeight(int i) {
        this.mVignetteHeight = i;
        requestLayout();
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mStateDrawable;
    }
}
