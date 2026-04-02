package com.sonymobile.ui.support;

import android.view.View;
/* loaded from: classes.dex */
public class SystemUiVisibilityWrapper {
    private static final int SOMC_EXTENSION_MASK;
    private static final int SYSTEM_UI_FLAG_DISABLE_ROUNDED_CORNERS;
    private static final int SYSTEM_UI_FLAG_FULL_TRANSPARENCY;
    private static final int SYSTEM_UI_FLAG_LIGHT;
    private static final int SYSTEM_UI_FLAG_ROUNDED_CORNERS;
    private static final int SYSTEM_UI_FLAG_SUPPRESS_NAVIGATION;
    private static final int SYSTEM_UI_FLAG_TRANSPARENT;
    private int mChangedMask = 0;
    private int mSystemUiVisibility;
    private final View mView;

    static {
        int value = getValue("SYSTEM_UI_FLAG_SUPPRESS_NAVIGATION");
        SYSTEM_UI_FLAG_SUPPRESS_NAVIGATION = value;
        int value2 = getValue("SYSTEM_UI_FLAG_TRANSPARENT");
        SYSTEM_UI_FLAG_TRANSPARENT = value2;
        int value3 = getValue("SYSTEM_UI_FLAG_FULL_TRANSPARENCY");
        SYSTEM_UI_FLAG_FULL_TRANSPARENCY = value3;
        int value4 = getValue("SYSTEM_UI_FLAG_ROUNDED_CORNERS");
        SYSTEM_UI_FLAG_ROUNDED_CORNERS = value4;
        int value5 = getValue("SYSTEM_UI_FLAG_DISABLE_ROUNDED_CORNERS");
        SYSTEM_UI_FLAG_DISABLE_ROUNDED_CORNERS = value5;
        int value6 = getValue("SYSTEM_UI_FLAG_LIGHT");
        SYSTEM_UI_FLAG_LIGHT = value6;
        SOMC_EXTENSION_MASK = value | value2 | value3 | value4 | value5 | value6;
    }

    private SystemUiVisibilityWrapper(View view) {
        this.mView = view;
        this.mSystemUiVisibility = view.getSystemUiVisibility();
    }

    private static int getValue(String str) {
        try {
            return View.class.getField(str).getInt(null);
        } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException unused) {
            return 0;
        }
    }

    public static SystemUiVisibilityWrapper newInstance(View view) {
        view.getClass();
        return new SystemUiVisibilityWrapper(view);
    }

    private void setFlag(int i, boolean z) {
        this.mSystemUiVisibility = z ? this.mSystemUiVisibility | i : this.mSystemUiVisibility & (~i);
        this.mChangedMask = i | this.mChangedMask;
    }

    public SystemUiVisibilityWrapper setVisibilityFlag(int i, boolean z) {
        setFlag(i & (~SOMC_EXTENSION_MASK), z);
        return this;
    }
}
