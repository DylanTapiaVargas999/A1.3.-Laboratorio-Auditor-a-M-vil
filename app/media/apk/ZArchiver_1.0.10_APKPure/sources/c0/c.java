package c0;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SectionIndexer;
import android.widget.TextView;
import java.lang.Thread;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import p0.g;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class c extends h implements SectionIndexer {

    /* renamed from: t  reason: collision with root package name */
    public static final Object[] f292t = new Object[0];

    /* renamed from: o  reason: collision with root package name */
    public final int f293o;

    /* renamed from: p  reason: collision with root package name */
    public final int f294p;

    /* renamed from: q  reason: collision with root package name */
    public final boolean f295q;

    /* renamed from: r  reason: collision with root package name */
    public g0.h f296r;

    /* renamed from: s  reason: collision with root package name */
    public c0.a f297s;

    /* loaded from: classes.dex */
    public static class a implements g {

        /* renamed from: a  reason: collision with root package name */
        public final View f298a;

        /* renamed from: b  reason: collision with root package name */
        public final TextView f299b;

        /* renamed from: c  reason: collision with root package name */
        public final ImageView f300c;

        /* renamed from: d  reason: collision with root package name */
        public final TextView f301d;

        /* renamed from: e  reason: collision with root package name */
        public final TextView f302e;

        /* renamed from: f  reason: collision with root package name */
        public final int f303f;

        /* renamed from: g  reason: collision with root package name */
        public final boolean f304g;

        public a(View view, int i2, boolean z2) {
            this.f298a = view;
            TextView textView = (TextView) view.findViewById(R.id.label);
            this.f299b = textView;
            y0.f.d(textView);
            TextView textView2 = (TextView) view.findViewById(R.id.info_size);
            y0.f.d(textView2);
            if (textView2 != null && i2 != R.layout.item_file_detail && !s0.b.g(4096)) {
                textView2.setVisibility(8);
                this.f302e = null;
            } else {
                this.f302e = textView2;
            }
            TextView textView3 = (TextView) view.findViewById(R.id.info_date);
            y0.f.d(textView3);
            if (textView3 != null && i2 != R.layout.item_file_detail && !s0.b.g(8192)) {
                textView3.setVisibility(8);
                this.f301d = null;
            } else {
                this.f301d = textView3;
            }
            this.f300c = (ImageView) view.findViewById(R.id.icon);
            this.f303f = i2;
            this.f304g = z2;
        }

        @Override // c0.g
        public final boolean a(d dVar, Bitmap bitmap, int i2) {
            ImageView imageView = this.f300c;
            if (((Integer) imageView.getTag(R.id.icon)).intValue() == i2) {
                if (bitmap != null) {
                    if (s0.b.l(4)) {
                        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    }
                    if (dVar.d() != 4 && s0.b.l(32)) {
                        y0.f.c(imageView, bitmap);
                    } else {
                        imageView.setImageBitmap(bitmap);
                    }
                }
                TextView textView = this.f302e;
                if (textView != null && this.f303f == R.layout.item_file_detail) {
                    textView.setText(dVar.c(true));
                }
                return true;
            }
            return false;
        }
    }

    public c(Context context, ru.zdevs.zarchiver.b bVar, h hVar) {
        super(context, bVar);
        boolean z2;
        if (hVar instanceof c) {
            this.f296r = ((c) hVar).f296r;
        } else {
            this.f296r = new g0.h("");
        }
        this.f297s = null;
        int i2 = bVar.f1504g;
        this.f293o = i2;
        int i3 = s0.b.f1890k;
        this.f294p = i3;
        if (i2 == R.layout.item_file_grid) {
            this.f294p = (int) (i3 * 1.6f);
        }
        if (i2 != R.layout.item_file_detail && (i2 != R.layout.item_file_compact || i3 >= y0.c.a(((int) (s0.b.f1891l * 2.2f)) + 2))) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.f295q = z2;
    }

    @Override // c0.h
    public final int c() {
        return this.f293o;
    }

    @Override // c0.h
    public final boolean e() {
        return this.f293o == R.layout.item_file_grid;
    }

    @Override // android.widget.SectionIndexer
    public final int getPositionForSection(int i2) {
        Integer num;
        c0.a aVar = this.f297s;
        if (aVar == null) {
            return 0;
        }
        Integer[] numArr = aVar.f287a;
        if (i2 >= numArr.length || (num = numArr[i2]) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // android.widget.SectionIndexer
    public final int getSectionForPosition(int i2) {
        if (this.f297s == null) {
            return 0;
        }
        int i3 = 1;
        while (true) {
            Integer[] numArr = this.f297s.f287a;
            if (i3 >= numArr.length) {
                return 0;
            }
            if (numArr[i3].intValue() > i2) {
                return i3 - 1;
            }
            i3++;
        }
    }

    @Override // android.widget.SectionIndexer
    public final Object[] getSections() {
        c0.a aVar = this.f297s;
        if (aVar == null) {
            return f292t;
        }
        return aVar.f288b;
    }

    @Override // android.widget.Adapter
    public final View getView(int i2, View view, ViewGroup viewGroup) {
        a aVar;
        boolean z2;
        String str;
        String str2;
        ImageView.ScaleType scaleType;
        d item = getItem(i2);
        if (view == null) {
            LayoutInflater layoutInflater = this.f321a;
            int i3 = this.f293o;
            view = layoutInflater.inflate(i3, viewGroup, false);
            aVar = new a(view, i3, this.f295q);
            ImageView imageView = aVar.f300c;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            int i4 = this.f294p;
            layoutParams.width = i4;
            layoutParams.height = i4;
            TextView textView = aVar.f299b;
            if (i3 != R.layout.item_file_grid) {
                textView.setTextSize(s0.b.f1891l);
                if (i3 == R.layout.item_file_detail) {
                    textView.setMinHeight(s0.b.f1890k - y0.c.a(s0.b.f1891l));
                } else {
                    textView.setMinHeight(s0.b.f1890k);
                }
                TextView textView2 = aVar.f302e;
                if (textView2 != null) {
                    textView2.setTextSize(s0.b.f1891l * 0.62f);
                }
                TextView textView3 = aVar.f301d;
                if (textView3 != null) {
                    textView3.setTextSize(s0.b.f1891l * 0.6f);
                }
                imageView.setOnClickListener(this);
            } else {
                textView.setTextSize(s0.b.f1891l * 0.8f);
                imageView.setClickable(false);
            }
            imageView.setLayoutParams(layoutParams);
            view.setTag(aVar);
        } else {
            aVar = (a) view.getTag();
            aVar.f300c.animate().cancel();
            ImageView imageView2 = aVar.f300c;
            imageView2.setAlpha(1.0f);
            imageView2.setTag(R.id.icon, 0);
        }
        int e2 = item.e(this.f296r);
        Bitmap b2 = b(e2, item, aVar, this.f296r, true);
        Integer valueOf = Integer.valueOf(i2);
        ImageView imageView3 = aVar.f300c;
        imageView3.setTag(valueOf);
        imageView3.setTag(R.id.icon, Integer.valueOf(e2));
        aVar.f299b.setText(item.f307a);
        if (s0.b.l(4)) {
            if (b2 == null) {
                scaleType = ImageView.ScaleType.CENTER_INSIDE;
            } else {
                scaleType = ImageView.ScaleType.CENTER_CROP;
            }
            imageView3.setScaleType(scaleType);
        }
        if (b2 == null) {
            imageView3.setImageBitmap(y0.b.c(imageView3.getContext(), y0.b.a(item.d()), item.f312f));
        } else {
            imageView3.setImageBitmap(b2);
        }
        int i5 = aVar.f303f;
        if (i5 != R.layout.item_file_grid) {
            imageView3.setClickable(item.h());
            TextView textView4 = aVar.f301d;
            if (textView4 != null) {
                boolean g2 = s0.b.g(16384);
                if (!item.g()) {
                    long j2 = item.f309c;
                    if (j2 != -1) {
                        DateFormat dateFormat = d.f305i;
                        if (g2) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(dateFormat.format(Long.valueOf(j2)));
                            if (aVar.f304g) {
                                str2 = " ";
                            } else {
                                str2 = "\n";
                            }
                            sb.append(str2);
                            sb.append(d.f306j.format(Long.valueOf(j2)));
                            str = sb.toString();
                        } else {
                            str = dateFormat.format(Long.valueOf(j2));
                        }
                        textView4.setText(str);
                    }
                }
                str = "";
                textView4.setText(str);
            }
            TextView textView5 = aVar.f302e;
            if (textView5 != null) {
                if (i5 == R.layout.item_file_detail) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                textView5.setText(item.c(z2));
            }
        }
        boolean z3 = item.f313g;
        TextView textView6 = aVar.f302e;
        TextView textView7 = aVar.f301d;
        View view2 = aVar.f298a;
        TextView textView8 = aVar.f299b;
        if (z3) {
            int i6 = this.f324d;
            textView8.setTextColor(i6);
            view2.setBackgroundColor(this.f325e);
            if (textView7 != null) {
                textView7.setTextColor(i6);
            }
            if (textView6 != null) {
                textView6.setTextColor(i6);
            }
        } else {
            textView8.setTextColor(this.f322b);
            view2.setBackgroundColor(this.f326f);
            int i7 = this.f323c;
            if (textView7 != null) {
                textView7.setTextColor(i7);
            }
            if (textView6 != null) {
                textView6.setTextColor(i7);
            }
        }
        int i8 = this.f330j & 4194304;
        ImageView imageView4 = aVar.f300c;
        if (i8 != 0 && !item.g()) {
            imageView4.setTag(R.id.info_date, item);
            imageView4.setTag(R.id.info_size, Integer.valueOf(i2));
            imageView4.setOnLongClickListener(this);
        } else {
            imageView4.setOnLongClickListener(null);
            imageView4.setLongClickable(false);
        }
        return view;
    }

    @Override // c0.h
    public final void n(int i2, int i3) {
        int i4;
        ArrayList arrayList;
        int i5;
        super.n(i2, i3);
        if (i2 >= 0 && this.f333m != null) {
            if (b.d.K(this.f331k, 4)) {
                i4 = -1;
            } else {
                i4 = 1;
            }
            if (this.f333m != null && this.f330j != 0 && i3 + i2 < getCount()) {
                b bVar = this.f328h;
                synchronized (bVar) {
                    int size = bVar.size();
                    int i6 = this.f333m.f1201e / 2;
                    if (i4 > 0) {
                        i5 = size - i2;
                    } else {
                        i5 = i2;
                    }
                    int min = Math.min(i6, i5);
                    arrayList = new ArrayList(min);
                    while (i2 >= 0 && i2 < size && min > 0) {
                        d dVar = bVar.get(i2);
                        if (f(dVar.d(), dVar.f312f, dVar.f310d)) {
                            arrayList.add(dVar);
                            min--;
                        }
                        i2 += i4;
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                p0.g gVar = this.f333m;
                g0.h hVar = this.f296r;
                g.a aVar = gVar.f1202f;
                if (aVar != null && gVar.f1203g) {
                    try {
                        if (aVar.getState() == Thread.State.NEW) {
                            gVar.f1202f.start();
                        }
                        ArrayList<g.b> arrayList2 = new ArrayList<>(arrayList.size());
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            d dVar2 = (d) it.next();
                            arrayList2.add(new g.b(dVar2, hVar, 5, null, dVar2.e(hVar)));
                        }
                        gVar.f1202f.a(arrayList2);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }
}
