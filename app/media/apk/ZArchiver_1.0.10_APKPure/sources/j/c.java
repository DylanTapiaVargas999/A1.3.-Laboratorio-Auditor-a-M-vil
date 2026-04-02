package j;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import j.a;
/* loaded from: classes.dex */
public interface c extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int f968a = 0;

        /* renamed from: j.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0020a implements c {

            /* renamed from: a  reason: collision with root package name */
            public final IBinder f969a;

            public C0020a(IBinder iBinder) {
                this.f969a = iBinder;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f969a;
            }

            @Override // j.c
            public final void d() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
                    obtain.writeInt(1);
                    this.f969a.transact(15, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // j.c
            public final boolean e() {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
                    boolean z2 = false;
                    this.f969a.transact(16, obtain, obtain2, 0);
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        z2 = true;
                    }
                    return z2;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // j.c
            public final j.a h(String[] strArr) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("moe.shizuku.server.IShizukuService");
                    obtain.writeStringArray(strArr);
                    j.a aVar = null;
                    obtain.writeStringArray(null);
                    obtain.writeString(null);
                    this.f969a.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    IBinder readStrongBinder = obtain2.readStrongBinder();
                    int i2 = a.AbstractBinderC0018a.f966a;
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("moe.shizuku.server.IRemoteProcess");
                        if (queryLocalInterface != null && (queryLocalInterface instanceof j.a)) {
                            aVar = (j.a) queryLocalInterface;
                        } else {
                            aVar = new a.AbstractBinderC0018a.C0019a(readStrongBinder);
                        }
                    }
                    return aVar;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }

    void d();

    boolean e();

    j.a h(String[] strArr);
}
