package com.sonyericsson.music.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.sonyericsson.music.R;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class HeaderDetailsLayout extends ViewGroup implements ViewGroup.OnHierarchyChangeListener {
    private List<View> mBottomAlignedViews;
    private List<View> mPrimaryViews;
    private TextView mTitle;
    private List<View> mTopAlignedViews;

    public HeaderDetailsLayout(Context context) {
        this(context, null);
    }

    public HeaderDetailsLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPrimaryViews = new ArrayList();
        this.mTopAlignedViews = new ArrayList();
        this.mBottomAlignedViews = new ArrayList();
    }

    private static <T> T nullCheck(T t) {
        t.getClass();
        return t;
    }

    private int placeChild(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i3 = marginLayoutParams.leftMargin;
        view.layout(i + i3, marginLayoutParams.topMargin + i2, i + i3 + view.getMeasuredWidth(), i2 + marginLayoutParams.topMargin + view.getMeasuredHeight());
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int placeChildInverted(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.layout(marginLayoutParams.leftMargin + i, (i2 - marginLayoutParams.bottomMargin) - view.getMeasuredHeight(), i + marginLayoutParams.leftMargin + view.getMeasuredWidth(), i2 - marginLayoutParams.bottomMargin);
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams;
    }

    protected void findViews() {
        this.mTitle = (TextView) nullCheck((TextView) findViewById(R.id.header_title));
        View view = (View) nullCheck(findViewById(R.id.subtitle1));
        View view2 = (View) nullCheck(findViewById(R.id.subtitle2));
        this.mPrimaryViews.clear();
        this.mPrimaryViews.add(view);
        this.mPrimaryViews.add(view2);
        this.mTopAlignedViews.clear();
        this.mTopAlignedViews.add(this.mTitle);
        this.mTopAlignedViews.add(view);
        this.mTopAlignedViews.add(view2);
        this.mBottomAlignedViews.clear();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public ViewGroup.MarginLayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.MarginLayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public ViewGroup.MarginLayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewAdded(View view, View view2) {
        if (view == this) {
            findViews();
        }
    }

    @Override // android.view.ViewGroup.OnHierarchyChangeListener
    public void onChildViewRemoved(View view, View view2) {
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        setOnHierarchyChangeListener(this);
        findViews();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingTop = getPaddingTop();
        int paddingLeft = getPaddingLeft();
        for (View view : this.mTopAlignedViews) {
            if (view.getVisibility() != 8) {
                paddingTop += placeChild(view, paddingLeft, paddingTop);
            }
        }
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        for (View view2 : this.mBottomAlignedViews) {
            if (view2.getVisibility() != 8) {
                paddingBottom -= placeChildInverted(view2, paddingLeft, paddingBottom);
            }
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int makeMeasureSpec;
        TextView textView;
        int i3;
        int i4;
        HeaderDetailsLayout headerDetailsLayout;
        int i5;
        int makeMeasureSpec2 = i2 == 0 ? View.MeasureSpec.makeMeasureSpec(getMinimumHeight(), LinearLayoutManager.INVALID_OFFSET) : i2;
        int i6 = 0;
        int i7 = 0;
        for (View view : this.mPrimaryViews) {
            if (view.getVisibility() != 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                measureChildWithMargins(view, i, 0, makeMeasureSpec2, i6);
                i6 += view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                i7 = Math.max(i7, view.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
        }
        int size = View.MeasureSpec.getSize(makeMeasureSpec2) - i6;
        int lineHeight = this.mTitle.getLineHeight() * 2;
        if (size >= lineHeight) {
            textView = this.mTitle;
            i3 = 0;
            headerDetailsLayout = this;
            i5 = i;
            makeMeasureSpec = makeMeasureSpec2;
            i4 = i6;
        } else {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(lineHeight, LinearLayoutManager.INVALID_OFFSET);
            textView = this.mTitle;
            i3 = 0;
            i4 = 0;
            headerDetailsLayout = this;
            i5 = i;
        }
        headerDetailsLayout.measureChildWithMargins(textView, i5, i3, makeMeasureSpec, i4);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.mTitle.getLayoutParams();
        setMeasuredDimension(View.resolveSize(Math.max(i7, this.mTitle.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin), i), View.resolveSize(Math.max(i6 + this.mTitle.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin, getMinimumHeight()), i2));
    }
}
