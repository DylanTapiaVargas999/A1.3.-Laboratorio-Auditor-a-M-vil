package r0;

import java.util.ArrayList;
import ru.zdevs.zarchiver.archiver.C2JBridge;
import ru.zdevs.zarchiver.service.ZArchiverService;
/* loaded from: classes.dex */
public final class e extends g {

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ int f1250i;

    /* renamed from: j  reason: collision with root package name */
    public Object f1251j;

    /* renamed from: k  reason: collision with root package name */
    public Object f1252k;

    /* renamed from: l  reason: collision with root package name */
    public Object f1253l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ZArchiverService zArchiverService, int i2, int i3) {
        super(zArchiverService, (byte) 8, i2);
        this.f1250i = i3;
        if (i3 != 1) {
            if (i3 != 2) {
                return;
            } else {
                super(zArchiverService, (byte) 6, i2);
                return;
            }
        }
        super(zArchiverService, (byte) 11, i2);
    }

    @Override // r0.g, r0.a
    public final void a(String str) {
        switch (this.f1250i) {
            case 2:
                String[] strArr = C2JBridge.f1464g;
                int i2 = this.f1261c;
                strArr[i2] = str;
                try {
                    this.f1259a.a(i2, str);
                    return;
                } catch (Exception unused) {
                    return;
                }
            default:
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:242:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0274  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v21, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r9v22 */
    @Override // r0.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p() {
        /*
            Method dump skipped, instructions count: 1222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r0.e.p():void");
    }

    public final void s(int i2, String str) {
        switch (this.f1250i) {
            case 0:
                this.f1253l = str;
                this.f1262d = i2;
                return;
            default:
                ArrayList arrayList = new ArrayList(1);
                this.f1252k = arrayList;
                arrayList.add(str);
                this.f1262d = i2;
                return;
        }
    }
}
