package b0;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import d0.a;
import java.util.ArrayList;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class c extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final LayoutInflater f149a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<a> f150b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    public final boolean f151c;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f152a;

        /* renamed from: b  reason: collision with root package name */
        public final String f153b;

        public a(int i2, String str) {
            this.f152a = i2;
            this.f153b = str;
        }

        public final String toString() {
            String str = this.f153b;
            int i2 = this.f152a;
            if (i2 == -1) {
                return "\n" + str + '\n';
            }
            return (i2 + 1) + "\t" + str + '\n';
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public TextView f154a;

        /* renamed from: b  reason: collision with root package name */
        public TextView f155b;
    }

    public c(Context context, a.b[] bVarArr) {
        this.f149a = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f151c = false;
        for (a.b bVar : bVarArr) {
            if (bVar != null) {
                this.f150b.add(new a(-1, b.d.y(bVar.f403b)));
                ArrayList<a.C0005a> arrayList = bVar.f404c;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (arrayList.get(i2).f400a != 0) {
                        this.f151c = true;
                    }
                    ArrayList<a> arrayList2 = this.f150b;
                    a.C0005a c0005a = arrayList.get(i2);
                    arrayList2.add(new a(i2, d0.a.e(c0005a.f400a, c0005a.f401b)));
                }
            }
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f150b.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        return this.f150b.get(i2);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        a aVar = this.f150b.get(i2);
        if (view == null) {
            view = this.f149a.inflate(R.layout.item_error, viewGroup, false);
            b bVar = new b();
            bVar.f154a = (TextView) view.findViewById(R.id.f2336n);
            bVar.f155b = (TextView) view.findViewById(R.id.text);
            view.setTag(bVar);
        }
        b bVar2 = (b) view.getTag();
        if (aVar.f152a == -1) {
            bVar2.f154a.setVisibility(8);
            bVar2.f155b.setTypeface(null, 1);
        } else {
            bVar2.f154a.setVisibility(0);
            bVar2.f154a.setText(String.valueOf(aVar.f152a + 1));
            bVar2.f155b.setTypeface(null, 0);
        }
        bVar2.f155b.setText(aVar.f153b);
        return view;
    }
}
