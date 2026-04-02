package f0;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.Spinner;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class e implements AdapterView.OnItemSelectedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f645a;

    public e(h hVar) {
        this.f645a = hVar;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView<?> adapterView, View view, int i2, long j2) {
        AlertDialog alertDialog;
        h hVar = this.f645a;
        if (i2 == hVar.f656l && (alertDialog = hVar.f651g) != null) {
            Context context = alertDialog.getContext();
            hVar.getClass();
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle(R.string.app_name);
            View inflate = LayoutInflater.from(context).inflate(R.layout.dlg_split_size, (ViewGroup) null, false);
            Spinner spinner = (Spinner) inflate.findViewById(R.id.spSplitSize);
            spinner.setSelection(2);
            builder.setView(inflate);
            builder.setPositiveButton(R.string.BTN_OK, new g(hVar, (EditText) inflate.findViewById(R.id.etSplitSize), context, spinner));
            AlertDialog create = builder.create();
            create.show();
            create.setCanceledOnTouchOutside(false);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView<?> adapterView) {
    }
}
