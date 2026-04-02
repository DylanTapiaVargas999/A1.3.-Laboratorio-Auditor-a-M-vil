package b0;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class a extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final LayoutInflater f129a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<C0001a> f130b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList<C0001a> f131c;

    /* renamed from: d  reason: collision with root package name */
    public String f132d;

    /* renamed from: b0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0001a implements Comparable<C0001a> {

        /* renamed from: a  reason: collision with root package name */
        public final PackageInfo f133a;

        /* renamed from: b  reason: collision with root package name */
        public final String f134b;

        /* renamed from: c  reason: collision with root package name */
        public Drawable f135c;

        /* renamed from: d  reason: collision with root package name */
        public final PackageManager f136d;

        public C0001a(PackageInfo packageInfo, PackageManager packageManager) {
            String str;
            this.f133a = packageInfo;
            this.f136d = packageManager;
            CharSequence loadLabel = packageInfo.applicationInfo.loadLabel(packageManager);
            if (loadLabel != null) {
                str = loadLabel.toString();
            } else {
                str = null;
            }
            this.f134b = str;
        }

        @Override // java.lang.Comparable
        public final int compareTo(C0001a c0001a) {
            String str = c0001a.f134b;
            String str2 = this.f134b;
            if (str2 == null) {
                if (str == null) {
                    return 0;
                }
                return 1;
            } else if (str == null) {
                return -1;
            } else {
                return str2.compareTo(str);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public ImageView f137a;

        /* renamed from: b  reason: collision with root package name */
        public TextView f138b;

        /* renamed from: c  reason: collision with root package name */
        public TextView f139c;
    }

    public a(Context context, ArrayList<C0001a> arrayList) {
        this.f130b = arrayList;
        this.f131c = arrayList;
        this.f129a = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f131c.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        return this.f131c.get(i2);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        Drawable drawable;
        C0001a c0001a = this.f131c.get(i2);
        if (view == null) {
            view = this.f129a.inflate(R.layout.item_simpe_desc, viewGroup, false);
            b bVar = new b();
            bVar.f137a = (ImageView) view.findViewById(R.id.icon);
            bVar.f138b = (TextView) view.findViewById(R.id.text);
            bVar.f139c = (TextView) view.findViewById(R.id.desc);
            view.setTag(bVar);
        }
        b bVar2 = (b) view.getTag();
        ImageView imageView = bVar2.f137a;
        synchronized (c0001a) {
            if (c0001a.f135c == null) {
                c0001a.f135c = c0001a.f133a.applicationInfo.loadIcon(c0001a.f136d);
            }
            drawable = c0001a.f135c;
        }
        imageView.setImageDrawable(drawable);
        y0.f.e(bVar2.f138b, c0001a.f134b, this.f132d);
        y0.f.e(bVar2.f139c, c0001a.f133a.packageName, this.f132d);
        return view;
    }
}
