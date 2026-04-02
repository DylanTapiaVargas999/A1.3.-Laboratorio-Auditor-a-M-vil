package p0;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
/* loaded from: classes.dex */
public final class b {
    public static Bitmap a(Resources resources, int i2, int i3, int i4) {
        Bitmap bitmap;
        try {
            bitmap = BitmapFactory.decodeResource(resources, i2);
            if (bitmap != null) {
                try {
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    if (i3 >= width && i4 >= height) {
                        return bitmap;
                    }
                    Matrix matrix = new Matrix();
                    matrix.postScale((i3 * 1.1f) / width, (i4 * 1.1f) / height);
                    return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            bitmap = null;
        }
        if (bitmap != null) {
            return bitmap;
        }
        return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
    }

    public static Bitmap b(AdaptiveIconDrawable adaptiveIconDrawable, int i2) {
        float max = i2 / Math.max(adaptiveIconDrawable.getIntrinsicWidth(), adaptiveIconDrawable.getIntrinsicHeight());
        Bitmap createBitmap = Bitmap.createBitmap((int) (adaptiveIconDrawable.getIntrinsicWidth() * max), (int) (max * adaptiveIconDrawable.getIntrinsicHeight()), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        adaptiveIconDrawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        adaptiveIconDrawable.draw(canvas);
        return createBitmap;
    }

    public static Bitmap c(byte[] bArr, int i2, byte[] bArr2) {
        int i3;
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inTempStorage = bArr2;
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i4 = options.outWidth;
            if (i4 != -1 && (i3 = options.outHeight) != -1) {
                options.inJustDecodeBounds = false;
                options.inSampleSize = Math.min(i4 / i2, i3 / i2);
                return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Bitmap d(Resources resources, int i2, int i3, int i4) {
        return e(resources, null, i2, i3, i4, 0);
    }

    public static Bitmap e(Resources resources, Resources.Theme theme, int i2, int i3, int i4, int i5) {
        try {
            Drawable i6 = y0.c.i(resources, theme, i2);
            if (i6 != null) {
                Bitmap createBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                i6.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                if (i5 != 0) {
                    i6.setTint(i5);
                }
                i6.draw(canvas);
                return createBitmap;
            }
        } catch (Exception unused) {
        }
        return Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
    }

    public static Bitmap f(Bitmap bitmap, float f2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.setRotate(f2, width >> 1, height >> 1);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
    }
}
