package j;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public abstract class b extends Binder implements IInterface {
    public b() {
        attachInterface(this, "moe.shizuku.server.IShizukuApplication");
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 >= 1 && i2 <= 16777215) {
            parcel.enforceInterface("moe.shizuku.server.IShizukuApplication");
        }
        if (i2 != 1598968902) {
            Object obj = null;
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 10001) {
                        return super.onTransact(i2, parcel, parcel2, i3);
                    }
                    parcel.readInt();
                    parcel.readInt();
                    parcel.readString();
                    parcel.readInt();
                    parcel2.writeNoException();
                } else {
                    parcel.readInt();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    if (parcel.readInt() != 0) {
                        obj = creator.createFromParcel(parcel);
                    }
                    ((Bundle) obj).getBoolean("shizuku:request-permission-reply-allowed", false);
                    IBinder iBinder = y.a.f2107a;
                }
            } else {
                Parcelable.Creator creator2 = Bundle.CREATOR;
                if (parcel.readInt() != 0) {
                    obj = creator2.createFromParcel(parcel);
                }
                Bundle bundle = (Bundle) obj;
                bundle.getInt("shizuku:attach-reply-uid", -1);
                IBinder iBinder2 = y.a.f2107a;
                bundle.getInt("shizuku:attach-reply-version", -1);
                bundle.getInt("shizuku:attach-reply-patch-version", -1);
                bundle.getString("shizuku:attach-reply-secontext");
                y.a.f2109c = bundle.getBoolean("shizuku:attach-reply-permission-granted", false);
                bundle.getBoolean("shizuku:attach-reply-should-show-request-permission-rationale", false);
                y.a.e();
            }
            return true;
        }
        parcel2.writeString("moe.shizuku.server.IShizukuApplication");
        return true;
    }
}
