package ru.zdevs.zarchiver.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import c0.h;
import f0.i;
import f0.v;
import g0.e;
import p0.g;
import ru.zdevs.zarchiver.R;
import v0.a;
/* loaded from: classes.dex */
public class FSSelect extends ListView implements AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener, i.c, a.c {

    /* renamed from: a  reason: collision with root package name */
    public b f1580a;

    /* renamed from: b  reason: collision with root package name */
    public c f1581b;

    /* renamed from: c  reason: collision with root package name */
    public h.a f1582c;

    /* renamed from: d  reason: collision with root package name */
    public final ru.zdevs.zarchiver.b f1583d;

    /* renamed from: e  reason: collision with root package name */
    public g f1584e;

    /* renamed from: f  reason: collision with root package name */
    public final g0.b[] f1585f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f1586g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f1587h;

    /* renamed from: i  reason: collision with root package name */
    public final v0.a f1588i;

    /* loaded from: classes.dex */
    public static class a implements a.b {

        /* renamed from: a  reason: collision with root package name */
        public final g0.h f1589a;

        /* renamed from: b  reason: collision with root package name */
        public final c0.b f1590b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1591c;

        public a(g0.h hVar, c0.b bVar, int i2) {
            this.f1589a = hVar;
            this.f1590b = bVar;
            this.f1591c = i2;
        }

        @Override // v0.a.b
        public final int a() {
            return 1;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void onFileSelect(String str, String str2, int i2);
    }

    /* loaded from: classes.dex */
    public interface c {
        void onPathChange(g0.h hVar);
    }

    /* loaded from: classes.dex */
    public static class d extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final ru.zdevs.zarchiver.b f1592e;

        /* renamed from: f  reason: collision with root package name */
        public final g0.h f1593f;

        /* renamed from: g  reason: collision with root package name */
        public final g0.b[] f1594g;

        /* renamed from: h  reason: collision with root package name */
        public final int f1595h;

        public d(ru.zdevs.zarchiver.b bVar, g0.h hVar, g0.b[] bVarArr, int i2) {
            this.f1592e = bVar;
            this.f1593f = hVar;
            this.f1594g = bVarArr;
            this.f1595h = i2;
        }

        @Override // v0.c
        public final a.b f() {
            g0.h hVar;
            int i2;
            c0.b bVar = new c0.b(0);
            g0.b[] bVarArr = this.f1594g;
            int length = bVarArr.length;
            int i3 = 0;
            while (true) {
                hVar = this.f1593f;
                if (i3 < length) {
                    g0.b bVar2 = bVarArr[i3];
                    if (bVar2 != null && bVar2.b(hVar, bVar, this.f1595h)) {
                        i2 = bVar2.d();
                        break;
                    }
                    i3++;
                } else {
                    i2 = R.string.MES_ACCESS_DENIED;
                    break;
                }
            }
            int size = bVar.size();
            if (size > 1) {
                e.i(this.f1592e.f1505h, bVar);
            } else if (size == 0 && i2 == R.string.MES_ACCESS_DENIED) {
                bVar.add(0, new c0.d("..", (byte) 3));
            }
            return new a(hVar, bVar, i2);
        }
    }

    public FSSelect(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f1588i = new v0.a();
        g0.b[] bVarArr = new g0.b[3];
        this.f1585f = bVarArr;
        bVarArr[0] = new i0.b();
        bVarArr[1] = new l0.a();
        ru.zdevs.zarchiver.b bVar = new ru.zdevs.zarchiver.b(0);
        this.f1583d = bVar;
        bVar.l(new g0.h(s0.b.f1881b[0]), (byte) 0, 0);
        setCacheColorHint(0);
        setDrawingCacheEnabled(false);
        setOnItemClickListener(this);
    }

    @Override // f0.i.c
    public final boolean b(i iVar) {
        switch (((v) iVar).f757j) {
            case 14:
                ((c0.c) getAdapter()).g();
                return true;
            case 15:
                ((c0.c) getAdapter()).h();
                return true;
            case 16:
                ((c0.c) getAdapter()).i();
                return true;
            default:
                return false;
        }
    }

    public final void c() {
        boolean z2;
        if ((s0.b.f1889j & 4128768) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (this.f1584e == null) {
                this.f1584e = new g(getContext());
            }
            this.f1584e.d(null, s0.b.f1890k);
            c0.c cVar = (c0.c) getAdapter();
            if (cVar != null) {
                cVar.f333m = this.f1584e;
            }
        }
        this.f1588i.a(this, getContext());
    }

    public final void d() {
        g gVar = this.f1584e;
        if (gVar != null) {
            gVar.e(0);
            this.f1584e = null;
        }
        v0.a aVar = this.f1588i;
        aVar.f(100, 1, -1);
        aVar.d(this);
    }

    public final void finalize() {
        d();
        super.finalize();
    }

    @Override // v0.a.c
    public final void g(a.b bVar) {
        setFileList((a) bVar);
    }

    public g0.h getPath() {
        return this.f1583d.f1500c;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        ru.zdevs.zarchiver.b bVar = this.f1583d;
        c0.d dVar = bVar.f1514q.get(i2);
        if (dVar == null) {
            return;
        }
        if (!dVar.f()) {
            if (this.f1586g) {
                ((c0.c) getAdapter()).j(i2, 2);
                return;
            }
            b bVar2 = this.f1580a;
            if (bVar2 != null) {
                bVar2.onFileSelect(bVar.f1500c.r(), dVar.f307a, dVar.d());
                return;
            }
            return;
        }
        g0.h hVar = new g0.h(bVar.f1500c);
        if (dVar.g()) {
            hVar.c();
        } else {
            hVar.a(dVar.f307a);
        }
        setPath(hVar);
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public final boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j2) {
        c0.d item;
        c0.c cVar = (c0.c) getAdapter();
        if (cVar == null || (item = cVar.getItem(i2)) == null) {
            return false;
        }
        if (item.g()) {
            if (cVar.f328h.f289a > 0) {
                cVar.h();
            } else {
                cVar.g();
            }
        } else {
            Context context = getContext();
            g0.g gVar = new g0.g(context);
            gVar.a(14);
            gVar.a(16);
            gVar.a(15);
            String string = getContext().getString(R.string.MENU_SELECT);
            gVar.f918d = string;
            v vVar = new v(context, gVar.f917c, string, 1);
            vVar.f669b = this;
            String str = gVar.f920f;
            if (str != null) {
                vVar.n(gVar.f919e, str);
            }
            vVar.t();
        }
        return true;
    }

    public void setEmptyText(TextView textView) {
        this.f1587h = textView;
    }

    public void setFileList(a aVar) {
        setEnabled(true);
        TextView textView = this.f1587h;
        if (textView != null) {
            int i2 = aVar.f1591c;
            if (i2 != 0) {
                textView.setText(i2);
                this.f1587h.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
        }
        c0.b bVar = aVar.f1590b;
        ru.zdevs.zarchiver.b bVar2 = this.f1583d;
        synchronized (bVar2.f1498a) {
            bVar2.f1514q = bVar;
            bVar2.f1516s = null;
            bVar2.f1503f &= -3;
        }
        g0.h hVar = aVar.f1589a;
        bVar2.l(hVar, (byte) 0, 0);
        h b2 = bVar2.b(getContext(), (h) getAdapter());
        b2.f333m = this.f1584e;
        b2.f334n = this.f1582c;
        b2.m(this.f1586g);
        setAdapter((ListAdapter) b2);
        c cVar = this.f1581b;
        if (cVar != null) {
            cVar.onPathChange(hVar);
        }
    }

    public void setMultiSelect(boolean z2) {
        this.f1586g = z2;
        if (z2) {
            setOnItemLongClickListener(this);
        } else {
            setOnItemLongClickListener(null);
        }
    }

    public void setOnFileClickListener(b bVar) {
        this.f1580a = bVar;
    }

    public void setOnItemSelectChanged(h.a aVar) {
        this.f1582c = aVar;
    }

    public void setOnPathChangeListener(c cVar) {
        this.f1581b = cVar;
    }

    public void setPath(g0.h hVar) {
        int i2;
        String j2;
        boolean m2 = hVar.m();
        g0.b[] bVarArr = this.f1585f;
        if (m2 && bVarArr[2] != null && (j2 = w0.c.j(hVar.f923c)) != null) {
            hVar.p(j2);
            hVar.q("root");
        }
        if (bVarArr[2] == null) {
            i2 = 6;
        } else {
            i2 = 4;
        }
        ru.zdevs.zarchiver.b bVar = this.f1583d;
        if (bVar.f1506i) {
            i2 |= 32;
        }
        new d(bVar, hVar, bVarArr, i2).g(null, this.f1588i);
        setEnabled(false);
    }

    public void setRootSupport(boolean z2) {
        g0.b[] bVarArr = this.f1585f;
        if (z2) {
            bVarArr[2] = new i0.c();
        } else {
            bVarArr[2] = null;
        }
    }
}
