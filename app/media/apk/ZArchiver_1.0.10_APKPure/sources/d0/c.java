package d0;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public String f418a;

    /* renamed from: b  reason: collision with root package name */
    public long f419b;

    /* renamed from: c  reason: collision with root package name */
    public int f420c;

    /* renamed from: d  reason: collision with root package name */
    public String f421d;

    /* renamed from: e  reason: collision with root package name */
    public long f422e;

    /* renamed from: f  reason: collision with root package name */
    public int f423f;

    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<c> {
        @Override // android.os.Parcelable.Creator
        public final c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final c[] newArray(int i2) {
            return new c[i2];
        }
    }

    public c() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f418a);
        parcel.writeLong(this.f419b);
        parcel.writeInt(this.f420c);
        parcel.writeString(this.f421d);
        parcel.writeLong(this.f422e);
        parcel.writeInt(this.f423f);
    }

    public c(Parcel parcel) {
        this.f418a = parcel.readString();
        this.f419b = parcel.readLong();
        this.f420c = parcel.readInt();
        this.f421d = parcel.readString();
        this.f422e = parcel.readLong();
        this.f423f = parcel.readInt();
    }
}
