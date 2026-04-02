package r0;

import android.system.Os;
import java.util.List;
import ru.zdevs.zarchiver.service.ZArchiverService;
/* loaded from: classes.dex */
public final class f extends g {

    /* renamed from: i  reason: collision with root package name */
    public List<g0.h> f1254i;

    /* renamed from: j  reason: collision with root package name */
    public List<String> f1255j;

    /* renamed from: k  reason: collision with root package name */
    public List<String> f1256k;

    /* renamed from: l  reason: collision with root package name */
    public List<g0.h> f1257l;

    /* renamed from: m  reason: collision with root package name */
    public List<String> f1258m;

    public f(ZArchiverService zArchiverService, int i2) {
        super(zArchiverService, (byte) 1, i2);
    }

    @Override // r0.g, r0.a
    public final void a(String str) {
    }

    @Override // r0.g, r0.a
    public final void c(long j2) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01fd  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r4v29 */
    @Override // r0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p() {
        /*
            Method dump skipped, instructions count: 1198
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.f.p():void");
    }

    public final String s(boolean z2) {
        long j2;
        List<String> list = this.f1256k;
        if (list == null) {
            return null;
        }
        String str = list.get(0);
        if (!str.isEmpty() && str.charAt(0) == '\\') {
            str = str.substring(1);
        }
        if (!z2) {
            return str;
        }
        try {
            j2 = Os.lstat(str).st_size;
        } catch (Exception unused) {
            j2 = -1;
        }
        if (j2 <= 0) {
            return null;
        }
        return str;
    }
}
