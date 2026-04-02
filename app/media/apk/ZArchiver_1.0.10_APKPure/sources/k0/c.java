package k0;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import g0.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ru.zdevs.zarchiver.ZApp;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f985a = {"_name", "_id", "_size", "_dir", "_last_mod"};

    /* renamed from: b  reason: collision with root package name */
    public static final String[] f986b = {"_name", "_id", "_size", "_dir", "_last_mod", "_path"};

    /* renamed from: c  reason: collision with root package name */
    public static Boolean f987c = Boolean.FALSE;

    /* renamed from: d  reason: collision with root package name */
    public static final ArrayList<C0021c> f988d = new ArrayList<>(0);

    /* renamed from: e  reason: collision with root package name */
    public static final ArrayList<String> f989e = new ArrayList<>(0);

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f990a;

        /* renamed from: b  reason: collision with root package name */
        public final long f991b;

        /* renamed from: c  reason: collision with root package name */
        public final String f992c;

        public a(String str, long j2, long j3) {
            this.f990a = j3;
            this.f991b = j2;
            this.f992c = str;
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public String f993a;

        /* renamed from: b  reason: collision with root package name */
        public String f994b;

        /* renamed from: c  reason: collision with root package name */
        public boolean f995c;

        /* renamed from: d  reason: collision with root package name */
        public long f996d;

        /* renamed from: e  reason: collision with root package name */
        public long f997e;
    }

    /* renamed from: k0.c$c  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0021c {

        /* renamed from: a  reason: collision with root package name */
        public final String f998a;

        /* renamed from: b  reason: collision with root package name */
        public final String f999b;

        /* renamed from: c  reason: collision with root package name */
        public final String f1000c;

        /* renamed from: d  reason: collision with root package name */
        public int f1001d;

        public C0021c(String str, String str2, String str3, int i2) {
            this.f998a = str;
            this.f999b = str2;
            this.f1000c = str3;
            this.f1001d = i2;
        }
    }

    public static boolean a(ContentResolver contentResolver, String str) {
        boolean z2;
        try {
            ContentProviderClient acquireContentProviderClient = contentResolver.acquireContentProviderClient(str);
            if (acquireContentProviderClient == null) {
                return false;
            }
            try {
                Cursor query = acquireContentProviderClient.query(new Uri.Builder().authority(str).build(), new String[]{"_name", "_id", "_flags"}, "get=accounts", null, null);
                if (query != null) {
                    while (query.moveToNext()) {
                        String string = query.getString(0);
                        String string2 = query.getString(1);
                        int i2 = query.getInt(2);
                        ArrayList<C0021c> arrayList = f988d;
                        Iterator<C0021c> it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                C0021c next = it.next();
                                if (str.equals(next.f999b) && string2.equals(next.f1000c) && string.equals(next.f998a)) {
                                    next.f1001d = i2;
                                    z2 = false;
                                    break;
                                }
                            } else {
                                z2 = true;
                                break;
                            }
                        }
                        if (z2) {
                            arrayList.add(new C0021c(string, str, string2, i2));
                        }
                    }
                    query.close();
                }
                return true;
            } catch (Exception unused) {
                return false;
            } finally {
                b(acquireContentProviderClient);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static void b(ContentProviderClient contentProviderClient) {
        if (Build.VERSION.SDK_INT >= 24) {
            contentProviderClient.close();
        } else {
            contentProviderClient.release();
        }
    }

    public static boolean c(h hVar, h hVar2, boolean z2) {
        String str;
        ContentProviderClient e2 = e(hVar);
        boolean z3 = false;
        if (e2 == null) {
            return false;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_account", hVar.f925e);
            bundle.putParcelable("_uri", g(hVar));
            bundle.putParcelable("_uri_to", g(hVar2));
            if (z2) {
                str = "move";
            } else {
                str = "copy";
            }
            Bundle call = e2.call(str, null, bundle);
            if (call == null) {
                return false;
            }
            if (call.getInt("_ret") == 0) {
                z3 = true;
            }
            return z3;
        } catch (Exception unused) {
            return false;
        } finally {
            b(e2);
        }
    }

    public static int d(h hVar) {
        Iterator<C0021c> it = f988d.iterator();
        while (it.hasNext()) {
            C0021c next = it.next();
            if (next.f1000c.equals(hVar.f925e)) {
                if (next.f999b.equals(hVar.f922b)) {
                    return next.f1001d;
                }
            }
        }
        return 0;
    }

    public static ContentProviderClient e(h hVar) {
        ZApp zApp;
        String str = hVar.f922b;
        if (str == null || (zApp = ZApp.f1281c) == null) {
            return null;
        }
        return zApp.getContentResolver().acquireUnstableContentProviderClient(str);
    }

    public static String f(h hVar) {
        ContentProviderClient e2 = e(hVar);
        if (e2 == null) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("_account", hVar.f925e);
            Bundle call = e2.call("error", null, bundle);
            if (call == null) {
                return null;
            }
            return call.getString("_text");
        } catch (Exception unused) {
            return null;
        } finally {
            b(e2);
        }
    }

    public static Uri g(h hVar) {
        return new Uri.Builder().authority(hVar.f922b).path(hVar.f923c).fragment(hVar.f925e).query(hVar.f924d).build();
    }

    public static void h(Context context) {
        if (!f987c.booleanValue()) {
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("ru.zdevs.zarchiver.plugin.PLUGIN_APPLICATION"), 0);
            ContentResolver contentResolver = context.getContentResolver();
            ArrayList<String> arrayList = f989e;
            arrayList.clear();
            ArrayList<C0021c> arrayList2 = f988d;
            arrayList2.clear();
            arrayList2.ensureCapacity(queryIntentActivities.size() * 2);
            for (ResolveInfo resolveInfo : queryIntentActivities) {
                if (a(contentResolver, resolveInfo.activityInfo.packageName)) {
                    arrayList.add(resolveInfo.activityInfo.packageName);
                }
            }
            f987c = Boolean.TRUE;
        }
    }

    public static boolean i() {
        ZApp zApp;
        if (f989e.isEmpty() || (zApp = ZApp.f1281c) == null) {
            return false;
        }
        ArrayList<C0021c> arrayList = f988d;
        int size = arrayList.size();
        Iterator<C0021c> it = arrayList.iterator();
        while (it.hasNext()) {
            C0021c next = it.next();
            next.f1001d = 1048576 | next.f1001d;
        }
        ContentResolver contentResolver = zApp.getContentResolver();
        Iterator<String> it2 = f989e.iterator();
        while (it2.hasNext()) {
            a(contentResolver, it2.next());
        }
        Iterator<C0021c> it3 = f988d.iterator();
        while (it3.hasNext()) {
            if (b.d.K(it3.next().f1001d, 1048576)) {
                it3.remove();
            }
        }
        if (size == f988d.size()) {
            return false;
        }
        return true;
    }
}
