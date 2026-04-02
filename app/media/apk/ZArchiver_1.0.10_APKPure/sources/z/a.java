package z;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0042a();

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<c0.d> f2157a;

    /* renamed from: b  reason: collision with root package name */
    public final g0.h f2158b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2159c;

    /* renamed from: z.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0042a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i2) {
            return new a[i2];
        }
    }

    public a(c0.b bVar, g0.h hVar, int[] iArr) {
        if (iArr.length != 0 && bVar != null && bVar.size() >= 1 && hVar != null) {
            this.f2159c = false;
            this.f2158b = new g0.h(hVar);
            this.f2157a = new ArrayList<>(iArr.length);
            for (int i2 : iArr) {
                this.f2157a.add(bVar.get(i2));
            }
            return;
        }
        throw new Exception("Fill failed");
    }

    public final g0.h a(int i2) {
        c0.d dVar = this.f2157a.get(i2);
        g0.h hVar = this.f2158b;
        if (hVar == null) {
            hVar = ((c0.f) dVar).f320k;
        }
        return new g0.h(dVar.f307a, hVar, dVar.f308b);
    }

    public final String b(int i2) {
        return this.f2157a.get(i2).f307a;
    }

    public final g0.h[] c() {
        ArrayList<c0.d> arrayList = this.f2157a;
        int size = arrayList.size();
        g0.h[] hVarArr = new g0.h[size];
        int i2 = 0;
        g0.h hVar = this.f2158b;
        if (hVar != null) {
            while (i2 < size) {
                hVarArr[i2] = hVar;
                i2++;
            }
        } else {
            while (i2 < size) {
                hVarArr[i2] = ((c0.f) arrayList.get(i2)).f320k;
                i2++;
            }
        }
        return hVarArr;
    }

    public final boolean d(String str) {
        g0.h hVar;
        if (str != null && (hVar = this.f2158b) != null && hVar.j() && b.d.A(str).equals(hVar.f923c)) {
            String y2 = b.d.y(str);
            Iterator<c0.d> it = this.f2157a.iterator();
            while (it.hasNext()) {
                if (y2.equals(it.next().f307a)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean e(int i2) {
        return this.f2157a.get(i2).f();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean f() {
        /*
            r5 = this;
            r0 = 0
            r1 = 1
            g0.h r2 = r5.f2158b
            if (r2 != 0) goto L2a
            java.util.ArrayList<c0.d> r2 = r5.f2157a
            java.util.Iterator r2 = r2.iterator()
        Lc:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L29
            java.lang.Object r3 = r2.next()
            c0.d r3 = (c0.d) r3
            c0.f r3 = (c0.f) r3
            g0.h r3 = r3.f320k
            boolean r4 = r3.i()
            if (r4 != 0) goto L28
            boolean r3 = r3.m()
            if (r3 == 0) goto Lc
        L28:
            return r1
        L29:
            return r0
        L2a:
            boolean r3 = r2.i()
            if (r3 != 0) goto L36
            boolean r2 = r2.m()
            if (r2 == 0) goto L37
        L36:
            r0 = r1
        L37:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z.a.f():boolean");
    }

    public final g0.h g() {
        g0.h hVar = this.f2158b;
        if (hVar != null) {
            return hVar;
        }
        return ((c0.f) this.f2157a.get(0)).f320k;
    }

    public final int h() {
        return this.f2157a.size();
    }

    public final String[] i() {
        ArrayList<c0.d> arrayList = this.f2157a;
        String[] strArr = new String[arrayList.size()];
        Iterator<c0.d> it = arrayList.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            strArr[i2] = it.next().f307a;
            i2++;
        }
        return strArr;
    }

    public final ArrayList j() {
        ArrayList<c0.d> arrayList = this.f2157a;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator<c0.d> it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().f307a);
        }
        return arrayList2;
    }

    public final ArrayList k(g0.h hVar) {
        g0.h hVar2 = this.f2158b;
        if (hVar2 != null) {
            if (hVar2.equals(hVar)) {
                return j();
            }
            return new ArrayList(0);
        }
        ArrayList<c0.d> arrayList = this.f2157a;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator<c0.d> it = arrayList.iterator();
        while (it.hasNext()) {
            c0.d next = it.next();
            if (hVar.equals(((c0.f) next).f320k)) {
                arrayList2.add(next.f307a);
            }
        }
        return arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        g0.h hVar = this.f2158b;
        parcel.writeParcelable(hVar, i2);
        parcel.writeByte(this.f2159c ? (byte) 1 : (byte) 0);
        ArrayList<c0.d> arrayList = this.f2157a;
        parcel.writeInt(arrayList.size());
        if (hVar != null) {
            Iterator<c0.d> it = arrayList.iterator();
            while (it.hasNext()) {
                c0.d next = it.next();
                parcel.writeString(next.f307a);
                parcel.writeString(next.f308b);
                parcel.writeByte(next.d());
                if (next.f312f == 28) {
                    parcel.writeLong(0L);
                } else {
                    parcel.writeLong(next.f310d);
                }
            }
            return;
        }
        Iterator<c0.d> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            c0.d next2 = it2.next();
            parcel.writeParcelable(((c0.f) next2).f320k, i2);
            parcel.writeString(next2.f307a);
            parcel.writeByte(next2.d());
            if (next2.f312f == 28) {
                parcel.writeLong(0L);
            } else {
                parcel.writeLong(next2.f310d);
            }
        }
    }

    public a(int[] iArr, c0.i iVar) {
        if (iArr.length != 0 && iVar != null && iVar.size() >= 1) {
            this.f2159c = false;
            if (iArr.length == 1) {
                c0.f fVar = iVar.get(iArr[0]);
                this.f2158b = fVar.f320k;
                ArrayList<c0.d> arrayList = new ArrayList<>(1);
                this.f2157a = arrayList;
                arrayList.add(fVar);
                return;
            }
            this.f2158b = null;
            this.f2157a = new ArrayList<>(iArr.length);
            for (int i2 : iArr) {
                this.f2157a.add(iVar.get(i2));
            }
            return;
        }
        throw new Exception("Fill failed");
    }

    public a(ArrayList<String> arrayList) {
        if (arrayList.size() >= 1) {
            this.f2159c = false;
            if (arrayList.size() == 1 && !arrayList.get(0).startsWith("/uri/")) {
                String str = arrayList.get(0);
                this.f2158b = new g0.h(b.d.A(str));
                ArrayList<c0.d> arrayList2 = new ArrayList<>(1);
                this.f2157a = arrayList2;
                arrayList2.add(new c0.d(b.d.y(str), (byte) 0));
                return;
            }
            this.f2158b = null;
            this.f2157a = new ArrayList<>(arrayList.size());
            Iterator<String> it = arrayList.iterator();
            while (it.hasNext()) {
                String next = it.next();
                this.f2157a.add(new c0.f(new g0.h(b.d.A(next)), b.d.y(next), null, (byte) 0, 0L, 0L));
            }
            return;
        }
        throw new Exception("Fill failed");
    }

    public a(ArrayList arrayList, int i2) {
        this.f2159c = false;
        this.f2158b = null;
        this.f2157a = new ArrayList<>(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            g0.h hVar = (g0.h) it.next();
            g0.h f2 = hVar.f();
            if (f2 != null) {
                this.f2157a.add(new c0.f(f2, b.d.y(hVar.f923c), null, (byte) 0, 0L, 0L));
            }
        }
    }

    public a(Parcel parcel) {
        g0.h hVar = (g0.h) parcel.readParcelable(g0.h.class.getClassLoader());
        this.f2158b = hVar;
        int i2 = 0;
        this.f2159c = parcel.readByte() != 0;
        int readInt = parcel.readInt();
        if (hVar != null) {
            this.f2157a = new ArrayList<>(readInt);
            while (i2 < readInt) {
                this.f2157a.add(new c0.d(parcel.readString(), parcel.readString(), parcel.readByte(), (byte) 0, 0L, parcel.readLong()));
                i2++;
            }
            return;
        }
        this.f2157a = new ArrayList<>(readInt);
        while (i2 < readInt) {
            this.f2157a.add(new c0.f((g0.h) parcel.readParcelable(g0.h.class.getClassLoader()), parcel.readString(), null, parcel.readByte(), 0L, parcel.readLong()));
            i2++;
        }
    }
}
