package com.sonyericsson.music.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import androidx.collection.LruCache;
import androidx.palette.graphics.Palette;
import java.util.List;
/* loaded from: classes.dex */
public class PaletteUtils {
    private static final int MAX_SIZE = 200;
    private static final float[] VALUE_CLAMP = {0.35f, 0.55f};
    private static final float[] VALUE_CLAMP_DARK = {0.35f, 0.55f};
    private static final float[] SATURATION_CLAMP = {0.0f, 0.6f};
    private static final float[] CARD_VALUE_CLAMP = {0.35f, 0.5f};
    private static final float[] CARD_VALUE_CLAMP_DARK = {0.25f, 0.4f};
    private static final float[] CARD_SATURATION_CLAMP = {0.0f, 0.6f};
    private static final LruCache sColorPickCache = new LruCache(200);
    private static boolean sUseDarkTheme = false;

    private PaletteUtils() {
    }

    public static void addColorPick(Uri uri, int i, int i2) {
        if (uri != null) {
            sColorPickCache.put(Integer.valueOf(uri.hashCode() + (i * 31)), Integer.valueOf(i2));
        }
    }

    private static float clamp(float f, float f2, float f3) {
        return Math.min(Math.max(f3, f), f2);
    }

    public static void clearColorPickCache() {
        sColorPickCache.evictAll();
    }

    public static int getBackgroundColor(Bitmap bitmap, Context context) {
        Palette generate = new Palette.Builder(bitmap).generate();
        int darkVibrantColor = generate.getDarkVibrantColor(0);
        if (darkVibrantColor == 0) {
            darkVibrantColor = generate.getDarkMutedColor(0);
        }
        if (darkVibrantColor == 0) {
            List swatches = generate.getSwatches();
            if (swatches.size() > 0) {
                darkVibrantColor = ((Palette.Swatch) swatches.get(0)).getRgb();
            }
        }
        return (darkVibrantColor != 0 || context == null) ? darkVibrantColor : ThemeColor.primary(context);
    }

    public static Integer getColorPick(Uri uri, int i) {
        if (uri != null) {
            return (Integer) sColorPickCache.get(Integer.valueOf(uri.hashCode() + (i * 31)));
        }
        return null;
    }

    public static int normalize(int i) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        float[] fArr2 = SATURATION_CLAMP;
        fArr[1] = clamp(fArr2[0], fArr2[1], fArr[1]);
        if (sUseDarkTheme) {
            float[] fArr3 = VALUE_CLAMP_DARK;
            float clamp = clamp(fArr3[0], fArr3[1], fArr[2]);
            fArr[2] = clamp;
            fArr[2] = (float) (clamp - 0.1d);
        } else {
            float[] fArr4 = VALUE_CLAMP;
            fArr[2] = clamp(fArr4[0], fArr4[1], fArr[2]);
        }
        return Color.HSVToColor(Color.alpha(i), fArr);
    }

    public static int normalizeCardViewColor(int i) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        float[] fArr2 = CARD_SATURATION_CLAMP;
        fArr[1] = clamp(fArr2[0], fArr2[1], fArr[1]);
        if (sUseDarkTheme) {
            float[] fArr3 = CARD_VALUE_CLAMP_DARK;
            fArr[2] = clamp(fArr3[0], fArr3[1], fArr[2]);
        } else {
            float[] fArr4 = CARD_VALUE_CLAMP;
            fArr[2] = clamp(fArr4[0], fArr4[1], fArr[2]);
        }
        return Color.HSVToColor(Color.alpha(i), fArr);
    }

    public static int normalizeHeaderViewColor(int i) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        float[] fArr2 = SATURATION_CLAMP;
        fArr[1] = clamp(fArr2[0], fArr2[1], fArr[1]);
        if (sUseDarkTheme) {
            float[] fArr3 = VALUE_CLAMP_DARK;
            fArr[2] = clamp(fArr3[0], fArr3[1], fArr[2]);
        } else {
            float[] fArr4 = VALUE_CLAMP;
            fArr[2] = clamp(fArr4[0], fArr4[1], fArr[2]);
        }
        return Color.HSVToColor(Color.alpha(i), fArr);
    }

    public static int normalizeHighlightTextColor(int i) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        float[] fArr2 = SATURATION_CLAMP;
        fArr[1] = clamp(fArr2[0], fArr2[1], fArr[1]);
        if (sUseDarkTheme) {
            float[] fArr3 = VALUE_CLAMP_DARK;
            float clamp = clamp(fArr3[0], fArr3[1], fArr[2]);
            fArr[2] = clamp;
            fArr[2] = (float) (clamp + 0.15d);
        } else {
            float[] fArr4 = VALUE_CLAMP;
            float clamp2 = clamp(fArr4[0], fArr4[1], fArr[2]);
            fArr[2] = clamp2;
            fArr[2] = (float) (clamp2 + 0.05d);
        }
        return Color.HSVToColor(Color.alpha(i), fArr);
    }

    public static int normalizeStatusBarColor(int i) {
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        float[] fArr2 = SATURATION_CLAMP;
        fArr[1] = clamp(fArr2[0], fArr2[1], fArr[1]);
        if (sUseDarkTheme) {
            float[] fArr3 = VALUE_CLAMP_DARK;
            fArr[2] = clamp(fArr3[0], fArr3[1], fArr[2]) - 0.08f;
        } else {
            float[] fArr4 = VALUE_CLAMP;
            fArr[2] = clamp(fArr4[0], fArr4[1], fArr[2]) - 0.08f;
        }
        return Color.HSVToColor(Color.alpha(i), fArr);
    }

    public static void setDarkTheme(boolean z) {
        sUseDarkTheme = z;
    }
}
