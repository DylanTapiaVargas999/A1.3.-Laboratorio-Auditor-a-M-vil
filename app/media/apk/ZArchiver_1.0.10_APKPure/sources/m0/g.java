package m0;

import java.io.InputStreamReader;
import java.io.Reader;
/* loaded from: classes.dex */
public final class g extends Reader {

    /* renamed from: a  reason: collision with root package name */
    public final Reader f1059a;

    /* renamed from: b  reason: collision with root package name */
    public final char[] f1060b;

    /* renamed from: c  reason: collision with root package name */
    public int f1061c;

    /* renamed from: d  reason: collision with root package name */
    public int f1062d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1063e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f1064f;

    public g(InputStreamReader inputStreamReader) {
        super(inputStreamReader);
        this.f1063e = false;
        this.f1064f = false;
        this.f1059a = inputStreamReader;
        this.f1060b = new char[8192];
        this.f1061c = 0;
        this.f1062d = 0;
    }

    public final void a() {
        int read;
        do {
            char[] cArr = this.f1060b;
            read = this.f1059a.read(cArr, 0, cArr.length);
        } while (read == 0);
        if (read > 0) {
            this.f1061c = read;
            this.f1062d = 0;
        }
    }

    public final int b(char[] cArr, int i2, int i3) {
        if (this.f1062d >= this.f1061c) {
            a();
            if (this.f1062d >= this.f1061c) {
                return -1;
            }
        }
        boolean z2 = this.f1063e;
        char[] cArr2 = this.f1060b;
        if (z2) {
            this.f1063e = false;
            int i4 = this.f1062d;
            if (cArr2[i4] == '\n') {
                int i5 = i4 + 1;
                this.f1062d = i5;
                if (i5 >= this.f1061c) {
                    a();
                    if (this.f1062d >= this.f1061c) {
                        return -1;
                    }
                }
            }
        }
        int min = Math.min(i3, this.f1061c - this.f1062d);
        System.arraycopy(cArr2, this.f1062d, cArr, i2, min);
        this.f1062d += min;
        return min;
    }

    public final boolean c(StringBuilder sb) {
        int length = sb.length();
        synchronized (((Reader) this).lock) {
            while (true) {
                boolean z2 = true;
                boolean z3 = false;
                if (this.f1062d >= this.f1061c) {
                    a();
                    if (this.f1062d >= this.f1061c) {
                        if (sb.length() <= length) {
                            z2 = false;
                        }
                        return z2;
                    }
                }
                if (this.f1063e) {
                    char[] cArr = this.f1060b;
                    int i2 = this.f1062d;
                    if (cArr[i2] == '\n') {
                        this.f1062d = i2 + 1;
                    }
                }
                this.f1063e = false;
                int i3 = this.f1062d;
                char c2 = 0;
                while (i3 < this.f1061c) {
                    c2 = this.f1060b[i3];
                    if (c2 != '\n' && c2 != '\r') {
                        i3++;
                    }
                    z3 = true;
                }
                int i4 = this.f1062d;
                this.f1062d = i3;
                if (z3) {
                    sb.append(this.f1060b, i4, i3 - i4);
                    sb.append('\n');
                    this.f1062d++;
                    if (c2 == '\r') {
                        this.f1063e = true;
                        this.f1064f = true;
                    }
                    return true;
                }
                sb.append(this.f1060b, i4, i3 - i4);
            }
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (((Reader) this).lock) {
            d.d(this.f1059a);
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i2, int i3) {
        int i4;
        synchronized (((Reader) this).lock) {
            if (i2 >= 0) {
                if (i2 <= cArr.length && i3 >= 0 && (i4 = i2 + i3) <= cArr.length && i4 >= 0) {
                    if (i3 == 0) {
                        return 0;
                    }
                    int b2 = b(cArr, i2, i3);
                    if (b2 <= 0) {
                        return b2;
                    }
                    while (b2 < i3 && this.f1059a.ready()) {
                        int b3 = b(cArr, i2 + b2, i3 - b2);
                        if (b3 <= 0) {
                            break;
                        }
                        b2 += b3;
                    }
                    return b2;
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }
}
