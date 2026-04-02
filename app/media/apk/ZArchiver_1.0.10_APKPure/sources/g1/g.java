package g1;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import ru.zdevs.zarchiver.ZApp;
/* loaded from: classes.dex */
public final class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f938a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f939b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f940c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f941d;

    public g(Activity activity, Intent intent, int i2, String str) {
        this.f938a = activity;
        this.f939b = intent;
        this.f940c = i2;
        this.f941d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f938a.startActivityForResult(this.f939b, this.f940c);
        } catch (ActivityNotFoundException unused) {
            String str = this.f941d;
            if (str != null) {
                ZApp.j(str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            ZApp.j("Failed to start activity: " + th.getMessage());
        }
    }
}
