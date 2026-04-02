package g;

import android.os.Handler;
import android.os.Message;
import android.view.View;
/* loaded from: classes.dex */
public final class c implements Handler.Callback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f796a;

    public c(d dVar) {
        this.f796a = dVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        d dVar;
        View.OnLongClickListener onLongClickListener;
        if (message.what == 1 && (onLongClickListener = (dVar = this.f796a).f816g0) != null) {
            dVar.K = 0;
            super/*android.view.View*/.setOnLongClickListener(onLongClickListener);
            dVar.performLongClick();
            super/*android.view.View*/.setOnLongClickListener(null);
        }
        return true;
    }
}
