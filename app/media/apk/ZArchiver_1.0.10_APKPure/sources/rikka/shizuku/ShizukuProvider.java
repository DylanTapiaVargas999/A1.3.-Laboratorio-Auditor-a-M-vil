package rikka.shizuku;

import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import b.d;
import moe.shizuku.api.BinderContainer;
/* loaded from: classes.dex */
public class ShizukuProvider extends ContentProvider {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f1279a = false;

    /* renamed from: b  reason: collision with root package name */
    public static boolean f1280b = false;

    /* loaded from: classes.dex */
    public class a extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            IBinder iBinder;
            BinderContainer binderContainer = (BinderContainer) intent.getParcelableExtra("moe.shizuku.privileged.api.intent.extra.BINDER");
            if (binderContainer != null && (iBinder = binderContainer.f1067a) != null) {
                Log.i("ShizukuProvider", "binder received from broadcast");
                y.a.d(iBinder, context.getPackageName());
            }
        }
    }

    public static void a(Context context) {
        IBinder iBinder;
        if (f1280b) {
            return;
        }
        Log.d("ShizukuProvider", "request binder in non-provider process");
        a aVar = new a();
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(aVar, new IntentFilter("moe.shizuku.api.action.BINDER_RECEIVED"), 4);
        } else {
            context.registerReceiver(aVar, new IntentFilter("moe.shizuku.api.action.BINDER_RECEIVED"));
        }
        Bundle bundle = null;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            bundle = contentResolver.call(Uri.parse("content://" + context.getPackageName() + ".shizuku"), "getBinder", (String) null, new Bundle());
        } catch (Throwable unused) {
        }
        if (bundle != null) {
            bundle.setClassLoader(BinderContainer.class.getClassLoader());
            BinderContainer binderContainer = (BinderContainer) bundle.getParcelable("moe.shizuku.privileged.api.intent.extra.BINDER");
            if (binderContainer != null && (iBinder = binderContainer.f1067a) != null) {
                Log.i("ShizukuProvider", "Binder received from other process");
                y.a.d(iBinder, context.getPackageName());
            }
        }
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if (!providerInfo.multiprocess) {
            if (providerInfo.exported) {
                f1280b = true;
                return;
            }
            throw new IllegalStateException("android:exported must be true");
        }
        throw new IllegalStateException("android:multiprocess must be false");
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        IBinder iBinder;
        if (bundle == null) {
            return null;
        }
        bundle.setClassLoader(BinderContainer.class.getClassLoader());
        Bundle bundle2 = new Bundle();
        str.getClass();
        boolean z2 = true;
        if (!str.equals("sendBinder")) {
            if (str.equals("getBinder")) {
                IBinder iBinder2 = y.a.f2107a;
                if (iBinder2 != null && iBinder2.pingBinder()) {
                    bundle2.putParcelable("moe.shizuku.privileged.api.intent.extra.BINDER", new BinderContainer(iBinder2));
                } else {
                    z2 = false;
                }
                if (!z2) {
                    return null;
                }
            }
        } else {
            IBinder iBinder3 = y.a.f2107a;
            if (iBinder3 == null || !iBinder3.pingBinder()) {
                z2 = false;
            }
            if (z2) {
                Log.d("ShizukuProvider", "sendBinder is called when already a living binder");
            } else {
                BinderContainer binderContainer = (BinderContainer) bundle.getParcelable("moe.shizuku.privileged.api.intent.extra.BINDER");
                if (binderContainer != null && (iBinder = binderContainer.f1067a) != null) {
                    Log.d("ShizukuProvider", "binder received");
                    y.a.d(iBinder, getContext().getPackageName());
                    if (f1279a) {
                        Log.d("ShizukuProvider", "broadcast binder");
                        getContext().sendBroadcast(new Intent("moe.shizuku.api.action.BINDER_RECEIVED").putExtra("moe.shizuku.privileged.api.intent.extra.BINDER", binderContainer).setPackage(getContext().getPackageName()));
                    }
                }
            }
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        if (!d.f95a) {
            boolean F = d.F(getContext().getPackageName());
            Log.d("ShizukuProvider", "Initialize Sui: " + F);
            return true;
        }
        return true;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }
}
