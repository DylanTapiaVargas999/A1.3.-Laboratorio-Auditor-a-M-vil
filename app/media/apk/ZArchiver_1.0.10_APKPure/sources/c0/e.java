package c0;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class e extends h {

    /* loaded from: classes.dex */
    public static class a implements g {

        /* renamed from: a  reason: collision with root package name */
        public final View f315a;

        /* renamed from: b  reason: collision with root package name */
        public final TextView f316b;

        /* renamed from: c  reason: collision with root package name */
        public final ImageView f317c;

        /* renamed from: d  reason: collision with root package name */
        public final TextView f318d;

        /* renamed from: e  reason: collision with root package name */
        public final TextView f319e;

        public a(View view) {
            this.f315a = view;
            this.f316b = (TextView) view.findViewById(R.id.name);
            this.f319e = (TextView) view.findViewById(R.id.desc);
            this.f318d = (TextView) view.findViewById(R.id.info);
            this.f317c = (ImageView) view.findViewById(R.id.icon);
        }

        @Override // c0.g
        public final boolean a(d dVar, Bitmap bitmap, int i2) {
            ImageView imageView = this.f317c;
            if (((Integer) imageView.getTag(R.id.icon)).intValue() == i2 && bitmap != null) {
                if (s0.b.l(4)) {
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
                if (s0.b.l(32)) {
                    y0.f.c(imageView, bitmap);
                    return true;
                }
                imageView.setImageBitmap(bitmap);
                return true;
            }
            return false;
        }
    }

    public e(Context context, ru.zdevs.zarchiver.b bVar) {
        super(context, bVar);
    }

    @Override // c0.h
    public final int c() {
        return R.layout.item_file_search;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        a aVar;
        String t2;
        ImageView.ScaleType scaleType;
        f fVar = (f) getItem(i2);
        if (view == null) {
            view = this.f321a.inflate(R.layout.item_file_search, viewGroup, false);
            aVar = new a(view);
            TextView textView = aVar.f316b;
            textView.setTextSize(s0.b.f1891l);
            textView.setMinHeight(s0.b.f1890k >> 1);
            TextView textView2 = aVar.f319e;
            textView2.setTextSize(s0.b.f1891l * 0.7f);
            textView2.setMinHeight(s0.b.f1890k >> 1);
            aVar.f318d.setTextSize(s0.b.f1891l * 0.6f);
            ImageView imageView = aVar.f317c;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            int i3 = s0.b.f1890k;
            layoutParams.height = i3;
            layoutParams.width = i3;
            imageView.setLayoutParams(layoutParams);
            imageView.setOnClickListener(this);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
            aVar.f317c.animate().cancel();
            ImageView imageView2 = aVar.f317c;
            imageView2.setAlpha(1.0f);
            imageView2.setTag(R.id.icon, 0);
        }
        int hashCode = fVar.hashCode();
        Bitmap b2 = b(hashCode, fVar, aVar, fVar.f320k, false);
        Integer valueOf = Integer.valueOf(i2);
        ImageView imageView3 = aVar.f317c;
        imageView3.setTag(valueOf);
        imageView3.setTag(R.id.icon, Integer.valueOf(hashCode));
        aVar.f316b.setText(fVar.f307a);
        if (s0.b.l(4)) {
            if (b2 == null) {
                scaleType = ImageView.ScaleType.CENTER_INSIDE;
            } else {
                scaleType = ImageView.ScaleType.CENTER_CROP;
            }
            imageView3.setScaleType(scaleType);
        }
        if (b2 == null) {
            b2 = y0.b.a(fVar.d());
        }
        imageView3.setImageBitmap(y0.b.c(imageView3.getContext(), b2, fVar.f312f));
        g0.h hVar = fVar.f320k;
        if (hVar.g()) {
            t2 = "~/";
            if (!u0.h.e(hVar.f925e)) {
                t2 = "~/" + hVar.f925e;
            }
        } else {
            t2 = hVar.t();
        }
        aVar.f319e.setText(t2);
        StringBuilder sb = new StringBuilder();
        if (s0.b.g(8192)) {
            sb.append(d.f305i.format(Long.valueOf(fVar.b())));
        }
        if (s0.b.g(4096) && fVar.f311e != 4) {
            if (s0.b.g(8192)) {
                sb.append("\n");
            }
            long j2 = fVar.f310d;
            if (j2 == -2) {
                sb.append("<LINK>");
            } else {
                sb.append(u0.h.b(j2, 0, null));
            }
        }
        aVar.f318d.setText(sb.toString());
        boolean z2 = fVar.f313g;
        View view2 = aVar.f315a;
        TextView textView3 = aVar.f319e;
        TextView textView4 = aVar.f318d;
        TextView textView5 = aVar.f316b;
        if (z2) {
            int i4 = this.f324d;
            textView5.setTextColor(i4);
            textView4.setTextColor(i4);
            textView3.setTextColor(i4);
            view2.setBackgroundColor(this.f325e);
        } else {
            int i5 = this.f322b;
            textView5.setTextColor(i5);
            textView4.setTextColor(i5);
            textView3.setTextColor(i5);
            view2.setBackgroundColor(this.f326f);
        }
        int i6 = this.f330j & 4194304;
        ImageView imageView4 = aVar.f317c;
        if (i6 != 0 && !fVar.g()) {
            imageView4.setTag(R.id.info_date, fVar);
            imageView4.setTag(R.id.info_size, Integer.valueOf(i2));
            imageView4.setOnLongClickListener(this);
        } else {
            imageView4.setOnLongClickListener(null);
            imageView4.setLongClickable(false);
        }
        return view;
    }

    @Override // c0.h
    public final void m(boolean z2) {
    }
}
