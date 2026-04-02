package f0;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import f0.i;
import java.util.Locale;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.ZArchiver;
/* loaded from: classes.dex */
public final class a0 extends i implements DialogInterface.OnCancelListener, DialogInterface.OnClickListener, View.OnClickListener {

    /* renamed from: g  reason: collision with root package name */
    public AlertDialog f620g;

    /* renamed from: h  reason: collision with root package name */
    public ProgressBar f621h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f622i;

    /* renamed from: j  reason: collision with root package name */
    public TextView f623j;

    /* renamed from: k  reason: collision with root package name */
    public TextView f624k;

    public a0(ru.zdevs.zarchiver.d dVar, ZArchiver zArchiver, int i2) {
        this.f673f = dVar;
        AlertDialog.Builder builder = new AlertDialog.Builder(zArchiver);
        View inflate = LayoutInflater.from(zArchiver).inflate(R.layout.dlg_progress, (ViewGroup) null, false);
        builder.setView(inflate);
        TextView textView = (TextView) inflate.findViewById(R.id.tvProgress);
        if (textView != null) {
            textView.setText(zArchiver.getResources().getString(i2));
        }
        this.f621h = (ProgressBar) inflate.findViewById(R.id.pbProgress);
        this.f622i = (TextView) inflate.findViewById(R.id.tvProgressPercent);
        this.f623j = (TextView) inflate.findViewById(R.id.tvProgressName);
        TextView textView2 = (TextView) inflate.findViewById(R.id.tvProgressCaption);
        this.f624k = textView2;
        textView2.setVisibility(8);
        y0.f.d(this.f622i);
        y0.f.d(this.f623j);
        y0.f.d(this.f624k);
        builder.setPositiveButton(R.string.BTN_HIDE, this);
        builder.setNegativeButton(R.string.BTN_CANCEL, this);
        builder.setOnCancelListener(this);
        AlertDialog create = builder.create();
        this.f620g = create;
        create.setCanceledOnTouchOutside(false);
        this.f621h.setIndeterminate(true);
        CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.cbKeepScreenOn);
        checkBox.setOnClickListener(new z(this, checkBox));
        a();
    }

    @Override // f0.i
    public final void d() {
        AlertDialog alertDialog = this.f620g;
        if (alertDialog != null) {
            try {
                alertDialog.dismiss();
            } catch (Exception unused) {
            }
            this.f620g = null;
        }
        this.f621h = null;
        this.f622i = null;
        this.f623j = null;
        this.f624k = null;
        f();
    }

    @Override // f0.i
    public final int k() {
        return 2;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        i.b bVar = this.f668a;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        i.b bVar;
        ZArchiver z2;
        ZApp zApp;
        if (i2 == -1) {
            int i3 = Build.VERSION.SDK_INT;
            boolean z3 = true;
            if (i3 >= 33 && (zApp = ZApp.f1281c) != null && zApp.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == -1) {
                z3 = false;
            }
            if (z3) {
                i.c cVar = this.f669b;
                if (cVar != null) {
                    cVar.b(this);
                }
                d();
            } else if (i3 >= 33 && (z2 = ZArchiver.z()) != null) {
                z2.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 0);
            }
        }
        if (i2 != -2 || (bVar = this.f668a) == null) {
            return;
        }
        bVar.a(this);
    }

    public final void r(int i2, int i3) {
        String format;
        float f2;
        String str;
        String str2;
        if (this.f620g != null) {
            if (i2 > 0) {
                this.f621h.setIndeterminate(false);
                if (i3 >= 0) {
                    if (i3 > 102400) {
                        f2 = i3 / 102400.0f;
                        str = u0.h.f1993e;
                    } else {
                        f2 = i3 / 100.0f;
                        str = u0.h.f1994f;
                    }
                    if (i3 < 10) {
                        str2 = "%d%%\n%.2f%s";
                    } else if (i3 < 100) {
                        str2 = "%d%%\n%.1f%s";
                    } else {
                        str2 = "%d%%\n%.0f%s";
                    }
                    format = String.format(Locale.ENGLISH, str2, Integer.valueOf(i2), Float.valueOf(f2), str);
                } else {
                    format = String.format(Locale.ENGLISH, "%d%%", Integer.valueOf(i2));
                }
                this.f622i.setText(format);
            } else {
                this.f621h.setIndeterminate(false);
                this.f622i.setText("");
            }
            this.f621h.setProgress(i2);
            this.f621h.postInvalidate();
            this.f622i.postInvalidate();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.getTag() != null) {
            onClick(this.f620g, ((Integer) view.getTag()).intValue());
        }
    }
}
