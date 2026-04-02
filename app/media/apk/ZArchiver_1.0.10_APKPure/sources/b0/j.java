package b0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import java.util.ArrayList;
/* loaded from: classes.dex */
public final class j extends BaseAdapter implements SpinnerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final LayoutInflater f192a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f193b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f194c = new ArrayList();

    public j(Context context) {
        this.f192a = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public final void a(String str) {
        this.f193b.add(str);
        this.f194c.add(Boolean.TRUE);
    }

    public final void b(int i2) {
        ArrayList arrayList = this.f194c;
        if (i2 >= arrayList.size()) {
            return;
        }
        arrayList.set(i2, Boolean.FALSE);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f193b.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f192a.inflate(17367049, viewGroup, false);
        }
        ((TextView) view).setText((CharSequence) this.f193b.get(i2));
        view.setEnabled(isEnabled(i2));
        return view;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        return this.f193b.get(i2);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f192a.inflate(17367048, viewGroup, false);
        }
        ((TextView) view).setText((CharSequence) this.f193b.get(i2));
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i2) {
        return ((Boolean) this.f194c.get(i2)).booleanValue();
    }
}
