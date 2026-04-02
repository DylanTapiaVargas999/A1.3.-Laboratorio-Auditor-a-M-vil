package y;

import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import j.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static IBinder f2107a = null;

    /* renamed from: b  reason: collision with root package name */
    public static j.c f2108b = null;

    /* renamed from: c  reason: collision with root package name */
    public static boolean f2109c = false;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f2110d = false;

    /* renamed from: e  reason: collision with root package name */
    public static final BinderC0041a f2111e = new BinderC0041a();

    /* renamed from: f  reason: collision with root package name */
    public static final b f2112f = new b();

    /* renamed from: g  reason: collision with root package name */
    public static final ArrayList f2113g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    public static final ArrayList f2114h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public static final ArrayList f2115i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    public static final Handler f2116j = new Handler(Looper.getMainLooper());

    /* renamed from: y.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class BinderC0041a extends j.b {
    }

    /* loaded from: classes.dex */
    public class b implements IBinder.DeathRecipient {
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            a.d(null, null);
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ d f2117a;

        public c(d dVar) {
            this.f2117a = dVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((f) this.f2117a.f2118a).a();
        }
    }

    /* loaded from: classes.dex */
    public static class d<T> {

        /* renamed from: a  reason: collision with root package name */
        public final T f2118a;

        /* renamed from: b  reason: collision with root package name */
        public final Handler f2119b;

        public d() {
            throw null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public d(Object obj) {
            this.f2118a = obj;
            this.f2119b = null;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (Objects.equals(this.f2118a, dVar.f2118a) && Objects.equals(this.f2119b, dVar.f2119b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.f2118a, this.f2119b);
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void a();
    }

    /* loaded from: classes.dex */
    public interface f {
        void a();
    }

    /* loaded from: classes.dex */
    public interface g {
    }

    public static void a(g gVar) {
        synchronized (f2113g) {
            f2115i.add(new d(gVar));
        }
    }

    public static boolean b(IBinder iBinder, String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
            BinderC0041a binderC0041a = f2111e;
            binderC0041a.getClass();
            obtain.writeStrongBinder(binderC0041a);
            obtain.writeString(str);
            boolean transact = iBinder.transact(14, obtain, obtain2, 0);
            obtain2.readException();
            return transact;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public static boolean c(IBinder iBinder, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("shizuku:attach-api-version", 13);
        bundle.putString("shizuku:attach-package-name", str);
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
            BinderC0041a binderC0041a = f2111e;
            binderC0041a.getClass();
            obtain.writeStrongBinder(binderC0041a);
            obtain.writeInt(1);
            bundle.writeToParcel(obtain, 0);
            boolean transact = iBinder.transact(18, obtain, obtain2, 0);
            obtain2.readException();
            return transact;
        } finally {
            obtain2.recycle();
            obtain.recycle();
        }
    }

    public static void d(IBinder iBinder, String str) {
        j.c c0020a;
        IBinder iBinder2 = f2107a;
        if (iBinder2 == iBinder) {
            return;
        }
        if (iBinder == null) {
            f2107a = null;
            f2108b = null;
            synchronized (f2113g) {
                Iterator it = f2114h.iterator();
                while (it.hasNext()) {
                    d dVar = (d) it.next();
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        ((e) dVar.f2118a).a();
                    } else {
                        f2116j.post(new y.b(dVar));
                    }
                }
            }
            return;
        }
        if (iBinder2 != null) {
            iBinder2.unlinkToDeath(f2112f, 0);
        }
        f2107a = iBinder;
        int i2 = c.a.f968a;
        IInterface queryLocalInterface = iBinder.queryLocalInterface("moe.shizuku.server.IShizukuService");
        if (queryLocalInterface != null && (queryLocalInterface instanceof j.c)) {
            c0020a = (j.c) queryLocalInterface;
        } else {
            c0020a = new c.a.C0020a(iBinder);
        }
        f2108b = c0020a;
        try {
            f2107a.linkToDeath(f2112f, 0);
        } catch (Throwable unused) {
            Log.i("ShizukuApplication", "attachApplication");
        }
        try {
            if (!c(f2107a, str) && !b(f2107a, str)) {
                f2110d = true;
            }
            Log.i("ShizukuApplication", "attachApplication");
        } catch (Throwable th) {
            Log.w("ShizukuApplication", Log.getStackTraceString(th));
        }
        if (f2110d) {
            e();
        }
    }

    public static void e() {
        ArrayList arrayList = f2113g;
        synchronized (arrayList) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                d dVar = (d) it.next();
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    ((f) dVar.f2118a).a();
                } else {
                    f2116j.post(new c(dVar));
                }
            }
        }
    }
}
