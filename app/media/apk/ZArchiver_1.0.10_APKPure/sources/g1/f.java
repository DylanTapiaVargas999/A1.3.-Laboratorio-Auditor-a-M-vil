package g1;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import ru.zdevs.zarchiver.ZApp;
/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f935a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f936b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f937c = null;

    public f(Context context, Intent intent) {
        this.f935a = context;
        this.f936b = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f935a.startActivity(this.f936b);
        } catch (ActivityNotFoundException unused) {
            String str = this.f937c;
            if (str != null) {
                ZApp.j(str);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            ZApp.j("Failed to start activity: " + th.getMessage());
        }
    }
}
