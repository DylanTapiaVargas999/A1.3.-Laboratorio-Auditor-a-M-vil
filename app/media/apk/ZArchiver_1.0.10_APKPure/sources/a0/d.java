package a0;

import android.content.Intent;
import p0.a;
import ru.zdevs.zarchiver.activity.InstallApksDlg;
import ru.zdevs.zarchiver.service.ZArchiverService;
/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ru.zdevs.zarchiver.c f10a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g0.h f11b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ InstallApksDlg f12c;

    public d(InstallApksDlg installApksDlg, ru.zdevs.zarchiver.c cVar, g0.h hVar) {
        this.f12c = installApksDlg;
        this.f10a = cVar;
        this.f11b = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0.h hVar = this.f11b;
        InstallApksDlg installApksDlg = this.f12c;
        try {
            if (p0.a.l(this.f10a, hVar) == 3) {
                installApksDlg.f1426d = hVar;
                installApksDlg.f1423a = g1.h.e(installApksDlg, new Intent(installApksDlg, ZArchiverService.class), installApksDlg.f1427e);
                return;
            }
            int i2 = InstallApksDlg.f1422f;
            installApksDlg.a(null, true);
        } catch (a.C0023a e2) {
            String message = e2.getMessage();
            int i3 = InstallApksDlg.f1422f;
            installApksDlg.a(message, false);
        }
    }
}
