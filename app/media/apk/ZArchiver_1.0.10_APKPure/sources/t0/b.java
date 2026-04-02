package t0;

import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public String f1974a;

    /* renamed from: b  reason: collision with root package name */
    public String f1975b;

    /* renamed from: c  reason: collision with root package name */
    public String f1976c;

    /* renamed from: d  reason: collision with root package name */
    public int f1977d;

    /* renamed from: e  reason: collision with root package name */
    public int f1978e;

    public b(ResolveInfo resolveInfo) {
        this.f1974a = null;
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        this.f1975b = activityInfo.packageName;
        this.f1976c = activityInfo.name;
        this.f1977d = 1;
        this.f1978e = 0;
    }

    public b() {
    }
}
