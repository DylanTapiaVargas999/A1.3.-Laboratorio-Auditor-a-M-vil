package i0;

import android.content.Context;
import android.net.Uri;
import g0.h;
import java.util.ArrayList;
import ru.zdevs.zarchiver.provider.FileProvider;
/* loaded from: classes.dex */
public final class e implements g0.c {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList<String> f962a;

    /* renamed from: b  reason: collision with root package name */
    public final int f963b;

    /* renamed from: c  reason: collision with root package name */
    public final String f964c;

    public e(ArrayList<String> arrayList, String str, int i2) {
        this.f962a = arrayList;
        this.f963b = i2;
        this.f964c = str;
    }

    @Override // g0.c
    public final int a() {
        return this.f963b;
    }

    @Override // g0.c
    public final Uri b(Context context, int i2) {
        return FileProvider.c(b.d.i(this.f964c, this.f962a.get(i2)));
    }

    @Override // g0.c
    public final boolean c() {
        return true;
    }

    @Override // g0.c
    public final g.a d(int i2) {
        String i3 = b.d.i(this.f964c, this.f962a.get(i2));
        if (i3 != null) {
            return new g.a(null, i3, null);
        }
        throw new NullPointerException("Path must not be null");
    }

    @Override // g0.c
    public final h e() {
        return new h(this.f964c);
    }

    @Override // g0.c
    public final int getCount() {
        return this.f962a.size();
    }

    @Override // g0.c
    public final String getName(int i2) {
        return this.f962a.get(i2);
    }

    @Override // g0.c
    public final boolean remove(int i2) {
        this.f962a.remove(i2);
        return true;
    }
}
