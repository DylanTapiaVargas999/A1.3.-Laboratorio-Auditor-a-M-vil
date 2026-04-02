package z;

import android.view.View;
import ru.zdevs.zarchiver.ZSelectFile;
/* loaded from: classes.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ZSelectFile f2288a;

    public x0(ZSelectFile zSelectFile) {
        this.f2288a = zSelectFile;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ZSelectFile zSelectFile = this.f2288a;
        zSelectFile.f1333l.setVisibility(0);
        if (!zSelectFile.f1327f.i()) {
            ZSelectFile.u(zSelectFile, "", null, true);
        }
    }
}
