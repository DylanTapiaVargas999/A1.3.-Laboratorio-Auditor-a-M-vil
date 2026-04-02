package b0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class i extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final LayoutInflater f179a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<a> f180b;

    /* loaded from: classes.dex */
    public static final class a implements Comparable<a> {

        /* renamed from: a  reason: collision with root package name */
        public final Intent f181a;

        /* renamed from: b  reason: collision with root package name */
        public final ResolveInfo f182b;

        /* renamed from: c  reason: collision with root package name */
        public final String f183c;

        /* renamed from: d  reason: collision with root package name */
        public Drawable f184d;

        /* renamed from: e  reason: collision with root package name */
        public String f185e;

        /* renamed from: f  reason: collision with root package name */
        public String f186f;

        /* renamed from: g  reason: collision with root package name */
        public boolean f187g = false;

        /* renamed from: h  reason: collision with root package name */
        public final PackageManager f188h;

        public a(Intent intent, ResolveInfo resolveInfo, PackageManager packageManager) {
            String str;
            this.f181a = intent;
            this.f182b = resolveInfo;
            this.f188h = packageManager;
            CharSequence loadLabel = resolveInfo.loadLabel(packageManager);
            if (loadLabel != null) {
                str = loadLabel.toString();
            } else {
                str = null;
            }
            this.f183c = str;
        }

        public final String a() {
            int lastIndexOf;
            if (this.f185e == null) {
                String str = this.f182b.activityInfo.name;
                if (str != null && (lastIndexOf = str.lastIndexOf(46)) > 0) {
                    str = str.substring(lastIndexOf + 1);
                }
                this.f185e = str;
            }
            return this.f185e;
        }

        public final synchronized Drawable b() {
            if (this.f184d == null) {
                this.f184d = this.f182b.activityInfo.loadIcon(this.f188h);
            }
            return this.f184d;
        }

        public final String c() {
            Uri data;
            if (this.f186f == null && (data = this.f181a.getData()) != null) {
                this.f186f = data.getScheme();
            }
            return this.f186f;
        }

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            a aVar2 = aVar;
            boolean z2 = this.f187g;
            int i2 = -1;
            if (z2 && !aVar2.f187g) {
                return -1;
            }
            if (!z2 && aVar2.f187g) {
                return 1;
            }
            String str = aVar2.f183c;
            String str2 = this.f183c;
            if (str2 == null) {
                if (str == null) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            } else if (str != null) {
                i2 = str2.compareTo(str);
            }
            if (i2 == 0) {
                i2 = a().compareTo(aVar2.a());
            }
            if (i2 == 0) {
                return c().compareTo(aVar2.c());
            }
            return i2;
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public ImageView f189a;

        /* renamed from: b  reason: collision with root package name */
        public TextView f190b;

        /* renamed from: c  reason: collision with root package name */
        public TextView f191c;
    }

    public i(Context context, ArrayList<a> arrayList) {
        this.f180b = arrayList;
        this.f179a = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f180b.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i2) {
        return this.f180b.get(i2);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        a aVar = this.f180b.get(i2);
        if (view == null) {
            view = this.f179a.inflate(R.layout.item_application, viewGroup, false);
            b bVar = new b();
            bVar.f189a = (ImageView) view.findViewById(R.id.icon);
            bVar.f190b = (TextView) view.findViewById(R.id.text);
            bVar.f191c = (TextView) view.findViewById(R.id.desc);
            view.setTag(bVar);
        }
        b bVar2 = (b) view.getTag();
        bVar2.f189a.setImageDrawable(aVar.b());
        bVar2.f190b.setText(aVar.f183c);
        TextView textView = bVar2.f191c;
        textView.setText(aVar.c() + " / " + aVar.a());
        return view;
    }
}
