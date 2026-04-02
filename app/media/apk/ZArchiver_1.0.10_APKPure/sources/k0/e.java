package k0;

import android.content.ContentProviderClient;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import g0.h;
import java.io.FileOutputStream;
import java.io.IOException;
/* loaded from: classes.dex */
public final class e extends FileOutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final ContentProviderClient f1007a;

    /* renamed from: b  reason: collision with root package name */
    public final ParcelFileDescriptor f1008b;

    /* renamed from: c  reason: collision with root package name */
    public final h f1009c;

    public e(ContentProviderClient contentProviderClient, h hVar, ParcelFileDescriptor parcelFileDescriptor) {
        super(parcelFileDescriptor.getFileDescriptor());
        this.f1007a = contentProviderClient;
        this.f1008b = parcelFileDescriptor;
        this.f1009c = hVar;
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ContentProviderClient contentProviderClient = this.f1007a;
        String[] strArr = c.f985a;
        h hVar = this.f1009c;
        boolean z2 = false;
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_account", hVar.f925e);
            bundle.putParcelable("_uri", c.g(hVar));
            Bundle call = contentProviderClient.call("flush", null, bundle);
            if (call != null) {
                if (call.getInt("_ret") == 0) {
                    z2 = true;
                }
            }
        } catch (Exception unused) {
        }
        this.f1008b.close();
        super.close();
        if (Build.VERSION.SDK_INT >= 24) {
            contentProviderClient.close();
        } else {
            contentProviderClient.release();
        }
        if (z2) {
            return;
        }
        throw new IOException("PUT file error!");
    }

    @Override // java.io.FileOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) {
        try {
            super.write(bArr, i2, i3);
        } catch (IOException e2) {
            String f2 = c.f(this.f1009c);
            if (f2 != null) {
                throw new IOException(f2);
            }
            throw e2;
        }
    }
}
