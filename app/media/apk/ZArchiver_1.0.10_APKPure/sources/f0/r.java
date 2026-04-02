package f0;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import ru.zdevs.zarchiver.ZArchiver;
/* loaded from: classes.dex */
public final class r implements DialogInterface.OnShowListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f742a;

    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String str;
            s sVar = r.this.f742a;
            int i2 = sVar.f746i;
            String str2 = "sd_permissions.html#";
            if (i2 == 5) {
                str = "files12";
            } else if (i2 == 6) {
                str2 = "android_data_obb.html";
                str = "";
            } else {
                int i3 = sVar.f745h;
                if (i3 != 4 && i3 != 0) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        if (i3 == 1) {
                            str = "and13obb";
                        } else {
                            str = "and13data";
                        }
                    } else {
                        str = "and11data";
                    }
                } else {
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 30) {
                        str = "and11";
                    } else if (i4 == 29) {
                        str = "and10";
                    } else if (i4 >= 26) {
                        str = "and7";
                    } else {
                        str = "and5";
                    }
                }
            }
            try {
                ZArchiver z2 = ZArchiver.z();
                if (z2 != null) {
                    g1.h.d(z2, new Intent("android.intent.action.VIEW", Uri.parse("http://zdevs.ru/za/" + str2 + str)));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public r(s sVar) {
        this.f742a = sVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        AlertDialog alertDialog = this.f742a.f744g;
        y0.e.h((AlertDialog) dialogInterface, new a());
    }
}
