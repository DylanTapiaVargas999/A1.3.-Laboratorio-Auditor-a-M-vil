package f0;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import f0.i;
import java.util.ArrayList;
import java.util.List;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZArchiver;
/* loaded from: classes.dex */
public final class v extends i implements z0.g, AdapterView.OnItemClickListener, DialogInterface.OnCancelListener {

    /* renamed from: m  reason: collision with root package name */
    public static int f753m;

    /* renamed from: g  reason: collision with root package name */
    public Dialog f754g;

    /* renamed from: h  reason: collision with root package name */
    public PopupWindow f755h;

    /* renamed from: i  reason: collision with root package name */
    public final int f756i;

    /* renamed from: j  reason: collision with root package name */
    public int f757j;

    /* renamed from: k  reason: collision with root package name */
    public int f758k;

    /* renamed from: l  reason: collision with root package name */
    public Point f759l;

    /* loaded from: classes.dex */
    public class a extends BaseAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final List<b0.h> f760a;

        /* renamed from: b  reason: collision with root package name */
        public final LayoutInflater f761b;

        /* renamed from: f0.v$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class View$OnClickListenerC0016a implements View.OnClickListener {
            public View$OnClickListenerC0016a() {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                v.this.onItemClick(null, view, 0, ((Integer) view.getTag()).intValue());
            }
        }

        public a(Context context, ArrayList arrayList) {
            context = s0.b.k(768) ? new ContextThemeWrapper(context, 2131558481) : context;
            this.f760a = arrayList;
            this.f761b = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            return this.f760a.size();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i2) {
            return this.f760a.get(i2);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i2) {
            return this.f760a.get(i2).f177c;
        }

        @Override // android.widget.Adapter
        public final View getView(int i2, View view, ViewGroup viewGroup) {
            if (view == null) {
                view = this.f761b.inflate(R.layout.item_bottom_menu, viewGroup, false);
            }
            b0.h hVar = this.f760a.get(i2);
            ImageView imageView = (ImageView) view.findViewById(R.id.more);
            ((TextView) view.findViewById(R.id.text)).setText(hVar.f175a);
            ((ImageView) view.findViewById(R.id.icon)).setImageDrawable(hVar.f176b);
            Drawable drawable = hVar.f178d;
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
                imageView.setTag(Integer.valueOf(hVar.f177c + 1));
                imageView.setClickable(true);
                imageView.setOnClickListener(new View$OnClickListenerC0016a());
            } else {
                imageView.setVisibility(8);
            }
            return view;
        }
    }

    public v(Context context, ArrayList arrayList, String str, int i2) {
        this.f673f = null;
        this.f756i = i2;
        this.f757j = -1;
        this.f758k = -1;
        r(context, arrayList, str, i2, null);
        a();
    }

    @Override // f0.i
    public final void d() {
        Dialog dialog = this.f754g;
        if (dialog != null) {
            try {
                dialog.dismiss();
            } catch (Exception unused) {
            }
            this.f754g = null;
        } else {
            PopupWindow popupWindow = this.f755h;
            if (popupWindow != null) {
                try {
                    popupWindow.dismiss();
                } catch (Exception unused2) {
                }
                this.f755h = null;
            }
        }
        f();
    }

    @Override // f0.i
    public final int k() {
        return 10;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0038 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039 A[Catch: Exception -> 0x0095, TryCatch #0 {Exception -> 0x0095, blocks: (B:11:0x0012, B:14:0x0019, B:16:0x0020, B:19:0x0026, B:21:0x0030, B:24:0x0039, B:26:0x004a, B:27:0x0050, B:29:0x0056, B:31:0x0068, B:33:0x007b, B:35:0x0085, B:36:0x008c, B:20:0x002d), top: B:39:0x0012 }] */
    @Override // f0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m(android.content.Context r7, android.content.res.Configuration r8) {
        /*
            r6 = this;
            android.app.Dialog r0 = r6.f754g
            if (r0 == 0) goto L95
            int r1 = r6.f758k
            if (r1 >= 0) goto La
            goto L95
        La:
            android.widget.PopupWindow r1 = r6.f755h
            if (r1 == 0) goto L12
            r6.d()
            return
        L12:
            android.view.Window r0 = r0.getWindow()     // Catch: java.lang.Exception -> L95
            if (r0 != 0) goto L19
            return
        L19:
            int r1 = r8.orientation     // Catch: java.lang.Exception -> L95
            r2 = 80
            r3 = 1
            if (r1 == r3) goto L2d
            int r1 = r8.screenLayout     // Catch: java.lang.Exception -> L95
            r4 = 3
            if (r1 >= r4) goto L26
            goto L2d
        L26:
            int r1 = r6.f758k     // Catch: java.lang.Exception -> L95
            r1 = r1 | r2
            r0.setGravity(r1)     // Catch: java.lang.Exception -> L95
            goto L30
        L2d:
            r0.setGravity(r2)     // Catch: java.lang.Exception -> L95
        L30:
            int r1 = r6.f756i     // Catch: java.lang.Exception -> L95
            boolean r1 = b.d.K(r1, r3)     // Catch: java.lang.Exception -> L95
            if (r1 == 0) goto L39
            return
        L39:
            android.app.Dialog r1 = r6.f754g     // Catch: java.lang.Exception -> L95
            r2 = 2131165359(0x7f0700af, float:1.7944933E38)
            android.view.View r1 = r1.findViewById(r2)     // Catch: java.lang.Exception -> L95
            com.sothree.slidinguppanel.SlidingUpPanelLayout r1 = (com.sothree.slidinguppanel.SlidingUpPanelLayout) r1     // Catch: java.lang.Exception -> L95
            android.view.ViewGroup$LayoutParams r2 = r1.getLayoutParams()     // Catch: java.lang.Exception -> L95
            if (r2 == 0) goto L50
            int r4 = z0.f.a(r7)     // Catch: java.lang.Exception -> L95
            r2.width = r4     // Catch: java.lang.Exception -> L95
        L50:
            boolean r2 = u0.b.c(r7)     // Catch: java.lang.Exception -> L95
            if (r2 == 0) goto L95
            android.app.Dialog r2 = r6.f754g     // Catch: java.lang.Exception -> L95
            r4 = 2131165358(0x7f0700ae, float:1.794493E38)
            android.view.View r2 = r2.findViewById(r4)     // Catch: java.lang.Exception -> L95
            boolean r8 = y0.e.b(r7, r3, r8)     // Catch: java.lang.Exception -> L95
            r3 = 0
            r4 = 134217728(0x8000000, float:3.85186E-34)
            if (r8 == 0) goto L8c
            r0.setFlags(r4, r4)     // Catch: java.lang.Exception -> L95
            android.content.res.Resources r8 = r7.getResources()     // Catch: java.lang.Exception -> L95
            java.lang.String r0 = "dimen"
            java.lang.String r4 = "android"
            java.lang.String r5 = "navigation_bar_height"
            int r8 = r8.getIdentifier(r5, r0, r4)     // Catch: java.lang.Exception -> L95
            if (r8 <= 0) goto L84
            android.content.res.Resources r7 = r7.getResources()     // Catch: java.lang.Exception -> L95
            int r7 = r7.getDimensionPixelSize(r8)     // Catch: java.lang.Exception -> L95
            goto L85
        L84:
            r7 = r3
        L85:
            r2.setPadding(r3, r3, r3, r7)     // Catch: java.lang.Exception -> L95
            r1.g(r7)     // Catch: java.lang.Exception -> L95
            goto L95
        L8c:
            r0.clearFlags(r4)     // Catch: java.lang.Exception -> L95
            r2.setPadding(r3, r3, r3, r3)     // Catch: java.lang.Exception -> L95
            r1.g(r3)     // Catch: java.lang.Exception -> L95
        L95:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.v.m(android.content.Context, android.content.res.Configuration):void");
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        i.b bVar = this.f668a;
        if (bVar != null) {
            bVar.a(this);
        }
        d();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        if (view == null) {
            return;
        }
        this.f757j = (int) j2;
        i.c cVar = this.f669b;
        if (cVar != null) {
            cVar.b(this);
        }
        this.f668a = null;
        d();
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(android.content.Context r9, java.util.ArrayList r10, java.lang.String r11, int r12, android.graphics.Point r13) {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.v.r(android.content.Context, java.util.ArrayList, java.lang.String, int, android.graphics.Point):void");
    }

    public final void s(z0.f fVar, int i2) {
        if (i2 == 1) {
            i.b bVar = this.f668a;
            if (bVar != null) {
                bVar.a(this);
            }
            f();
        } else if (i2 == 3) {
            View findViewById = fVar.findViewById(16908298);
            if (findViewById instanceof ListView) {
                findViewById.setVerticalScrollBarEnabled(true);
                findViewById.scrollTo(0, 0);
            }
        } else if (i2 == 2) {
            View findViewById2 = fVar.findViewById(16908298);
            if (findViewById2 instanceof ListView) {
                findViewById2.setVerticalScrollBarEnabled(false);
            }
        }
    }

    public final void t() {
        Dialog dialog = this.f754g;
        if (dialog != null) {
            i.q(dialog);
            return;
        }
        PopupWindow popupWindow = this.f755h;
        if (popupWindow != null) {
            Context context = popupWindow.getContentView().getContext();
            if (context instanceof ZArchiver) {
                PopupWindow popupWindow2 = this.f755h;
                View findViewById = ((ZArchiver) context).findViewById(R.id.rlRoot);
                int i2 = this.f758k;
                Point point = this.f759l;
                popupWindow2.showAtLocation(findViewById, i2, point.x, point.y);
            }
        }
    }

    public v(ru.zdevs.zarchiver.d dVar, Context context, ArrayList arrayList, String str, int i2, Point point) {
        this.f673f = dVar;
        this.f756i = i2;
        this.f757j = -1;
        this.f758k = -1;
        r(context, arrayList, str, i2, point);
        a();
    }
}
