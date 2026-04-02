package android.support.constraint;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import c.c;
import c.d;
import c.e;
import c.g;
import java.util.ArrayList;
/* loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {

    /* renamed from: a  reason: collision with root package name */
    public final SparseArray<View> f42a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList<c> f43b;

    /* renamed from: c  reason: collision with root package name */
    public final d f44c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f45d;

    /* renamed from: e  reason: collision with root package name */
    public int f46e;

    /* renamed from: f  reason: collision with root package name */
    public int f47f;

    /* renamed from: g  reason: collision with root package name */
    public int f48g;

    /* renamed from: h  reason: collision with root package name */
    public int f49h;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        SparseArray<View> sparseArray = new SparseArray<>();
        this.f42a = sparseArray;
        this.f43b = new ArrayList<>(100);
        d dVar = new d();
        this.f44c = dVar;
        this.f45d = true;
        this.f46e = -1;
        this.f47f = -1;
        this.f48g = -1;
        this.f49h = -1;
        dVar.E = this;
        sparseArray.put(getId(), this);
    }

    public final c a(int i2) {
        d dVar = this.f44c;
        if (i2 == 0) {
            return dVar;
        }
        View view = this.f42a.get(i2);
        if (view == this) {
            return dVar;
        }
        if (view == null) {
            return null;
        }
        return ((a) view.getLayoutParams()).S;
    }

    public final c b(View view) {
        if (view == this) {
            return this.f44c;
        }
        if (view == null) {
            return null;
        }
        return ((a) view.getLayoutParams()).S;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            a aVar = (a) childAt.getLayoutParams();
            if (childAt.getVisibility() != 8 || aVar.K) {
                c cVar = aVar.S;
                int i7 = cVar.f270t + cVar.f274x;
                int i8 = cVar.f271u + cVar.f275y;
                childAt.layout(i7, i8, cVar.e() + i7, cVar.d() + i8);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
        if (r11 > 0) goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007b, code lost:
        if (r13 > 0) goto L278;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a2  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMeasure(int r35, int r36) {
        /*
            Method dump skipped, instructions count: 1331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.constraint.ConstraintLayout.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        c b2 = b(view);
        if ((view instanceof a.a) && !(b2 instanceof e)) {
            a aVar = (a) view.getLayoutParams();
            e eVar = new e();
            aVar.S = eVar;
            aVar.K = true;
            eVar.s(aVar.G);
            b2 = aVar.S;
        }
        b2.E = view;
        this.f42a.put(view.getId(), view);
        d dVar = this.f44c;
        dVar.M.add(b2);
        c cVar = b2.f263m;
        if (cVar != null) {
            ((g) cVar).M.remove(b2);
            b2.f263m = null;
        }
        b2.f263m = dVar;
        this.f45d = true;
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.f42a.remove(view.getId());
        c b2 = b(view);
        this.f44c.M.remove(b2);
        b2.f263m = null;
        this.f45d = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        this.f45d = true;
    }

    public void setDebugDirectResolution(boolean z2) {
        this.f44c.U = z2;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    /* loaded from: classes.dex */
    public static class a extends ViewGroup.MarginLayoutParams {
        public final float A;
        public final float B;
        public final int C;
        public final int D;
        public final int E;
        public final int F;
        public final int G;
        public boolean H;
        public boolean I;
        public boolean J;
        public boolean K;
        public int L;
        public int M;
        public int N;
        public int O;
        public int P;
        public int Q;
        public float R;
        public c S;

        /* renamed from: a  reason: collision with root package name */
        public final int f50a;

        /* renamed from: b  reason: collision with root package name */
        public final int f51b;

        /* renamed from: c  reason: collision with root package name */
        public final float f52c;

        /* renamed from: d  reason: collision with root package name */
        public final int f53d;

        /* renamed from: e  reason: collision with root package name */
        public final int f54e;

        /* renamed from: f  reason: collision with root package name */
        public final int f55f;

        /* renamed from: g  reason: collision with root package name */
        public final int f56g;

        /* renamed from: h  reason: collision with root package name */
        public final int f57h;

        /* renamed from: i  reason: collision with root package name */
        public final int f58i;

        /* renamed from: j  reason: collision with root package name */
        public final int f59j;

        /* renamed from: k  reason: collision with root package name */
        public final int f60k;

        /* renamed from: l  reason: collision with root package name */
        public final int f61l;

        /* renamed from: m  reason: collision with root package name */
        public final int f62m;

        /* renamed from: n  reason: collision with root package name */
        public final int f63n;

        /* renamed from: o  reason: collision with root package name */
        public final int f64o;

        /* renamed from: p  reason: collision with root package name */
        public final int f65p;

        /* renamed from: q  reason: collision with root package name */
        public final int f66q;

        /* renamed from: r  reason: collision with root package name */
        public final int f67r;

        /* renamed from: s  reason: collision with root package name */
        public final int f68s;

        /* renamed from: t  reason: collision with root package name */
        public final int f69t;

        /* renamed from: u  reason: collision with root package name */
        public final int f70u;

        /* renamed from: v  reason: collision with root package name */
        public final int f71v;

        /* renamed from: w  reason: collision with root package name */
        public final float f72w;

        /* renamed from: x  reason: collision with root package name */
        public final float f73x;

        /* renamed from: y  reason: collision with root package name */
        public final String f74y;

        /* renamed from: z  reason: collision with root package name */
        public final int f75z;

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            int i2;
            this.f50a = -1;
            this.f51b = -1;
            this.f52c = -1.0f;
            this.f53d = -1;
            this.f54e = -1;
            this.f55f = -1;
            this.f56g = -1;
            this.f57h = -1;
            this.f58i = -1;
            this.f59j = -1;
            this.f60k = -1;
            this.f61l = -1;
            this.f62m = -1;
            this.f63n = -1;
            this.f64o = -1;
            this.f65p = -1;
            this.f66q = -1;
            this.f67r = -1;
            this.f68s = -1;
            this.f69t = -1;
            this.f70u = -1;
            this.f71v = -1;
            this.f72w = 0.5f;
            this.f73x = 0.5f;
            this.f74y = null;
            this.f75z = 1;
            this.A = 0.0f;
            this.B = 0.0f;
            this.C = 0;
            this.D = 0;
            this.E = -1;
            this.F = -1;
            this.G = -1;
            this.H = true;
            this.I = true;
            this.J = false;
            this.K = false;
            this.L = -1;
            this.M = -1;
            this.N = -1;
            this.O = -1;
            this.P = -1;
            this.Q = -1;
            this.R = 0.5f;
            this.S = new c();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.d.f102h);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = obtainStyledAttributes.getIndex(i3);
                if (index == 16) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, this.f53d);
                    this.f53d = resourceId;
                    if (resourceId == -1) {
                        this.f53d = obtainStyledAttributes.getInt(index, -1);
                    }
                } else if (index == 17) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f54e);
                    this.f54e = resourceId2;
                    if (resourceId2 == -1) {
                        this.f54e = obtainStyledAttributes.getInt(index, -1);
                    }
                } else if (index == 19) {
                    int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f55f);
                    this.f55f = resourceId3;
                    if (resourceId3 == -1) {
                        this.f55f = obtainStyledAttributes.getInt(index, -1);
                    }
                } else if (index == 20) {
                    int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f56g);
                    this.f56g = resourceId4;
                    if (resourceId4 == -1) {
                        this.f56g = obtainStyledAttributes.getInt(index, -1);
                    }
                } else if (index == 25) {
                    int resourceId5 = obtainStyledAttributes.getResourceId(index, this.f57h);
                    this.f57h = resourceId5;
                    if (resourceId5 == -1) {
                        this.f57h = obtainStyledAttributes.getInt(index, -1);
                    }
                } else if (index == 24) {
                    int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f58i);
                    this.f58i = resourceId6;
                    if (resourceId6 == -1) {
                        this.f58i = obtainStyledAttributes.getInt(index, -1);
                    }
                } else if (index == 5) {
                    int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f59j);
                    this.f59j = resourceId7;
                    if (resourceId7 == -1) {
                        this.f59j = obtainStyledAttributes.getInt(index, -1);
                    }
                } else if (index == 4) {
                    int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f60k);
                    this.f60k = resourceId8;
                    if (resourceId8 == -1) {
                        this.f60k = obtainStyledAttributes.getInt(index, -1);
                    }
                } else if (index == 2) {
                    int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f61l);
                    this.f61l = resourceId9;
                    if (resourceId9 == -1) {
                        this.f61l = obtainStyledAttributes.getInt(index, -1);
                    }
                } else if (index == 29) {
                    this.E = obtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                } else if (index == 30) {
                    this.F = obtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                } else if (index == 9) {
                    this.f50a = obtainStyledAttributes.getDimensionPixelOffset(index, this.f50a);
                } else if (index == 10) {
                    this.f51b = obtainStyledAttributes.getDimensionPixelOffset(index, this.f51b);
                } else if (index == 11) {
                    this.f52c = obtainStyledAttributes.getFloat(index, this.f52c);
                } else if (index == 0) {
                    this.G = obtainStyledAttributes.getInt(index, this.G);
                } else if (index == 21) {
                    int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f62m);
                    this.f62m = resourceId10;
                    if (resourceId10 == -1) {
                        this.f62m = obtainStyledAttributes.getInt(index, -1);
                    }
                } else if (index == 22) {
                    int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f63n);
                    this.f63n = resourceId11;
                    if (resourceId11 == -1) {
                        this.f63n = obtainStyledAttributes.getInt(index, -1);
                    }
                } else if (index == 8) {
                    int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f64o);
                    this.f64o = resourceId12;
                    if (resourceId12 == -1) {
                        this.f64o = obtainStyledAttributes.getInt(index, -1);
                    }
                } else if (index == 7) {
                    int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f65p);
                    this.f65p = resourceId13;
                    if (resourceId13 == -1) {
                        this.f65p = obtainStyledAttributes.getInt(index, -1);
                    }
                } else if (index == 33) {
                    this.f66q = obtainStyledAttributes.getDimensionPixelSize(index, this.f66q);
                } else if (index == 36) {
                    this.f67r = obtainStyledAttributes.getDimensionPixelSize(index, this.f67r);
                } else if (index == 34) {
                    this.f68s = obtainStyledAttributes.getDimensionPixelSize(index, this.f68s);
                } else if (index == 31) {
                    this.f69t = obtainStyledAttributes.getDimensionPixelSize(index, this.f69t);
                } else if (index == 35) {
                    this.f70u = obtainStyledAttributes.getDimensionPixelSize(index, this.f70u);
                } else if (index == 32) {
                    this.f71v = obtainStyledAttributes.getDimensionPixelSize(index, this.f71v);
                } else if (index == 12) {
                    this.f72w = obtainStyledAttributes.getFloat(index, this.f72w);
                } else if (index == 26) {
                    this.f73x = obtainStyledAttributes.getFloat(index, this.f73x);
                } else if (index == 6) {
                    String string = obtainStyledAttributes.getString(index);
                    this.f74y = string;
                    this.f75z = -1;
                    if (string != null) {
                        int length = string.length();
                        int indexOf = string.indexOf(44);
                        if (indexOf <= 0 || indexOf >= length - 1) {
                            i2 = 0;
                        } else {
                            String substring = string.substring(0, indexOf);
                            if (substring.equalsIgnoreCase("W")) {
                                this.f75z = 0;
                            } else if (substring.equalsIgnoreCase("H")) {
                                this.f75z = 1;
                            }
                            i2 = indexOf + 1;
                        }
                        int indexOf2 = string.indexOf(58);
                        if (indexOf2 >= 0 && indexOf2 < length - 1) {
                            String substring2 = string.substring(i2, indexOf2);
                            String substring3 = string.substring(indexOf2 + 1);
                            if (substring2.length() > 0 && substring3.length() > 0) {
                                try {
                                    float parseFloat = Float.parseFloat(substring2);
                                    float parseFloat2 = Float.parseFloat(substring3);
                                    if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                                        if (this.f75z == 1) {
                                            Math.abs(parseFloat2 / parseFloat);
                                        } else {
                                            Math.abs(parseFloat / parseFloat2);
                                        }
                                    }
                                } catch (NumberFormatException unused) {
                                }
                            }
                        } else {
                            String substring4 = string.substring(i2);
                            if (substring4.length() > 0) {
                                Float.parseFloat(substring4);
                            }
                        }
                    }
                } else if (index == 14) {
                    this.A = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == 28) {
                    this.B = obtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == 13) {
                    this.C = obtainStyledAttributes.getInt(index, 0);
                } else if (index == 27) {
                    this.D = obtainStyledAttributes.getInt(index, 0);
                } else if (index != 15 && index != 23 && index != 18 && index != 3 && index != 1) {
                    Log.w("ConstraintLayout", "Unknown attribute 0x" + Integer.toHexString(index));
                }
            }
            obtainStyledAttributes.recycle();
            this.K = false;
            this.H = true;
            this.I = true;
            int i4 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i4 == 0 || i4 == -1) {
                this.H = false;
            }
            int i5 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i5 == 0 || i5 == -1) {
                this.I = false;
            }
            if (this.f52c == -1.0f && this.f50a == -1 && this.f51b == -1) {
                return;
            }
            this.K = true;
            this.H = true;
            this.I = true;
            if (!(this.S instanceof e)) {
                this.S = new e();
            }
            ((e) this.S).s(this.G);
        }

        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        public final void resolveLayoutDirection(int i2) {
            super.resolveLayoutDirection(i2);
            this.N = -1;
            this.O = -1;
            this.L = -1;
            this.M = -1;
            this.P = this.f66q;
            this.Q = this.f68s;
            float f2 = this.f72w;
            this.R = f2;
            boolean z2 = true;
            if (1 != getLayoutDirection()) {
                z2 = false;
            }
            int i3 = this.f71v;
            int i4 = this.f70u;
            int i5 = this.f65p;
            int i6 = this.f64o;
            int i7 = this.f63n;
            int i8 = this.f62m;
            if (z2) {
                if (i8 != -1) {
                    this.N = i8;
                } else if (i7 != -1) {
                    this.O = i7;
                }
                if (i6 != -1) {
                    this.M = i6;
                }
                if (i5 != -1) {
                    this.L = i5;
                }
                if (i4 != -1) {
                    this.Q = i4;
                }
                if (i3 != -1) {
                    this.P = i3;
                }
                this.R = 1.0f - f2;
            } else {
                if (i8 != -1) {
                    this.M = i8;
                }
                if (i7 != -1) {
                    this.L = i7;
                }
                if (i6 != -1) {
                    this.N = i6;
                }
                if (i5 != -1) {
                    this.O = i5;
                }
                if (i4 != -1) {
                    this.P = i4;
                }
                if (i3 != -1) {
                    this.Q = i3;
                }
            }
            if (i6 == -1 && i5 == -1) {
                int i9 = this.f55f;
                if (i9 != -1) {
                    this.N = i9;
                } else {
                    int i10 = this.f56g;
                    if (i10 != -1) {
                        this.O = i10;
                    }
                }
            }
            if (i7 == -1 && i8 == -1) {
                int i11 = this.f53d;
                if (i11 != -1) {
                    this.L = i11;
                    return;
                }
                int i12 = this.f54e;
                if (i12 != -1) {
                    this.M = i12;
                }
            }
        }

        public a() {
            super(-2, -2);
            this.f50a = -1;
            this.f51b = -1;
            this.f52c = -1.0f;
            this.f53d = -1;
            this.f54e = -1;
            this.f55f = -1;
            this.f56g = -1;
            this.f57h = -1;
            this.f58i = -1;
            this.f59j = -1;
            this.f60k = -1;
            this.f61l = -1;
            this.f62m = -1;
            this.f63n = -1;
            this.f64o = -1;
            this.f65p = -1;
            this.f66q = -1;
            this.f67r = -1;
            this.f68s = -1;
            this.f69t = -1;
            this.f70u = -1;
            this.f71v = -1;
            this.f72w = 0.5f;
            this.f73x = 0.5f;
            this.f74y = null;
            this.f75z = 1;
            this.A = 0.0f;
            this.B = 0.0f;
            this.C = 0;
            this.D = 0;
            this.E = -1;
            this.F = -1;
            this.G = -1;
            this.H = true;
            this.I = true;
            this.J = false;
            this.K = false;
            this.L = -1;
            this.M = -1;
            this.N = -1;
            this.O = -1;
            this.P = -1;
            this.Q = -1;
            this.R = 0.5f;
            this.S = new c();
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f50a = -1;
            this.f51b = -1;
            this.f52c = -1.0f;
            this.f53d = -1;
            this.f54e = -1;
            this.f55f = -1;
            this.f56g = -1;
            this.f57h = -1;
            this.f58i = -1;
            this.f59j = -1;
            this.f60k = -1;
            this.f61l = -1;
            this.f62m = -1;
            this.f63n = -1;
            this.f64o = -1;
            this.f65p = -1;
            this.f66q = -1;
            this.f67r = -1;
            this.f68s = -1;
            this.f69t = -1;
            this.f70u = -1;
            this.f71v = -1;
            this.f72w = 0.5f;
            this.f73x = 0.5f;
            this.f74y = null;
            this.f75z = 1;
            this.A = 0.0f;
            this.B = 0.0f;
            this.C = 0;
            this.D = 0;
            this.E = -1;
            this.F = -1;
            this.G = -1;
            this.H = true;
            this.I = true;
            this.J = false;
            this.K = false;
            this.L = -1;
            this.M = -1;
            this.N = -1;
            this.O = -1;
            this.P = -1;
            this.Q = -1;
            this.R = 0.5f;
            this.S = new c();
        }
    }
}
