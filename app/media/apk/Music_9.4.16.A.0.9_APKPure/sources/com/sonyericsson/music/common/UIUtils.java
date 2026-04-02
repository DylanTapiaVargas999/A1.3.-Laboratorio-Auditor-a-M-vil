package com.sonyericsson.music.common;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import android.widget.AdapterView;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.text.BidiFormatter;
import androidx.core.view.MenuItemCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.preference.PreferenceManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.sonyericsson.music.R;
import com.sonyericsson.music.ToolbarControl;
import com.sonyericsson.music.ui.ShadowingToolbar;
import com.sonyericsson.music.ui.TintedMediaRouteActionProvider;
import com.sonymobile.ui.support.SystemUiVisibilityWrapper;
/* loaded from: classes.dex */
public class UIUtils {
    public static final float DISPLAY_ASPECT_RATIO_21_TO_9 = 2.3333333f;
    private static final int GESTURE_NAVIGATION = 2;
    public static final int SYSTEM_UI_VISIBILITY_NAVIGATIONBAR = 2;
    public static final int SYSTEM_UI_VISIBILITY_STATUSBAR = 1;
    private static final float[] BG_NORMALIZED_HSV = {0.0f, 0.8f, 0.6f};
    private static int sStatusBarHeight = 0;

    /* loaded from: classes.dex */
    public interface MeasureCallback {
        void onMeasured(View view, int i, int i2);
    }

    private UIUtils() {
    }

    public static void adjustEdgeToEdge(Window window, View view, final boolean z) {
        if (!isEteEnabled() || window == null || view == null) {
            return;
        }
        WindowCompat.setDecorFitsSystemWindows(window, false);
        ViewCompat.setOnApplyWindowInsetsListener(view, new OnApplyWindowInsetsListener() { // from class: com.sonyericsson.music.common.UIUtils$$ExternalSyntheticLambda2
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat lambda$adjustEdgeToEdge$0;
                lambda$adjustEdgeToEdge$0 = UIUtils.lambda$adjustEdgeToEdge$0(z, view2, windowInsetsCompat);
                return lambda$adjustEdgeToEdge$0;
            }
        });
    }

    public static void colorizeToolbarContent(ToolbarControl toolbarControl, int i) {
        ShadowingToolbar toolbar = toolbarControl.getToolbar();
        Menu menu = toolbar.getMenu();
        int size = menu.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = menu.getItem(i2);
            Drawable icon = item.getIcon();
            if (icon != null) {
                icon.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            } else if (MenuItemCompat.getActionProvider(item) instanceof TintedMediaRouteActionProvider) {
                ((TintedMediaRouteActionProvider) MenuItemCompat.getActionProvider(item)).setTint(i);
            }
        }
        Drawable overflowIcon = toolbar.getOverflowIcon();
        if (overflowIcon != null) {
            overflowIcon.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        }
        Drawable navigationIcon = toolbar.getNavigationIcon();
        if (navigationIcon != null) {
            navigationIcon.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        }
        toolbar.setTitleTextColor(i);
    }

    public static int dip2px(double d, Activity activity) {
        return (int) ((d * activity.getResources().getDisplayMetrics().density) + 0.5d);
    }

    public static int getColorFromAttr(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.data;
    }

    public static int getEstimatedGridItemWidth(Context context, int i) {
        Point point = new Point();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getSize(point);
        return point.x / context.getResources().getInteger(i);
    }

    public static int getNavigationBarHeight(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static int getStatusBarHeight() {
        return sStatusBarHeight;
    }

    private static SystemUiVisibilityWrapper getSystemUiWrapper(View view, boolean z, boolean z2, boolean z3) {
        SystemUiVisibilityWrapper newInstance = SystemUiVisibilityWrapper.newInstance(view);
        if (z) {
            newInstance.setVisibilityFlag(IntentConstants.KEYCODE_VENDOR_1, z3);
        }
        if (z2) {
            newInstance.setVisibilityFlag(512, z3);
        }
        return newInstance;
    }

    public static LayoutInflater getThemedLayoutInflater(LayoutInflater layoutInflater, int i) {
        return (LayoutInflater) new ContextThemeWrapper(layoutInflater.getContext(), i).getSystemService("layout_inflater");
    }

    public static Drawable getTintedDrawable(Context context, int i) {
        return getTintedDrawable(context, i, isUseDarkTheme(context));
    }

    public static Drawable getTintedDrawable(Context context, int i, boolean z) {
        Drawable drawable = context.getResources().getDrawable(i);
        if (z) {
            DrawableCompat.setTint(DrawableCompat.wrap(drawable), -1);
        }
        return drawable;
    }

    private static void init(Context context) {
        try {
            Resources system = Resources.getSystem();
            sStatusBarHeight = system.getDimensionPixelSize(system.getIdentifier("status_bar_height", "dimen", "android"));
        } catch (Resources.NotFoundException unused) {
        }
    }

    public static boolean isEteEnabled() {
        return Build.VERSION.SDK_INT >= 35;
    }

    private static boolean isGestureNavigation(Context context) {
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "navigation_mode") == 2;
        } catch (Settings.SettingNotFoundException unused) {
            return false;
        }
    }

    public static boolean isInteractive(Context context) {
        return ((PowerManager) context.getSystemService("power")).isInteractive();
    }

    public static boolean isPhabletLayout(Activity activity) {
        return activity.getResources().getBoolean(R.bool.is_phablet_layout);
    }

    public static boolean isPhoneLandscape(Activity activity) {
        if (activity != null) {
            return !isTabletLayout(activity) && activity.getResources().getConfiguration().orientation == 2;
        }
        return false;
    }

    public static boolean isRTL(Context context) {
        return context != null && context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    public static boolean isRTL(String str) {
        return BidiFormatter.getInstance().isRtl(str);
    }

    public static boolean isScreenPortrait(Context context) {
        return context.getResources().getConfiguration().orientation == 1;
    }

    public static boolean isSeascapeMode(Context context) {
        WindowManager windowManager;
        return (context == null || (windowManager = (WindowManager) context.getSystemService("window")) == null || windowManager.getDefaultDisplay().getRotation() != 3) ? false : true;
    }

    public static boolean isTabletLandscape(Activity activity) {
        if (activity != null) {
            return isTabletLayout(activity) && activity.getResources().getConfiguration().orientation == 2;
        }
        return false;
    }

    public static boolean isTabletLayout(Activity activity) {
        return activity.getResources().getBoolean(R.bool.is_tablet_layout);
    }

    public static boolean isTabletPortrait(Activity activity) {
        if (activity != null) {
            return isTabletLayout(activity) && activity.getResources().getConfiguration().orientation == 1;
        }
        return false;
    }

    public static boolean isTouchExplorationEnabled(Context context) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility");
        return accessibilityManager != null && accessibilityManager.isTouchExplorationEnabled();
    }

    public static boolean isUseDarkTheme(Context context) {
        return (Build.VERSION.SDK_INT >= 29 ? PreferenceManager.getDefaultSharedPreferences(context) : android.preference.PreferenceManager.getDefaultSharedPreferences(context)).getString(ActivityProcessPreferenceUtils.KEY_PREF_THEME, context.getString(R.string.pref_theme_value_light)).equals(context.getString(R.string.pref_theme_value_dark));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ WindowInsetsCompat lambda$adjustEdgeToEdge$0(boolean z, View view, WindowInsetsCompat windowInsetsCompat) {
        Insets insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.systemBars());
        view.setPadding(insets.left, insets.top, insets.right, z ? insets.bottom : 0);
        return WindowInsetsCompat.CONSUMED;
    }

    public static int normalizeTrackColor(Context context, int i) {
        if (i == 0) {
            i = ThemeColor.primary(context);
        }
        Color.colorToHSV(i, r2);
        float[] fArr = BG_NORMALIZED_HSV;
        float[] fArr2 = {0.0f, fArr[1], fArr[2]};
        return Color.HSVToColor(fArr2);
    }

    public static AnimatorSet playTogether(Animator... animatorArr) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(animatorArr);
        return animatorSet;
    }

    public static void setDefaultLightSystemUI(Activity activity) {
        setLightSystemUI(activity, !isUseDarkTheme(activity));
    }

    public static void setDefaultSystemUIVisibility(Activity activity) {
        setSystemUIVisibility(activity.getWindow().getDecorView(), 3, 0, activity);
    }

    public static void setEtePaddingForOverflowViews(View view) {
        if (!isEteEnabled() || view == null) {
            return;
        }
        Context context = view.getContext();
        if (isScreenPortrait(context) || isGestureNavigation(context)) {
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom() + getNavigationBarHeight(context));
        }
    }

    public static void setLightSystemUI(Activity activity, boolean z) {
        View decorView = activity.getWindow().getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility | 8208 : systemUiVisibility & (-8209));
    }

    public static void setNavigationBarContrastEnforced(Activity activity, boolean z) {
        boolean isNavigationBarContrastEnforced;
        if (activity == null || !isEteEnabled()) {
            return;
        }
        isNavigationBarContrastEnforced = activity.getWindow().isNavigationBarContrastEnforced();
        if (isNavigationBarContrastEnforced != z) {
            activity.getWindow().setNavigationBarContrastEnforced(z);
        }
    }

    public static void setSystemUIBackgroundColor(Activity activity, int i, int i2) {
        Window window = activity.getWindow();
        window.setNavigationBarColor(ContextCompat.getColor(activity, i2));
        window.setStatusBarColor(ContextCompat.getColor(activity, i));
    }

    public static void setSystemUIVisibility(View view, int i, int i2, Activity activity) {
        init(activity);
        boolean z = (i & 1) == 1;
        boolean z2 = (i & 2) == 2;
        int i3 = Build.VERSION.SDK_INT;
        view.setSystemUiVisibility((z ? IntentConstants.KEYCODE_VENDOR_1 : 0) | (z2 ? 512 : 0));
        Window window = activity.getWindow();
        if (z) {
            window.setStatusBarColor(0);
        }
        if (z2) {
            window.setNavigationBarColor(i2);
            if (i3 >= 29) {
                window.setNavigationBarContrastEnforced(false);
            }
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.flags |= LinearLayoutManager.INVALID_OFFSET;
        window.setAttributes(attributes);
    }

    public static boolean setSystemUIVisibilityPreKK(View view, int i, boolean z) {
        return false;
    }

    public static boolean setSystemUIVisibilityPreKK(View view, boolean z) {
        return setSystemUIVisibilityPreKK(view, 3, z);
    }

    public static void unbindDrawables(View view) {
        if (view == null) {
            return;
        }
        Drawable background = view.getBackground();
        if (background != null) {
            background.setCallback(null);
        }
        view.setBackground(null);
        if (view instanceof ImageView) {
            ((ImageView) view).setImageBitmap(null);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                unbindDrawables(viewGroup.getChildAt(i));
            }
            if (view instanceof AdapterView) {
                return;
            }
            viewGroup.removeAllViews();
        }
    }

    public static void waitForMeasure(final View view, final MeasureCallback measureCallback) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        if (measuredWidth > 0 || measuredHeight > 0) {
            measureCallback.onMeasured(view, measuredWidth, measuredHeight);
        } else {
            view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.sonyericsson.music.common.UIUtils.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    view.getViewTreeObserver().removeOnPreDrawListener(this);
                    MeasureCallback measureCallback2 = measureCallback;
                    View view2 = view;
                    measureCallback2.onMeasured(view2, view2.getMeasuredWidth(), view.getMeasuredHeight());
                    return true;
                }
            });
        }
    }
}
