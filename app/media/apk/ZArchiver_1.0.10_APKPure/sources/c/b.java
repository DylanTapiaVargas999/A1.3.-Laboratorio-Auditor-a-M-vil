package c;

import java.util.HashSet;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final c f233a;

    /* renamed from: b  reason: collision with root package name */
    public final a f234b;

    /* renamed from: c  reason: collision with root package name */
    public b f235c;

    /* renamed from: d  reason: collision with root package name */
    public int f236d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f237e = -1;

    /* renamed from: f  reason: collision with root package name */
    public int f238f = 1;

    /* renamed from: g  reason: collision with root package name */
    public int f239g = 1;

    /* renamed from: h  reason: collision with root package name */
    public int f240h = 0;

    /* renamed from: i  reason: collision with root package name */
    public b.g f241i;

    /* loaded from: classes.dex */
    public enum a {
        /* JADX INFO: Fake field, exist only in values array */
        EF0,
        f242a,
        f243b,
        f244c,
        f245d,
        f246e,
        f247f,
        f248g,
        f249h;

        a() {
        }
    }

    public b(c cVar, a aVar) {
        this.f233a = cVar;
        this.f234b = aVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0038, code lost:
        if (r14 == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0055, code lost:
        if (r4 == r7) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x006a, code lost:
        if (r4 != r7) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x007f, code lost:
        if (r4 != r6) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(c.b r9, int r10, int r11, int r12, int r13, boolean r14) {
        /*
            r8 = this;
            r0 = 2
            r1 = 1
            r2 = 0
            if (r9 != 0) goto L12
            r9 = 0
            r8.f235c = r9
            r8.f236d = r2
            r9 = -1
            r8.f237e = r9
            r8.f238f = r1
            r8.f240h = r0
            return r1
        L12:
            if (r14 != 0) goto L88
            c.b$a r14 = c.b.a.f246e
            c.c r3 = r9.f233a
            c.b$a r4 = r9.f234b
            c.b$a r5 = r8.f234b
            if (r4 != r5) goto L3b
            c.b$a r0 = c.b.a.f247f
            if (r5 != r0) goto L24
            goto L82
        L24:
            if (r5 != r14) goto L84
            int r14 = r3.f276z
            if (r14 <= 0) goto L2c
            r14 = r1
            goto L2d
        L2c:
            r14 = r2
        L2d:
            if (r14 == 0) goto L82
            c.c r14 = r8.f233a
            int r14 = r14.f276z
            if (r14 <= 0) goto L37
            r14 = r1
            goto L38
        L37:
            r14 = r2
        L38:
            if (r14 != 0) goto L84
            goto L82
        L3b:
            int r5 = r5.ordinal()
            c.b$a r6 = c.b.a.f248g
            if (r5 == r1) goto L6d
            c.b$a r7 = c.b.a.f249h
            if (r5 == r0) goto L58
            r0 = 3
            if (r5 == r0) goto L6d
            r0 = 4
            if (r5 == r0) goto L58
            r0 = 6
            if (r5 == r0) goto L51
            goto L82
        L51:
            if (r4 == r14) goto L82
            if (r4 == r6) goto L82
            if (r4 == r7) goto L82
            goto L84
        L58:
            c.b$a r14 = c.b.a.f243b
            if (r4 == r14) goto L63
            c.b$a r14 = c.b.a.f245d
            if (r4 != r14) goto L61
            goto L63
        L61:
            r14 = r2
            goto L64
        L63:
            r14 = r1
        L64:
            boolean r0 = r3 instanceof c.e
            if (r0 == 0) goto L85
            if (r14 != 0) goto L84
            if (r4 != r7) goto L82
            goto L84
        L6d:
            c.b$a r14 = c.b.a.f242a
            if (r4 == r14) goto L78
            c.b$a r14 = c.b.a.f244c
            if (r4 != r14) goto L76
            goto L78
        L76:
            r14 = r2
            goto L79
        L78:
            r14 = r1
        L79:
            boolean r0 = r3 instanceof c.e
            if (r0 == 0) goto L85
            if (r14 != 0) goto L84
            if (r4 != r6) goto L82
            goto L84
        L82:
            r14 = r2
            goto L85
        L84:
            r14 = r1
        L85:
            if (r14 != 0) goto L88
            return r2
        L88:
            r8.f235c = r9
            if (r10 <= 0) goto L8f
            r8.f236d = r10
            goto L91
        L8f:
            r8.f236d = r2
        L91:
            r8.f237e = r11
            r8.f238f = r12
            r8.f240h = r13
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: c.b.a(c.b, int, int, int, int, boolean):boolean");
    }

    public final int b() {
        b bVar;
        if (this.f233a.F == 8) {
            return 0;
        }
        int i2 = this.f237e;
        if (i2 > -1 && (bVar = this.f235c) != null && bVar.f233a.F == 8) {
            return i2;
        }
        return this.f236d;
    }

    public final void c() {
        this.f235c = null;
        this.f236d = 0;
        this.f237e = -1;
        this.f238f = 2;
        this.f240h = 0;
        this.f239g = 1;
    }

    public final void d() {
        b.g gVar = this.f241i;
        if (gVar == null) {
            this.f241i = new b.g(1);
        } else {
            gVar.b();
        }
    }

    public final String e(HashSet<b> hashSet) {
        String str;
        if (hashSet.add(this)) {
            StringBuilder sb = new StringBuilder("null:");
            this.f233a.getClass();
            sb.append(this.f234b.toString());
            if (this.f235c != null) {
                str = " connected to " + this.f235c.e(hashSet);
            } else {
                str = "";
            }
            sb.append(str);
            return sb.toString();
        }
        return "<-";
    }

    public final String toString() {
        String str;
        HashSet<b> hashSet = new HashSet<>();
        StringBuilder sb = new StringBuilder("null:");
        this.f233a.getClass();
        sb.append(this.f234b.toString());
        if (this.f235c != null) {
            str = " connected to " + this.f235c.e(hashSet);
        } else {
            str = "";
        }
        sb.append(str);
        return sb.toString();
    }
}
