package v0;

import android.content.Context;
import java.util.concurrent.Callable;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import u0.d;
import v0.a;
/* loaded from: classes.dex */
public abstract class c implements Callable<a.b>, d {

    /* renamed from: d  reason: collision with root package name */
    public static final ThreadPoolExecutor f2012d = new ThreadPoolExecutor(0, 5, 3, TimeUnit.SECONDS, new SynchronousQueue());

    /* renamed from: a  reason: collision with root package name */
    public a f2013a;

    /* renamed from: b  reason: collision with root package name */
    public b f2014b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicBoolean f2015c = new AtomicBoolean();

    public static void h(Runnable runnable) {
        try {
            f2012d.execute(runnable);
        } catch (RejectedExecutionException unused) {
            runnable.run();
        }
    }

    @Override // java.util.concurrent.Callable
    public final a.b call() {
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        try {
            currentThread.setName("ZAsyncTask[" + j() + "]");
            a.b f2 = f();
            currentThread.setName(name);
            a aVar = this.f2013a;
            if (aVar != null) {
                aVar.g(this);
            }
            return f2;
        } catch (Throwable th) {
            currentThread.setName(name);
            a aVar2 = this.f2013a;
            if (aVar2 != null) {
                synchronized (aVar2.f2008d) {
                    aVar2.f2008d.remove(this);
                }
            }
            throw th;
        }
    }

    public void e() {
        this.f2015c.set(true);
        b bVar = this.f2014b;
        if (bVar != null) {
            bVar.cancel(true);
        }
        a aVar = this.f2013a;
        if (aVar != null) {
            synchronized (aVar.f2008d) {
                aVar.f2008d.remove(this);
            }
        }
    }

    public abstract a.b f();

    public final void g(Context context, a aVar) {
        try {
            this.f2013a = aVar;
            this.f2014b = new b(this, this);
            l(context);
            f2012d.execute(this.f2014b);
            a aVar2 = this.f2013a;
            if (aVar2 != null) {
                aVar2.e(this);
            }
        } catch (RejectedExecutionException unused) {
            k();
        } catch (Exception unused2) {
        }
    }

    public int i() {
        return -1;
    }

    @Override // u0.d
    public final boolean isCancelled() {
        return this.f2015c.get();
    }

    public int j() {
        return -1;
    }

    public void k() {
    }

    public void l(Context context) {
    }
}
