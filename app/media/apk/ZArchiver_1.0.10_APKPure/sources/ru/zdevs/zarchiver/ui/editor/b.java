package ru.zdevs.zarchiver.ui.editor;

import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Selection;
import android.text.SpanWatcher;
import android.text.TextUtils;
import android.text.TextWatcher;
import java.lang.reflect.Array;
import java.text.CharacterIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import ru.zdevs.zarchiver.ui.editor.a;
/* loaded from: classes.dex */
public final class b implements Editable {

    /* renamed from: a  reason: collision with root package name */
    public final ru.zdevs.zarchiver.ui.editor.e f1700a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f1701b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public int f1702c = 0;

    /* renamed from: d  reason: collision with root package name */
    public d f1703d = null;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1704e = false;

    /* renamed from: f  reason: collision with root package name */
    public int f1705f = 0;

    /* renamed from: g  reason: collision with root package name */
    public final int[] f1706g = new int[2];

    /* renamed from: h  reason: collision with root package name */
    public final int[] f1707h = new int[2];

    /* renamed from: i  reason: collision with root package name */
    public final e[] f1708i = new e[10];

    /* renamed from: j  reason: collision with root package name */
    public final IdentityHashMap<Object, Integer> f1709j = new IdentityHashMap<>();

    /* renamed from: k  reason: collision with root package name */
    public final ru.zdevs.zarchiver.ui.editor.a f1710k;

    /* renamed from: l  reason: collision with root package name */
    public c1.b f1711l;

    /* renamed from: m  reason: collision with root package name */
    public byte f1712m;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final ArrayList f1713a;

        /* renamed from: b  reason: collision with root package name */
        public final int[] f1714b = new int[2];

        /* renamed from: c  reason: collision with root package name */
        public int f1715c;

        public a(int i2) {
            this.f1713a = new ArrayList(i2);
        }
    }

    /* renamed from: ru.zdevs.zarchiver.ui.editor.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0035b implements CharacterIterator {

        /* renamed from: a  reason: collision with root package name */
        public char[] f1716a = new char[0];

        /* renamed from: d  reason: collision with root package name */
        public int f1719d = 0;

        /* renamed from: b  reason: collision with root package name */
        public int f1717b = 0;

        /* renamed from: c  reason: collision with root package name */
        public int f1718c = 0;

        @Override // java.text.CharacterIterator
        public final Object clone() {
            throw new InternalError();
        }

        @Override // java.text.CharacterIterator
        public final char current() {
            int i2 = this.f1719d;
            if (i2 == this.f1718c) {
                return (char) 65535;
            }
            return this.f1716a[i2];
        }

        @Override // java.text.CharacterIterator
        public final char first() {
            this.f1719d = this.f1717b;
            return current();
        }

        @Override // java.text.CharacterIterator
        public final int getBeginIndex() {
            return this.f1717b;
        }

        @Override // java.text.CharacterIterator
        public final int getEndIndex() {
            return this.f1718c;
        }

        @Override // java.text.CharacterIterator
        public final int getIndex() {
            return this.f1719d;
        }

        @Override // java.text.CharacterIterator
        public final char last() {
            int i2 = this.f1717b;
            int i3 = this.f1718c;
            if (i2 == i3) {
                this.f1719d = i3;
                return (char) 65535;
            }
            int i4 = i3 - 1;
            this.f1719d = i4;
            return this.f1716a[i4];
        }

        @Override // java.text.CharacterIterator
        public final char next() {
            int i2 = this.f1719d + 1;
            this.f1719d = i2;
            int i3 = this.f1718c;
            if (i2 >= i3) {
                this.f1719d = i3;
                return (char) 65535;
            }
            return this.f1716a[i2];
        }

        @Override // java.text.CharacterIterator
        public final char previous() {
            int i2 = this.f1719d;
            if (i2 <= this.f1717b) {
                return (char) 65535;
            }
            char[] cArr = this.f1716a;
            int i3 = i2 - 1;
            this.f1719d = i3;
            return cArr[i3];
        }

        @Override // java.text.CharacterIterator
        public final char setIndex(int i2) {
            if (this.f1717b <= i2 && i2 <= this.f1718c) {
                this.f1719d = i2;
                return current();
            }
            throw new IllegalArgumentException("invalid position");
        }
    }

    /* loaded from: classes.dex */
    public static class c implements CharSequence {

        /* renamed from: a  reason: collision with root package name */
        public final char[] f1720a;

        /* renamed from: b  reason: collision with root package name */
        public final int f1721b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1722c;

        public c(char[] cArr, int i2, int i3) {
            this.f1720a = cArr;
            this.f1721b = i2;
            this.f1722c = i3;
        }

        @Override // java.lang.CharSequence
        public final char charAt(int i2) {
            b.a(i2, this.f1722c);
            return this.f1720a[this.f1721b + i2];
        }

        @Override // java.lang.CharSequence
        public final int length() {
            return this.f1722c;
        }

        @Override // java.lang.CharSequence
        public final CharSequence subSequence(int i2, int i3) {
            b.b(i2, i3, this.f1722c, "subSequence");
            return new c(this.f1720a, this.f1721b + i2, i3 - i2);
        }

        @Override // java.lang.CharSequence
        public final String toString() {
            return new String(this.f1720a, this.f1721b, this.f1722c);
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public final Object f1732a;

        /* renamed from: b  reason: collision with root package name */
        public int f1733b;

        /* renamed from: c  reason: collision with root package name */
        public int f1734c;

        /* renamed from: d  reason: collision with root package name */
        public int f1735d;

        public e(Object obj, int i2, int i3, int i4) {
            this.f1732a = obj;
            this.f1733b = i2;
            this.f1734c = i3;
            this.f1735d = i4;
        }
    }

    public b(ru.zdevs.zarchiver.ui.editor.e eVar) {
        this.f1700a = eVar;
        if (Build.VERSION.SDK_INT < 24) {
            this.f1710k = new a.b();
        } else {
            this.f1710k = new a.C0034a();
        }
        this.f1712m = (byte) 0;
    }

    public static void a(int i2, int i3) {
        if (i2 >= 0) {
            if (i2 < i3) {
                return;
            }
            throw new IndexOutOfBoundsException("charAt: " + i2 + " >= length " + i3);
        }
        throw new IndexOutOfBoundsException("charAt: " + i2 + " < 0");
    }

    public static void b(int i2, int i3, int i4, String str) {
        if (i3 >= i2) {
            if (i2 <= i4 && i3 <= i4) {
                if (i2 >= 0) {
                    return;
                }
                throw new IndexOutOfBoundsException(str + " (" + i2 + ", " + i3 + ") starts before 0");
            }
            throw new IndexOutOfBoundsException(str + " (" + i2 + ", " + i3 + ") ends beyond length " + i4);
        }
        throw new IndexOutOfBoundsException(str + " (" + i2 + ", " + i3 + ") has end before start");
    }

    public static int c(d dVar, int i2, int i3, char c2) {
        int i4 = i2;
        while (i4 >= 0 && i4 < dVar.f1726d) {
            char c3 = dVar.f1725c[i4];
            if ((c2 == 0 && !Character.isLetter(c3) && !Character.isDigit(c3) && c3 != '-' && c3 != '_') || (c2 != 0 && c2 != c3)) {
                if (i3 == -1 && i4 < i2) {
                    return i4 + 1;
                }
                return i4;
            }
            i4 += i3;
        }
        return Math.max(i4, 0);
    }

    public static int m(Object obj) {
        if (obj == Selection.SELECTION_START) {
            return 0;
        }
        if (obj == Selection.SELECTION_END) {
            return 1;
        }
        return -1;
    }

    @Override // android.text.Editable, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(char c2) {
        append(c2);
        return this;
    }

    @Override // java.lang.CharSequence
    public final synchronized char charAt(int i2) {
        d dVar;
        a(i2, this.f1702c);
        d dVar2 = this.f1703d;
        if (dVar2 == null || !dVar2.d(i2)) {
            int f2 = f(i2);
            d d2 = d(f2);
            this.f1703d = d2;
            if (d2 == null) {
                throw new IndexOutOfBoundsException("charAt: line " + f2 + " not found");
            }
        }
        dVar = this.f1703d;
        return dVar.f1725c[i2 - dVar.f1723a];
    }

    @Override // android.text.Editable
    public final synchronized void clear() {
        this.f1701b.clear();
        this.f1702c = 0;
        k(0, 0);
        clearSpans();
        q(0, false, false, false);
    }

    @Override // android.text.Editable
    public final void clearSpans() {
        boolean z2;
        int[] iArr = this.f1706g;
        if (iArr[0] != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        iArr[1] = -1;
        iArr[0] = -1;
        this.f1709j.clear();
        Arrays.fill(this.f1708i, (Object) null);
        if (z2) {
            n(1);
        }
    }

    public final synchronized d d(int i2) {
        if (i2 >= 0) {
            if (i2 < this.f1701b.size()) {
                return (d) this.f1701b.get(i2);
            }
        }
        return null;
    }

    @Override // android.text.Editable
    public final Editable delete(int i2, int i3) {
        replace(i2, i3, "", 0, 0);
        return this;
    }

    public final synchronized d e(int i2, int i3) {
        if (i2 >= this.f1701b.size()) {
            if (i3 >= 0) {
                return k(i2, i3);
            }
            return new d(0, 0);
        }
        return (d) this.f1701b.get(i2);
    }

    public final synchronized int f(int i2) {
        int i3;
        Iterator it = this.f1701b.iterator();
        i3 = 0;
        while (it.hasNext() && !((d) it.next()).d(i2)) {
            i3++;
        }
        return i3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x001b, code lost:
        if (r7 == null) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001d, code lost:
        r7[0] = (r6 + r4) - r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized int g(int r6, int[] r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.util.ArrayList r0 = r5.f1701b     // Catch: java.lang.Throwable -> L27
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L27
            r1 = 0
            r2 = r1
            r3 = r2
        La:
            boolean r4 = r0.hasNext()     // Catch: java.lang.Throwable -> L27
            if (r4 == 0) goto L25
            java.lang.Object r4 = r0.next()     // Catch: java.lang.Throwable -> L27
            ru.zdevs.zarchiver.ui.editor.b$d r4 = (ru.zdevs.zarchiver.ui.editor.b.d) r4     // Catch: java.lang.Throwable -> L27
            int r4 = r4.f1727e     // Catch: java.lang.Throwable -> L27
            int r2 = r2 + r4
            if (r6 >= r2) goto L22
            if (r7 == 0) goto L25
            int r6 = r6 + r4
            int r6 = r6 - r2
            r7[r1] = r6     // Catch: java.lang.Throwable -> L27
            goto L25
        L22:
            int r3 = r3 + 1
            goto La
        L25:
            monitor-exit(r5)
            return r3
        L27:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ui.editor.b.g(int, int[]):int");
    }

    @Override // android.text.GetChars
    public final synchronized void getChars(int i2, int i3, char[] cArr, int i4) {
        int i5;
        b(i2, i3, this.f1702c, "getChars");
        int f2 = f(i2);
        int f3 = f(i3 - 1);
        if (f2 == f3) {
            d e2 = e(f2, -1);
            System.arraycopy(e2.f1725c, i2 - e2.f1723a, cArr, i4, i3 - i2);
        } else {
            for (int i6 = f2; i6 <= f3; i6++) {
                d e3 = e(i6, -1);
                if (i6 == f2) {
                    int i7 = i2 - e3.f1723a;
                    i5 = e3.f1726d - i7;
                    System.arraycopy(e3.f1725c, i7, cArr, i4, i5);
                } else if (i6 == f3) {
                    i5 = i3 - e3.f1723a;
                    System.arraycopy(e3.f1725c, 0, cArr, i4, i5);
                } else {
                    i5 = e3.f1726d;
                    System.arraycopy(e3.f1725c, 0, cArr, i4, i5);
                }
                i4 += i5;
            }
        }
    }

    @Override // android.text.Editable
    public final InputFilter[] getFilters() {
        return new InputFilter[0];
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        int m2 = m(obj);
        if (m2 >= 0) {
            return this.f1706g[m2];
        }
        e h2 = h(obj);
        if (h2 == null) {
            return -1;
        }
        return h2.f1734c;
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        int m2 = m(obj);
        if (m2 >= 0) {
            return this.f1707h[m2];
        }
        e h2 = h(obj);
        if (h2 == null) {
            return 0;
        }
        return h2.f1735d;
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        int m2 = m(obj);
        if (m2 >= 0) {
            return this.f1706g[m2];
        }
        e h2 = h(obj);
        if (h2 == null) {
            return -1;
        }
        return h2.f1733b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.Spanned
    public final <T> T[] getSpans(int i2, int i3, Class<T> cls) {
        int i4;
        if (cls != null) {
            int i5 = 2;
            if (Object.class == cls) {
                i4 = 2;
            } else {
                i4 = 0;
            }
            e[] eVarArr = this.f1708i;
            for (e eVar : eVarArr) {
                if (eVar != null && (Object.class == cls || cls.isInstance(eVar.f1732a))) {
                    i4++;
                }
            }
            if (i4 > 0) {
                T[] tArr = (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i4));
                if (Object.class == cls) {
                    tArr[0] = Selection.SELECTION_START;
                    tArr[1] = Selection.SELECTION_END;
                } else {
                    i5 = 0;
                }
                for (e eVar2 : eVarArr) {
                    if (eVar2 != null) {
                        Object obj = eVar2.f1732a;
                        if (Object.class == cls || cls.isInstance(obj)) {
                            tArr[i5] = obj;
                            i5++;
                        }
                    }
                }
                return tArr;
            }
        }
        return (T[]) ((Object[]) Array.newInstance((Class<?>) cls, 0));
    }

    public final e h(Object obj) {
        Integer num = this.f1709j.get(obj);
        if (num == null) {
            return null;
        }
        return this.f1708i[num.intValue()];
    }

    public final synchronized CharSequence i(int i2) {
        int min;
        int i3;
        int i4 = this.f1706g[0];
        if (i4 >= 0 && i2 != 0) {
            d d2 = d(f(i4));
            if (d2 == null) {
                return "";
            }
            if (i2 > 0) {
                i3 = i4 - d2.f1723a;
                min = Math.min(i2, d2.f1726d - i3);
            } else {
                int i5 = i4 - d2.f1723a;
                min = Math.min(i5, -i2);
                i3 = i5 - min;
            }
            if (min <= 0) {
                return "";
            }
            return new c(d2.f1725c, i3, min);
        }
        return "";
    }

    @Override // android.text.Editable
    public final Editable insert(int i2, CharSequence charSequence, int i3, int i4) {
        replace(i2, i2, charSequence, i3, i4);
        return this;
    }

    public final synchronized int[] j(int i2) {
        int i3;
        d d2 = d(f(i2));
        if (d2 == null) {
            return new int[]{i2, i2};
        }
        int i4 = i2 - d2.f1723a;
        int c2 = c(d2, i4, -1, (char) 0);
        int c3 = c(d2, i4, 1, (char) 0);
        if (c2 == i4 && c3 == i4 && (i3 = d2.f1726d - (d2.f1724b & 1)) > 0) {
            if (i4 + 1 > i3) {
                i4--;
            }
            char c4 = d2.f1725c[i4];
            int c5 = c(d2, i4, -1, c4);
            c3 = c(d2, i4, 1, c4);
            c2 = c5;
        }
        int i5 = d2.f1723a;
        return new int[]{c2 + i5, i5 + c3};
    }

    public final synchronized d k(int i2, int i3) {
        d dVar;
        dVar = new d(i3, 0);
        if (i2 == this.f1701b.size()) {
            this.f1701b.add(dVar);
            dVar.f1723a = this.f1702c;
        } else {
            this.f1701b.add(i2, dVar);
        }
        return dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(java.lang.CharSequence r9, int r10, int r11, int r12) {
        /*
            r8 = this;
        L0:
            r0 = r11
        L1:
            r1 = 10
            r2 = -1
            if (r0 >= r12) goto Lf
            char r3 = r9.charAt(r0)
            int r0 = r0 + 1
            if (r3 != r1) goto L1
            goto L10
        Lf:
            r0 = r2
        L10:
            r3 = 1
            r4 = 0
            if (r0 == r2) goto L31
            int r2 = r0 - r11
            ru.zdevs.zarchiver.ui.editor.b$d r5 = r8.k(r10, r2)
            char[] r6 = r5.f1725c
            android.text.TextUtils.getChars(r9, r11, r0, r6, r4)
            r5.f1726d = r2
            char[] r11 = r5.f1725c
            int r2 = r2 - r3
            char r11 = r11[r2]
            if (r11 != r1) goto L29
            goto L2a
        L29:
            r3 = r4
        L2a:
            r5.i(r3)
            int r10 = r10 + 1
            r11 = r0
            goto L72
        L31:
            int r0 = r12 - r11
            ru.zdevs.zarchiver.ui.editor.b$d r2 = r8.e(r10, r0)
            int r5 = r2.f1726d
            if (r5 > 0) goto L47
            char[] r6 = r2.f1725c
            int r7 = r6.length
            if (r7 >= r0) goto L41
            goto L47
        L41:
            android.text.TextUtils.getChars(r9, r11, r12, r6, r4)
            r2.f1726d = r0
            goto L5e
        L47:
            int r5 = r5 + r0
            int r5 = r5 + r1
            char[] r5 = new char[r5]
            android.text.TextUtils.getChars(r9, r11, r12, r5, r4)
            int r11 = r2.f1726d
            if (r11 <= 0) goto L57
            char[] r6 = r2.f1725c
            java.lang.System.arraycopy(r6, r4, r5, r0, r11)
        L57:
            r2.f1725c = r5
            int r11 = r2.f1726d
            int r11 = r11 + r0
            r2.f1726d = r11
        L5e:
            char[] r11 = r2.f1725c
            int r0 = r2.f1726d
            int r0 = r0 - r3
            char r11 = r11[r0]
            if (r11 != r1) goto L68
            goto L69
        L68:
            r3 = r4
        L69:
            r2.i(r3)
            r11 = 0
            r2.f1730h = r11
            r2.f1727e = r4
            r11 = r12
        L72:
            if (r11 < r12) goto L0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ui.editor.b.l(java.lang.CharSequence, int, int, int):void");
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f1702c;
    }

    public final void n(int i2) {
        if (this.f1704e) {
            this.f1705f = i2 | this.f1705f;
        } else {
            ((EditableView) this.f1700a).m(i2);
        }
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i2, int i3, Class cls) {
        return i3;
    }

    public final void o(StringBuilder sb) {
        d dVar = new d(sb, sb.length());
        dVar.f1723a = this.f1702c;
        synchronized (this.f1710k) {
            this.f1712m = dVar.f(this.f1710k, this.f1711l, this.f1712m, false);
        }
        ((EditableView) this.f1700a).l(dVar);
        synchronized (this) {
            if (this.f1702c == 0 && !this.f1701b.isEmpty()) {
                this.f1701b.clear();
            }
            this.f1701b.add(dVar);
        }
        this.f1702c += dVar.f1726d;
    }

    public final boolean p(int i2) {
        c1.b aVar;
        byte b2;
        if (i2 <= 0) {
            if (this.f1711l == null) {
                return false;
            }
            this.f1711l = null;
        } else {
            c1.b bVar = this.f1711l;
            if (bVar != null && bVar.c() == i2) {
                return false;
            }
            if (i2 == 11) {
                aVar = new c1.a(i2, 1);
            } else if (i2 != 12 && i2 != 13) {
                aVar = new c1.c(i2);
            } else {
                aVar = new c1.a(i2, 0);
            }
            this.f1711l = aVar;
        }
        c1.b bVar2 = this.f1711l;
        if (bVar2 != null) {
            b2 = bVar2.d((byte) 0);
        } else {
            b2 = 0;
        }
        this.f1712m = b2;
        r(true, false, false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031 A[Catch: all -> 0x00a0, TryCatch #2 {, blocks: (B:3:0x0001, B:7:0x000b, B:10:0x0013, B:12:0x0021, B:14:0x0025, B:18:0x0031, B:19:0x003b, B:31:0x0055, B:36:0x0065, B:38:0x0068, B:45:0x0087, B:48:0x008d, B:41:0x007b, B:42:0x007d, B:53:0x009a, B:15:0x0029, B:20:0x003c, B:22:0x0040, B:24:0x0044, B:26:0x0048, B:27:0x004b, B:30:0x0054, B:43:0x007e, B:44:0x0086), top: B:59:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068 A[Catch: all -> 0x00a0, TryCatch #2 {, blocks: (B:3:0x0001, B:7:0x000b, B:10:0x0013, B:12:0x0021, B:14:0x0025, B:18:0x0031, B:19:0x003b, B:31:0x0055, B:36:0x0065, B:38:0x0068, B:45:0x0087, B:48:0x008d, B:41:0x007b, B:42:0x007d, B:53:0x009a, B:15:0x0029, B:20:0x003c, B:22:0x0040, B:24:0x0044, B:26:0x0048, B:27:0x004b, B:30:0x0054, B:43:0x007e, B:44:0x0086), top: B:59:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void q(int r10, boolean r11, boolean r12, boolean r13) {
        /*
            r9 = this;
            monitor-enter(r9)
            java.util.ArrayList r0 = r9.f1701b     // Catch: java.lang.Throwable -> La0
            int r0 = r0.size()     // Catch: java.lang.Throwable -> La0
            if (r10 < r0) goto Lb
            monitor-exit(r9)
            return
        Lb:
            c1.b r1 = r9.f1711l     // Catch: java.lang.Throwable -> La0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L2e
            if (r10 <= 0) goto L29
            java.util.ArrayList r1 = r9.f1701b     // Catch: java.lang.Throwable -> La0
            int r4 = r10 + (-1)
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> La0
            ru.zdevs.zarchiver.ui.editor.b$d r1 = (ru.zdevs.zarchiver.ui.editor.b.d) r1     // Catch: java.lang.Throwable -> La0
            int r4 = r1.f1729g     // Catch: java.lang.Throwable -> La0
            if (r4 <= 0) goto L2e
            byte[] r1 = r1.f1731i     // Catch: java.lang.Throwable -> La0
            if (r1 == 0) goto L2e
            int r4 = r4 - r2
            r1 = r1[r4]     // Catch: java.lang.Throwable -> La0
            goto L2f
        L29:
            byte r1 = r1.d(r3)     // Catch: java.lang.Throwable -> La0
            goto L2f
        L2e:
            r1 = r3
        L2f:
            if (r10 < 0) goto L65
            java.util.ArrayList r4 = r9.f1701b     // Catch: java.lang.Throwable -> La0
            java.lang.Object r4 = r4.get(r10)     // Catch: java.lang.Throwable -> La0
            ru.zdevs.zarchiver.ui.editor.b$d r4 = (ru.zdevs.zarchiver.ui.editor.b.d) r4     // Catch: java.lang.Throwable -> La0
            ru.zdevs.zarchiver.ui.editor.a r5 = r9.f1710k     // Catch: java.lang.Throwable -> La0
            monitor-enter(r5)     // Catch: java.lang.Throwable -> La0
            c1.b r6 = r9.f1711l     // Catch: java.lang.Throwable -> L62
            if (r6 == 0) goto L4b
            int r7 = r4.f1729g     // Catch: java.lang.Throwable -> L62
            if (r7 <= 0) goto L4b
            byte[] r8 = r4.f1731i     // Catch: java.lang.Throwable -> L62
            if (r8 == 0) goto L4b
            int r7 = r7 - r2
            r3 = r8[r7]     // Catch: java.lang.Throwable -> L62
        L4b:
            ru.zdevs.zarchiver.ui.editor.a r7 = r9.f1710k     // Catch: java.lang.Throwable -> L62
            byte r1 = r4.f(r7, r6, r1, r13)     // Catch: java.lang.Throwable -> L62
            if (r3 == r1) goto L54
            r11 = r2
        L54:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L62
            ru.zdevs.zarchiver.ui.editor.e r3 = r9.f1700a     // Catch: java.lang.Throwable -> La0
            ru.zdevs.zarchiver.ui.editor.EditableView r3 = (ru.zdevs.zarchiver.ui.editor.EditableView) r3     // Catch: java.lang.Throwable -> La0
            r3.l(r4)     // Catch: java.lang.Throwable -> La0
            int r3 = r4.f1723a     // Catch: java.lang.Throwable -> La0
            int r4 = r4.f1726d     // Catch: java.lang.Throwable -> La0
            int r3 = r3 + r4
            goto L65
        L62:
            r10 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L62
            throw r10     // Catch: java.lang.Throwable -> La0
        L65:
            int r10 = r10 + r2
        L66:
            if (r10 >= r0) goto L9a
            java.util.ArrayList r2 = r9.f1701b     // Catch: java.lang.Throwable -> La0
            java.lang.Object r2 = r2.get(r10)     // Catch: java.lang.Throwable -> La0
            ru.zdevs.zarchiver.ui.editor.b$d r2 = (ru.zdevs.zarchiver.ui.editor.b.d) r2     // Catch: java.lang.Throwable -> La0
            r2.f1723a = r3     // Catch: java.lang.Throwable -> La0
            int r4 = r2.f1726d     // Catch: java.lang.Throwable -> La0
            int r3 = r3 + r4
            int[] r4 = r2.f1730h     // Catch: java.lang.Throwable -> La0
            if (r4 == 0) goto L7b
            if (r11 == 0) goto L87
        L7b:
            ru.zdevs.zarchiver.ui.editor.a r4 = r9.f1710k     // Catch: java.lang.Throwable -> La0
            monitor-enter(r4)     // Catch: java.lang.Throwable -> La0
            ru.zdevs.zarchiver.ui.editor.a r5 = r9.f1710k     // Catch: java.lang.Throwable -> L97
            c1.b r6 = r9.f1711l     // Catch: java.lang.Throwable -> L97
            byte r1 = r2.f(r5, r6, r1, r13)     // Catch: java.lang.Throwable -> L97
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L97
        L87:
            int r4 = r2.f1727e     // Catch: java.lang.Throwable -> La0
            if (r4 == 0) goto L8d
            if (r12 == 0) goto L94
        L8d:
            ru.zdevs.zarchiver.ui.editor.e r4 = r9.f1700a     // Catch: java.lang.Throwable -> La0
            ru.zdevs.zarchiver.ui.editor.EditableView r4 = (ru.zdevs.zarchiver.ui.editor.EditableView) r4     // Catch: java.lang.Throwable -> La0
            r4.l(r2)     // Catch: java.lang.Throwable -> La0
        L94:
            int r10 = r10 + 1
            goto L66
        L97:
            r10 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L97
            throw r10     // Catch: java.lang.Throwable -> La0
        L9a:
            r9.f1712m = r1     // Catch: java.lang.Throwable -> La0
            r9.f1702c = r3     // Catch: java.lang.Throwable -> La0
            monitor-exit(r9)
            return
        La0:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ui.editor.b.q(int, boolean, boolean, boolean):void");
    }

    public final synchronized void r(boolean z2, boolean z3, boolean z4) {
        if (this.f1702c != 0) {
            boolean z5 = false;
            if (z4) {
                synchronized (this.f1710k) {
                    int size = this.f1701b.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        d dVar = (d) this.f1701b.get(i2);
                        for (int i3 = 0; i3 < dVar.f1729g; i3++) {
                            int[] iArr = dVar.f1730h;
                            iArr[i3] = iArr[i3] & 8388607;
                        }
                    }
                }
            }
            q(-1, z2, (z3 || z4) ? true : true, !z4);
        }
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        int m2 = m(obj);
        if (m2 >= 0) {
            this.f1706g[m2] = -1;
            if (m2 == 1) {
                n(1);
                return;
            }
            return;
        }
        Integer remove = this.f1709j.remove(obj);
        if (remove != null) {
            this.f1708i[remove.intValue()] = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0157 A[Catch: all -> 0x01a9, TryCatch #0 {, blocks: (B:4:0x000d, B:10:0x001e, B:17:0x0030, B:24:0x003f, B:28:0x004f, B:30:0x0059, B:32:0x005d, B:34:0x006a, B:37:0x0093, B:39:0x009d, B:41:0x00a1, B:43:0x00a6, B:45:0x00ac, B:47:0x00b2, B:49:0x00bb, B:51:0x00c0, B:52:0x00c8, B:57:0x00dc, B:59:0x00e0, B:63:0x00ed, B:65:0x00f2, B:67:0x00f6, B:71:0x0103, B:73:0x0108, B:75:0x0110, B:77:0x0120, B:80:0x012c, B:82:0x0132, B:91:0x014c, B:93:0x0157, B:94:0x0163, B:96:0x0172, B:98:0x017f, B:103:0x018f, B:105:0x0195, B:106:0x01a0, B:107:0x01a3, B:55:0x00cf, B:56:0x00d7, B:36:0x0077, B:27:0x0049, B:13:0x0026), top: B:113:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0172 A[Catch: all -> 0x01a9, TryCatch #0 {, blocks: (B:4:0x000d, B:10:0x001e, B:17:0x0030, B:24:0x003f, B:28:0x004f, B:30:0x0059, B:32:0x005d, B:34:0x006a, B:37:0x0093, B:39:0x009d, B:41:0x00a1, B:43:0x00a6, B:45:0x00ac, B:47:0x00b2, B:49:0x00bb, B:51:0x00c0, B:52:0x00c8, B:57:0x00dc, B:59:0x00e0, B:63:0x00ed, B:65:0x00f2, B:67:0x00f6, B:71:0x0103, B:73:0x0108, B:75:0x0110, B:77:0x0120, B:80:0x012c, B:82:0x0132, B:91:0x014c, B:93:0x0157, B:94:0x0163, B:96:0x0172, B:98:0x017f, B:103:0x018f, B:105:0x0195, B:106:0x01a0, B:107:0x01a3, B:55:0x00cf, B:56:0x00d7, B:36:0x0077, B:27:0x0049, B:13:0x0026), top: B:113:0x000d }] */
    @Override // android.text.Editable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized android.text.Editable replace(int r21, int r22, java.lang.CharSequence r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ui.editor.b.replace(int, int, java.lang.CharSequence, int, int):android.text.Editable");
    }

    @Override // android.text.Editable
    public final void setFilters(InputFilter[] inputFilterArr) {
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i2, int i3, int i4) {
        int m2 = m(obj);
        int i5 = 0;
        if (m2 >= 0) {
            int[] iArr = this.f1706g;
            iArr[m2] = i2;
            this.f1707h[m2] = i4;
            if (m2 == 1) {
                int i6 = iArr[0];
                int i7 = iArr[1];
                if (i6 > i7 && i7 != -1) {
                    iArr[0] = i7;
                    iArr[1] = i6;
                }
                n(1);
                return;
            }
            return;
        }
        e h2 = h(obj);
        if (h2 != null) {
            h2.f1733b = i2;
            h2.f1734c = i3;
            h2.f1735d = i4;
        } else {
            e eVar = new e(obj, i2, i3, i4);
            while (true) {
                e[] eVarArr = this.f1708i;
                if (i5 >= eVarArr.length) {
                    break;
                } else if (eVarArr[i5] == null) {
                    eVarArr[i5] = eVar;
                    this.f1709j.put(eVar.f1732a, Integer.valueOf(i5));
                    break;
                } else {
                    i5++;
                }
            }
        }
        boolean z2 = obj instanceof SpanWatcher;
        boolean z3 = obj instanceof TextWatcher;
    }

    @Override // java.lang.CharSequence
    public final synchronized CharSequence subSequence(int i2, int i3) {
        if (i2 == i3) {
            return "";
        }
        int f2 = f(i2);
        int f3 = f(i3 - 1);
        if (f2 == f3) {
            d e2 = e(f2, -1);
            return new c(e2.f1725c, i2 - e2.f1723a, i3 - i2);
        }
        StringBuilder sb = new StringBuilder();
        for (int i4 = f2; i4 <= f3; i4++) {
            d d2 = d(i4);
            if (d2 == null) {
                break;
            }
            if (i4 == f2) {
                int i5 = i2 - d2.f1723a;
                sb.append(d2.f1725c, i5, d2.f1726d - i5);
            } else if (i4 == f3) {
                sb.append(d2.f1725c, 0, Math.min(i3 - d2.f1723a, d2.f1726d));
            } else {
                sb.append(d2.f1725c, 0, d2.f1726d);
            }
        }
        return sb;
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return "";
    }

    @Override // android.text.Editable, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) {
        append(charSequence);
        return this;
    }

    @Override // android.text.Editable
    public final Editable insert(int i2, CharSequence charSequence) {
        replace(i2, i2, charSequence, 0, charSequence.length());
        return this;
    }

    @Override // android.text.Editable, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i2, int i3) {
        append(charSequence, i2, i3);
        return this;
    }

    @Override // android.text.Editable, java.lang.Appendable
    public final Editable append(char c2) {
        append((CharSequence) String.valueOf(c2));
        return this;
    }

    @Override // android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        int i2 = this.f1702c;
        replace(i2, i2, charSequence, 0, charSequence.length());
        return this;
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public int f1723a;

        /* renamed from: b  reason: collision with root package name */
        public int f1724b;

        /* renamed from: c  reason: collision with root package name */
        public char[] f1725c;

        /* renamed from: d  reason: collision with root package name */
        public int f1726d;

        /* renamed from: e  reason: collision with root package name */
        public int f1727e;

        /* renamed from: f  reason: collision with root package name */
        public int f1728f;

        /* renamed from: g  reason: collision with root package name */
        public int f1729g;

        /* renamed from: h  reason: collision with root package name */
        public int[] f1730h;

        /* renamed from: i  reason: collision with root package name */
        public byte[] f1731i;

        public d(int i2, int i3) {
            this.f1724b = i3;
            this.f1725c = new char[i2];
            this.f1726d = 0;
            this.f1730h = null;
            this.f1728f = 0;
            this.f1727e = 0;
        }

        public final int a(b1.e eVar, int i2, int i3, float f2) {
            int i4;
            char[] cArr;
            int i5 = 0;
            if (i2 == i3) {
                return 0;
            }
            int i6 = this.f1726d;
            if (i3 == i6 && i3 > 0) {
                int i7 = i3 - 1;
                if (this.f1725c[i7] == '\n') {
                    i4 = i7;
                    cArr = this.f1725c;
                    if (cArr[i2] != '\t' && i6 < 1024) {
                        int i8 = (int) f2;
                        if (eVar.f217e == 0) {
                            eVar.f217e = (int) (eVar.f213a.measureText(" ") * 3.0f);
                        }
                        int i9 = eVar.f217e;
                        int i10 = i8 / i9;
                        if (i8 % i9 > i9 / 2) {
                            i5 = 1;
                        }
                        return Math.min(i10 + i5, i4);
                    }
                    return eVar.f213a.getOffsetForAdvance(cArr, i2, i4, i2, i4, false, f2);
                }
            }
            i4 = i3;
            cArr = this.f1725c;
            if (cArr[i2] != '\t') {
            }
            return eVar.f213a.getOffsetForAdvance(cArr, i2, i4, i2, i4, false, f2);
        }

        public final int b(int i2) {
            return this.f1730h[i2 + 1] & 8388607;
        }

        public final int c(int i2) {
            return this.f1730h[i2] & 8388607;
        }

        public final boolean d(int i2) {
            int i3 = this.f1723a;
            return i2 >= i3 && i2 <= (i3 + this.f1726d) - (this.f1724b & 1);
        }

        public final boolean e(int i2, int i3) {
            int i4;
            int[] iArr = this.f1730h;
            int i5 = iArr[i3 + 1] & 8388607;
            if (i5 == this.f1726d) {
                i4 = this.f1724b & 1;
            } else {
                i4 = 1;
            }
            int i6 = i5 - i4;
            if (i2 >= (iArr[i3] & 8388607) && i2 <= i6) {
                return true;
            }
            return false;
        }

        public final byte f(ru.zdevs.zarchiver.ui.editor.a aVar, c1.b bVar, byte b2, boolean z2) {
            int i2;
            this.f1729g = 0;
            int[] iArr = this.f1730h;
            byte[] bArr = null;
            if (iArr == null) {
                this.f1730h = new int[10];
                if (bVar != null) {
                    bArr = new byte[10];
                }
                this.f1731i = bArr;
            } else if (bVar == null) {
                this.f1731i = null;
            } else if (this.f1731i == null) {
                this.f1731i = new byte[iArr.length];
            }
            this.f1724b &= -3;
            char[] cArr = this.f1725c;
            int i3 = this.f1726d;
            C0035b c0035b = aVar.f1697a;
            c0035b.f1716a = cArr;
            c0035b.f1719d = 0;
            c0035b.f1717b = 0;
            c0035b.f1718c = i3;
            aVar.c(c0035b);
            int i4 = -1;
            int i5 = 1;
            int i6 = 0;
            int i7 = 0;
            char c2 = 0;
            byte b3 = 0;
            int i8 = 0;
            int a2 = aVar.a();
            int i9 = -1;
            int i10 = 1;
            byte b4 = b2;
            while (a2 != i4) {
                if (a2 > 0 && this.f1730h[i9] + i5 == a2) {
                    char[] cArr2 = this.f1725c;
                    int i11 = a2 - 1;
                    char c3 = cArr2[i11];
                    if (bVar != null) {
                        b3 = bVar.a(b4, c3, cArr2, i11);
                    }
                    if (i10 != 0) {
                        if (c3 == '\t') {
                            i10 = i5;
                        } else {
                            i10 = 0;
                        }
                    }
                    if (c2 != 0 && c2 == c3 && b3 == b4) {
                        int[] iArr2 = this.f1730h;
                        iArr2[i9] = iArr2[i9] + i5;
                        if (bVar != null) {
                            this.f1731i[i9] = b3;
                        }
                    } else {
                        if (Character.isWhitespace(c3) && c3 != '\t' && c3 != '\n') {
                            i2 = i5;
                        } else {
                            i2 = 0;
                        }
                        if (i8 != 0 && i2 != 0) {
                            int[] iArr3 = this.f1730h;
                            iArr3[i9] = iArr3[i9] + i5;
                            if (bVar != null) {
                                this.f1731i[i9] = b3;
                            }
                        } else {
                            i8 = i2;
                            c2 = c3;
                        }
                    }
                    a2 = aVar.b();
                    i4 = -1;
                    i5 = 1;
                } else {
                    if (bVar != null) {
                        b3 = bVar.e(b4);
                    }
                    c2 = 0;
                    i8 = 0;
                }
                int i12 = this.f1729g;
                if (i12 >= this.f1730h.length) {
                    int max = Math.max((this.f1726d - (i12 * 200)) / 200, 10);
                    this.f1730h = Arrays.copyOf(this.f1730h, this.f1729g + max);
                    if (bVar != null) {
                        this.f1731i = Arrays.copyOf(this.f1731i, this.f1729g + max);
                    }
                }
                if (z2) {
                    if (i6 != 0 && i9 > 0) {
                        int[] iArr4 = this.f1730h;
                        int i13 = iArr4[i9];
                        int i14 = i9 - 1;
                        int i15 = iArr4[i14];
                        int i16 = i13 - i15;
                        if (i16 > i5 && i16 == (i7 & 8388607) - (i6 & 8388607)) {
                            iArr4[i14] = i15 | (i6 & (-8388608));
                        }
                    }
                    i6 = i7;
                    i7 = this.f1730h[this.f1729g];
                }
                int[] iArr5 = this.f1730h;
                int i17 = this.f1729g;
                iArr5[i17] = a2;
                if (bVar != null && i17 > 0) {
                    if ((b3 & 64) != 0) {
                        this.f1731i[i9] = b4;
                        b4 = (byte) (b3 & (-65));
                    } else {
                        this.f1731i[i9] = b3;
                        b4 = b3;
                    }
                }
                this.f1729g = i17 + 1;
                i9++;
                a2 = aVar.b();
                i4 = -1;
                i5 = 1;
            }
            if (z2 && i6 != 0 && i9 > 0) {
                int[] iArr6 = this.f1730h;
                int i18 = iArr6[i9];
                int i19 = i9 - 1;
                int i20 = iArr6[i19];
                int i21 = i18 - i20;
                if (i21 > 1 && i21 == (i7 & 8388607) - (i6 & 8388607)) {
                    iArr6[i19] = (i6 & (-8388608)) | i20;
                }
            }
            int i22 = this.f1729g;
            if (i22 == 1) {
                int[] iArr7 = this.f1730h;
                iArr7[i22] = iArr7[i9];
                this.f1729g = i22 + 1;
                i9++;
            }
            int i23 = this.f1729g + 1;
            while (true) {
                int[] iArr8 = this.f1730h;
                if (i23 >= iArr8.length) {
                    break;
                }
                iArr8[i23] = 0;
                i23++;
            }
            if (bVar != null) {
                b4 = bVar.d(b4);
            }
            if (bVar != null && this.f1729g > 0) {
                this.f1731i[i9] = b4;
            }
            if (i10 == 0 && this.f1726d < 1024) {
                this.f1724b |= 2;
            }
            return b4;
        }

        public final int g(b1.e eVar, int i2) {
            int[] iArr = this.f1730h;
            int i3 = iArr[i2];
            int i4 = (-8388608) & i3;
            if (i4 > 0) {
                return i4 >>> 23;
            }
            int i5 = i3 & 8388607;
            int h2 = h(eVar, i5, (iArr[i2 + 1] & 8388607) - i5);
            if (h2 <= 511) {
                int[] iArr2 = this.f1730h;
                iArr2[i2] = iArr2[i2] | (h2 << 23);
            }
            return h2;
        }

        public final int h(b1.e eVar, int i2, int i3) {
            if (i3 == 0) {
                return 0;
            }
            char[] cArr = this.f1725c;
            if (cArr[i2] == '\t' && this.f1726d < 1024) {
                if (eVar.f217e == 0) {
                    eVar.f217e = (int) (eVar.f213a.measureText(" ") * 3.0f);
                }
                return eVar.f217e * i3;
            }
            return (int) eVar.c(i2, i3, cArr, this.f1726d);
        }

        public final void i(boolean z2) {
            if (z2) {
                this.f1724b |= 1;
            } else {
                this.f1724b &= -2;
            }
        }

        public d(StringBuilder sb, int i2) {
            this.f1726d = i2 + 0;
            this.f1724b = (i2 <= 0 || sb.charAt(i2 + (-1)) != '\n') ? 0 : 1;
            char[] cArr = new char[this.f1726d];
            this.f1725c = cArr;
            TextUtils.getChars(sb, 0, i2, cArr, 0);
            this.f1730h = null;
            this.f1728f = 0;
            this.f1727e = 0;
        }
    }

    @Override // android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i2, int i3) {
        int i4 = this.f1702c;
        replace(i4, i4, charSequence, i2, i3);
        return this;
    }

    @Override // android.text.Editable
    public final Editable replace(int i2, int i3, CharSequence charSequence) {
        replace(i2, i3, charSequence, 0, charSequence.length());
        return this;
    }
}
