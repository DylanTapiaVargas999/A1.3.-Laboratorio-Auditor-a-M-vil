package g;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f790a;

    /* renamed from: b  reason: collision with root package name */
    public final String f791b;

    /* renamed from: c  reason: collision with root package name */
    public final ParcelFileDescriptor f792c;

    /* renamed from: d  reason: collision with root package name */
    public final String f793d;

    /* renamed from: e  reason: collision with root package name */
    public long f794e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f795f;

    public a(Uri uri, String str, ParcelFileDescriptor parcelFileDescriptor) {
        this.f790a = uri;
        this.f791b = str;
        this.f792c = parcelFileDescriptor;
        this.f793d = null;
        this.f795f = true;
        this.f794e = -1L;
    }

    public a(String str) {
        this.f790a = null;
        this.f791b = null;
        this.f793d = str;
        this.f792c = null;
        this.f795f = true;
        this.f794e = -1L;
    }
}
