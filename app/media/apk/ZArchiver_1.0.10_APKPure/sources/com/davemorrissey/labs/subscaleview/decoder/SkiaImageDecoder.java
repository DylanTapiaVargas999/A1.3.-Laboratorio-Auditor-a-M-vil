package com.davemorrissey.labs.subscaleview.decoder;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.system.OsConstants;
import g.d;
import h.c;
import java.io.InputStream;
/* loaded from: classes.dex */
public class SkiaImageDecoder implements c {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap.Config f346a;

    public SkiaImageDecoder() {
        Bitmap.Config preferredBitmapConfig = d.getPreferredBitmapConfig();
        if (preferredBitmapConfig != null) {
            this.f346a = preferredBitmapConfig;
        } else {
            this.f346a = Bitmap.Config.RGB_565;
        }
    }

    @Override // h.c
    public final Bitmap a(Context context, g.a aVar) {
        Throwable th;
        InputStream openInputStream;
        Bitmap bitmap;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = this.f346a;
        if (aVar.f793d == null) {
            String str = aVar.f791b;
            if (str != null) {
                bitmap = BitmapFactory.decodeFile(str, options);
            } else {
                InputStream inputStream = null;
                ParcelFileDescriptor parcelFileDescriptor = aVar.f792c;
                if (parcelFileDescriptor != null) {
                    Os.lseek(parcelFileDescriptor.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                    bitmap = BitmapFactory.decodeFileDescriptor(parcelFileDescriptor.getFileDescriptor(), null, options);
                } else {
                    try {
                        openInputStream = context.getContentResolver().openInputStream(aVar.f790a);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        Bitmap decodeStream = BitmapFactory.decodeStream(openInputStream, null, options);
                        if (openInputStream != null) {
                            m0.d.d(openInputStream);
                        }
                        bitmap = decodeStream;
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = openInputStream;
                        if (inputStream != null) {
                            m0.d.d(inputStream);
                        }
                        throw th;
                    }
                }
            }
            if (bitmap != null) {
                return bitmap;
            }
            throw new RuntimeException("Skia image region decoder returned null bitmap - image format may not be supported");
        }
        throw new RuntimeException(aVar.f793d);
    }
}
