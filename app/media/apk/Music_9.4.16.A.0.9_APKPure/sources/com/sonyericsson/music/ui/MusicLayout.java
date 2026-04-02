package com.sonyericsson.music.ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import com.sonyericsson.music.R;
import com.sonyericsson.music.common.ThemeColor;
import com.sonyericsson.music.common.UIUtils;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class MusicLayout extends DrawerLayout {
    private View mAppBarWrap;
    private View mContent;
    private Rect mInsets;
    private View mNavBarShade;
    private View mNavBarSpacer;
    private View mNavigationDrawerView;
    private final List<OnInsetsListener> mOnInsetsListeners;
    private View mStatusBarColorView;

    /* loaded from: classes.dex */
    public interface OnInsetsListener {
        void onInsetsChanged(Rect rect);
    }

    public MusicLayout(Context context) {
        super(context);
        this.mInsets = null;
        this.mOnInsetsListeners = new ArrayList();
        init();
    }

    public MusicLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mInsets = null;
        this.mOnInsetsListeners = new ArrayList();
        init();
    }

    private void dispatchOnInsetsChanged(Rect rect) {
        for (OnInsetsListener onInsetsListener : this.mOnInsetsListeners) {
            onInsetsListener.onInsetsChanged(rect);
        }
    }

    private void init() {
        setFitsSystemWindows(true);
    }

    private static <T> T nullCheck(T t) {
        t.getClass();
        return t;
    }

    private void setMargins(View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.setMargins(i, i2, i3, i4);
        view.setLayoutParams(marginLayoutParams);
    }

    public void addOnInsetsListener(OnInsetsListener onInsetsListener) {
        if (this.mOnInsetsListeners.contains(onInsetsListener)) {
            throw new IllegalArgumentException("listener already added " + onInsetsListener);
        }
        this.mOnInsetsListeners.add(onInsetsListener);
        Rect rect = this.mInsets;
        if (rect != null) {
            onInsetsListener.onInsetsChanged(rect);
        }
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect rect) {
        View view = this.mStatusBarColorView;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams.height = rect.top;
            this.mStatusBarColorView.setLayoutParams(marginLayoutParams);
        }
        View view2 = this.mAppBarWrap;
        if (view2 != null) {
            setMargins(view2, rect.left, 0, rect.right, 0);
        }
        View view3 = this.mNavBarSpacer;
        if (view3 != null) {
            setMargins(view3, rect.left, 0, rect.right, rect.bottom);
        }
        View view4 = this.mContent;
        if (view4 != null) {
            setMargins(view4, rect.left, 0, rect.right, 0);
        }
        if (this.mNavigationDrawerView != null && !UIUtils.isEteEnabled()) {
            setMargins(this.mNavigationDrawerView, rect.left, 0, rect.right, rect.bottom);
        }
        if (UIUtils.isEteEnabled()) {
            this.mNavBarShade.setBackgroundColor(ThemeColor.primary(getContext()));
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mNavBarShade.getLayoutParams();
        if (layoutParams != null) {
            int i = rect.bottom;
            if (i > 0) {
                layoutParams.width = -1;
                layoutParams.height = i;
                layoutParams.addRule(12);
            } else if (UIUtils.isSeascapeMode(getContext())) {
                layoutParams.width = rect.left;
                layoutParams.height = -1;
                layoutParams.addRule(9);
                layoutParams.removeRule(11);
            } else {
                layoutParams.width = rect.right;
                layoutParams.height = -1;
                layoutParams.addRule(11);
                layoutParams.removeRule(9);
            }
            this.mNavBarShade.setLayoutParams(layoutParams);
        }
        Rect rect2 = new Rect(rect);
        this.mInsets = rect2;
        dispatchOnInsetsChanged(rect2);
        return true;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mNavBarShade = (View) nullCheck(findViewById(R.id.nav_bar_shade));
        this.mNavBarSpacer = (View) nullCheck(findViewById(R.id.nav_bar_spacer));
        this.mContent = (View) nullCheck(findViewById(R.id.content));
        this.mAppBarWrap = (View) nullCheck(findViewById(R.id.app_bar_wrap));
        this.mStatusBarColorView = (View) nullCheck(findViewById(R.id.status_bar_color));
        this.mNavigationDrawerView = (View) nullCheck(findViewById(R.id.navigation_drawer));
    }

    public void removeOnInsetsListener(OnInsetsListener onInsetsListener) {
        if (this.mOnInsetsListeners.remove(onInsetsListener)) {
            return;
        }
        throw new IllegalArgumentException("listener not added " + onInsetsListener);
    }
}
