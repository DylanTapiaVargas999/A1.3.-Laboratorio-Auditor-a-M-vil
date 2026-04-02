package z;

import ru.zdevs.zarchiver.ZArchiver;
import ru.zdevs.zarchiver.ui.text.ExSearchView;
/* loaded from: classes.dex */
public final class c implements ExSearchView.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ZArchiver f2166a;

    public c(ZArchiver zArchiver) {
        this.f2166a = zArchiver;
    }

    @Override // ru.zdevs.zarchiver.ui.text.ExSearchView.c
    public final void a(String str, String[] strArr) {
        ZArchiver zArchiver = this.f2166a;
        zArchiver.P(zArchiver.f1292h.f1532e, str, strArr, false);
    }
}
