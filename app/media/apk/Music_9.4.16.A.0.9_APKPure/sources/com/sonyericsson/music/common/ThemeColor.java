package com.sonyericsson.music.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import androidx.core.content.ContextCompat;
import com.sonyericsson.music.R;
/* loaded from: classes.dex */
public class ThemeColor {
    private ThemeColor() {
    }

    public static int accent(Context context) {
        return getThemeColor(context, 16843829);
    }

    public static int controlNormal(Context context) {
        return getThemeColor(context, 16843817);
    }

    private static int getThemeColor(Context context, int i) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{i});
        try {
            return obtainStyledAttributes.getColor(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static int icons(Context context) {
        return themeSwitch(context, R.color.light_theme_icon_color, R.color.dark_theme_icon_color);
    }

    public static int landingpageArtistViewTopColor(Context context) {
        return themeSwitch(context, R.color.light_header_image_top, R.color.dark_header_image_top);
    }

    public static int movingItemBackground(Context context) {
        return themeSwitch(context, R.color.light_theme_moving_background, R.color.dark_theme_moving_background);
    }

    public static int primary(Context context) {
        return getThemeColor(context, 16843827);
    }

    public static int primaryDark(Context context) {
        return getThemeColor(context, 16843828);
    }

    public static int primaryLight(Context context) {
        return getThemeColor(context, R.attr.colorPrimaryLight);
    }

    public static int primaryText(Context context) {
        return getThemeColor(context, 16842806);
    }

    public static int primaryTextDisabled(Context context) {
        return getThemeColor(context, 16842807);
    }

    public static int secondaryText(Context context) {
        return getThemeColor(context, 16842808);
    }

    public static int statusBar(Context context) {
        return themeSwitch(context, R.color.light_theme_status_bar_color, R.color.dark_theme_status_bar_color);
    }

    private static int themeSwitch(Context context, int i, int i2) {
        if (UIUtils.isUseDarkTheme(context)) {
            i = i2;
        }
        return ContextCompat.getColor(context, i);
    }

    public static int window(Context context) {
        return themeSwitch(context, R.color.light_theme_default_window_background_color, R.color.dark_theme_default_window_background_color);
    }
}
