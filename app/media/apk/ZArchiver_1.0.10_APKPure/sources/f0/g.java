package f0;

import android.content.Context;
import android.content.DialogInterface;
import android.widget.EditText;
import android.widget.Spinner;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class g implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText f647a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f648b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Spinner f649c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ h f650d;

    public g(h hVar, EditText editText, Context context, Spinner spinner) {
        this.f650d = hVar;
        this.f647a = editText;
        this.f648b = context;
        this.f649c = spinner;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        h hVar = this.f650d;
        if (hVar.f651g == null) {
            return;
        }
        try {
            int parseInt = Integer.parseInt(this.f647a.getText().toString());
            Spinner spinner = (Spinner) hVar.f651g.findViewById(R.id.spn_split);
            if (parseInt > 0 && spinner != null) {
                Context context = this.f648b;
                hVar.r(context, parseInt + this.f649c.getSelectedItem().toString());
            }
        } catch (Exception unused) {
        }
    }
}
