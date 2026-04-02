package z;

import ru.zdevs.zarchiver.ZSelectFile;
import ru.zdevs.zarchiver.ui.text.ExSearchView;
/* loaded from: classes.dex */
public final class y0 implements ExSearchView.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ZSelectFile f2290a;

    public y0(ZSelectFile zSelectFile) {
        this.f2290a = zSelectFile;
    }

    @Override // ru.zdevs.zarchiver.ui.text.ExSearchView.c
    public final void a(String str, String[] strArr) {
        ZSelectFile.u(this.f2290a, str, strArr, false);
    }
}
