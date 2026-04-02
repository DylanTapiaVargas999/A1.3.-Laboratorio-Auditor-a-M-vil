package ru.zdevs.zarchiver.service;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import g0.h;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public interface c extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements c {

        /* renamed from: ru.zdevs.zarchiver.service.c$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0033a implements c {

            /* renamed from: a  reason: collision with root package name */
            public final IBinder f1579a;

            public C0033a(IBinder iBinder) {
                this.f1579a = iBinder;
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void ArchiveAddFiles(String str, h hVar, String str2, String str3, h hVar2, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeString(str);
                    b.c(obtain, hVar);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    b.c(obtain, hVar2);
                    obtain.writeInt(i2);
                    this.f1579a.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void ArchiveAddFilesMulti(String str, h hVar, String str2, List<String> list, List<h> list2, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeString(str);
                    b.c(obtain, hVar);
                    obtain.writeString(str2);
                    obtain.writeStringList(list);
                    b.b(obtain, (ArrayList) list2);
                    obtain.writeInt(i2);
                    this.f1579a.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void ArchiveCompress(String str, h hVar, String str2, List<String> list, h hVar2, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeString(str);
                    b.c(obtain, hVar);
                    obtain.writeString(str2);
                    obtain.writeStringList(list);
                    b.c(obtain, hVar2);
                    obtain.writeInt(i2);
                    this.f1579a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void ArchiveCompressMulti(List<h> list, String str, List<String> list2, h hVar, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    b.b(obtain, (ArrayList) list);
                    obtain.writeString(str);
                    obtain.writeStringList(list2);
                    b.c(obtain, hVar);
                    obtain.writeInt(i2);
                    this.f1579a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void ArchiveCreateFile(String str, h hVar, String str2, String str3, boolean z2, int i2) {
                int i3;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeString(str);
                    b.c(obtain, hVar);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (z2) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    obtain.writeInt(i3);
                    obtain.writeInt(i2);
                    this.f1579a.transact(12, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void ArchiveDelFiles(String str, h hVar, String str2, String str3, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeString(str);
                    b.c(obtain, hVar);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeInt(i2);
                    this.f1579a.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void ArchiveExtract(String str, h hVar, String str2, String str3, h hVar2, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeString(str);
                    b.c(obtain, hVar);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    b.c(obtain, hVar2);
                    obtain.writeInt(i2);
                    this.f1579a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void ArchiveExtractMulti(List<String> list, List<h> list2, List<String> list3, List<String> list4, List<h> list5, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeStringList(list);
                    b.b(obtain, (ArrayList) list2);
                    obtain.writeStringList(list3);
                    obtain.writeStringList(list4);
                    b.b(obtain, (ArrayList) list5);
                    obtain.writeInt(i2);
                    this.f1579a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void ArchiveOpenFile(String str, h hVar, String str2, String str3, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeString(str);
                    b.c(obtain, hVar);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeInt(i2);
                    this.f1579a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void ArchiveRenFile(String str, h hVar, String str2, String str3, String str4, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeString(str);
                    b.c(obtain, hVar);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeString(str4);
                    obtain.writeInt(i2);
                    this.f1579a.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void ArchiveTest(String str, h hVar, String str2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeString(str);
                    b.c(obtain, hVar);
                    obtain.writeString(str2);
                    this.f1579a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void ArchiveTestMulti(List<String> list, List<h> list2, List<String> list3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeStringList(list);
                    b.b(obtain, (ArrayList) list2);
                    obtain.writeStringList(list3);
                    this.f1579a.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void Copy(h hVar, h hVar2, List<String> list, boolean z2, int i2) {
                int i3;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    b.c(obtain, hVar);
                    b.c(obtain, hVar2);
                    obtain.writeStringList(list);
                    if (z2) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    obtain.writeInt(i3);
                    obtain.writeInt(i2);
                    this.f1579a.transact(14, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void CopyList(List<h> list, h hVar, boolean z2, int i2) {
                int i3;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    b.b(obtain, (ArrayList) list);
                    b.c(obtain, hVar);
                    if (z2) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    obtain.writeInt(i3);
                    obtain.writeInt(i2);
                    this.f1579a.transact(15, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void GUIStatus(boolean z2) {
                int i2;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    if (z2) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    obtain.writeInt(i2);
                    this.f1579a.transact(20, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final int GetProgPercent(int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeInt(i2);
                    this.f1579a.transact(25, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final String GetProgText(int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeInt(i2);
                    this.f1579a.transact(24, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final int GetStatusTask(int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeInt(i2);
                    this.f1579a.transact(26, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void HideNotification(int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeInt(i2);
                    this.f1579a.transact(21, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final boolean IsLock(h hVar, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    b.c(obtain, hVar);
                    obtain.writeInt(i2);
                    boolean z2 = false;
                    this.f1579a.transact(13, obtain, obtain2, 0);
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

            @Override // ru.zdevs.zarchiver.service.c
            public final void PluginOpenFile(h hVar, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    b.c(obtain, hVar);
                    obtain.writeInt(i2);
                    this.f1579a.transact(18, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void Remove(h hVar, List<String> list, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    b.c(obtain, hVar);
                    obtain.writeStringList(list);
                    obtain.writeInt(i2);
                    this.f1579a.transact(16, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void RemoveList(List<h> list, int i2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    b.b(obtain, (ArrayList) list);
                    obtain.writeInt(i2);
                    this.f1579a.transact(17, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void SetOverwrite(int i2, int i3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    this.f1579a.transact(23, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void SetPassword(int i2, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeInt(i2);
                    obtain.writeString(str);
                    this.f1579a.transact(22, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void SetSettings(int i2, int i3, String str) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeString(str);
                    this.f1579a.transact(19, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // ru.zdevs.zarchiver.service.c
            public final void SetStatusTask(int i2, int i3) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    this.f1579a.transact(27, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f1579a;
            }
        }

        public a() {
            attachInterface(this, "ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
        }

        public static c asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
            if (queryLocalInterface != null && (queryLocalInterface instanceof c)) {
                return (c) queryLocalInterface;
            }
            return new C0033a(iBinder);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
            boolean z2;
            boolean z3;
            if (i2 >= 1 && i2 <= 16777215) {
                parcel.enforceInterface("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
            }
            if (i2 != 1598968902) {
                boolean z4 = false;
                switch (i2) {
                    case 1:
                        String readString = parcel.readString();
                        Parcelable.Creator<h> creator = h.CREATOR;
                        ArchiveCompress(readString, (h) b.a(parcel, creator), parcel.readString(), parcel.createStringArrayList(), (h) b.a(parcel, creator), parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 2:
                        Parcelable.Creator<h> creator2 = h.CREATOR;
                        ArchiveCompressMulti(parcel.createTypedArrayList(creator2), parcel.readString(), parcel.createStringArrayList(), (h) b.a(parcel, creator2), parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 3:
                        String readString2 = parcel.readString();
                        Parcelable.Creator<h> creator3 = h.CREATOR;
                        ArchiveExtract(readString2, (h) b.a(parcel, creator3), parcel.readString(), parcel.readString(), (h) b.a(parcel, creator3), parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 4:
                        ArrayList<String> createStringArrayList = parcel.createStringArrayList();
                        Parcelable.Creator<h> creator4 = h.CREATOR;
                        ArchiveExtractMulti(createStringArrayList, parcel.createTypedArrayList(creator4), parcel.createStringArrayList(), parcel.createStringArrayList(), parcel.createTypedArrayList(creator4), parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 5:
                        ArchiveOpenFile(parcel.readString(), (h) b.a(parcel, h.CREATOR), parcel.readString(), parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 6:
                        ArchiveTest(parcel.readString(), (h) b.a(parcel, h.CREATOR), parcel.readString());
                        parcel2.writeNoException();
                        break;
                    case 7:
                        ArchiveTestMulti(parcel.createStringArrayList(), parcel.createTypedArrayList(h.CREATOR), parcel.createStringArrayList());
                        parcel2.writeNoException();
                        break;
                    case 8:
                        String readString3 = parcel.readString();
                        Parcelable.Creator<h> creator5 = h.CREATOR;
                        ArchiveAddFiles(readString3, (h) b.a(parcel, creator5), parcel.readString(), parcel.readString(), (h) b.a(parcel, creator5), parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 9:
                        String readString4 = parcel.readString();
                        Parcelable.Creator<h> creator6 = h.CREATOR;
                        ArchiveAddFilesMulti(readString4, (h) b.a(parcel, creator6), parcel.readString(), parcel.createStringArrayList(), parcel.createTypedArrayList(creator6), parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 10:
                        ArchiveDelFiles(parcel.readString(), (h) b.a(parcel, h.CREATOR), parcel.readString(), parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 11:
                        ArchiveRenFile(parcel.readString(), (h) b.a(parcel, h.CREATOR), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 12:
                        String readString5 = parcel.readString();
                        h hVar = (h) b.a(parcel, h.CREATOR);
                        String readString6 = parcel.readString();
                        String readString7 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        ArchiveCreateFile(readString5, hVar, readString6, readString7, z2, parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 13:
                        boolean IsLock = IsLock((h) b.a(parcel, h.CREATOR), parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(IsLock ? 1 : 0);
                        break;
                    case 14:
                        Parcelable.Creator<h> creator7 = h.CREATOR;
                        h hVar2 = (h) b.a(parcel, creator7);
                        h hVar3 = (h) b.a(parcel, creator7);
                        ArrayList<String> createStringArrayList2 = parcel.createStringArrayList();
                        if (parcel.readInt() != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        Copy(hVar2, hVar3, createStringArrayList2, z3, parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 15:
                        Parcelable.Creator<h> creator8 = h.CREATOR;
                        ArrayList createTypedArrayList = parcel.createTypedArrayList(creator8);
                        h hVar4 = (h) b.a(parcel, creator8);
                        if (parcel.readInt() != 0) {
                            z4 = true;
                        }
                        CopyList(createTypedArrayList, hVar4, z4, parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 16:
                        Remove((h) b.a(parcel, h.CREATOR), parcel.createStringArrayList(), parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 17:
                        RemoveList(parcel.createTypedArrayList(h.CREATOR), parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 18:
                        PluginOpenFile((h) b.a(parcel, h.CREATOR), parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 19:
                        SetSettings(parcel.readInt(), parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        break;
                    case 20:
                        if (parcel.readInt() != 0) {
                            z4 = true;
                        }
                        GUIStatus(z4);
                        parcel2.writeNoException();
                        break;
                    case 21:
                        HideNotification(parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 22:
                        SetPassword(parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        break;
                    case 23:
                        SetOverwrite(parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    case 24:
                        String GetProgText = GetProgText(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeString(GetProgText);
                        break;
                    case 25:
                        int GetProgPercent = GetProgPercent(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(GetProgPercent);
                        break;
                    case 26:
                        int GetStatusTask = GetStatusTask(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(GetStatusTask);
                        break;
                    case 27:
                        SetStatusTask(parcel.readInt(), parcel.readInt());
                        parcel2.writeNoException();
                        break;
                    default:
                        return super.onTransact(i2, parcel, parcel2, i3);
                }
                return true;
            }
            parcel2.writeString("ru.zdevs.zarchiver.service.ZArchiverServiceConnect");
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public static Object a(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static void b(Parcel parcel, ArrayList arrayList) {
            if (arrayList == null) {
                parcel.writeInt(-1);
                return;
            }
            int size = arrayList.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                c(parcel, (Parcelable) arrayList.get(i2));
            }
        }

        public static void c(Parcel parcel, Parcelable parcelable) {
            if (parcelable != null) {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, 0);
                return;
            }
            parcel.writeInt(0);
        }
    }

    void ArchiveAddFiles(String str, h hVar, String str2, String str3, h hVar2, int i2);

    void ArchiveAddFilesMulti(String str, h hVar, String str2, List<String> list, List<h> list2, int i2);

    void ArchiveCompress(String str, h hVar, String str2, List<String> list, h hVar2, int i2);

    void ArchiveCompressMulti(List<h> list, String str, List<String> list2, h hVar, int i2);

    void ArchiveCreateFile(String str, h hVar, String str2, String str3, boolean z2, int i2);

    void ArchiveDelFiles(String str, h hVar, String str2, String str3, int i2);

    void ArchiveExtract(String str, h hVar, String str2, String str3, h hVar2, int i2);

    void ArchiveExtractMulti(List<String> list, List<h> list2, List<String> list3, List<String> list4, List<h> list5, int i2);

    void ArchiveOpenFile(String str, h hVar, String str2, String str3, int i2);

    void ArchiveRenFile(String str, h hVar, String str2, String str3, String str4, int i2);

    void ArchiveTest(String str, h hVar, String str2);

    void ArchiveTestMulti(List<String> list, List<h> list2, List<String> list3);

    void Copy(h hVar, h hVar2, List<String> list, boolean z2, int i2);

    void CopyList(List<h> list, h hVar, boolean z2, int i2);

    void GUIStatus(boolean z2);

    int GetProgPercent(int i2);

    String GetProgText(int i2);

    int GetStatusTask(int i2);

    void HideNotification(int i2);

    boolean IsLock(h hVar, int i2);

    void PluginOpenFile(h hVar, int i2);

    void Remove(h hVar, List<String> list, int i2);

    void RemoveList(List<h> list, int i2);

    void SetOverwrite(int i2, int i3);

    void SetPassword(int i2, String str);

    void SetSettings(int i2, int i3, String str);

    void SetStatusTask(int i2, int i3);
}
