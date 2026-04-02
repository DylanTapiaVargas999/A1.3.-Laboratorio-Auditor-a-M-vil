package v0;

import android.content.Context;
import android.os.Handler;
import g1.i;
import java.io.InvalidObjectException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import ru.zdevs.zarchiver.ZApp;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f2005a = true;

    /* renamed from: b  reason: collision with root package name */
    public final ConcurrentLinkedQueue<b> f2006b = new ConcurrentLinkedQueue<>();

    /* renamed from: c  reason: collision with root package name */
    public final i<c> f2007c = new i<>();

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f2008d = new ArrayList(4);

    /* renamed from: v0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0038a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ c f2009a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ b f2010b;

        public RunnableC0038a(c cVar, b bVar) {
            this.f2009a = cVar;
            this.f2010b = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f2009a.g(this.f2010b);
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        int a();
    }

    /* loaded from: classes.dex */
    public interface c {
        void g(b bVar);
    }

    public final void a(c cVar, Context context) {
        if (this.f2007c.add(cVar) && this.f2005a) {
            this.f2005a = false;
            while (!this.f2006b.isEmpty()) {
                c(this.f2006b.poll(), context);
            }
        }
    }

    public final void b(b bVar, boolean z2) {
        if (!this.f2005a) {
            c(bVar, null);
            this.f2005a = this.f2007c.isEmpty();
        }
        if (this.f2005a && !z2) {
            this.f2006b.offer(bVar);
        }
    }

    public final void c(b bVar, Context context) {
        Handler handler;
        if (bVar == null) {
            return;
        }
        try {
            handler = ZApp.f();
        } catch (InvalidObjectException unused) {
            if (context == null) {
                return;
            }
            handler = new Handler(context.getMainLooper());
        }
        Iterator<c> it = this.f2007c.iterator();
        while (it.hasNext()) {
            handler.post(new RunnableC0038a(it.next(), bVar));
        }
    }

    public final void d(c cVar) {
        this.f2007c.remove(cVar);
        this.f2005a = this.f2007c.isEmpty();
    }

    public final void e(v0.c cVar) {
        if (cVar.j() != -1) {
            synchronized (this.f2008d) {
                this.f2008d.add(cVar);
            }
        }
    }

    public final void f(int i2, int i3, int i4) {
        v0.c[] cVarArr;
        synchronized (this.f2008d) {
            if (this.f2008d.size() == 0) {
                return;
            }
            for (v0.c cVar : (v0.c[]) this.f2008d.toArray(new v0.c[0])) {
                if (cVar != null && (((i3 == 0 && cVar.j() == i2) || (i3 == 1 && cVar.j() < i2)) && (i4 == -1 || i4 == cVar.i()))) {
                    cVar.e();
                }
            }
        }
    }

    public final void g(v0.c cVar) {
        synchronized (this.f2008d) {
            this.f2008d.remove(cVar);
        }
    }
}
