package f0;

import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import d0.a;
import f0.i;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.ZArchiver;
/* loaded from: classes.dex */
public final class n extends i implements DialogInterface.OnClickListener, View.OnClickListener {

    /* renamed from: g  reason: collision with root package name */
    public AlertDialog f686g;

    /* loaded from: classes.dex */
    public class a implements DialogInterface.OnShowListener {

        /* renamed from: f0.n$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class View$OnClickListenerC0015a implements View.OnClickListener {
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    ZArchiver z2 = ZArchiver.z();
                    if (z2 != null) {
                        g1.h.d(z2, new Intent("android.intent.action.VIEW", Uri.parse("http://zdevs.ru/za/errors_desc.html")));
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        public a() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            n nVar = n.this;
            AlertDialog alertDialog = nVar.f686g;
            AlertDialog alertDialog2 = (AlertDialog) dialogInterface;
            Button button = alertDialog2.getButton(-2);
            if (button != null) {
                button.setOnClickListener(nVar);
            }
            y0.e.h(alertDialog2, new View$OnClickListenerC0015a());
        }
    }

    public n(ru.zdevs.zarchiver.d dVar, Context context, a.b[] bVarArr) {
        this.f673f = dVar;
        r(context, R.string.MES_END_WITH_ERROR, new b0.c(context, bVarArr));
        a();
    }

    @Override // f0.i
    public final void d() {
        AlertDialog alertDialog = this.f686g;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f686g = null;
        }
        f();
    }

    @Override // f0.i
    public final int k() {
        return 4;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        i.c cVar;
        if (i2 == -1 && (cVar = this.f669b) != null) {
            cVar.b(this);
        }
        d();
    }

    public final void r(Context context, int i2, BaseAdapter baseAdapter) {
        boolean z2;
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(i2);
        View inflate = LayoutInflater.from(context).inflate(R.layout.dlg_errors, (ViewGroup) null, false);
        builder.setView(inflate);
        ListView listView = (ListView) inflate.findViewById(R.id.lvErrors);
        listView.setAdapter((ListAdapter) baseAdapter);
        y0.e.j(listView);
        builder.setPositiveButton(R.string.BTN_OK, this);
        builder.setNegativeButton(R.string.BTN_COPY, this);
        if ((baseAdapter instanceof b0.c) && ((b0.c) baseAdapter).f151c) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            builder.setNeutralButton("help", (DialogInterface.OnClickListener) null);
        }
        AlertDialog create = builder.create();
        this.f686g = create;
        create.setCanceledOnTouchOutside(false);
        this.f686g.setOnShowListener(new a());
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ClipboardManager clipboardManager;
        AlertDialog alertDialog = this.f686g;
        if (alertDialog == null || (clipboardManager = (ClipboardManager) alertDialog.getContext().getSystemService("clipboard")) == null) {
            return;
        }
        BaseAdapter baseAdapter = (BaseAdapter) ((ListView) this.f686g.findViewById(R.id.lvErrors)).getAdapter();
        StringBuilder sb = new StringBuilder();
        int count = baseAdapter.getCount();
        for (int i2 = 0; i2 < count; i2++) {
            sb.append(baseAdapter.getItem(i2).toString());
        }
        try {
            clipboardManager.setPrimaryClip(ClipData.newPlainText("ZA Errors", sb.length() > 1 ? sb.substring(1) : ""));
            if (Build.VERSION.SDK_INT < 33) {
                ZApp.i(R.string.MES_COPIED);
            }
        } catch (SecurityException unused) {
            ZApp.j("SecurityException");
        }
    }

    public n(ru.zdevs.zarchiver.d dVar, ZArchiver zArchiver, d0.i[] iVarArr) {
        this.f673f = dVar;
        r(zArchiver, iVarArr.length > 1 ? R.string.MES_SUCESSFUL_TESTS : R.string.MES_SUCESSFUL_TEST, new b0.k(zArchiver, iVarArr));
        a();
    }
}
