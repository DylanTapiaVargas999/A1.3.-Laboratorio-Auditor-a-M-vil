package com.sonyericsson.music;

import android.animation.Animator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import com.sonyericsson.music.common.ThemeColor;
import com.sonyericsson.music.ui.BackgroundColorDrawable;
import com.sonyericsson.music.ui.ShadowLayout;
import com.sonyericsson.music.ui.ShadowingToolbar;
import com.sonyericsson.music.ui.ToolbarText;
import com.sonyericsson.music.ui.ToolbarWrap;
import com.sonyericsson.music.ui.TouchInterceptLayout;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class ToolbarControl implements Animator.AnimatorListener {
    private static final long COLORIZE_ANIMATION_DURATION = 400;
    private static final long COLORIZE_TEXT_ANIMATION_DURATION = 200;
    private static final ToolbarScroller FIXED_SCROLLER = new FixedScroller(null);
    private int mAnimateTargetFraction;
    private boolean mAnimationRunning;
    private ViewGroup mAppBarWrapper;
    private final int mColorMaterialPrimary;
    private BackgroundColorDrawable mColorizedHeaderBackground;
    private View mColorizedView;
    private final int mMaximumFlingVelocity;
    private final int mMinimumFlingVelocity;
    private final List<OnToolbarHeightListener> mOnToolbarHeightListeners = new ArrayList();
    private final TouchInterceptLayout.TouchInterceptDelegate mScrollDelegate;
    private ToolbarScroller mScroller;
    private BackgroundColorDrawable mStatusBarBackground;
    private final int mStatusBarColor;
    private ShadowingToolbar mToolbar;
    private final ViewPropertyAnimator mToolbarAnimator;
    private BackgroundColorDrawable mToolbarBackground;
    private ToolbarText mToolbarText;
    private ToolbarWrap mToolbarWrapper;
    private final int mTouchSlop;

    /* loaded from: classes.dex */
    public static class FixedScroller extends ToolbarScroller {
        public FixedScroller(ToolbarControl toolbarControl) {
            super(toolbarControl);
        }

        @Override // com.sonyericsson.music.ToolbarControl.ToolbarScroller
        public void onScroll(int i) {
        }

        @Override // com.sonyericsson.music.ToolbarControl.ToolbarScroller
        public void onScrollEnd(boolean z, float f) {
        }

        @Override // com.sonyericsson.music.ToolbarControl.ToolbarScroller
        public void onScrollStart() {
        }

        @Override // com.sonyericsson.music.ToolbarControl.ToolbarScroller
        public void setScrollAllowed(boolean z) {
        }
    }

    /* loaded from: classes.dex */
    public interface OnToolbarHeightListener {
        void onToolbarHeightChanged(int i);
    }

    /* loaded from: classes.dex */
    public static abstract class ToolbarScroller {
        private final ToolbarControl mToolbarControl;

        public ToolbarScroller(ToolbarControl toolbarControl) {
            this.mToolbarControl = toolbarControl;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public ToolbarControl getControl() {
            return this.mToolbarControl;
        }

        public abstract void onScroll(int i);

        public abstract void onScrollEnd(boolean z, float f);

        public abstract void onScrollStart();

        public abstract void setScrollAllowed(boolean z);
    }

    public ToolbarControl(ViewGroup viewGroup, TouchInterceptLayout touchInterceptLayout) {
        TouchInterceptLayout.TouchInterceptDelegate touchInterceptDelegate = new TouchInterceptLayout.TouchInterceptDelegate() { // from class: com.sonyericsson.music.ToolbarControl.1
            private float mDownY;
            private boolean mIsBeingDragged;
            private int mLastY;
            private VelocityTracker mVelocityTracker;

            private void beginDrag() {
                if (this.mIsBeingDragged) {
                    return;
                }
                this.mIsBeingDragged = true;
                this.mVelocityTracker = VelocityTracker.obtain();
            }

            private void drag(MotionEvent motionEvent) {
                if (this.mIsBeingDragged) {
                    this.mVelocityTracker.addMovement(motionEvent);
                }
            }

            private void endDrag() {
                if (this.mIsBeingDragged) {
                    this.mIsBeingDragged = false;
                    this.mVelocityTracker.recycle();
                    this.mVelocityTracker = null;
                }
            }

            /* JADX WARN: Code restructure failed: missing block: B:9:0x000e, code lost:
                if (r0 != 3) goto L9;
             */
            @Override // com.sonyericsson.music.ui.TouchInterceptLayout.TouchInterceptDelegate
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public boolean onInterceptTouchEvent(android.view.MotionEvent r5) {
                /*
                    r4 = this;
                    int r0 = r5.getActionMasked()
                    r1 = 0
                    if (r0 == 0) goto L8b
                    r2 = 1
                    if (r0 == r2) goto L59
                    r3 = 2
                    if (r0 == r3) goto L12
                    r5 = 3
                    if (r0 == r5) goto L59
                    goto L98
                L12:
                    boolean r0 = r4.mIsBeingDragged
                    if (r0 != 0) goto L3b
                    float r0 = r5.getY()
                    float r2 = r4.mDownY
                    float r0 = r0 - r2
                    float r0 = java.lang.Math.abs(r0)
                    com.sonyericsson.music.ToolbarControl r2 = com.sonyericsson.music.ToolbarControl.this
                    int r2 = com.sonyericsson.music.ToolbarControl.m176$$Nest$fgetmTouchSlop(r2)
                    float r2 = (float) r2
                    int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                    if (r0 <= 0) goto L3b
                    float r0 = r5.getY()
                    int r0 = (int) r0
                    r4.mLastY = r0
                    r4.beginDrag()
                    com.sonyericsson.music.ToolbarControl r0 = com.sonyericsson.music.ToolbarControl.this
                    com.sonyericsson.music.ToolbarControl.m179$$Nest$monScrollStart(r0)
                L3b:
                    boolean r0 = r4.mIsBeingDragged
                    if (r0 == 0) goto L98
                    r4.drag(r5)
                    float r0 = r5.getY()
                    int r0 = (int) r0
                    int r2 = r4.mLastY
                    int r0 = r0 - r2
                    float r5 = r5.getY()
                    int r5 = (int) r5
                    r4.mLastY = r5
                    if (r0 == 0) goto L98
                    com.sonyericsson.music.ToolbarControl r5 = com.sonyericsson.music.ToolbarControl.this
                    r5.onScroll(r0)
                    goto L98
                L59:
                    boolean r5 = r4.mIsBeingDragged
                    if (r5 == 0) goto L98
                    android.view.VelocityTracker r5 = r4.mVelocityTracker
                    com.sonyericsson.music.ToolbarControl r0 = com.sonyericsson.music.ToolbarControl.this
                    int r0 = com.sonyericsson.music.ToolbarControl.m174$$Nest$fgetmMaximumFlingVelocity(r0)
                    float r0 = (float) r0
                    r3 = 1000(0x3e8, float:1.401E-42)
                    r5.computeCurrentVelocity(r3, r0)
                    android.view.VelocityTracker r5 = r4.mVelocityTracker
                    float r5 = r5.getYVelocity()
                    float r0 = java.lang.Math.abs(r5)
                    com.sonyericsson.music.ToolbarControl r3 = com.sonyericsson.music.ToolbarControl.this
                    int r3 = com.sonyericsson.music.ToolbarControl.m175$$Nest$fgetmMinimumFlingVelocity(r3)
                    float r3 = (float) r3
                    int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                    if (r0 <= 0) goto L81
                    goto L82
                L81:
                    r2 = r1
                L82:
                    com.sonyericsson.music.ToolbarControl r0 = com.sonyericsson.music.ToolbarControl.this
                    com.sonyericsson.music.ToolbarControl.m178$$Nest$monScrollEnd(r0, r2, r5)
                    r4.endDrag()
                    goto L98
                L8b:
                    float r0 = r5.getY()
                    r4.mDownY = r0
                    float r5 = r5.getY()
                    int r5 = (int) r5
                    r4.mLastY = r5
                L98:
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.ToolbarControl.AnonymousClass1.onInterceptTouchEvent(android.view.MotionEvent):boolean");
            }
        };
        this.mScrollDelegate = touchInterceptDelegate;
        Context context = viewGroup.getContext();
        this.mAppBarWrapper = viewGroup;
        this.mToolbar = (ShadowingToolbar) viewGroup.findViewById(R.id.music_toolbar);
        View findViewById = this.mAppBarWrapper.findViewById(R.id.status_bar_color);
        this.mToolbarWrapper = (ToolbarWrap) this.mAppBarWrapper.findViewById(R.id.toolbar_wrap);
        this.mToolbar.setTitle(R.string.music_app_action_bar_title_txt);
        int primary = ThemeColor.primary(context);
        this.mColorMaterialPrimary = primary;
        this.mStatusBarColor = ThemeColor.statusBar(context);
        BackgroundColorDrawable backgroundColorDrawable = new BackgroundColorDrawable();
        this.mStatusBarBackground = backgroundColorDrawable;
        backgroundColorDrawable.setColor(0);
        BackgroundColorDrawable backgroundColorDrawable2 = new BackgroundColorDrawable();
        this.mToolbarBackground = backgroundColorDrawable2;
        backgroundColorDrawable2.setColor(0);
        BackgroundColorDrawable backgroundColorDrawable3 = new BackgroundColorDrawable();
        this.mColorizedHeaderBackground = backgroundColorDrawable3;
        backgroundColorDrawable3.setColor(primary);
        this.mToolbarWrapper.setBackground(this.mToolbarBackground);
        ViewPropertyAnimator animate = this.mToolbarWrapper.animate();
        this.mToolbarAnimator = animate;
        animate.setListener(this);
        animate.setInterpolator(new DecelerateInterpolator());
        findViewById.setBackground(this.mStatusBarBackground);
        this.mToolbarWrapper.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.sonyericsson.music.ToolbarControl.2
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (view.getHeight() > 0) {
                    ToolbarControl.this.dispatchOnToolbarHeightChanged(view.getHeight());
                }
            }
        });
        touchInterceptLayout.setTarget(touchInterceptDelegate);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    public static int clamp(int i, int i2, int i3) {
        return Math.min(Math.max(i3, i), i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchOnToolbarHeightChanged(int i) {
        for (OnToolbarHeightListener onToolbarHeightListener : this.mOnToolbarHeightListeners) {
            onToolbarHeightListener.onToolbarHeightChanged(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScrollEnd(boolean z, float f) {
        ToolbarScroller toolbarScroller = this.mScroller;
        if (toolbarScroller != null) {
            toolbarScroller.onScrollEnd(z, f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onScrollStart() {
        ToolbarScroller toolbarScroller = this.mScroller;
        if (toolbarScroller != null) {
            toolbarScroller.onScrollStart();
        }
    }

    public void addOnToolbarHeightListener(OnToolbarHeightListener onToolbarHeightListener) {
        if (this.mOnToolbarHeightListeners.contains(onToolbarHeightListener)) {
            throw new IllegalArgumentException("listener already added " + onToolbarHeightListener);
        }
        this.mOnToolbarHeightListeners.add(onToolbarHeightListener);
        int height = this.mToolbarWrapper.getHeight();
        if (height > 0) {
            onToolbarHeightListener.onToolbarHeightChanged(height);
        }
    }

    public void allowScrollOfToolbar(boolean z) {
        ToolbarScroller toolbarScroller = this.mScroller;
        if (toolbarScroller != null) {
            toolbarScroller.setScrollAllowed(z);
        }
    }

    public void animateTo(float f) {
        int height = (int) (f * this.mToolbar.getHeight());
        float f2 = height;
        if (this.mToolbarWrapper.getTranslationY() != f2) {
            if (this.mAnimationRunning && this.mAnimateTargetFraction == height) {
                return;
            }
            this.mToolbarAnimator.translationY(f2);
            this.mAnimateTargetFraction = height;
        }
    }

    public void animateToolbarShadowAlpha(float f) {
        this.mToolbarWrapper.animateShadowAlpha(ShadowLayout.SHADOW_ANIMATION_DURATION, f);
    }

    public void cancelAnimation() {
        ViewPropertyAnimator viewPropertyAnimator = this.mToolbarAnimator;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public View getAppBarFooter() {
        return this.mToolbarWrapper.getChildAt(1);
    }

    public View getAppWrapper() {
        return this.mAppBarWrapper;
    }

    public ShadowingToolbar getToolbar() {
        return this.mToolbar;
    }

    public int getToolbarHeight() {
        return this.mToolbarWrapper.getHeight();
    }

    public int getToolbarVisibleHeight() {
        return this.mToolbarWrapper.getHeight() + ((int) this.mToolbarWrapper.getTranslationY());
    }

    public View getToolbarWrapper() {
        return this.mToolbarWrapper;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.mAnimationRunning = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.mAnimationRunning = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.mAnimationRunning = true;
    }

    public void onScroll(int i) {
        ToolbarScroller toolbarScroller = this.mScroller;
        if (toolbarScroller != null) {
            toolbarScroller.onScroll(i);
        }
    }

    public void removeOnToolbarHeightListener(OnToolbarHeightListener onToolbarHeightListener) {
        if (this.mOnToolbarHeightListeners.remove(onToolbarHeightListener)) {
            return;
        }
        throw new IllegalArgumentException("listener not added " + onToolbarHeightListener);
    }

    public void setAppBarColorized(int i, int i2, int i3, boolean z) {
        this.mStatusBarBackground.cancelAnimation();
        this.mStatusBarBackground.setColor(i);
        this.mToolbarBackground.cancelAnimation();
        this.mToolbarBackground.setColor(i2);
        this.mColorizedHeaderBackground.cancelAnimation();
        this.mColorizedHeaderBackground.setColor(i3);
        this.mToolbarWrapper.animateShadowAlpha(ShadowLayout.SHADOW_ANIMATION_DURATION, z ? 1.0f : 0.0f);
    }

    public void setAppBarColorized(boolean z) {
        int i = this.mStatusBarColor;
        int i2 = this.mColorMaterialPrimary;
        setAppBarColorized(i, i2, i2, z);
    }

    public void setAppBarFooter(View view) {
        int childCount = this.mToolbarWrapper.getChildCount();
        if (view != null && childCount == 1) {
            this.mToolbarWrapper.addView(view);
        } else if (view == null && childCount == 2) {
            this.mToolbarWrapper.removeViewAt(1);
        }
    }

    public void setAppBarTransparent() {
        setToolbarShadowAlpha(0.0f);
        this.mStatusBarBackground.cancelAnimation();
        this.mStatusBarBackground.setColor(0);
        this.mToolbarBackground.cancelAnimation();
        this.mToolbarBackground.setColor(0);
        this.mColorizedHeaderBackground.cancelAnimation();
        this.mColorizedHeaderBackground.setColor(0);
        this.mColorizedView = null;
    }

    public void setColorizedView(View view) {
        this.mColorizedView = view;
        if (view != null) {
            view.setBackground(this.mColorizedHeaderBackground);
        }
    }

    public void setScroller(ToolbarScroller toolbarScroller) {
        this.mScroller = toolbarScroller;
    }

    public void setStatusBarColorized(boolean z) {
        this.mStatusBarBackground.setColorWithAnimation(z ? this.mStatusBarColor : 0, COLORIZE_ANIMATION_DURATION);
    }

    public void setTitle(String str, int i) {
        ToolbarText toolbarText = this.mToolbarText;
        if (toolbarText != null) {
            toolbarText.cleanupToolbarText();
            this.mToolbarText = null;
        }
        this.mToolbarText = new ToolbarText(this.mToolbar, str, i);
    }

    public void setTitleAlpha(int i) {
        ToolbarText toolbarText = this.mToolbarText;
        if (toolbarText != null) {
            toolbarText.setTextAlpha(i);
        }
    }

    public void setToolbarColorized(boolean z) {
        this.mToolbarBackground.setColorWithAnimation(z ? this.mColorMaterialPrimary : 0, COLORIZE_ANIMATION_DURATION);
    }

    public void setToolbarShadowAlpha(float f) {
        this.mToolbarWrapper.cancelShadowAnimation();
        this.mToolbarWrapper.setShadowAlpha(f);
    }

    public void startToolbarTextAnimation(boolean z) {
        ToolbarText toolbarText = this.mToolbarText;
        if (toolbarText != null) {
            toolbarText.animateTextAlpha(z ? 0 : 255, z ? 255 : 0, COLORIZE_TEXT_ANIMATION_DURATION);
        }
    }

    public void unsetScroller() {
        this.mScroller = FIXED_SCROLLER;
        cancelAnimation();
        this.mToolbarWrapper.cancelShadowAnimation();
        ToolbarText toolbarText = this.mToolbarText;
        if (toolbarText != null) {
            toolbarText.cleanupToolbarText();
        }
        animateTo(0.0f);
    }
}
