package n0;

import ru.zdevs.zarchiver.ZApp;
import y.a;
/* loaded from: classes.dex */
public final class e extends n0.a {

    /* renamed from: k  reason: collision with root package name */
    public static byte f1110k;

    /* renamed from: l  reason: collision with root package name */
    public static a f1111l;

    /* loaded from: classes.dex */
    public class a implements a.g {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b A[Catch: Exception -> 0x00b5, TRY_ENTER, TryCatch #7 {Exception -> 0x00b5, blocks: (B:3:0x0003, B:7:0x000a, B:9:0x000e, B:14:0x001b, B:16:0x0021, B:18:0x0025, B:19:0x002c, B:21:0x0030, B:22:0x0033, B:31:0x0048, B:32:0x004f, B:34:0x0051, B:35:0x0056, B:36:0x0057, B:39:0x005c, B:41:0x0060, B:49:0x0070, B:50:0x0077, B:52:0x0079, B:53:0x007e, B:47:0x006d, B:66:0x00a6, B:67:0x00ad, B:69:0x00af, B:70:0x00b4), top: B:82:0x0003, inners: #0, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x008b A[Catch: RemoteException -> 0x009e, Exception -> 0x00a5, TRY_LEAVE, TryCatch #2 {RemoteException -> 0x009e, blocks: (B:55:0x0085, B:57:0x008b, B:60:0x0096, B:61:0x009d), top: B:76:0x0085, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0096 A[Catch: RemoteException -> 0x009e, Exception -> 0x00a5, TRY_ENTER, TryCatch #2 {RemoteException -> 0x009e, blocks: (B:55:0x0085, B:57:0x008b, B:60:0x0096, B:61:0x009d), top: B:76:0x0085, outer: #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e() {
        /*
            r6 = this;
            r6.<init>()
            boolean r0 = y.a.f2109c     // Catch: java.lang.Exception -> Lb5
            r1 = -1
            r2 = 0
            if (r0 == 0) goto La
            goto L16
        La:
            j.c r0 = y.a.f2108b     // Catch: android.os.RemoteException -> Lae java.lang.Exception -> Lb5
            if (r0 == 0) goto La6
            boolean r0 = r0.e()     // Catch: android.os.RemoteException -> Lae java.lang.Exception -> Lb5
            y.a.f2109c = r0     // Catch: android.os.RemoteException -> Lae java.lang.Exception -> Lb5
            if (r0 == 0) goto L18
        L16:
            r0 = r2
            goto L19
        L18:
            r0 = r1
        L19:
            if (r0 == 0) goto L7f
            ru.zdevs.zarchiver.ZArchiver r0 = ru.zdevs.zarchiver.ZArchiver.z()     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto L57
            n0.e$a r0 = n0.e.f1111l     // Catch: java.lang.Exception -> Lb5
            if (r0 != 0) goto L2c
            n0.e$a r0 = new n0.e$a     // Catch: java.lang.Exception -> Lb5
            r0.<init>()     // Catch: java.lang.Exception -> Lb5
            n0.e.f1111l = r0     // Catch: java.lang.Exception -> Lb5
        L2c:
            j.c r0 = y.a.f2108b     // Catch: android.os.RemoteException -> L50 java.lang.Exception -> Lb5
            if (r0 == 0) goto L48
            r0.d()     // Catch: android.os.RemoteException -> L50 java.lang.Exception -> Lb5
            n0.e$a r0 = n0.e.f1111l     // Catch: java.lang.Exception -> Lb5
            y.a.a(r0)     // Catch: java.lang.Exception -> Lb5
            n0.e$a r0 = n0.e.f1111l     // Catch: java.lang.Exception -> L57
            monitor-enter(r0)     // Catch: java.lang.Exception -> L57
            n0.e$a r3 = n0.e.f1111l     // Catch: java.lang.Throwable -> L45
            r4 = 600000(0x927c0, double:2.964394E-318)
            r3.wait(r4)     // Catch: java.lang.Throwable -> L45
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L45
            goto L57
        L45:
            r3 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L45
            throw r3     // Catch: java.lang.Exception -> L57
        L48:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: android.os.RemoteException -> L50 java.lang.Exception -> Lb5
            java.lang.String r1 = "binder haven't been received"
            r0.<init>(r1)     // Catch: android.os.RemoteException -> L50 java.lang.Exception -> Lb5
            throw r0     // Catch: android.os.RemoteException -> L50 java.lang.Exception -> Lb5
        L50:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Exception -> Lb5
            r1.<init>(r0)     // Catch: java.lang.Exception -> Lb5
            throw r1     // Catch: java.lang.Exception -> Lb5
        L57:
            boolean r0 = y.a.f2109c     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto L5c
            goto L6a
        L5c:
            j.c r0 = y.a.f2108b     // Catch: android.os.RemoteException -> L78 java.lang.Exception -> Lb5
            if (r0 == 0) goto L70
            boolean r0 = r0.e()     // Catch: android.os.RemoteException -> L78 java.lang.Exception -> Lb5
            y.a.f2109c = r0     // Catch: android.os.RemoteException -> L78 java.lang.Exception -> Lb5
            if (r0 == 0) goto L69
            r1 = r2
        L69:
            r2 = r1
        L6a:
            if (r2 == 0) goto L7f
            r0 = 1
            r6.f1100j = r0     // Catch: java.lang.Exception -> Lb5
            return
        L70:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: android.os.RemoteException -> L78 java.lang.Exception -> Lb5
            java.lang.String r1 = "binder haven't been received"
            r0.<init>(r1)     // Catch: android.os.RemoteException -> L78 java.lang.Exception -> Lb5
            throw r0     // Catch: android.os.RemoteException -> L78 java.lang.Exception -> Lb5
        L78:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Exception -> Lb5
            r1.<init>(r0)     // Catch: java.lang.Exception -> Lb5
            throw r1     // Catch: java.lang.Exception -> Lb5
        L7f:
            java.lang.String r0 = "sh"
            java.lang.String[] r0 = new java.lang.String[]{r0}     // Catch: java.lang.Exception -> La5
            y.c r1 = new y.c     // Catch: android.os.RemoteException -> L9e java.lang.Exception -> La5
            j.c r2 = y.a.f2108b     // Catch: android.os.RemoteException -> L9e java.lang.Exception -> La5
            if (r2 == 0) goto L96
            j.a r0 = r2.h(r0)     // Catch: android.os.RemoteException -> L9e java.lang.Exception -> La5
            r1.<init>(r0)     // Catch: android.os.RemoteException -> L9e java.lang.Exception -> La5
            r6.e(r1)     // Catch: java.lang.Exception -> La5
            goto La5
        L96:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: android.os.RemoteException -> L9e java.lang.Exception -> La5
            java.lang.String r1 = "binder haven't been received"
            r0.<init>(r1)     // Catch: android.os.RemoteException -> L9e java.lang.Exception -> La5
            throw r0     // Catch: android.os.RemoteException -> L9e java.lang.Exception -> La5
        L9e:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Exception -> La5
            r1.<init>(r0)     // Catch: java.lang.Exception -> La5
            throw r1     // Catch: java.lang.Exception -> La5
        La5:
            return
        La6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: android.os.RemoteException -> Lae java.lang.Exception -> Lb5
            java.lang.String r1 = "binder haven't been received"
            r0.<init>(r1)     // Catch: android.os.RemoteException -> Lae java.lang.Exception -> Lb5
            throw r0     // Catch: android.os.RemoteException -> Lae java.lang.Exception -> Lb5
        Lae:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch: java.lang.Exception -> Lb5
            r1.<init>(r0)     // Catch: java.lang.Exception -> Lb5
            throw r1     // Catch: java.lang.Exception -> Lb5
        Lb5:
            r0 = 2
            r6.f1100j = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n0.e.<init>():void");
    }

    @Override // n0.a
    public final int d() {
        return ZApp.f1285g ? 3 : 2;
    }
}
