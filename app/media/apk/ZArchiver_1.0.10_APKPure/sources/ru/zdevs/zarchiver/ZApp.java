package ru.zdevs.zarchiver;

import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import java.io.InvalidObjectException;
import rikka.shizuku.ShizukuProvider;
import ru.zdevs.zarchiver.service.ZArchiverClearTemp;
import u0.h;
/* loaded from: classes.dex */
public class ZApp extends Application {

    /* renamed from: c  reason: collision with root package name */
    public static volatile ZApp f1281c;

    /* renamed from: d  reason: collision with root package name */
    public static final Object f1282d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public static Toast f1283e;

    /* renamed from: f  reason: collision with root package name */
    public static ContentResolver f1284f;

    /* renamed from: g  reason: collision with root package name */
    public static final boolean f1285g;

    /* renamed from: a  reason: collision with root package name */
    public Handler f1286a;

    /* renamed from: b  reason: collision with root package name */
    public PendingIntent f1287b;

    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f1288a;

        /* renamed from: ru.zdevs.zarchiver.ZApp$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0025a implements x0.a {
        }

        public a(String str) {
            this.f1288a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Toast makeText;
            if (Build.VERSION.SDK_INT == 25) {
                ZApp zApp = ZApp.f1281c;
                String str = this.f1288a;
                int i2 = x0.c.f2105b;
                Toast makeText2 = Toast.makeText(zApp, str, 0);
                x0.c.a(makeText2.getView(), new x0.b(zApp, makeText2));
                makeText = new x0.c(zApp, makeText2);
                C0025a c0025a = new C0025a();
                Context context = makeText.getView().getContext();
                if (context instanceof x0.b) {
                    ((x0.b) context).f2101b = c0025a;
                }
            } else {
                makeText = Toast.makeText(ZApp.f1281c, this.f1288a, 0);
            }
            synchronized (ZApp.f1282d) {
                Toast toast = ZApp.f1283e;
                if (toast != null) {
                    toast.cancel();
                }
                ZApp.f1283e = makeText;
                makeText.show();
            }
        }
    }

    static {
        boolean z2;
        String str;
        boolean F = b.d.F("ru.zdevs.zarchiver");
        f1285g = F;
        if (!F) {
            String processName = getProcessName();
            if (processName != null && processName.indexOf(58) != -1) {
                z2 = false;
            } else {
                z2 = true;
            }
            boolean z3 = ShizukuProvider.f1279a;
            StringBuilder sb = new StringBuilder("Enable built-in multi-process support (from ");
            if (z2) {
                str = "provider process";
            } else {
                str = "non-provider process";
            }
            sb.append(str);
            sb.append(")");
            Log.d("ShizukuProvider", sb.toString());
            ShizukuProvider.f1280b = z2;
            ShizukuProvider.f1279a = true;
        }
    }

    public static ContentResolver a() {
        ContentResolver contentResolver = f1284f;
        if (contentResolver != null) {
            return contentResolver;
        }
        throw new RuntimeException("ContentResolver is NULL");
    }

    public static ContentResolver b(Context context) {
        if (f1284f == null) {
            f1284f = context.getApplicationContext().getContentResolver();
        }
        return f1284f;
    }

    public static Context c(Context context) {
        if (f1281c == null) {
            return context;
        }
        return f1281c;
    }

    public static ZApp d() {
        return f1281c;
    }

    public static ZApp e() {
        if (f1281c != null) {
            return f1281c;
        }
        throw new InvalidObjectException("App context is NULL");
    }

    public static Handler f() {
        if (f1281c != null) {
            return f1281c.f1286a;
        }
        throw new InvalidObjectException("App context is NULL");
    }

    public static void g() {
        synchronized (f1282d) {
            Toast toast = f1283e;
            if (toast != null) {
                toast.cancel();
                f1283e = null;
            }
        }
    }

    public static String getProcessName() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            return (String) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void i(int i2) {
        if (f1281c == null) {
            return;
        }
        try {
            j(f1281c.getResources().getString(i2));
        } catch (Exception unused) {
        }
    }

    public static void j(String str) {
        try {
            if (h.e(str)) {
                return;
            }
            f().post(new a(str));
        } catch (Exception unused) {
        }
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        f1281c = this;
        super.attachBaseContext(context);
    }

    public final void h() {
        AlarmManager alarmManager = (AlarmManager) getSystemService("alarm");
        if (alarmManager == null) {
            return;
        }
        PendingIntent pendingIntent = this.f1287b;
        if (pendingIntent == null) {
            this.f1287b = PendingIntent.getService(this, 0, new Intent(this, ZArchiverClearTemp.class), 301989888);
        } else {
            alarmManager.cancel(pendingIntent);
        }
        alarmManager.set(1, System.currentTimeMillis() + 10800000, this.f1287b);
    }

    @Override // android.app.Application
    public final void onCreate() {
        boolean z2;
        f1281c = this;
        this.f1286a = new Handler(Looper.getMainLooper());
        f1284f = getContentResolver();
        String processName = getProcessName();
        if (processName == null || processName.indexOf(58) == -1) {
            if (Build.VERSION.SDK_INT >= 26) {
                z2 = true;
            } else {
                z2 = false;
            }
            b.d.h(this, ".activity.InstallApksDlg", z2);
            b.d.h(this, ".provider.PluginFileProvider", z2);
            s0.b.m(this, true, null);
        }
        if (!f1285g) {
            ShizukuProvider.a(this);
        }
        super.onCreate();
    }

    @Override // android.app.Application
    public final void onTerminate() {
        super.onTerminate();
        g();
        d0.h hVar = d0.h.f444d;
        if (hVar != null) {
            hVar.a();
        }
        d0.h.f444d = null;
        e0.a aVar = e0.a.f533e;
        if (aVar != null) {
            aVar.a();
        }
        e0.a.f533e = null;
        f1281c = this;
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        if (i2 >= 40) {
            e0.a.m().a();
        }
        super.onTrimMemory(i2);
    }
}
