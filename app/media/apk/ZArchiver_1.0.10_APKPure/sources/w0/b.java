package w0;

import android.database.ContentObserver;
import android.os.Handler;
import w0.c;
/* loaded from: classes.dex */
public final class b extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.b f2049a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Handler handler, ru.zdevs.zarchiver.a aVar) {
        super(handler);
        this.f2049a = aVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2) {
        this.f2049a.c(null, false);
    }
}
