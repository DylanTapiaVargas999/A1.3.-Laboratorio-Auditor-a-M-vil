package com.sonyericsson.music.common;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import com.sonymobile.music.common.ThreadingUtils;
/* loaded from: classes.dex */
public final class BitmapUtils {
    private static final Matrix sScaleMatrix = new Matrix();
    private static final RectF sSourceRect = new RectF();
    private static final RectF sTargetRect = new RectF();

    private BitmapUtils() {
    }

    public static int calculateInSampleSize(BitmapFactory.Options options, Rect rect) {
        return Math.max(1, Integer.highestOneBit(Math.max(options.outHeight / Math.max(1, rect.height()), options.outWidth / Math.max(1, rect.width()))));
    }

    public static Bitmap createColoredBitmap(int i, int i2, int i3) {
        Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        createBitmap.eraseColor(i3);
        return createBitmap;
    }

    public static Bitmap decodeBitmap(byte[] bArr, Rect rect) {
        Bitmap createBitmap;
        ThreadingUtils.throwIfMainDebug();
        if (bArr == null) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        options.inJustDecodeBounds = false;
        options.inSampleSize = calculateInSampleSize(options, rect);
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (decodeByteArray == null || decodeByteArray.getWidth() <= 0 || decodeByteArray.getHeight() <= 0) {
            return null;
        }
        Matrix matrix = sScaleMatrix;
        synchronized (matrix) {
            int min = Math.min(decodeByteArray.getWidth(), rect.width());
            int min2 = Math.min(decodeByteArray.getHeight(), rect.height());
            RectF rectF = sSourceRect;
            rectF.set(0.0f, 0.0f, decodeByteArray.getWidth(), decodeByteArray.getHeight());
            RectF rectF2 = sTargetRect;
            rectF2.set(0.0f, 0.0f, min, min2);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            createBitmap = Bitmap.createBitmap(decodeByteArray, 0, 0, decodeByteArray.getWidth(), decodeByteArray.getHeight(), matrix, true);
        }
        return createBitmap;
    }
}
