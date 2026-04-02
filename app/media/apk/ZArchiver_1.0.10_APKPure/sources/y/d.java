package y;

import android.util.Log;
import java.lang.reflect.Method;
import java.util.HashMap;
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final HashMap f2124a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    public static final Method f2125b;

    static {
        new HashMap();
        try {
            f2125b = Class.forName("android.os.ServiceManager").getMethod("getService", String.class);
        } catch (ClassNotFoundException | NoSuchMethodException e2) {
            Log.w("SystemServiceHelper", Log.getStackTraceString(e2));
        }
    }
}
