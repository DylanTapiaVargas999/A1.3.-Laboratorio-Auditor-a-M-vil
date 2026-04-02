package z;

import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ListPopupWindow;
import ru.zdevs.zarchiver.ZSelectFile;
/* loaded from: classes.dex */
public final class z0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ZSelectFile f2292a;

    /* loaded from: classes.dex */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ ListPopupWindow f2293a;

        public a(ListPopupWindow listPopupWindow) {
            this.f2293a = listPopupWindow;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public final void onItemClick(AdapterView<?> adapterView, View view, int i2, long j2) {
            if (adapterView != null) {
                ZSelectFile zSelectFile = z0.this.f2292a;
                g0.h hVar = new g0.h(((b0.e) adapterView.getItemAtPosition(i2)).f167c);
                int i3 = ZSelectFile.f1326n;
                zSelectFile.y(null, hVar, false);
            }
            this.f2293a.dismiss();
        }
    }

    public z0(ZSelectFile zSelectFile) {
        this.f2292a = zSelectFile;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ZSelectFile zSelectFile = this.f2292a;
        DisplayMetrics displayMetrics = zSelectFile.getResources().getDisplayMetrics();
        ListPopupWindow listPopupWindow = new ListPopupWindow(zSelectFile);
        listPopupWindow.setAnchorView(zSelectFile.f1332k);
        listPopupWindow.setContentWidth(Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels));
        listPopupWindow.setAdapter(new b0.d(zSelectFile, true, true));
        listPopupWindow.setOnItemClickListener(new a(listPopupWindow));
        try {
            listPopupWindow.setModal(true);
            listPopupWindow.show();
        } catch (WindowManager.BadTokenException unused) {
        }
    }
}
