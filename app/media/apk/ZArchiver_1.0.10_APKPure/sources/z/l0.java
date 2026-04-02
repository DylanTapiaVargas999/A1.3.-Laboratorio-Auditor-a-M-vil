package z;

import android.content.ClipData;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import java.util.ArrayList;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.ZArchiver;
/* loaded from: classes.dex */
public final class l0 extends v0.c {

    /* renamed from: e  reason: collision with root package name */
    public final a f2208e;

    /* renamed from: f  reason: collision with root package name */
    public final g0.h f2209f;

    /* renamed from: g  reason: collision with root package name */
    public final long f2210g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f2211h;

    /* renamed from: i  reason: collision with root package name */
    public final int f2212i;

    /* renamed from: j  reason: collision with root package name */
    public final int f2213j;

    /* renamed from: k  reason: collision with root package name */
    public final byte f2214k;

    public l0(g0.h hVar, long j2, boolean z2, int i2, int i3, byte b2) {
        this.f2208e = null;
        this.f2209f = hVar;
        this.f2210g = j2;
        this.f2211h = z2;
        this.f2212i = i2;
        this.f2213j = i3;
        this.f2214k = b2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x007c, code lost:
        if (r3 == null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0080, code lost:
        if (r3 == null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0082, code lost:
        r3.b(null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0085, code lost:
        r3 = true;
     */
    @Override // v0.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final v0.a.b f() {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z.l0.f():v0.a$b");
    }

    @Override // v0.c
    public final int j() {
        return 111;
    }

    public final void m(String str) {
        ZArchiver z2 = ZArchiver.z();
        if (z2 == null) {
            return;
        }
        if (this.f2208e != null) {
            if (str == null) {
                str = "";
            }
            n(str);
            return;
        }
        z2.f1292h.f1530c.f1401g.e(this.f2209f, this.f2212i);
    }

    public final boolean n(String str) {
        boolean z2;
        a aVar = this.f2208e;
        int h2 = aVar.h();
        g0.h hVar = this.f2209f;
        boolean g2 = hVar.g();
        ArrayList<c0.d> arrayList = aVar.f2157a;
        if (g2 && str == null && !d0.h.d().e(hVar.f923c)) {
            for (int i2 = 0; i2 < h2; i2++) {
                if (arrayList.get(i2).f312f == 28) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return false;
                }
            }
        }
        ZArchiver z3 = ZArchiver.z();
        if (z3 == null) {
            return true;
        }
        if (h2 > 1) {
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(h2);
            for (int i3 = 0; i3 < h2; i3++) {
                Uri b2 = u0.e.b(z3, aVar.a(i3), arrayList.get(i3).f310d, str);
                if (b2 != null) {
                    arrayList2.add(b2);
                }
            }
            if (arrayList2.size() == 0) {
                ZApp.i(R.string.ERROR_UNSUPORTED_METOD);
            } else {
                Intent intent = new Intent("android.intent.action.SEND_MULTIPLE");
                intent.setFlags(268435456);
                intent.setType("*/*");
                intent.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList2);
                if (Build.VERSION.SDK_INT >= 24) {
                    ClipData clipData = new ClipData(null, new String[]{"*/*"}, new ClipData.Item((Uri) arrayList2.get(0)));
                    int size = arrayList2.size();
                    for (int i4 = 1; i4 < size; i4++) {
                        clipData.addItem(new ClipData.Item((Uri) arrayList2.get(i4)));
                    }
                    intent.setClipData(clipData);
                    intent.addFlags(1);
                }
                z3.startActivity(Intent.createChooser(intent, z3.getResources().getString(R.string.MENU_SHARE)));
            }
        } else {
            Uri b3 = u0.e.b(z3, aVar.a(0), arrayList.get(0).f310d, str);
            if (b3 != null) {
                u0.e.e(z3, b3, aVar.b(0));
            }
        }
        return true;
    }

    public l0(a aVar) {
        this.f2208e = aVar;
        this.f2209f = aVar.g();
        this.f2210g = 0L;
        this.f2211h = false;
        this.f2212i = 0;
        this.f2213j = 0;
        this.f2214k = (byte) 1;
    }
}
