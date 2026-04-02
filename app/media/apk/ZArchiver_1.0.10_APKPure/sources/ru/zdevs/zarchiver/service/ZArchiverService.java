package ru.zdevs.zarchiver.service;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.os.PowerManager;
import android.util.Log;
import b.d;
import g0.h;
import java.util.ArrayList;
import java.util.List;
import r0.e;
import r0.f;
import r0.g;
import r0.i;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.ZArchiver;
import ru.zdevs.zarchiver.archiver.C2JBridge;
import ru.zdevs.zarchiver.service.c;
/* loaded from: classes.dex */
public class ZArchiverService extends Service implements C2JBridge.a {

    /* renamed from: f  reason: collision with root package name */
    public static int f1558f = 16777223;

    /* renamed from: g  reason: collision with root package name */
    public static int f1559g = 866;

    /* renamed from: b  reason: collision with root package name */
    public NotificationManager f1561b;

    /* renamed from: a  reason: collision with root package name */
    public boolean f1560a = false;

    /* renamed from: c  reason: collision with root package name */
    public final a f1562c = new a();

    /* renamed from: d  reason: collision with root package name */
    public final Handler f1563d = new Handler(Looper.getMainLooper()) { // from class: ru.zdevs.zarchiver.service.ZArchiverService.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Intent h2;
            int i2;
            int i3 = message.what;
            int i4 = message.arg1;
            int i5 = 2;
            if (i4 != 1) {
                int i6 = -1;
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                            if (i4 != 15) {
                                if (i4 != 22) {
                                    return;
                                }
                            } else {
                                String str = (String) message.obj;
                                ZArchiverService zArchiverService = ZArchiverService.this;
                                NotificationManager notificationManager = zArchiverService.f1561b;
                                if (notificationManager != null) {
                                    if (((byte) (d.f99e[i3] & Byte.MAX_VALUE)) == 11) {
                                        i2 = R.string.NTF_TEST;
                                    } else {
                                        i2 = R.string.NTF_EXTRACT;
                                    }
                                    b.h(notificationManager, i3, zArchiverService.getString(i2).replace("%1", str));
                                }
                                if (ZArchiverService.this.f1560a) {
                                    Intent h3 = ZArchiverService.h(i3, 15);
                                    h3.putExtra("sText", str);
                                    ZArchiverService.this.sendBroadcast(h3);
                                    return;
                                }
                                return;
                            }
                        }
                        ZArchiverService zArchiverService2 = ZArchiverService.this;
                        int i7 = message.arg2;
                        NotificationManager notificationManager2 = zArchiverService2.f1561b;
                        if (notificationManager2 != null) {
                            boolean z2 = b.f1571f;
                            synchronized (b.class) {
                                b bVar = b.f1573h.get(i3);
                                if (bVar != null) {
                                    int i8 = Build.VERSION.SDK_INT;
                                    if (i8 >= 34) {
                                        long currentTimeMillis = System.currentTimeMillis();
                                        if (i7 - bVar.f1576c >= 10 || currentTimeMillis >= bVar.f1577d + 500) {
                                            bVar.f1576c = i7;
                                            bVar.f1577d = currentTimeMillis;
                                        }
                                    }
                                    bVar.f1578e.setProgress(100, i7, false);
                                    if (i8 < 24) {
                                        bVar.f1578e.setNumber(i7);
                                    } else {
                                        bVar.f1578e.setContentText(i7 + "%");
                                    }
                                    notificationManager2.notify(bVar.f1574a, bVar.b());
                                }
                            }
                        }
                        if (ZArchiverService.this.f1560a) {
                            Intent h4 = ZArchiverService.h(i3, message.arg1);
                            h4.putExtra("iProgress", message.arg2);
                            if (message.arg1 == 4) {
                                Object obj = message.obj;
                                if (obj != null) {
                                    i6 = ((Integer) obj).intValue();
                                }
                                h4.putExtra("iSpeed", i6);
                            } else {
                                h4.putExtra("sText", (String) message.obj);
                            }
                            ZArchiverService.this.sendBroadcast(h4);
                            return;
                        }
                        return;
                    } else if (ZArchiverService.this.f1560a) {
                        Intent h5 = ZArchiverService.h(i3, 3);
                        h5.putExtra("sText", (String) message.obj);
                        ZArchiverService.this.sendBroadcast(h5);
                        return;
                    } else {
                        return;
                    }
                }
                int i9 = message.arg2;
                if (i9 != 0) {
                    if (i9 != 1 && i9 != 2) {
                        if (i9 == 3) {
                            ZArchiverService zArchiverService3 = ZArchiverService.this;
                            b.f(zArchiverService3.f1561b, zArchiverService3, i3);
                        }
                    } else {
                        ZArchiverService.c(ZArchiverService.this, i3);
                    }
                } else {
                    ZArchiverService.c(ZArchiverService.this, i3);
                    ZArchiverService zArchiverService4 = ZArchiverService.this;
                    b.f(zArchiverService4.f1561b, zArchiverService4, i3);
                }
                if (ZArchiverService.this.f1560a) {
                    int i10 = message.arg2;
                    if (i10 == 0 || i10 == 3) {
                        Intent h6 = ZArchiverService.h(i3, 2);
                        if (message.arg2 != 3) {
                            i5 = -1;
                        }
                        h6.putExtra("iDialogType", i5);
                        ZArchiverService.this.sendBroadcast(h6);
                        return;
                    }
                    return;
                }
                return;
            }
            int i11 = message.arg2;
            if (i11 != 1) {
                if (i11 == 2) {
                    ZArchiverService.b(ZArchiverService.this, i3, d.f100f[i3], R.string.NTF_REQUEST_OVERWRITE, 23);
                }
            } else {
                ZArchiverService.b(ZArchiverService.this, i3, d.f100f[i3], R.string.NTF_REQUEST_PASSWORD, 22);
            }
            if (ZArchiverService.this.f1560a) {
                int i12 = message.arg2;
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 != 3) {
                            h2 = null;
                        } else {
                            h2 = ZArchiverService.h(i3, 1);
                        }
                    } else {
                        h2 = ZArchiverService.h(i3, 8);
                        h2.putExtra("oData", C2JBridge.f1467j[i3]);
                    }
                } else {
                    h2 = ZArchiverService.h(i3, 5);
                }
                if (h2 != null) {
                    ZArchiverService.this.sendBroadcast(h2);
                }
            }
        }
    };

    /* renamed from: e  reason: collision with root package name */
    public final c.a f1564e = new c.a() { // from class: ru.zdevs.zarchiver.service.ZArchiverService.2
        @Override // ru.zdevs.zarchiver.service.c
        public void ArchiveAddFiles(String str, h hVar, String str2, String str3, h hVar2, int i2) {
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            String[] strArr = d.f100f;
            strArr[v2] = str;
            ZArchiverService zArchiverService = ZArchiverService.this;
            r0.b bVar = new r0.b(zArchiverService, v2, 0);
            bVar.s(hVar);
            bVar.t(i2, str2);
            ArrayList arrayList = new ArrayList(1);
            bVar.f1240l = arrayList;
            arrayList.add(str3);
            ArrayList arrayList2 = new ArrayList(1);
            bVar.f1241m = arrayList2;
            arrayList2.add(hVar2);
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(R.string.NTF_ADD_FILES_TO_ARC).replace("%1", strArr[v2]));
            bVar.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void ArchiveAddFilesMulti(String str, h hVar, String str2, List<String> list, List<h> list2, int i2) {
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            String[] strArr = d.f100f;
            strArr[v2] = str;
            ZArchiverService zArchiverService = ZArchiverService.this;
            r0.b bVar = new r0.b(zArchiverService, v2, 0);
            bVar.s(hVar);
            bVar.t(i2, str2);
            bVar.f1240l = list;
            bVar.f1241m = list2;
            if (list.size() > 1) {
                bVar.r((byte) -121);
            }
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(R.string.NTF_ADD_FILES_TO_ARC).replace("%1", strArr[v2]));
            bVar.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void ArchiveCompress(String str, h hVar, String str2, List<String> list, h hVar2, int i2) {
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            String[] strArr = d.f100f;
            strArr[v2] = str;
            ZArchiverService zArchiverService = ZArchiverService.this;
            r0.c cVar = new r0.c(zArchiverService, v2);
            ArrayList arrayList = new ArrayList(1);
            cVar.f1242i = arrayList;
            arrayList.add(hVar);
            cVar.f1243j = list;
            cVar.f1244k = hVar2;
            cVar.f1245l = str2;
            cVar.f1262d = i2;
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(R.string.NTF_COMPRESS).replace("%1", strArr[v2]));
            cVar.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void ArchiveCompressMulti(List<h> list, String str, List<String> list2, h hVar, int i2) {
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            String[] strArr = d.f100f;
            strArr[v2] = list.get(0).e() + ", ...";
            ZArchiverService zArchiverService = ZArchiverService.this;
            r0.c cVar = new r0.c(zArchiverService, v2);
            cVar.f1242i = list;
            if (list.size() > 1) {
                cVar.r((byte) -125);
            }
            cVar.f1243j = list2;
            cVar.f1244k = hVar;
            cVar.f1245l = str;
            cVar.f1262d = i2;
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(R.string.NTF_COMPRESS).replace("%1", list.get(0).e() + " (1/" + list.size() + ")"));
            cVar.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void ArchiveCreateFile(String str, h hVar, String str2, String str3, boolean z2, int i2) {
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            String[] strArr = d.f100f;
            strArr[v2] = str;
            ZArchiverService zArchiverService = ZArchiverService.this;
            r0.d dVar = new r0.d(zArchiverService, v2);
            dVar.f1246i = hVar;
            dVar.f1247j = str3;
            dVar.f1248k = z2;
            dVar.f1249l = str2;
            dVar.f1262d = i2;
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(R.string.NTF_ADD_FILES_TO_ARC).replace("%1", strArr[v2]));
            dVar.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void ArchiveDelFiles(String str, h hVar, String str2, String str3, int i2) {
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            String[] strArr = d.f100f;
            strArr[v2] = str;
            ZArchiverService zArchiverService = ZArchiverService.this;
            e eVar = new e(zArchiverService, v2, 0);
            switch (eVar.f1250i) {
                case 0:
                    eVar.f1251j = hVar;
                    break;
                default:
                    ArrayList arrayList = new ArrayList(1);
                    eVar.f1251j = arrayList;
                    arrayList.add(hVar);
                    break;
            }
            eVar.f1252k = str3;
            eVar.s(i2, str2);
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(R.string.NTF_DEL_FILES_FROM_ARC).replace("%1", strArr[v2]));
            eVar.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void ArchiveExtract(String str, h hVar, String str2, String str3, h hVar2, int i2) {
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            String[] strArr = d.f100f;
            strArr[v2] = str;
            ZArchiverService zArchiverService = ZArchiverService.this;
            f fVar = new f(zArchiverService, v2);
            ArrayList arrayList = new ArrayList(1);
            fVar.f1254i = arrayList;
            arrayList.add(hVar);
            ArrayList arrayList2 = new ArrayList(1);
            fVar.f1256k = arrayList2;
            arrayList2.add(str3);
            ArrayList arrayList3 = new ArrayList(1);
            fVar.f1257l = arrayList3;
            arrayList3.add(hVar2);
            ArrayList arrayList4 = new ArrayList(1);
            fVar.f1255j = arrayList4;
            arrayList4.add(str2);
            fVar.f1262d = i2;
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(R.string.NTF_EXTRACT).replace("%1", strArr[v2]));
            fVar.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void ArchiveExtractMulti(List<String> list, List<h> list2, List<String> list3, List<String> list4, List<h> list5, int i2) {
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            String[] strArr = d.f100f;
            strArr[v2] = list.get(0) + ", ...";
            ZArchiverService zArchiverService = ZArchiverService.this;
            f fVar = new f(zArchiverService, v2);
            fVar.f1254i = list2;
            if (list2.size() > 1) {
                fVar.r((byte) -127);
            }
            fVar.f1256k = list4;
            fVar.f1257l = list5;
            fVar.f1255j = list3;
            fVar.f1262d = i2;
            fVar.f1258m = list;
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(R.string.NTF_EXTRACT).replace("%1", list.get(0) + " (1/" + list.size() + ")"));
            fVar.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void ArchiveOpenFile(String str, h hVar, String str2, String str3, int i2) {
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            String[] strArr = d.f100f;
            strArr[v2] = str;
            ZArchiverService zArchiverService = ZArchiverService.this;
            f fVar = new f(zArchiverService, v2);
            ArrayList arrayList = new ArrayList(1);
            fVar.f1254i = arrayList;
            arrayList.add(hVar);
            ArrayList arrayList2 = new ArrayList(1);
            fVar.f1256k = arrayList2;
            arrayList2.add(str3);
            h hVar2 = new h("file", m0.d.g());
            int i3 = i2 | 16;
            ArrayList arrayList3 = new ArrayList(1);
            fVar.f1257l = arrayList3;
            arrayList3.add(hVar2);
            ArrayList arrayList4 = new ArrayList(1);
            fVar.f1255j = arrayList4;
            arrayList4.add(str2);
            fVar.f1262d = i3;
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(R.string.NTF_OPEN_FILE_FROM_ARCHIVE).replace("%1", strArr[v2]));
            fVar.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void ArchiveRenFile(String str, h hVar, String str2, String str3, String str4, int i2) {
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            d.f100f[v2] = str;
            ZArchiverService zArchiverService = ZArchiverService.this;
            r0.b bVar = new r0.b(zArchiverService, v2, 1);
            bVar.s(hVar);
            bVar.f1239k = str3;
            bVar.f1240l = str4;
            bVar.t(i2, str2);
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(R.string.NTF_MOVE_FILE));
            bVar.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void ArchiveTest(String str, h hVar, String str2) {
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            String[] strArr = d.f100f;
            strArr[v2] = str;
            ZArchiverService zArchiverService = ZArchiverService.this;
            e eVar = new e(zArchiverService, v2, 1);
            switch (eVar.f1250i) {
                case 0:
                    eVar.f1251j = hVar;
                    break;
                default:
                    ArrayList arrayList = new ArrayList(1);
                    eVar.f1251j = arrayList;
                    arrayList.add(hVar);
                    break;
            }
            eVar.s(0, str2);
            eVar.start();
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(R.string.NTF_TEST).replace("%1", strArr[v2]));
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void ArchiveTestMulti(List<String> list, List<h> list2, List<String> list3) {
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            String[] strArr = d.f100f;
            strArr[v2] = list.get(0) + ", ...";
            ZArchiverService zArchiverService = ZArchiverService.this;
            e eVar = new e(zArchiverService, v2, 1);
            eVar.f1251j = list2;
            if (list2.size() > 1) {
                eVar.r((byte) -117);
            }
            eVar.f1252k = list3;
            eVar.f1262d = 0;
            eVar.f1253l = list;
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(R.string.NTF_TEST).replace("%1", list.get(0) + " (1/" + list.size() + ")"));
            eVar.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void Copy(h hVar, h hVar2, List<String> list, boolean z2, int i2) {
            int i3;
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            d.f100f[v2] = "";
            ZArchiverService zArchiverService = ZArchiverService.this;
            r0.h hVar3 = new r0.h(zArchiverService, z2, v2);
            hVar3.f1267i = hVar;
            hVar3.f1268j = hVar2;
            hVar3.f1269k = list;
            hVar3.f1270l = null;
            hVar3.f1262d = i2;
            if (z2) {
                i3 = R.string.NTF_MOVE_FILE;
            } else {
                i3 = R.string.NTF_COPY_FILE;
            }
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(i3));
            hVar3.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void CopyList(List<h> list, h hVar, boolean z2, int i2) {
            int i3;
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            d.f100f[v2] = "";
            ZArchiverService zArchiverService = ZArchiverService.this;
            r0.h hVar2 = new r0.h(zArchiverService, z2, v2);
            hVar2.f1267i = null;
            hVar2.f1268j = hVar;
            hVar2.f1269k = null;
            hVar2.f1270l = list;
            hVar2.f1262d = i2;
            if (z2) {
                i3 = R.string.NTF_MOVE_FILE;
            } else {
                i3 = R.string.NTF_COPY_FILE;
            }
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(i3));
            hVar2.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void GUIStatus(boolean z2) {
            ZArchiverService zArchiverService = ZArchiverService.this;
            zArchiverService.f1560a = z2;
            if (!z2) {
                zArchiverService.r();
            }
        }

        @Override // ru.zdevs.zarchiver.service.c
        public int GetProgPercent(int i2) {
            if (i2 >= 5) {
                return 0;
            }
            return C2JBridge.f1465h[i2];
        }

        @Override // ru.zdevs.zarchiver.service.c
        public String GetProgText(int i2) {
            if (i2 >= 5) {
                return "";
            }
            return C2JBridge.f1464g[i2];
        }

        @Override // ru.zdevs.zarchiver.service.c
        public int GetStatusTask(int i2) {
            if (i2 >= 5) {
                return 1048576;
            }
            return d.f98d[i2];
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void HideNotification(int i2) {
            ZArchiverService.c(ZArchiverService.this, i2);
        }

        @Override // ru.zdevs.zarchiver.service.c
        public boolean IsLock(h hVar, int i2) {
            a aVar = ZArchiverService.this.f1562c;
            aVar.getClass();
            if (aVar.b(i2, -1, 0, a.c(hVar)) == null) {
                return false;
            }
            return true;
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void PluginOpenFile(h hVar, int i2) {
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            String[] strArr = d.f100f;
            strArr[v2] = hVar.e();
            ZArchiverService zArchiverService = ZArchiverService.this;
            i iVar = new i(zArchiverService, v2);
            iVar.f1276i = hVar;
            iVar.f1262d = i2;
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(R.string.NTF_OPEN_FILE_FROM_ARCHIVE).replace("%1", strArr[v2]));
            iVar.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void Remove(h hVar, List<String> list, int i2) {
            String y2;
            int i3;
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            if (list.size() > 1) {
                y2 = d.y(hVar.f923c);
            } else {
                y2 = d.y(list.get(0));
            }
            String[] strArr = d.f100f;
            strArr[v2] = y2;
            ZArchiverService zArchiverService = ZArchiverService.this;
            e eVar = new e(zArchiverService, v2, 2);
            eVar.f1251j = hVar;
            eVar.f1252k = list;
            eVar.f1262d = i2;
            if (list.size() > 1) {
                i3 = R.string.NTF_REMOVE_FILES;
            } else {
                i3 = R.string.NTF_REMOVE_FILE;
            }
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(i3).replace("%1", strArr[v2]));
            eVar.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void RemoveList(List<h> list, int i2) {
            int i3;
            int v2 = d.v();
            if (v2 < 0) {
                return;
            }
            String[] strArr = d.f100f;
            strArr[v2] = list.get(0).e() + ", ...";
            ZArchiverService zArchiverService = ZArchiverService.this;
            e eVar = new e(zArchiverService, v2, 2);
            eVar.f1251j = null;
            eVar.f1253l = list;
            eVar.f1262d = i2;
            if (list.size() > 1) {
                i3 = R.string.NTF_REMOVE_FILES;
            } else {
                i3 = R.string.NTF_REMOVE_FILE;
            }
            ZArchiverService.f(zArchiverService, v2, zArchiverService.getString(i3).replace("%1", strArr[v2]));
            eVar.start();
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void SetOverwrite(int i2, int i3) {
            C2JBridge.a(i2, i3);
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void SetPassword(int i2, String str) {
            C2JBridge.b(i2, str);
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void SetSettings(int i2, int i3, String str) {
            w0.c.p(null);
            ZArchiverService.f1558f = i2;
            ZArchiverService.f1559g = i3;
            y0.e.i(ZApp.f1281c, str);
        }

        @Override // ru.zdevs.zarchiver.service.c
        public void SetStatusTask(int i2, int i3) {
            d.h0(ZArchiverService.this, i2, i3);
        }
    };

    public static void b(ZArchiverService zArchiverService, int i2, String str, int i3, int i4) {
        Notification.Builder builder;
        zArchiverService.getClass();
        Intent intent = new Intent(zArchiverService, ZArchiver.class);
        intent.setFlags(537919488);
        intent.putExtra("ZArchiver.iCMD", i4);
        intent.putExtra("iTaskID", i2);
        intent.putExtra("iTaskType", (int) d.f99e[i2]);
        if (i4 == 23) {
            intent.putExtra("iData", C2JBridge.f1467j[i2]);
        }
        if (zArchiverService.f1561b != null) {
            b c2 = b.c(zArchiverService, i2, str, zArchiverService.getString(i3), intent);
            if (!zArchiverService.j() && (builder = c2.f1578e) != null) {
                builder.setLights(-256, 300, 3000);
            }
            c2.i(zArchiverService.f1561b);
        }
    }

    public static void c(ZArchiverService zArchiverService, int i2) {
        NotificationManager notificationManager = zArchiverService.f1561b;
        boolean z2 = b.f1571f;
        synchronized (b.class) {
            if (notificationManager != null) {
                notificationManager.cancel(i2 + 70);
            }
        }
    }

    public static void f(ZArchiverService zArchiverService, int i2, String str) {
        zArchiverService.getClass();
        Intent intent = new Intent(zArchiverService, ZArchiver.class);
        intent.setFlags(537919488);
        intent.putExtra("ZArchiver.iCMD", 21);
        intent.putExtra("iTaskID", i2);
        intent.putExtra("iTaskType", (int) d.f99e[i2]);
        if (zArchiverService.f1561b != null) {
            b.e(zArchiverService, i2, str, intent).i(zArchiverService.f1561b);
        }
    }

    public static Intent h(int i2, int i3) {
        Intent intent = new Intent("ZArchiver.iMES");
        intent.putExtra("iTaskID", i2);
        intent.putExtra("iTaskType", (int) d.f99e[i2]);
        intent.putExtra("iAction", i3);
        intent.setPackage("ru.zdevs.zarchiver");
        return intent;
    }

    public static boolean i(int i2) {
        return d.K(f1558f, i2);
    }

    @Override // ru.zdevs.zarchiver.archiver.C2JBridge.a
    public final synchronized void a(int i2, String str) {
        this.f1563d.obtainMessage(i2, 3, 0, str).sendToTarget();
    }

    @Override // ru.zdevs.zarchiver.archiver.C2JBridge.a
    public final synchronized void d(int i2, int i3) {
        this.f1563d.obtainMessage(i2, 4, i3).sendToTarget();
    }

    @Override // ru.zdevs.zarchiver.archiver.C2JBridge.a
    public final synchronized void e(int i2, int i3, String str) {
        boolean z2;
        if (this.f1560a && j()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return;
        }
        String e2 = d0.a.e(i3, str);
        Intent h2 = h(i2, 18);
        h2.putExtra("sText", e2);
        h2.putExtra("iType", 1);
        sendBroadcast(h2);
    }

    public final synchronized void g(int i2, int i3) {
        this.f1563d.removeMessages(i2);
        this.f1563d.obtainMessage(i2, 2, i3).sendToTarget();
    }

    public final boolean j() {
        PowerManager powerManager = (PowerManager) getSystemService("power");
        if (powerManager == null) {
            return true;
        }
        try {
            return powerManager.isInteractive();
        } catch (Exception unused) {
            return true;
        }
    }

    public final synchronized void k(int i2, h hVar, int i3) {
        String str = d.f100f[i2];
        Intent h2 = h(i2, 0);
        h2.putExtra("iAction", 19);
        h2.putExtra("sFilePath", m0.d.g() + "/" + str);
        if (hVar != null) {
            h2.putExtra("oPath", hVar);
        }
        h2.putExtra("iFlags", i3);
        sendBroadcast(h2);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cb A[Catch: all -> 0x014b, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0007, B:9:0x0010, B:11:0x0018, B:73:0x00db, B:79:0x0126, B:75:0x00f3, B:77:0x00f9, B:78:0x0114, B:88:0x0146, B:87:0x013d, B:84:0x0132, B:12:0x0020, B:14:0x002f, B:16:0x0035, B:18:0x0043, B:25:0x0056, B:65:0x00cb, B:46:0x0094), top: B:94:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void l(r0.g r12, boolean r13, java.util.ArrayList<d0.a.b> r14, java.util.ArrayList<d0.i> r15) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.service.ZArchiverService.l(r0.g, boolean, java.util.ArrayList, java.util.ArrayList):void");
    }

    public final synchronized void m(int i2, int i3, h hVar) {
        if (!this.f1560a) {
            return;
        }
        Intent h2 = h(i2, 0);
        h2.putExtra("iAction", 6);
        h2.putExtra("iType", i3);
        h2.putExtra("oPath", hVar);
        sendBroadcast(h2);
    }

    public final synchronized void n(int i2, int i3) {
        this.f1563d.obtainMessage(i2, 1, i3).sendToTarget();
    }

    public final synchronized void o(int i2, String str) {
        this.f1563d.obtainMessage(i2, 15, 0, str).sendToTarget();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f1564e;
    }

    @Override // android.app.Service
    public final void onCreate() {
        for (int i2 = 0; i2 < 5; i2++) {
            d.f98d[i2] = 1048576;
            d.f99e[i2] = 0;
            d.f100f[i2] = "";
        }
        this.f1561b = (NotificationManager) getSystemService("notification");
        C2JBridge.f1458a = this;
        C2JBridge.f1459b = this;
        ZApp.b(this);
        w0.c.c(this);
        C2JBridge.c(this);
        b.a(this);
        Log.d("ZArchiverService", "Service started");
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f1563d.removeCallbacksAndMessages(null);
        C2JBridge.f1458a = null;
        C2JBridge.f1459b = null;
        b.g(this.f1561b);
        this.f1561b = null;
        Log.d("ZArchiverService", "Service stopped");
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i2, int i3) {
        Bundle extras;
        if (!d.K(i2, 1) && intent != null) {
            if ("ru.zdevs.zarchiver.service.cancel_task".equals(intent.getAction()) && (extras = intent.getExtras()) != null) {
                int i4 = extras.getInt("iTaskID");
                if (d.J(i4)) {
                    d.h0(this, i4, 15);
                } else {
                    b.f(this.f1561b, this, i4);
                }
            }
        } else {
            Log.w("ZArchiverService", "Service restart...");
            r();
        }
        return 1;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        r();
    }

    public final synchronized void p(int i2, int i3, String str) {
        this.f1563d.obtainMessage(i2, 22, i3, str).sendToTarget();
    }

    public final void q(g gVar, String str, Parcelable[] parcelableArr, Parcelable[] parcelableArr2) {
        Notification.Builder builder;
        Intent intent = new Intent(this, ZArchiver.class);
        intent.setFlags(537919488);
        byte[] bArr = d.f99e;
        if (parcelableArr != null) {
            intent.putExtra("ZArchiver.iCMD", 24);
            intent.putExtra("iTaskType", (int) bArr[gVar.f1261c]);
            intent.putExtra("iErrorData", parcelableArr);
        } else if (parcelableArr2 != null) {
            intent.putExtra("ZArchiver.iCMD", 25);
            intent.putExtra("iTaskType", (int) bArr[gVar.f1261c]);
            intent.putExtra("iData", parcelableArr2);
        }
        if (this.f1561b == null) {
            return;
        }
        int i2 = gVar.f1261c;
        b d2 = b.d(this, i2, d.f100f[i2], str, (int) ((System.currentTimeMillis() - gVar.f1265g) / 1000), intent);
        if (!j() && (builder = d2.f1578e) != null) {
            builder.setLights(-16711681, 300, 3000);
        }
        d2.i(this.f1561b);
    }

    public final void r() {
        boolean z2;
        synchronized (d.f98d) {
            z2 = false;
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    break;
                } else if (!d.K(d.f98d[i2], 1048576)) {
                    z2 = true;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (!z2 && !this.f1560a) {
            Log.w("ZArchiverService", "Stop service...");
            b.g(this.f1561b);
            stopSelf();
        }
    }
}
