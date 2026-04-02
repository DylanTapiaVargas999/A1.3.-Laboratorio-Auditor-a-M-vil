package m0;

import android.content.ContentResolver;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.io.OutputStream;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.io.SAF;
/* loaded from: classes.dex */
public final class a extends OutputStream {

    /* renamed from: a  reason: collision with root package name */
    public final OutputStream f1036a;

    /* renamed from: b  reason: collision with root package name */
    public final Uri f1037b;

    /* renamed from: c  reason: collision with root package name */
    public final Uri f1038c;

    /* renamed from: d  reason: collision with root package name */
    public final String f1039d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f1040e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f1041f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public volatile boolean f1042g = false;

    public a(OutputStream outputStream, Uri uri, Uri uri2, String str, boolean z2) {
        this.f1036a = outputStream;
        this.f1037b = uri;
        this.f1038c = uri2;
        this.f1039d = str;
        this.f1040e = z2;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f1041f) {
            if (this.f1042g) {
                return;
            }
            this.f1042g = true;
            this.f1036a.close();
            Uri k2 = SAF.k(0, this.f1039d);
            ContentResolver a2 = ZApp.a();
            try {
                try {
                    if (this.f1040e) {
                        DocumentsContract.deleteDocument(a2, SAF.k(0, this.f1039d + '/' + b.d.y(this.f1037b.getPath())));
                    }
                    DocumentsContract.moveDocument(a2, this.f1037b, this.f1038c, k2);
                } catch (IllegalStateException e2) {
                    String message = e2.getMessage();
                    if (message != null && message.contains("Already exists")) {
                        DocumentsContract.deleteDocument(a2, SAF.k(0, this.f1039d + '/' + b.d.y(this.f1037b.getPath())));
                        DocumentsContract.moveDocument(a2, this.f1037b, this.f1038c, k2);
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public final void finalize() {
        close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() {
        this.f1036a.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i2) {
        this.f1036a.write(i2);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i2, int i3) {
        this.f1036a.write(bArr, i2, i3);
    }
}
