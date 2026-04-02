package g0;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.File;
import ru.zdevs.zarchiver.io.SAF;
/* loaded from: classes.dex */
public final class h implements Comparable<h>, Parcelable {
    public static final Parcelable.Creator<h> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public String f921a;

    /* renamed from: b  reason: collision with root package name */
    public String f922b;

    /* renamed from: c  reason: collision with root package name */
    public String f923c;

    /* renamed from: d  reason: collision with root package name */
    public String f924d;

    /* renamed from: e  reason: collision with root package name */
    public String f925e;

    /* renamed from: f  reason: collision with root package name */
    public int f926f;

    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<h> {
        @Override // android.os.Parcelable.Creator
        public final h createFromParcel(Parcel parcel) {
            return new h(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final h[] newArray(int i2) {
            return new h[i2];
        }
    }

    public h() {
        throw null;
    }

    public h(h hVar) {
        this.f921a = hVar.f921a;
        this.f922b = hVar.f922b;
        this.f923c = hVar.f923c;
        this.f924d = hVar.f924d;
        this.f925e = hVar.f925e;
        this.f926f = hVar.f926f;
    }

    public final void a(String str) {
        if (u0.h.e(str)) {
            return;
        }
        if (g()) {
            this.f925e = b.d.i(this.f925e, str);
        } else {
            this.f923c = b.d.i(this.f923c, str);
        }
        this.f926f = 0;
    }

    @Override // java.lang.Comparable
    /* renamed from: b */
    public final int compareTo(h hVar) {
        return toString().compareTo(hVar.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c() {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g0.h.c():boolean");
    }

    public final boolean d(h hVar) {
        if (hVar == null || !this.f921a.equals(hVar.f921a) || !b.d.n(this.f923c, hVar.f923c) || !u0.h.f(this.f922b, hVar.f922b) || !u0.h.f(this.f925e, hVar.f925e)) {
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String e() {
        String[] g2;
        if (g()) {
            if (!u0.h.e(this.f925e)) {
                return b.d.y(this.f925e);
            }
        } else if (m() && this.f923c.indexOf(47, 5) == -1 && (g2 = SAF.g(this.f923c)) != null) {
            String str = g2[1];
            if (str != null) {
                return b.d.y(str);
            }
            return b.d.y(g2[0]);
        }
        String y2 = b.d.y(this.f923c);
        String str2 = m0.h.f1065a;
        if (!y2.isEmpty() && y2.charAt(0) == 8234) {
            return y2.substring(1);
        }
        return y2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        return d((h) obj);
    }

    public final h f() {
        h hVar = new h(this);
        if (hVar.c()) {
            return hVar;
        }
        return null;
    }

    public final boolean g() {
        if (!"arch".equals(this.f921a) && !"rarch".equals(this.f921a)) {
            return false;
        }
        return true;
    }

    public final boolean h() {
        return "rarch".equals(this.f921a);
    }

    public final int hashCode() {
        int hashCode;
        if (this.f926f == 0) {
            int hashCode2 = this.f921a.hashCode();
            int hashCode3 = this.f925e.hashCode() + (this.f923c.hashCode() * 31);
            String str = this.f922b;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            this.f926f = ((hashCode3 + hashCode) * 31) + hashCode2;
        }
        return this.f926f;
    }

    public final boolean i() {
        return this.f923c.startsWith("/uri/");
    }

    public final boolean j() {
        if (!"file".equals(this.f921a) && !"root".equals(this.f921a)) {
            return false;
        }
        return true;
    }

    public final boolean k() {
        if (!"plugin".equals(this.f921a) && !"plglocal".equals(this.f921a)) {
            return false;
        }
        return true;
    }

    public final boolean l() {
        return "root".equals(this.f921a);
    }

    public final boolean m() {
        return "saf".equals(this.f921a);
    }

    public final boolean n() {
        return m() && this.f923c.endsWith("%2F");
    }

    public final boolean o() {
        if (!"file".equals(this.f921a) && !"root".equals(this.f921a) && !"saf".equals(this.f921a)) {
            return false;
        }
        return true;
    }

    public final void p(String str) {
        this.f923c = str;
        this.f926f = 0;
    }

    public final void q(String str) {
        this.f921a = str;
        this.f926f = 0;
    }

    public final String r() {
        if (m()) {
            return this.f923c;
        }
        if (!j()) {
            return "";
        }
        return this.f923c;
    }

    public final Uri s() {
        return Uri.fromParts(this.f921a, this.f923c, this.f925e);
    }

    public final String t() {
        if (g()) {
            return b.d.i(this.f923c, this.f925e);
        }
        if (m()) {
            return this.f923c.replace("/SAF", "/storage").replace("%3A", "/").replace("%2F", "/");
        }
        return this.f923c;
    }

    public final File toFile() {
        if (j() && u0.h.e(this.f925e)) {
            return new File(this.f923c);
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f921a);
        sb.append(":/");
        if (!u0.h.e(this.f922b)) {
            sb.append(this.f922b);
        }
        if (this.f923c.isEmpty() || this.f923c.charAt(0) != '/') {
            sb.append('/');
        }
        sb.append(this.f923c);
        if (!u0.h.e(this.f925e)) {
            sb.append('#');
            sb.append(this.f925e);
        }
        if (!u0.h.e(this.f924d)) {
            sb.append('$');
            sb.append(this.f924d);
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f921a);
        parcel.writeString(this.f922b);
        parcel.writeString(this.f923c);
        parcel.writeString(this.f924d);
        parcel.writeString(this.f925e);
    }

    public h(Uri uri) {
        this.f921a = uri.getScheme();
        this.f922b = uri.getHost();
        this.f923c = uri.getSchemeSpecificPart();
        this.f924d = null;
        String fragment = uri.getFragment();
        this.f925e = fragment;
        if (fragment == null) {
            this.f925e = "";
        }
        this.f926f = 0;
    }

    public h(String str, h hVar) {
        this.f921a = hVar.f921a;
        this.f922b = hVar.f922b;
        if (hVar.g()) {
            this.f923c = hVar.f923c;
            this.f925e = b.d.i(hVar.f925e, str);
        } else if (hVar.n()) {
            this.f923c = hVar.f923c + str;
            this.f925e = hVar.f925e;
        } else {
            this.f923c = b.d.i(hVar.f923c, str);
            this.f925e = hVar.f925e;
        }
        this.f926f = 0;
    }

    public h(String str, h hVar, String str2) {
        this(str, hVar);
        this.f924d = str2;
    }

    public h(String str) {
        if (str.startsWith("/SAF")) {
            this.f921a = "saf";
        } else {
            this.f921a = "file";
        }
        this.f923c = str;
        this.f925e = "";
        this.f922b = null;
        this.f924d = null;
        this.f926f = 0;
    }

    public h(String str, String str2) {
        this.f921a = str;
        this.f923c = str2;
        this.f925e = "";
        this.f922b = null;
        this.f924d = null;
        this.f926f = 0;
    }

    public h(String str, String str2, String str3) {
        this.f921a = str;
        this.f923c = str2;
        this.f925e = str3;
        this.f922b = null;
        this.f924d = null;
        this.f926f = 0;
    }

    public h(String str, String str2, String str3, String str4) {
        this.f921a = str;
        this.f923c = str2;
        this.f925e = str3;
        this.f922b = str4;
        this.f924d = null;
        this.f926f = 0;
    }

    public h(Parcel parcel) {
        this.f921a = parcel.readString();
        this.f922b = parcel.readString();
        this.f923c = parcel.readString();
        this.f924d = parcel.readString();
        this.f925e = parcel.readString();
        this.f926f = 0;
    }
}
