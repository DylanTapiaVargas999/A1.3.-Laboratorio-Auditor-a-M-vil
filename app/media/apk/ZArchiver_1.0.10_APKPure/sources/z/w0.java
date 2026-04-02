package z;

import android.widget.SearchView;
import ru.zdevs.zarchiver.ZSelectFile;
import ru.zdevs.zarchiver.ui.text.ExSearchView;
/* loaded from: classes.dex */
public final class w0 implements SearchView.OnCloseListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ZSelectFile f2285a;

    public w0(ZSelectFile zSelectFile) {
        this.f2285a = zSelectFile;
    }

    @Override // android.widget.SearchView.OnCloseListener
    public final boolean onClose() {
        int i2;
        ZSelectFile zSelectFile = this.f2285a;
        if (zSelectFile.f1327f.i()) {
            zSelectFile.A(false, true);
        }
        ExSearchView exSearchView = zSelectFile.f1333l;
        if (u0.b.g(zSelectFile)) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        exSearchView.setVisibility(i2);
        return false;
    }
}
