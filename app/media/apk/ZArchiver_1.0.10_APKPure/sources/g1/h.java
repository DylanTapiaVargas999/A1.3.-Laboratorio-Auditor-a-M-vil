package g1;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.a;
/* loaded from: classes.dex */
public final class h {

    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f942a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Intent f943b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ ServiceConnection f944c;

        public a(Context context, Intent intent, ServiceConnection serviceConnection) {
            this.f942a = context;
            this.f943b = intent;
            this.f944c = serviceConnection;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Intent intent = this.f943b;
            Context context = this.f942a;
            try {
                context.startService(intent);
                context.bindService(intent, this.f944c, 72);
            } catch (IllegalStateException e2) {
                e2.printStackTrace();
            }
        }
    }

    public static boolean a(Context context) {
        int i2 = Build.VERSION.SDK_INT;
        if (context == null) {
            context = ZApp.f1281c;
        } else {
            ZApp zApp = ZApp.f1281c;
        }
        if (context == null) {
            return true;
        }
        if (i2 >= 30 && (i2 >= 33 || !y0.e.c(context))) {
            return Environment.isExternalStorageManager();
        }
        if (context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != -1 && context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != -1) {
            return true;
        }
        return false;
    }

    public static boolean b() {
        ZApp zApp = ZApp.f1281c;
        if (zApp == null) {
            return false;
        }
        return zApp.getPackageManager().canRequestPackageInstalls();
    }

    public static void c(Context context, a.C0026a c0026a, IntentFilter intentFilter) {
        if (Build.VERSION.SDK_INT >= 26) {
            context.registerReceiver(c0026a, intentFilter, 4);
        } else {
            context.registerReceiver(c0026a, intentFilter);
        }
    }

    public static void d(Context context, Intent intent) {
        v0.c.h(new f(context, intent));
    }

    public static Handler e(Context context, Intent intent, ServiceConnection serviceConnection) {
        try {
            context.startService(intent);
            context.bindService(intent, serviceConnection, 72);
            return null;
        } catch (IllegalStateException | SecurityException unused) {
            Handler handler = new Handler(Looper.getMainLooper());
            handler.postDelayed(new a(context, intent, serviceConnection), 700L);
            return handler;
        }
    }
}
