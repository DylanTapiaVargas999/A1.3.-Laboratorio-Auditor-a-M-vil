package e1;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.PopupWindow;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public class b implements PopupWindow.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final PopupWindow f572a;

    public b(Context context) {
        PopupWindow popupWindow = new PopupWindow(LayoutInflater.from(s0.b.k(768) ? new ContextThemeWrapper(context, 16974126) : context).inflate(R.layout.menu_view_mode, (ViewGroup) null, false), -2, -2, true);
        this.f572a = popupWindow;
        popupWindow.setOutsideTouchable(true);
        popupWindow.setInputMethodMode(1);
        if (!s0.b.k(1536)) {
            popupWindow.setElevation(8.0f);
        }
        popupWindow.setWindowLayoutType(1002);
        popupWindow.setOnDismissListener(this);
    }

    public final void a(Window window, View view) {
        View decorView = window.getDecorView();
        PopupWindow popupWindow = this.f572a;
        try {
            if (view == null) {
                popupWindow.showAtLocation(decorView, 8388659, decorView.getWidth(), 0);
            } else {
                view.getLocationOnScreen(r4);
                int[] iArr = new int[2];
                decorView.getLocationOnScreen(iArr);
                int i2 = r4[0] - iArr[0];
                int i3 = r4[1] - iArr[1];
                int[] iArr2 = {i2, i3};
                popupWindow.showAtLocation(view, 8388659, i2, i3);
            }
        } catch (Exception unused) {
        }
    }
}
