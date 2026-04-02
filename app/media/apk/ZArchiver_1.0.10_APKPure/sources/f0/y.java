package f0;

import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ProgressBar;
import android.widget.TextView;
import f0.i;
import ru.zdevs.zarchiver.R;
import z0.f;
/* loaded from: classes.dex */
public final class y extends i implements DialogInterface.OnCancelListener, DialogInterface.OnKeyListener {

    /* renamed from: g  reason: collision with root package name */
    public Dialog f781g;

    /* renamed from: h  reason: collision with root package name */
    public ProgressBar f782h;

    /* renamed from: i  reason: collision with root package name */
    public final int f783i;

    public y(ru.zdevs.zarchiver.d dVar, Context context, int i2, int i3) {
        this(i3, context, context.getResources().getString(i2), dVar);
    }

    @Override // f0.i
    public final void d() {
        Dialog dialog = this.f781g;
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (Exception unused) {
            }
            this.f781g = null;
        }
        f();
    }

    @Override // f0.i
    public final int k() {
        return 1;
    }

    @Override // f0.i
    public final void m(Context context, Configuration configuration) {
        int i2;
        if ((this.f783i & 1) == 0) {
            return;
        }
        try {
            Window window = this.f781g.getWindow();
            if (window == null) {
                return;
            }
            View findViewById = this.f781g.findViewById(R.id.sup_container);
            if (y0.e.b(context, true, configuration)) {
                window.setFlags(134217728, 134217728);
                int identifier = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
                if (identifier > 0) {
                    i2 = context.getResources().getDimensionPixelSize(identifier);
                } else {
                    i2 = 0;
                }
                findViewById.setPadding(0, 0, 0, i2);
                return;
            }
            window.setFlags(0, 134217728);
            findViewById.setPadding(0, 0, 0, 0);
        } catch (Exception unused) {
        }
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        i.b bVar = this.f668a;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 1) {
            onCancel(dialogInterface);
            return false;
        }
        return false;
    }

    public final void r() {
        Dialog dialog = this.f781g;
        if (dialog != null) {
            i.q(dialog);
        }
    }

    public y(int i2, Context context, String str, ru.zdevs.zarchiver.d dVar) {
        this.f673f = dVar;
        this.f783i = i2;
        if ((i2 & 1) == 0) {
            ProgressDialog progressDialog = new ProgressDialog(context);
            progressDialog.setProgressStyle(1);
            progressDialog.setIndeterminate(true);
            progressDialog.setProgressNumberFormat(null);
            progressDialog.setProgressPercentFormat(null);
            progressDialog.setTitle(R.string.app_name);
            progressDialog.setMessage(str);
            progressDialog.setCancelable(false);
            progressDialog.setOnKeyListener(this);
            progressDialog.setCanceledOnTouchOutside(false);
            this.f781g = progressDialog;
        } else {
            View inflate = LayoutInflater.from(context).inflate(R.layout.dlg_bottom_process, (ViewGroup) null, false);
            this.f782h = (ProgressBar) inflate.findViewById(R.id.progress);
            ((TextView) inflate.findViewById(R.id.title)).setText(str);
            f.a aVar = new f.a();
            aVar.f2306a = inflate;
            aVar.f2307b = false;
            aVar.f2309d = context.getResources().getDimensionPixelSize(R.dimen.bottomsheet_dlg_width);
            aVar.f2310e = 0;
            aVar.f2311f = y0.e.b(context, true, null);
            aVar.f2312g = false;
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.bottomSheetStyle, typedValue, true);
            z0.f fVar = new z0.f(context, typedValue.resourceId, aVar);
            this.f781g = fVar;
            fVar.setOnKeyListener(this);
        }
        a();
    }
}
