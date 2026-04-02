package f0;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.ui.text.BtnEditText;
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a  reason: collision with root package name */
    public b f668a = null;

    /* renamed from: b  reason: collision with root package name */
    public c f669b = null;

    /* renamed from: c  reason: collision with root package name */
    public int f670c = -1;

    /* renamed from: d  reason: collision with root package name */
    public int f671d = 0;

    /* renamed from: e  reason: collision with root package name */
    public SparseArray<Object> f672e;

    /* renamed from: f  reason: collision with root package name */
    public ru.zdevs.zarchiver.d f673f;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i.this.d();
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(i iVar);
    }

    /* loaded from: classes.dex */
    public interface c {
        boolean b(i iVar);
    }

    public static void h(ViewGroup viewGroup, ArrayList<View> arrayList) {
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof AdapterView) {
                arrayList.add(childAt);
            } else if (childAt instanceof ViewGroup) {
                h((ViewGroup) childAt, arrayList);
                if (childAt instanceof LinearLayout) {
                    arrayList.add(childAt);
                }
            } else if (childAt instanceof TextView) {
                arrayList.add(childAt);
            }
        }
    }

    public static void l(FrameLayout frameLayout, View view) {
        ArrayList arrayList = new ArrayList();
        if (frameLayout instanceof ViewGroup) {
            h(frameLayout, arrayList);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view2 = (View) it.next();
            View findViewById = view.findViewById(view2.getId());
            if (findViewById != null) {
                findViewById.setEnabled(view2.isEnabled());
                findViewById.setVisibility(view2.getVisibility());
                if (findViewById instanceof AdapterView) {
                    AdapterView adapterView = (AdapterView) findViewById;
                    AdapterView adapterView2 = (AdapterView) view2;
                    adapterView.setAdapter(adapterView2.getAdapter());
                    adapterView.setSelection(adapterView2.getSelectedItemPosition());
                    adapterView.setOnItemSelectedListener(adapterView2.getOnItemSelectedListener());
                } else if (findViewById instanceof CheckBox) {
                    ((CheckBox) findViewById).setChecked(((CheckBox) view2).isChecked());
                } else if (findViewById instanceof TextView) {
                    TextView textView = (TextView) findViewById;
                    TextView textView2 = (TextView) view2;
                    textView.setText(textView2.getText());
                    textView.setHint(textView2.getHint());
                    textView.setFilters(textView2.getFilters());
                    textView.setInputType(textView2.getInputType());
                    if (findViewById instanceof BtnEditText) {
                        ((BtnEditText) findViewById).setButton(((BtnEditText) view2).getButton());
                    }
                }
            }
        }
    }

    public static void o(Dialog dialog, boolean z2) {
        int i2;
        Window window = dialog.getWindow();
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.copyFrom(dialog.getWindow().getAttributes());
        if (z2) {
            i2 = -1;
        } else {
            i2 = -2;
        }
        layoutParams.width = i2;
        window.setAttributes(layoutParams);
    }

    public static boolean q(Dialog dialog) {
        try {
            dialog.show();
            return true;
        } catch (WindowManager.BadTokenException unused) {
            return false;
        }
    }

    public final void a() {
        ru.zdevs.zarchiver.d dVar = this.f673f;
        if (dVar == null) {
            return;
        }
        synchronized (dVar.f1531d) {
            this.f673f.f1531d.add(this);
        }
    }

    public abstract void d();

    public final void e() {
        try {
            ZApp.f().post(new a());
        } catch (Exception unused) {
        }
    }

    public final void f() {
        ru.zdevs.zarchiver.d dVar = this.f673f;
        if (dVar == null) {
            return;
        }
        synchronized (dVar.f1531d) {
            this.f673f.f1531d.remove(this);
        }
    }

    public final String i(int i2) {
        SparseArray<Object> sparseArray = this.f672e;
        if (sparseArray == null) {
            return null;
        }
        return (String) sparseArray.get(i2);
    }

    public final int j() {
        return this.f671d & 65535;
    }

    public int k() {
        return 0;
    }

    public void m(Context context, Configuration configuration) {
    }

    public final void n(int i2, Object obj) {
        if (this.f672e == null) {
            this.f672e = new SparseArray<>(2);
        }
        this.f672e.append(i2, obj);
    }

    public final void p(int i2) {
        this.f671d = (i2 & 65535) | (this.f671d & (-65536));
    }
}
