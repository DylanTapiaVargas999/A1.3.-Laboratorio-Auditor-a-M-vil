package b0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class d extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final LayoutInflater f156a;

    /* renamed from: b  reason: collision with root package name */
    public final Resources f157b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f158c;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList<e> f159d;

    /* renamed from: e  reason: collision with root package name */
    public final Resources.Theme f160e;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public TextView f161a;

        /* renamed from: b  reason: collision with root package name */
        public ImageView f162b;

        /* renamed from: c  reason: collision with root package name */
        public TextView f163c;

        /* renamed from: d  reason: collision with root package name */
        public TextView f164d;
    }

    public d(Context context, boolean z2, boolean z3) {
        this.f157b = context.getResources();
        this.f156a = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f158c = z3;
        ArrayList<e> d2 = s0.a.d(z2);
        if (d2.size() != 0 && !z2) {
            ArrayList<e> arrayList = new ArrayList<>(d2.size());
            this.f159d = arrayList;
            arrayList.addAll(d2);
        } else {
            this.f159d = d2;
        }
        Resources.Theme newTheme = context.getResources().newTheme();
        this.f160e = newTheme;
        newTheme.applyStyle(s0.b.f1888i, true);
    }

    public final void a(int i2) {
        Iterator<e> it = this.f159d.iterator();
        while (it.hasNext()) {
            e next = it.next();
            if (next.b(32)) {
                next.f167c = new g0.h(s0.b.f1881b[i2]);
                notifyDataSetInvalidated();
                return;
            }
        }
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f159d.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        return this.f159d.get(i2);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        Drawable drawable;
        e eVar = this.f159d.get(i2);
        if (view == null) {
            view = this.f156a.inflate(R.layout.item_favorite, viewGroup, false);
            a aVar = new a();
            aVar.f161a = (TextView) view.findViewById(R.id.text);
            aVar.f163c = (TextView) view.findViewById(R.id.desc);
            aVar.f164d = (TextView) view.findViewById(R.id.mark);
            aVar.f162b = (ImageView) view.findViewById(R.id.icon);
            view.setTag(aVar);
        }
        a aVar2 = (a) view.getTag();
        aVar2.f161a.setText(eVar.f166b);
        ImageView imageView = aVar2.f162b;
        int i3 = eVar.f165a;
        int d2 = s0.b.d();
        int b2 = y0.b.b(d2, i3);
        Resources resources = this.f157b;
        if (d2 != 4096) {
            drawable = y0.c.i(resources, this.f160e, b2);
        } else {
            drawable = resources.getDrawable(b2);
        }
        imageView.setImageDrawable(drawable);
        aVar2.f163c.setText(eVar.f167c.t());
        if (this.f158c) {
            TextView textView = aVar2.f164d;
            String str = eVar.f168d;
            if (str == null) {
                str = "";
            }
            textView.setText(str);
        }
        return view;
    }
}
