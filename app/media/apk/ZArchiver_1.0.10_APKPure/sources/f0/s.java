package f0;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.storage.StorageVolume;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZArchiver;
import w0.c;
/* loaded from: classes.dex */
public final class s extends i implements DialogInterface.OnClickListener {

    /* renamed from: g  reason: collision with root package name */
    public AlertDialog f744g;

    /* renamed from: h  reason: collision with root package name */
    public final int f745h;

    /* renamed from: i  reason: collision with root package name */
    public int f746i;

    /* renamed from: j  reason: collision with root package name */
    public final c.a f747j;

    /* renamed from: k  reason: collision with root package name */
    public final String f748k;

    /* renamed from: l  reason: collision with root package name */
    public final int f749l;

    /* renamed from: m  reason: collision with root package name */
    public StorageVolume f750m;

    public s(ru.zdevs.zarchiver.d dVar, Context context, int i2, int i3, c.a aVar, int i4, String str) {
        String str2;
        this.f673f = dVar;
        this.f746i = i4;
        this.f745h = i4;
        this.f747j = aVar;
        this.f748k = str;
        this.f749l = i2 == 0 ? i3 == 0 ? 105 : 106 : i2;
        this.f750m = null;
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        View inflate = LayoutInflater.from(context).inflate(R.layout.dlg_fix_sd, (ViewGroup) null, false);
        builder.setView(inflate);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.cbDontShow);
        TextView textView = (TextView) inflate.findViewById(R.id.text);
        builder.setPositiveButton(R.string.BTN_OK, this);
        boolean z2 = true;
        if (i4 != 1 && i4 != 2 && i4 != 3) {
            if (i4 == 4 && Build.VERSION.SDK_INT >= 30) {
                checkBox.setVisibility(8);
                builder.setTitle(R.string.app_name);
                textView.setText(context.getString(R.string.FSD_ACCESS_TO_ALL_STORAGE));
            } else if (i4 == 0) {
                int i5 = Build.VERSION.SDK_INT;
                builder.setNegativeButton(R.string.BTN_CANCEL, this);
                builder.setTitle(R.string.FSD_TTL_FIX_SD);
                if (aVar == null) {
                    d();
                    a();
                }
                if (i5 >= 24) {
                    Object obj = aVar.f2057e;
                    if (obj instanceof StorageVolume) {
                        this.f750m = (StorageVolume) obj;
                    }
                }
                if (aVar.f2053a != null) {
                    str2 = "[" + aVar.f2053a + "]";
                } else {
                    str2 = "";
                }
                if (this.f750m != null && i5 < 29) {
                    textView.setText(context.getString(R.string.FSD_ALLOW_ACCESS_TO_EXT_SD).replace("%1", str2));
                } else {
                    textView.setText(context.getString(R.string.FSD_SELECT_PATH_TO_EXT_SD).replace("%1", str2));
                }
            }
        } else {
            builder.setNegativeButton(R.string.BTN_CANCEL, this);
            builder.setTitle(R.string.app_name);
            if (i4 == 1) {
                textView.setText(context.getString(R.string.FSD_ACCESS_TO_OBB_FOLDER));
            } else {
                int c2 = w0.g.c(context);
                if (c2 == 0) {
                    String str3 = (aVar == null || !b.d.K(aVar.f2058f, 2)) ? "PHONE/" : "SD/";
                    textView.setText(context.getString(R.string.FSD_SELECT_PATH_TO_EXT_SD).replace("%1", str3 + str));
                } else {
                    boolean z3 = c2 == 2;
                    StringBuilder sb = new StringBuilder();
                    sb.append(context.getString(R.string.FSD_ACCESS_FILES_DENIED));
                    sb.append(" ");
                    sb.append(context.getString(z3 ? R.string.FSD_REMOVE_FILES_UPDATE : R.string.FSD_USE_ROOT));
                    textView.setText(sb.toString());
                    this.f746i = z3 ? 5 : 6;
                }
            }
            if (this.f746i != 3) {
                checkBox.setVisibility(8);
            }
        }
        if (Build.VERSION.SDK_INT >= 30 && (i4 == 2 || i4 == 3)) {
            MenuItem findItem = y0.e.g(builder, R.string.FSD_TTL_FIX_SD, R.menu.menu_sd_fix, new q(this)).findItem(R.id.bForceSelect);
            int i6 = this.f746i;
            if (i6 != 6 && i6 != 5) {
                z2 = false;
            }
            findItem.setVisible(z2);
        }
        builder.setView(inflate);
        builder.setCancelable(false);
        builder.setNeutralButton("help", (DialogInterface.OnClickListener) null);
        AlertDialog create = builder.create();
        this.f744g = create;
        create.setCanceledOnTouchOutside(false);
        this.f744g.setOnShowListener(new r(this));
        a();
    }

    public static void r(ru.zdevs.zarchiver.d dVar, Context context, int i2, int i3, c.a aVar, int i4, String str) {
        ZArchiver z2;
        if (i4 == 3 && !s0.b.h(256) && w0.g.c(context) == 0 && (z2 = ZArchiver.z()) != null) {
            if (i2 == 0) {
                if (i3 == 0) {
                    i2 = 105;
                } else {
                    i2 = 106;
                }
            }
            w0.g.h(z2, aVar, str, i2);
            return;
        }
        AlertDialog alertDialog = new s(dVar, context, i2, i3, aVar, i4, str).f744g;
        if (alertDialog != null) {
            i.q(alertDialog);
        }
    }

    @Override // f0.i
    public final void d() {
        AlertDialog alertDialog = this.f744g;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f744g = null;
        }
        f();
    }

    @Override // f0.i
    public final int k() {
        return 4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0130, code lost:
        if (r1.contains("~!@" + r8.a() + "~!@") == false) goto L57;
     */
    @Override // android.content.DialogInterface.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onClick(android.content.DialogInterface r8, int r9) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.s.onClick(android.content.DialogInterface, int):void");
    }
}
