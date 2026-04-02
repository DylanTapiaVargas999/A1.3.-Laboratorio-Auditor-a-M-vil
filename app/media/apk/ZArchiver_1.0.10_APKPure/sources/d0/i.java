package d0;

import android.os.Parcel;
import android.os.Parcelable;
/* loaded from: classes.dex */
public final class i implements Parcelable {
    public static final Parcelable.Creator<i> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public final String f448a;

    /* renamed from: b  reason: collision with root package name */
    public String f449b;

    /* renamed from: c  reason: collision with root package name */
    public String f450c;

    /* renamed from: d  reason: collision with root package name */
    public int f451d;

    /* renamed from: e  reason: collision with root package name */
    public long f452e;

    /* renamed from: f  reason: collision with root package name */
    public int f453f;

    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator<i> {
        @Override // android.os.Parcelable.Creator
        public final i createFromParcel(Parcel parcel) {
            return new i(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final i[] newArray(int i2) {
            return new i[i2];
        }
    }

    public i(String str) {
        this.f448a = str;
        this.f450c = null;
        this.f449b = null;
        this.f453f = 0;
        this.f451d = 0;
        this.f452e = 0L;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f448a);
        parcel.writeString(this.f449b);
        parcel.writeString(this.f450c);
        parcel.writeInt(this.f451d);
        parcel.writeLong(this.f452e);
        parcel.writeInt(this.f453f);
    }

    public i(Parcel parcel) {
        this.f448a = parcel.readString();
        this.f449b = parcel.readString();
        this.f450c = parcel.readString();
        this.f451d = parcel.readInt();
        this.f452e = parcel.readLong();
        this.f453f = parcel.readInt();
    }
}
