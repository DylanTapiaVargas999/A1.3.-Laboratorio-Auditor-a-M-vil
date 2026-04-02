package o;

import java.util.Locale;
import p.g;
import p.l;
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public final int f1117a;

    /* loaded from: classes.dex */
    public static class a extends b {
        public a(int i2) {
            super(i2);
        }

        @Override // o.b
        public final float a() {
            return this.f1117a;
        }

        @Override // o.b
        public final int b() {
            return this.f1117a;
        }

        @Override // o.b
        public final String c(p.g gVar, Locale locale) {
            return String.valueOf(this.f1117a != 0);
        }
    }

    /* renamed from: o.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0022b extends b {
        public C0022b(int i2) {
            super(i2);
        }

        @Override // o.b
        public final float a() {
            return this.f1117a;
        }

        @Override // o.b
        public final int b() {
            return this.f1117a;
        }

        @Override // o.b
        public final String c(p.g gVar, Locale locale) {
            return String.valueOf(this.f1117a);
        }
    }

    /* loaded from: classes.dex */
    public static class c extends b {
        public c(int i2) {
            super(i2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
            if (r0 != 5) goto L10;
         */
        @Override // o.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final float a() {
            /*
                r8 = this;
                int r0 = r8.f1117a
                int r1 = r0 >> 8
                int r0 = r0 >> 0
                r0 = r0 & 15
                r2 = 5
                r3 = 4
                r4 = 1
                if (r0 == r4) goto L30
                r5 = 2
                if (r0 == r5) goto L24
                r6 = 3
                if (r0 == r6) goto L18
                if (r0 == r3) goto L3c
                if (r0 == r2) goto L48
                goto L54
            L18:
                float r0 = (float) r1
                android.content.res.Resources r7 = android.content.res.Resources.getSystem()
                android.util.DisplayMetrics r7 = r7.getDisplayMetrics()
                android.util.TypedValue.applyDimension(r6, r0, r7)
            L24:
                float r0 = (float) r1
                android.content.res.Resources r6 = android.content.res.Resources.getSystem()
                android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
                android.util.TypedValue.applyDimension(r5, r0, r6)
            L30:
                float r0 = (float) r1
                android.content.res.Resources r5 = android.content.res.Resources.getSystem()
                android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
                android.util.TypedValue.applyDimension(r4, r0, r5)
            L3c:
                float r0 = (float) r1
                android.content.res.Resources r4 = android.content.res.Resources.getSystem()
                android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
                android.util.TypedValue.applyDimension(r3, r0, r4)
            L48:
                float r0 = (float) r1
                android.content.res.Resources r3 = android.content.res.Resources.getSystem()
                android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
                android.util.TypedValue.applyDimension(r2, r0, r3)
            L54:
                float r0 = (float) r1
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: o.b.c.a():float");
        }

        /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
            if (r0 != 5) goto L10;
         */
        @Override // o.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final int b() {
            /*
                r8 = this;
                int r0 = r8.f1117a
                int r1 = r0 >> 8
                int r0 = r0 >> 0
                r0 = r0 & 15
                r2 = 5
                r3 = 4
                r4 = 1
                if (r0 == r4) goto L30
                r5 = 2
                if (r0 == r5) goto L24
                r6 = 3
                if (r0 == r6) goto L18
                if (r0 == r3) goto L3c
                if (r0 == r2) goto L48
                goto L54
            L18:
                float r0 = (float) r1
                android.content.res.Resources r7 = android.content.res.Resources.getSystem()
                android.util.DisplayMetrics r7 = r7.getDisplayMetrics()
                android.util.TypedValue.applyDimension(r6, r0, r7)
            L24:
                float r0 = (float) r1
                android.content.res.Resources r6 = android.content.res.Resources.getSystem()
                android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
                android.util.TypedValue.applyDimension(r5, r0, r6)
            L30:
                float r0 = (float) r1
                android.content.res.Resources r5 = android.content.res.Resources.getSystem()
                android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
                android.util.TypedValue.applyDimension(r4, r0, r5)
            L3c:
                float r0 = (float) r1
                android.content.res.Resources r4 = android.content.res.Resources.getSystem()
                android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
                android.util.TypedValue.applyDimension(r3, r0, r4)
            L48:
                float r0 = (float) r1
                android.content.res.Resources r3 = android.content.res.Resources.getSystem()
                android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
                android.util.TypedValue.applyDimension(r2, r0, r3)
            L54:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: o.b.c.b():int");
        }

        @Override // o.b
        public final String c(p.g gVar, Locale locale) {
            int i2;
            String str;
            short s2 = (short) (this.f1117a & 255);
            if (s2 != 0) {
                if (s2 != 1) {
                    if (s2 != 2) {
                        if (s2 != 3) {
                            if (s2 != 4) {
                                if (s2 != 5) {
                                    str = "unknown unit:0x" + Integer.toHexString(s2);
                                } else {
                                    str = "mm";
                                }
                            } else {
                                str = "in";
                            }
                        } else {
                            str = "pt";
                        }
                    } else {
                        str = "sp";
                    }
                } else {
                    str = "dp";
                }
            } else {
                str = "px";
            }
            return (i2 >> 8) + str;
        }
    }

    /* loaded from: classes.dex */
    public static class d extends b {
        public d(int i2) {
            super(i2);
        }

        @Override // o.b
        public final float a() {
            return this.f1117a;
        }

        @Override // o.b
        public final int b() {
            return this.f1117a;
        }

        @Override // o.b
        public final String c(p.g gVar, Locale locale) {
            String str;
            int i2 = this.f1117a;
            int i3 = (i2 >> 0) & 15;
            if (i3 != 0) {
                if (i3 != 1) {
                    str = "unknown type:0x" + Integer.toHexString(i3);
                } else {
                    str = "%p";
                }
            } else {
                str = "%";
            }
            return Float.intBitsToFloat(i2 >> 4) + str;
        }
    }

    /* loaded from: classes.dex */
    public static class e extends b {
        public e(int i2) {
            super(i2);
        }

        @Override // o.b
        public final float a() {
            return this.f1117a;
        }

        @Override // o.b
        public final int b() {
            return this.f1117a;
        }

        @Override // o.b
        public final String c(p.g gVar, Locale locale) {
            return "0x" + Integer.toHexString(this.f1117a);
        }
    }

    /* loaded from: classes.dex */
    public static class f extends b {

        /* renamed from: b  reason: collision with root package name */
        public static final f f1118b = new f();

        public f() {
            super(-1);
        }

        @Override // o.b
        public final float a() {
            return 0.0f;
        }

        @Override // o.b
        public final int b() {
            return 0;
        }

        @Override // o.b
        public final String c(p.g gVar, Locale locale) {
            return "";
        }
    }

    /* loaded from: classes.dex */
    public static class g extends b {

        /* renamed from: b  reason: collision with root package name */
        public final int f1119b;

        public g(int i2, int i3) {
            super(i2);
            this.f1119b = i3;
        }

        @Override // o.b
        public final float a() {
            return this.f1117a;
        }

        @Override // o.b
        public final int b() {
            int i2 = this.f1119b;
            int i3 = this.f1117a;
            return i2 == 6 ? (-16777216) | i3 : i3;
        }

        @Override // o.b
        public final String c(p.g gVar, Locale locale) {
            StringBuilder sb = new StringBuilder();
            for (int i2 = (this.f1119b / 2) - 1; i2 >= 0; i2--) {
                String hexString = Integer.toHexString((this.f1117a >> (i2 * 8)) & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        }
    }

    /* loaded from: classes.dex */
    public static class h extends b {

        /* renamed from: b  reason: collision with root package name */
        public final short f1120b;

        public h(int i2, short s2) {
            super(i2);
            this.f1120b = s2;
        }

        @Override // o.b
        public final float a() {
            return this.f1117a;
        }

        @Override // o.b
        public final int b() {
            return this.f1117a;
        }

        @Override // o.b
        public final String c(p.g gVar, Locale locale) {
            return "{" + ((int) this.f1120b) + ":" + (this.f1117a & 4294967295L) + "}";
        }
    }

    /* loaded from: classes.dex */
    public static class i extends b {
        public i(int i2) {
            super(i2);
        }

        @Override // o.b
        public final float a() {
            return 0.0f;
        }

        @Override // o.b
        public final int b() {
            return 0;
        }

        @Override // o.b
        public final String c(p.g gVar, Locale locale) {
            long j2 = this.f1117a & 4294967295L;
            if (j2 > 16973824 && j2 < 16977920) {
                return "@android:style/sys" + ((int) j2);
            }
            String str = "resourceId:0x" + Long.toHexString(j2);
            if (gVar == null) {
                return str;
            }
            p.d dVar = null;
            int i2 = -1;
            l lVar = null;
            for (g.a aVar : gVar.a(j2)) {
                int i3 = aVar.f1158b.f1167g;
                i3 = (i3 == 65534 || i3 == 65535) ? -1 : -1;
                if (i3 > i2) {
                    dVar = aVar.f1159c;
                    i2 = i3;
                }
                lVar = aVar.f1157a;
            }
            if (dVar != null) {
                if (locale == null) {
                    return "@" + lVar.f1173b + "/" + dVar.f1146c;
                }
                return dVar.a(gVar, locale);
            }
            return str;
        }
    }

    /* loaded from: classes.dex */
    public static class j extends b {

        /* renamed from: b  reason: collision with root package name */
        public final e.b f1121b;

        public j(int i2, e.b bVar) {
            super(i2);
            this.f1121b = bVar;
        }

        @Override // o.b
        public final float a() {
            return 0.0f;
        }

        @Override // o.b
        public final int b() {
            return 0;
        }

        @Override // o.b
        public final String c(p.g gVar, Locale locale) {
            int i2 = this.f1117a;
            if (i2 >= 0) {
                return this.f1121b.a(i2);
            }
            return null;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            int i2 = this.f1117a;
            sb.append(i2);
            sb.append(":");
            sb.append(this.f1121b.a(i2));
            return sb.toString();
        }
    }

    public b(int i2) {
        this.f1117a = i2;
    }

    public abstract float a();

    public abstract int b();

    public abstract String c(p.g gVar, Locale locale);
}
