package ru.zdevs.zarchiver.activity;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.widget.Toast;
import f0.y;
import g0.h;
import g1.g;
import java.lang.ref.WeakReference;
import p0.a;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.service.c;
import u0.f;
/* loaded from: classes.dex */
public class InstallApksDlg extends Activity {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f1422f = 0;

    /* renamed from: a  reason: collision with root package name */
    public Handler f1423a;

    /* renamed from: b  reason: collision with root package name */
    public y f1424b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f1425c;

    /* renamed from: d  reason: collision with root package name */
    public h f1426d;

    /* renamed from: e  reason: collision with root package name */
    public final e f1427e = new e();

    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Intent f1428a;

        public a(Intent intent) {
            this.f1428a = intent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Uri data = this.f1428a.getData();
            InstallApksDlg installApksDlg = InstallApksDlg.this;
            String f2 = f.f(installApksDlg, data);
            if (f2 != null) {
                s0.b.m(installApksDlg, false, null);
                try {
                    if (!p0.a.j(new h(f2), InstallApksDlg.class)) {
                        int i2 = InstallApksDlg.f1422f;
                        installApksDlg.a(null, false);
                        return;
                    }
                    return;
                } catch (a.b e2) {
                    installApksDlg.startActivityForResult(e2.f1177a, 1203);
                    return;
                }
            }
            int i3 = InstallApksDlg.f1422f;
            installApksDlg.a("Failed to get path to the APKS/XAPK file", false);
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f1430a;

        public b(String str) {
            this.f1430a = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            InstallApksDlg installApksDlg = InstallApksDlg.this;
            p0.a.a(installApksDlg);
            int i2 = InstallApksDlg.f1422f;
            installApksDlg.a(this.f1430a, false);
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f1432a;

        public c(h hVar) {
            this.f1432a = hVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                p0.a.j(this.f1432a, InstallApksDlg.class);
            } catch (a.b unused) {
                int i2 = InstallApksDlg.f1422f;
                InstallApksDlg.this.a(null, false);
            }
        }
    }

    /* loaded from: classes.dex */
    public class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f1434a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f1435b;

        public d(String str, boolean z2) {
            this.f1434a = str;
            this.f1435b = z2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i2;
            InstallApksDlg installApksDlg = InstallApksDlg.this;
            String str = this.f1434a;
            if (str == null) {
                if (this.f1435b) {
                    i2 = R.string.MES_INSTALL_APP_DONE;
                } else {
                    i2 = R.string.MES_INSTALL_APP_FAILED;
                }
                str = installApksDlg.getString(i2);
            }
            if (str != null) {
                Toast.makeText(installApksDlg, str, 1).show();
            }
            installApksDlg.finishAndRemoveTask();
        }
    }

    /* loaded from: classes.dex */
    public class e implements ServiceConnection {
        public e() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            InstallApksDlg installApksDlg = InstallApksDlg.this;
            installApksDlg.f1425c = true;
            installApksDlg.f1423a = null;
            ru.zdevs.zarchiver.service.c asInterface = c.a.asInterface(iBinder);
            try {
                asInterface.SetSettings(s0.b.b(), s0.b.f1886g, s0.b.f1884e);
            } catch (Exception unused) {
            }
            ru.zdevs.zarchiver.c cVar = new ru.zdevs.zarchiver.c();
            cVar.f1522a = new WeakReference<>(asInterface);
            v0.c.f2012d.execute(new a0.d(installApksDlg, cVar, installApksDlg.f1426d));
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public final void a(String str, boolean z2) {
        runOnUiThread(new d(str, z2));
    }

    @Override // android.app.Activity
    public final void finishAndRemoveTask() {
        y yVar = this.f1424b;
        if (yVar != null) {
            yVar.d();
        }
        super.finishAndRemoveTask();
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        h hVar;
        if (i2 == 1203) {
            if (i3 == -1 && intent != null && (hVar = (h) intent.getParcelableExtra("apk_path")) != null) {
                v0.c.f2012d.execute(new c(hVar));
            } else {
                a(null, false);
            }
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            finishAndRemoveTask();
            return;
        }
        y yVar = new y((ru.zdevs.zarchiver.d) null, this, (int) R.string.MENU_INSTALL, 0);
        this.f1424b = yVar;
        yVar.r();
        v0.c.f2012d.execute(new a(intent));
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        Bundle extras;
        h hVar;
        boolean z2;
        y yVar;
        super.onNewIntent(intent);
        if (intent == null || !"ru.zdevs.zarchiver.APP_INSTALL_RESULT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return;
        }
        int i2 = extras.getInt("android.content.pm.extra.STATUS", -1);
        String string = extras.getString("android.content.pm.extra.STATUS_MESSAGE");
        Uri data = intent.getData();
        if (data == null) {
            hVar = null;
        } else {
            hVar = new h(data);
        }
        if (hVar != null && hVar.f923c.toLowerCase().endsWith(".xapk")) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && i2 == 0) {
            v0.c.f2012d.execute(new a0.d(this, null, hVar));
            return;
        }
        if (i2 != -1 && (yVar = this.f1424b) != null) {
            yVar.d();
        }
        if (i2 != -1) {
            if (i2 != 0) {
                if (i2 != 3) {
                    v0.c.h(new b(string));
                    return;
                } else {
                    a(null, false);
                    return;
                }
            }
            a(null, true);
            return;
        }
        Intent intent2 = (Intent) extras.get("android.intent.extra.INTENT");
        if (intent2 != null) {
            ComponentName resolveActivity = intent2.resolveActivity(getPackageManager());
            if (resolveActivity != null && (resolveActivity.getPackageName().startsWith("ru.zdevs") || resolveActivity.getClassName().startsWith("ru.zdevs"))) {
                a("Incorrect confirm pending", false);
            } else if (b.d.L(intent2.getFlags(), 3)) {
                a("Incorrect confirm pending", false);
            } else {
                v0.c.h(new g(this, intent2, 112, null));
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        Handler handler = this.f1423a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f1423a = null;
        }
        try {
            if (this.f1425c) {
                unbindService(this.f1427e);
            }
        } catch (Exception unused) {
        }
    }
}
