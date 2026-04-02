package l0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import g0.h;
import java.util.ArrayList;
import java.util.Collections;
import ru.zdevs.zarchiver.io.SAF;
import ru.zdevs.zarchiver.provider.FileProvider;
import w0.c;
import w0.f;
/* loaded from: classes.dex */
public final class d implements g0.c {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f1031a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1032b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList<String> f1033c;

    /* renamed from: d  reason: collision with root package name */
    public final String f1034d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1035e;

    public d(ArrayList<String> arrayList, String str, int i2) {
        this.f1031a = null;
        this.f1032b = null;
        this.f1033c = arrayList;
        this.f1034d = str;
        this.f1035e = i2;
    }

    public static d f(String str) {
        h m2;
        Cursor cursor;
        String y2 = b.d.y(str);
        String A = b.d.A(str);
        String[] a2 = f.a(A);
        int i2 = 0;
        Cursor cursor2 = null;
        if (a2 == null) {
            c.a e2 = w0.c.e(A);
            if (e2 == null || !b.d.K(e2.f2058f, 4)) {
                return null;
            }
            m2 = null;
        } else {
            m2 = SAF.m(a2[0], a2[2], false, false);
        }
        if (m2 != null) {
            try {
                Uri l2 = SAF.l(1, m2.f923c);
                if (l2 == null) {
                    cursor = null;
                } else {
                    cursor = SAF.s(l2, SAF.f1540b);
                }
            } catch (Exception unused) {
                cursor = null;
            } catch (Throwable th) {
                th = th;
            }
            if (cursor == null) {
                m0.d.b(cursor);
                return null;
            }
            try {
                ArrayList arrayList = new ArrayList();
                while (cursor.moveToNext()) {
                    if (!"vnd.android.document/directory".equals(cursor.getString(1))) {
                        String string = cursor.getString(0);
                        if (b.d.E(string) == 9) {
                            arrayList.add(string);
                        }
                    }
                }
                Collections.sort(arrayList, new g1.e(1));
                int size = arrayList.size();
                while (true) {
                    if (i2 < size) {
                        if (y2.equals(arrayList.get(i2))) {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 >= 0) {
                    d dVar = new d(arrayList, m2.f923c, i2);
                    m0.d.b(cursor);
                    return dVar;
                }
            } catch (Exception unused2) {
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursor;
                m0.d.b(cursor2);
                throw th;
            }
            m0.d.b(cursor);
        }
        return null;
    }

    @Override // g0.c
    public final int a() {
        return this.f1035e;
    }

    @Override // g0.c
    public final Uri b(Context context, int i2) {
        Uri uri = this.f1031a;
        if (uri != null) {
            return uri;
        }
        ArrayList<String> arrayList = this.f1033c;
        if (arrayList != null) {
            return FileProvider.c(b.d.i(this.f1034d, arrayList.get(i2)));
        }
        return null;
    }

    @Override // g0.c
    public final boolean c() {
        return true;
    }

    @Override // g0.c
    public final g.a d(int i2) {
        Uri uri = this.f1031a;
        if (uri != null) {
            return new g.a(uri, null, null);
        }
        ArrayList<String> arrayList = this.f1033c;
        if (arrayList != null) {
            try {
                Uri k2 = SAF.k(0, b.d.i(this.f1034d, arrayList.get(i2)));
                if (k2 != null) {
                    return new g.a(k2, null, null);
                }
                throw new NullPointerException("Uri must not be null");
            } catch (Exception e2) {
                String message = e2.getMessage();
                if (message == null) {
                    message = "Failed to get Uri for document";
                }
                return new g.a(message);
            }
        }
        return new g.a("Error");
    }

    @Override // g0.c
    public final h e() {
        Uri uri = this.f1031a;
        if (uri != null) {
            if (!"file".equals(uri.getScheme())) {
                return null;
            }
            return new h(b.d.A(uri.getPath()));
        }
        String str = this.f1034d;
        if (str == null) {
            return null;
        }
        return new h(str);
    }

    @Override // g0.c
    public final int getCount() {
        if (this.f1031a != null) {
            return 1;
        }
        ArrayList<String> arrayList = this.f1033c;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // g0.c
    public final String getName(int i2) {
        String str = this.f1032b;
        if (str != null) {
            return str;
        }
        ArrayList<String> arrayList = this.f1033c;
        if (arrayList != null) {
            return arrayList.get(i2);
        }
        return "";
    }

    @Override // g0.c
    public final boolean remove(int i2) {
        ArrayList<String> arrayList = this.f1033c;
        if (arrayList != null) {
            arrayList.remove(i2);
            return true;
        }
        return false;
    }

    public d(Uri uri, String str) {
        this.f1031a = uri;
        this.f1032b = str;
        this.f1033c = null;
        this.f1034d = null;
        this.f1035e = 0;
    }
}
