package com.davemorrissey.labs.subscaleview.decoder;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.ParcelFileDescriptor;
import android.system.Os;
import android.system.OsConstants;
import h.d;
import java.io.File;
import java.io.InputStream;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* loaded from: classes.dex */
public class SkiaPooledImageRegionDecoder implements d {

    /* renamed from: c  reason: collision with root package name */
    public final Bitmap.Config f352c;

    /* renamed from: d  reason: collision with root package name */
    public Context f353d;

    /* renamed from: e  reason: collision with root package name */
    public g.a f354e;

    /* renamed from: a  reason: collision with root package name */
    public a f350a = new a();

    /* renamed from: b  reason: collision with root package name */
    public final ReentrantReadWriteLock f351b = new ReentrantReadWriteLock(true);

    /* renamed from: f  reason: collision with root package name */
    public long f355f = Long.MAX_VALUE;

    /* renamed from: g  reason: collision with root package name */
    public final Point f356g = new Point(0, 0);

    /* renamed from: h  reason: collision with root package name */
    public final AtomicBoolean f357h = new AtomicBoolean(false);

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final Semaphore f358a = new Semaphore(0, true);

        /* renamed from: b  reason: collision with root package name */
        public final ConcurrentHashMap f359b = new ConcurrentHashMap();

        public static void a(a aVar) {
            synchronized (aVar) {
                while (!aVar.f359b.isEmpty()) {
                    BitmapRegionDecoder d2 = aVar.d();
                    d2.recycle();
                    aVar.f359b.remove(d2);
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
            r1.setValue(java.lang.Boolean.FALSE);
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002f, code lost:
            r4 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
            if (((java.lang.Boolean) r1.getValue()).booleanValue() == false) goto L20;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static void b(com.davemorrissey.labs.subscaleview.decoder.SkiaPooledImageRegionDecoder.a r3, android.graphics.BitmapRegionDecoder r4) {
            /*
                monitor-enter(r3)
                java.util.concurrent.ConcurrentHashMap r0 = r3.f359b     // Catch: java.lang.Throwable -> L3d
                java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L3d
                java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L3d
            Lb:
                boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L3d
                if (r1 == 0) goto L33
                java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L3d
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L3d
                java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Throwable -> L3d
                if (r4 != r2) goto Lb
                java.lang.Object r4 = r1.getValue()     // Catch: java.lang.Throwable -> L3d
                java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Throwable -> L3d
                boolean r4 = r4.booleanValue()     // Catch: java.lang.Throwable -> L3d
                if (r4 == 0) goto L31
                java.lang.Boolean r4 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L3d
                r1.setValue(r4)     // Catch: java.lang.Throwable -> L3d
                monitor-exit(r3)
                r4 = 1
                goto L35
            L31:
                monitor-exit(r3)
                goto L34
            L33:
                monitor-exit(r3)
            L34:
                r4 = 0
            L35:
                if (r4 == 0) goto L3c
                java.util.concurrent.Semaphore r3 = r3.f358a
                r3.release()
            L3c:
                return
            L3d:
                r4 = move-exception
                monitor-exit(r3)
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.davemorrissey.labs.subscaleview.decoder.SkiaPooledImageRegionDecoder.a.b(com.davemorrissey.labs.subscaleview.decoder.SkiaPooledImageRegionDecoder$a, android.graphics.BitmapRegionDecoder):void");
        }

        public static boolean c(a aVar) {
            boolean isEmpty;
            synchronized (aVar) {
                isEmpty = aVar.f359b.isEmpty();
            }
            return isEmpty;
        }

        public final BitmapRegionDecoder d() {
            this.f358a.acquireUninterruptibly();
            synchronized (this) {
                for (Map.Entry entry : this.f359b.entrySet()) {
                    if (!((Boolean) entry.getValue()).booleanValue()) {
                        entry.setValue(Boolean.TRUE);
                        return (BitmapRegionDecoder) entry.getKey();
                    }
                }
                return null;
            }
        }
    }

    public SkiaPooledImageRegionDecoder() {
        Bitmap.Config preferredBitmapConfig = g.d.getPreferredBitmapConfig();
        if (preferredBitmapConfig != null) {
            this.f352c = preferredBitmapConfig;
        } else {
            this.f352c = Bitmap.Config.RGB_565;
        }
    }

    @Override // h.d
    public final synchronized boolean a() {
        boolean z2;
        a aVar = this.f350a;
        if (aVar != null) {
            if (!a.c(aVar)) {
                z2 = true;
            }
        }
        z2 = false;
        return z2;
    }

    @Override // h.d
    public final Bitmap b(int i2, Rect rect) {
        Objects.toString(rect);
        Thread.currentThread().getName();
        int width = rect.width();
        Point point = this.f356g;
        if ((width < point.x || rect.height() < point.y) && this.f357h.compareAndSet(false, true) && this.f355f < Long.MAX_VALUE) {
            new com.davemorrissey.labs.subscaleview.decoder.a(this).start();
        }
        ReentrantReadWriteLock reentrantReadWriteLock = this.f351b;
        reentrantReadWriteLock.readLock().lock();
        try {
            a aVar = this.f350a;
            if (aVar != null) {
                BitmapRegionDecoder d2 = aVar.d();
                if (d2 != null && !d2.isRecycled()) {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = i2;
                    options.inPreferredConfig = this.f352c;
                    Bitmap decodeRegion = d2.decodeRegion(rect, options);
                    if (decodeRegion != null) {
                        a.b(this.f350a, d2);
                        return decodeRegion;
                    }
                    throw new RuntimeException("Skia image decoder returned null bitmap - image format may not be supported");
                } else if (d2 != null) {
                    a.b(this.f350a, d2);
                }
            }
            throw new IllegalStateException("Cannot decode region after decoder has been recycled");
        } finally {
            reentrantReadWriteLock.readLock().unlock();
        }
    }

    @Override // h.d
    public final synchronized void c() {
        this.f351b.writeLock().lock();
        a aVar = this.f350a;
        if (aVar != null) {
            a.a(aVar);
            this.f350a = null;
            this.f353d = null;
            this.f354e = null;
        }
        this.f351b.writeLock().unlock();
    }

    @Override // h.d
    public final Point d(Context context, g.a aVar) {
        this.f353d = context;
        this.f354e = aVar;
        e();
        return this.f356g;
    }

    public final void e() {
        BitmapRegionDecoder bitmapRegionDecoder;
        g.a aVar = this.f354e;
        if (aVar.f793d == null) {
            String str = aVar.f791b;
            long j2 = Long.MAX_VALUE;
            if (str != null) {
                bitmapRegionDecoder = BitmapRegionDecoder.newInstance(str, false);
                try {
                    File file = new File(this.f354e.f791b);
                    if (file.exists()) {
                        j2 = file.length();
                    }
                } catch (Exception unused) {
                }
            } else {
                ParcelFileDescriptor parcelFileDescriptor = aVar.f792c;
                if (parcelFileDescriptor != null) {
                    Os.lseek(parcelFileDescriptor.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                    bitmapRegionDecoder = BitmapRegionDecoder.newInstance(parcelFileDescriptor.getFileDescriptor(), false);
                    j2 = this.f354e.f794e;
                } else {
                    InputStream inputStream = null;
                    try {
                        ContentResolver contentResolver = this.f353d.getContentResolver();
                        inputStream = contentResolver.openInputStream(this.f354e.f790a);
                        BitmapRegionDecoder newInstance = BitmapRegionDecoder.newInstance(inputStream, false);
                        try {
                            AssetFileDescriptor openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(this.f354e.f790a, "r");
                            if (openAssetFileDescriptor != null) {
                                j2 = openAssetFileDescriptor.getLength();
                                openAssetFileDescriptor.close();
                            }
                        } catch (Exception unused2) {
                        }
                        bitmapRegionDecoder = newInstance;
                    } finally {
                        if (inputStream != null) {
                            m0.d.d(inputStream);
                        }
                    }
                }
            }
            this.f355f = j2;
            this.f356g.set(bitmapRegionDecoder.getWidth(), bitmapRegionDecoder.getHeight());
            this.f351b.writeLock().lock();
            try {
                a aVar2 = this.f350a;
                if (aVar2 != null) {
                    synchronized (aVar2) {
                        aVar2.f359b.put(bitmapRegionDecoder, Boolean.FALSE);
                        aVar2.f358a.release();
                    }
                }
                return;
            } finally {
                this.f351b.writeLock().unlock();
            }
        }
        throw new RuntimeException(this.f354e.f793d);
    }
}
