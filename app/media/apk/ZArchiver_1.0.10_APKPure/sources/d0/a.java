package d0;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import java.util.ArrayList;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static SparseArray<b> f399a;

    /* loaded from: classes.dex */
    public static class b implements Parcelable {
        public static final Parcelable.Creator<b> CREATOR = new C0007a();

        /* renamed from: a  reason: collision with root package name */
        public final int f402a;

        /* renamed from: b  reason: collision with root package name */
        public final String f403b;

        /* renamed from: c  reason: collision with root package name */
        public final ArrayList<C0005a> f404c;

        /* renamed from: d  reason: collision with root package name */
        public int f405d;

        /* renamed from: e  reason: collision with root package name */
        public int f406e;

        /* renamed from: d0.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0007a implements Parcelable.Creator<b> {
            @Override // android.os.Parcelable.Creator
            public final b createFromParcel(Parcel parcel) {
                return new b(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final b[] newArray(int i2) {
                return new b[i2];
            }
        }

        public b(String str) {
            this(-1, 0, str);
        }

        public final void a(int i2, String str) {
            ArrayList<C0005a> arrayList = this.f404c;
            int size = arrayList.size();
            if (size <= 100) {
                if (size > 0) {
                    C0005a c0005a = arrayList.get(size - 1);
                    if (c0005a.f400a == i2 && u0.h.f(c0005a.f401b, str)) {
                        return;
                    }
                }
                arrayList.add(new C0005a(i2, str));
                return;
            }
            this.f406e |= 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.f402a);
            parcel.writeInt(i2);
            parcel.writeString(this.f403b);
            parcel.writeTypedList(this.f404c);
        }

        public b(int i2, int i3, String str) {
            this.f402a = i2;
            this.f403b = str;
            this.f404c = new ArrayList<>(3);
            this.f405d = (int) (System.currentTimeMillis() / 1000);
            this.f406e = i3;
        }

        public b(Parcel parcel) {
            this.f402a = parcel.readInt();
            this.f406e = parcel.readInt();
            this.f403b = parcel.readString();
            ArrayList<C0005a> createTypedArrayList = parcel.createTypedArrayList(C0005a.CREATOR);
            this.f404c = createTypedArrayList == null ? new ArrayList<>(3) : createTypedArrayList;
        }
    }

    public static synchronized b a(int i2) {
        synchronized (a.class) {
            SparseArray<b> sparseArray = f399a;
            if (sparseArray == null) {
                return null;
            }
            b bVar = sparseArray.get(i2);
            if (bVar == null) {
                return null;
            }
            f399a.delete(i2);
            if (bVar.f404c.isEmpty()) {
                return null;
            }
            bVar.f405d = ((int) (System.currentTimeMillis() / 1000)) - bVar.f405d;
            return bVar;
        }
    }

    public static synchronized void b(int i2, boolean z2, String str) {
        int i3;
        synchronized (a.class) {
            if (f399a == null) {
                f399a = new SparseArray<>();
            }
            SparseArray<b> sparseArray = f399a;
            if (z2) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            sparseArray.put(i2, new b(i2, i3, str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045 A[Catch: all -> 0x0055, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x0009, B:12:0x0013, B:14:0x001b, B:18:0x002a, B:23:0x003e, B:27:0x004f, B:26:0x0045), top: B:33:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized void c(int r3, boolean r4) {
        /*
            java.lang.Class<d0.a> r0 = d0.a.class
            monitor-enter(r0)
            android.util.SparseArray<d0.a$b> r1 = d0.a.f399a     // Catch: java.lang.Throwable -> L55
            if (r1 != 0) goto L9
            monitor-exit(r0)
            return
        L9:
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Throwable -> L55
            d0.a$b r1 = (d0.a.b) r1     // Catch: java.lang.Throwable -> L55
            if (r1 != 0) goto L13
            monitor-exit(r0)
            return
        L13:
            java.util.ArrayList<d0.a$a> r2 = r1.f404c     // Catch: java.lang.Throwable -> L55
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L55
            if (r2 == 0) goto L53
            int[] r2 = b.d.f98d     // Catch: java.lang.Throwable -> L55
            r3 = r2[r3]     // Catch: java.lang.Throwable -> L55
            r2 = 15
            boolean r3 = b.d.K(r3, r2)     // Catch: java.lang.Throwable -> L55
            if (r3 != 0) goto L3b
            if (r4 == 0) goto L2a
            goto L3b
        L2a:
            int r3 = r1.f406e     // Catch: java.lang.Throwable -> L55
            r4 = 1
            boolean r3 = b.d.K(r3, r4)     // Catch: java.lang.Throwable -> L55
            if (r3 == 0) goto L37
            r3 = 2131493089(0x7f0c00e1, float:1.8609648E38)
            goto L3e
        L37:
            r3 = 2131493095(0x7f0c00e7, float:1.860966E38)
            goto L3e
        L3b:
            r3 = 2131493084(0x7f0c00dc, float:1.8609638E38)
        L3e:
            ru.zdevs.zarchiver.ZApp r4 = ru.zdevs.zarchiver.ZApp.f1281c     // Catch: java.lang.Throwable -> L55
            if (r4 != 0) goto L45
            java.lang.String r3 = ""
            goto L4f
        L45:
            ru.zdevs.zarchiver.ZApp r4 = ru.zdevs.zarchiver.ZApp.f1281c     // Catch: java.lang.Throwable -> L55
            android.content.res.Resources r4 = r4.getResources()     // Catch: java.lang.Throwable -> L55
            java.lang.String r3 = r4.getString(r3)     // Catch: java.lang.Throwable -> L55
        L4f:
            r4 = 0
            r1.a(r4, r3)     // Catch: java.lang.Throwable -> L55
        L53:
            monitor-exit(r0)
            return
        L55:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: d0.a.c(int, boolean):void");
    }

    public static synchronized boolean d(int i2, int i3, String str) {
        synchronized (a.class) {
            SparseArray<b> sparseArray = f399a;
            if (sparseArray == null) {
                return false;
            }
            b bVar = sparseArray.get(i2);
            if (bVar == null) {
                return false;
            }
            bVar.a(i3, str);
            return true;
        }
    }

    public static String e(int i2, String str) {
        ZApp zApp = ZApp.f1281c;
        if (zApp == null) {
            return null;
        }
        if (i2 != 200) {
            switch (i2) {
                case 0:
                    return str;
                case 1:
                    return zApp.getString(R.string.ERROR_UNKNOWN_FORMAT);
                case 2:
                    return zApp.getString(R.string.ERROR_WRONG_PASSWORD);
                case 3:
                    return zApp.getString(R.string.ERROR_IS_NOT_ARCHIVE);
                case 4:
                    return zApp.getString(R.string.ERROR_OUT_OF_MEMORY);
                case 5:
                    return zApp.getString(R.string.ERROR_CRC_ERROR);
                case 6:
                    return zApp.getString(R.string.ERROR_DATA_ERROR);
                case 7:
                    return zApp.getString(R.string.ERROR_UNSUPORTED_METOD);
                case 8:
                    return zApp.getString(R.string.MES_DONT_SUPPORT_EDIT);
                case 9:
                    return zApp.getString(R.string.ERROR_UNEXPECTED_END);
                case 10:
                    return zApp.getString(R.string.ERROR_NOT_ENOUGH_DISK_SPACE);
                default:
                    return null;
            }
        }
        return zApp.getString(R.string.MES_ACCESS_DENIED);
    }

    /* renamed from: d0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0005a implements Parcelable {
        public static final Parcelable.Creator<C0005a> CREATOR = new C0006a();

        /* renamed from: a  reason: collision with root package name */
        public final int f400a;

        /* renamed from: b  reason: collision with root package name */
        public final String f401b;

        /* renamed from: d0.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0006a implements Parcelable.Creator<C0005a> {
            @Override // android.os.Parcelable.Creator
            public final C0005a createFromParcel(Parcel parcel) {
                return new C0005a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final C0005a[] newArray(int i2) {
                return new C0005a[i2];
            }
        }

        public C0005a() {
            throw null;
        }

        public C0005a(int i2, String str) {
            this.f400a = i2;
            this.f401b = str;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.f400a);
            parcel.writeString(this.f401b);
        }

        public C0005a(Parcel parcel) {
            this.f400a = parcel.readInt();
            this.f401b = parcel.readString();
        }
    }
}
