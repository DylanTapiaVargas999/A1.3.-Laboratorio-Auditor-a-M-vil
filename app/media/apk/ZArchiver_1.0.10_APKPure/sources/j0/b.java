package j0;

import android.content.ContentProviderClient;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import b.d;
import g0.f;
import g0.h;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import k0.c;
import k0.e;
/* loaded from: classes.dex */
public final class b extends f {

    /* renamed from: b  reason: collision with root package name */
    public c.b f971b;

    public b(h hVar, c.b bVar) {
        super(hVar);
        this.f971b = bVar;
    }

    public final boolean A() {
        c.b bVar;
        boolean z2;
        if (this.f971b == null) {
            h hVar = this.f912a;
            ContentProviderClient e2 = c.e(hVar);
            c.b bVar2 = null;
            if (e2 != null) {
                try {
                    Cursor query = e2.query(c.g(hVar), c.f985a, "get=file", null, null);
                    if (query != null) {
                        if (query.moveToNext()) {
                            bVar = new c.b();
                            bVar.f993a = query.getString(0);
                            bVar.f994b = query.getString(1);
                            if (query.getInt(3) == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            bVar.f995c = z2;
                            bVar.f996d = query.getLong(4);
                            bVar.f997e = query.getLong(2);
                        } else {
                            bVar = null;
                        }
                        query.close();
                        bVar2 = bVar;
                    }
                } catch (Exception unused) {
                } catch (Throwable th) {
                    c.b(e2);
                    throw th;
                }
                c.b(e2);
            }
            this.f971b = bVar2;
        }
        if (this.f971b != null) {
            return true;
        }
        return false;
    }

    @Override // g0.f
    public final boolean a(h hVar) {
        if (hVar.k()) {
            String str = hVar.f925e;
            h hVar2 = this.f912a;
            if (str.equals(hVar2.f925e)) {
                return c.c(hVar2, hVar, false);
            }
        }
        return false;
    }

    @Override // g0.f
    public final h b(String str) {
        return null;
    }

    @Override // g0.f
    public final boolean c() {
        h hVar = this.f912a;
        ContentProviderClient e2 = c.e(hVar);
        boolean z2 = false;
        if (e2 != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("_account", hVar.f925e);
                bundle.putParcelable("_uri", c.g(hVar));
                Bundle call = e2.call("remove", null, bundle);
                if (call != null) {
                    if (call.getInt("_ret") == 0) {
                        z2 = true;
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                c.b(e2);
                throw th;
            }
            c.b(e2);
        }
        return z2;
    }

    @Override // g0.f
    public final boolean d() {
        return A();
    }

    @Override // g0.f
    public final boolean f(String str) {
        return false;
    }

    @Override // g0.f
    public final String h() {
        return c.f(this.f912a);
    }

    @Override // g0.f
    public final boolean k() {
        return A() && this.f971b.f995c;
    }

    @Override // g0.f
    public final boolean l() {
        return A() && !this.f971b.f995c;
    }

    @Override // g0.f
    public final boolean m() {
        return false;
    }

    @Override // g0.f
    public final long n() {
        if (A()) {
            return this.f971b.f996d;
        }
        return 0L;
    }

    @Override // g0.f
    public final long o() {
        if (A()) {
            return this.f971b.f997e;
        }
        return 0L;
    }

    @Override // g0.f
    public final f[] p() {
        h hVar = this.f912a;
        ContentProviderClient e2 = c.e(hVar);
        int i2 = 0;
        ArrayList<c.b> arrayList = null;
        if (e2 != null) {
            ArrayList arrayList2 = new ArrayList(0);
            try {
                Cursor query = e2.query(c.g(hVar), c.f985a, "get=list", null, null);
                if (query != null) {
                    arrayList2.ensureCapacity(query.getCount());
                    while (query.moveToNext()) {
                        c.b bVar = new c.b();
                        bVar.f993a = query.getString(0);
                        boolean z2 = true;
                        bVar.f994b = query.getString(1);
                        if (query.getInt(3) != 1) {
                            z2 = false;
                        }
                        bVar.f995c = z2;
                        bVar.f996d = query.getLong(4);
                        bVar.f997e = query.getLong(2);
                        arrayList2.add(bVar);
                    }
                    query.close();
                }
                c.b(e2);
                arrayList = arrayList2;
            } catch (Exception unused) {
                c.b(e2);
            } catch (Throwable th) {
                c.b(e2);
                throw th;
            }
        }
        if (arrayList == null) {
            return new f[0];
        }
        f[] fVarArr = new f[arrayList.size()];
        for (c.b bVar2 : arrayList) {
            h hVar2 = new h(bVar2.f993a, hVar);
            hVar2.f924d = bVar2.f994b;
            fVarArr[i2] = new b(hVar2, bVar2);
            i2++;
        }
        return fVarArr;
    }

    @Override // g0.f
    public final boolean q(String str) {
        h hVar = this.f912a;
        ContentProviderClient e2 = c.e(hVar);
        boolean z2 = false;
        if (e2 != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("_account", hVar.f925e);
                bundle.putParcelable("_uri", c.g(hVar));
                bundle.putString("_name", str);
                Bundle call = e2.call("mkdir", null, bundle);
                if (call != null) {
                    if (call.getInt("_ret") == 0) {
                        z2 = true;
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                c.b(e2);
                throw th;
            }
            c.b(e2);
        }
        return z2;
    }

    @Override // g0.f
    public final boolean s(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // g0.f
    public final boolean t(h hVar) {
        if (hVar.k()) {
            String str = hVar.f925e;
            h hVar2 = this.f912a;
            if (str.equals(hVar2.f925e)) {
                return c.c(hVar2, hVar, true);
            }
            return false;
        }
        return false;
    }

    @Override // g0.f
    public final ParcelFileDescriptor v(int i2) {
        boolean z2;
        ContentProviderClient e2;
        String str;
        ParcelFileDescriptor parcelFileDescriptor;
        boolean K = d.K(i2, 36864);
        h hVar = this.f912a;
        if (K) {
            e2 = c.e(hVar);
            parcelFileDescriptor = null;
            if (e2 != null) {
                try {
                    parcelFileDescriptor = e2.openFile(c.g(hVar), "rt");
                } catch (Exception unused) {
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            if ((i2 & 536870912) == 536870912) {
                z2 = true;
            } else {
                z2 = false;
            }
            e2 = c.e(hVar);
            try {
                if (e2 != null) {
                    try {
                        Uri g2 = c.g(hVar);
                        if (z2) {
                            str = "w";
                        } else {
                            str = "r";
                        }
                        ParcelFileDescriptor openFile = e2.openFile(g2, str);
                        c.b(e2);
                        parcelFileDescriptor = openFile;
                    } catch (RemoteException unused2) {
                        throw new FileNotFoundException();
                    }
                } else {
                    throw new FileNotFoundException();
                }
            } finally {
                c.b(e2);
            }
        }
        if (parcelFileDescriptor != null) {
            return parcelFileDescriptor;
        }
        throw new FileNotFoundException();
    }

    @Override // g0.f
    public final InputStream w() {
        long o2 = o();
        h hVar = this.f912a;
        ContentProviderClient e2 = c.e(hVar);
        k0.d dVar = null;
        if (e2 != null) {
            try {
                ParcelFileDescriptor openFile = e2.openFile(c.g(hVar), "r");
                if (openFile != null) {
                    dVar = new k0.d(e2, hVar, openFile, o2);
                }
            } catch (Exception unused) {
            }
            c.b(e2);
        }
        if (dVar != null) {
            return dVar;
        }
        throw new FileNotFoundException();
    }

    @Override // g0.f
    public final OutputStream x(long j2) {
        h hVar = this.f912a;
        ContentProviderClient e2 = c.e(hVar);
        e eVar = null;
        if (e2 != null) {
            String str = "w";
            if (j2 > 0) {
                try {
                    str = "w" + j2;
                } catch (Exception unused) {
                }
            }
            ParcelFileDescriptor openFile = e2.openFile(c.g(hVar), str);
            if (openFile != null) {
                eVar = new e(e2, hVar, openFile);
            }
            c.b(e2);
        }
        if (eVar != null) {
            return eVar;
        }
        throw new FileNotFoundException();
    }

    @Override // g0.f
    public final boolean y(String str) {
        h hVar = this.f912a;
        ContentProviderClient e2 = c.e(hVar);
        boolean z2 = false;
        if (e2 != null) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("_account", hVar.f925e);
                bundle.putParcelable("_uri", c.g(hVar));
                bundle.putString("_name", str);
                Bundle call = e2.call("rename", null, bundle);
                if (call != null) {
                    if (call.getInt("_ret") == 0) {
                        z2 = true;
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                c.b(e2);
                throw th;
            }
            c.b(e2);
        }
        return z2;
    }

    @Override // g0.f
    public final boolean z(long j2, OutputStream outputStream) {
        return false;
    }

    public b(h hVar) {
        super(hVar);
        this.f971b = null;
    }
}
