package ru.zdevs.zarchiver;

import android.content.ContentResolver;
import android.provider.DocumentsContract;
import g0.h;
import ru.zdevs.zarchiver.a;
import v0.a;
import z.p;
import z.z;
/* loaded from: classes.dex */
public final class e extends v0.c {

    /* renamed from: e  reason: collision with root package name */
    public final ContentResolver f1535e;

    /* renamed from: f  reason: collision with root package name */
    public final a.b f1536f;

    /* renamed from: g  reason: collision with root package name */
    public final int f1537g;

    /* renamed from: h  reason: collision with root package name */
    public final int f1538h;

    public e(ContentResolver contentResolver, a.b bVar, int i2, int i3) {
        this.f1535e = contentResolver;
        this.f1536f = bVar;
        this.f1537g = i2;
        this.f1538h = i3;
    }

    @Override // v0.c
    public final a.b f() {
        ContentResolver contentResolver = this.f1535e;
        int i2 = this.f1537g;
        a.b bVar = this.f1536f;
        try {
            if (i2 == 109) {
                DocumentsContract.deleteDocument(contentResolver, bVar.f1406c);
            } else {
                DocumentsContract.renameDocument(contentResolver, bVar.f1406c, bVar.f1405b);
            }
            if (i2 != 109 && i2 != 110) {
                return new p(new h("file", b.d.i(bVar.f1404a, bVar.f1405b)));
            }
            return new z(this.f1538h);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // v0.c
    public final int j() {
        return 112;
    }
}
