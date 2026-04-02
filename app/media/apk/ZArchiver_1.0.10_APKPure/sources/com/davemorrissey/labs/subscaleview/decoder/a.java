package com.davemorrissey.labs.subscaleview.decoder;
/* loaded from: classes.dex */
public final class a extends Thread {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SkiaPooledImageRegionDecoder f360a;

    public a(SkiaPooledImageRegionDecoder skiaPooledImageRegionDecoder) {
        this.f360a = skiaPooledImageRegionDecoder;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f A[SYNTHETIC] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r7 = this;
        L0:
            com.davemorrissey.labs.subscaleview.decoder.SkiaPooledImageRegionDecoder r0 = r7.f360a
            com.davemorrissey.labs.subscaleview.decoder.SkiaPooledImageRegionDecoder$a r1 = r0.f350a
            if (r1 == 0) goto L6f
            monitor-enter(r1)
            java.util.concurrent.ConcurrentHashMap r2 = r1.f359b     // Catch: java.lang.Throwable -> L6c
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L6c
            monitor-exit(r1)
            com.davemorrissey.labs.subscaleview.decoder.SkiaPooledImageRegionDecoder r1 = r7.f360a
            long r3 = r1.f355f
            r1 = 4
            if (r2 < r1) goto L16
            goto L4d
        L16:
            long r5 = (long) r2
            long r5 = r5 * r3
            r3 = 20971520(0x1400000, double:1.03613076E-316)
            int r1 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r1 <= 0) goto L20
            goto L4d
        L20:
            java.lang.Runtime r1 = java.lang.Runtime.getRuntime()
            int r1 = r1.availableProcessors()
            if (r2 < r1) goto L32
            java.lang.Runtime r0 = java.lang.Runtime.getRuntime()
            r0.availableProcessors()
            goto L4d
        L32:
            android.content.Context r0 = r0.f353d
            java.lang.String r1 = "activity"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.app.ActivityManager r0 = (android.app.ActivityManager) r0
            r1 = 1
            if (r0 == 0) goto L4a
            android.app.ActivityManager$MemoryInfo r2 = new android.app.ActivityManager$MemoryInfo
            r2.<init>()
            r0.getMemoryInfo(r2)
            boolean r0 = r2.lowMemory
            goto L4b
        L4a:
            r0 = r1
        L4b:
            if (r0 == 0) goto L4f
        L4d:
            r1 = 0
            goto L53
        L4f:
            r2 = 1048576(0x100000, double:5.180654E-318)
            long r5 = r5 / r2
        L53:
            if (r1 == 0) goto L6f
            com.davemorrissey.labs.subscaleview.decoder.SkiaPooledImageRegionDecoder r0 = r7.f360a     // Catch: java.lang.Exception -> L67
            com.davemorrissey.labs.subscaleview.decoder.SkiaPooledImageRegionDecoder$a r0 = r0.f350a     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L0
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L67
            com.davemorrissey.labs.subscaleview.decoder.SkiaPooledImageRegionDecoder r0 = r7.f360a     // Catch: java.lang.Exception -> L67
            r0.e()     // Catch: java.lang.Exception -> L67
            java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L67
            goto L0
        L67:
            r0 = move-exception
            r0.getMessage()
            goto L0
        L6c:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L6f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.davemorrissey.labs.subscaleview.decoder.a.run():void");
    }
}
