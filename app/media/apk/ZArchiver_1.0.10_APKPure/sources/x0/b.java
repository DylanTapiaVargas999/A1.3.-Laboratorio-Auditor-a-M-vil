package x0;

import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Toast;
/* loaded from: classes.dex */
public final class b extends ContextWrapper {

    /* renamed from: a  reason: collision with root package name */
    public final Toast f2100a;

    /* renamed from: b  reason: collision with root package name */
    public x0.a f2101b;

    /* loaded from: classes.dex */
    public final class a extends ContextWrapper {
        public a(Context context) {
            super(context);
        }

        @Override // android.content.ContextWrapper, android.content.Context
        public final Object getSystemService(String str) {
            if ("window".equals(str)) {
                return new WindowManagerC0040b((WindowManager) getBaseContext().getSystemService(str));
            }
            return super.getSystemService(str);
        }
    }

    /* renamed from: x0.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class WindowManagerC0040b implements WindowManager {

        /* renamed from: a  reason: collision with root package name */
        public final WindowManager f2103a;

        public WindowManagerC0040b(WindowManager windowManager) {
            this.f2103a = windowManager;
        }

        @Override // android.view.ViewManager
        public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
            try {
                Log.d("WindowManagerWrapper", "WindowManager's addView(view, params) has been hooked.");
                this.f2103a.addView(view, layoutParams);
            } catch (WindowManager.BadTokenException e2) {
                Log.i("WindowManagerWrapper", e2.getMessage());
                b bVar = b.this;
                x0.a aVar = bVar.f2101b;
                if (aVar != null) {
                    Toast toast = bVar.f2100a;
                    aVar.getClass();
                }
            } catch (Throwable th) {
                Log.e("WindowManagerWrapper", "[addView]", th);
            }
        }

        @Override // android.view.WindowManager
        public final Display getDefaultDisplay() {
            return this.f2103a.getDefaultDisplay();
        }

        @Override // android.view.ViewManager
        public final void removeView(View view) {
            this.f2103a.removeView(view);
        }

        @Override // android.view.WindowManager
        public final void removeViewImmediate(View view) {
            this.f2103a.removeViewImmediate(view);
        }

        @Override // android.view.ViewManager
        public final void updateViewLayout(View view, ViewGroup.LayoutParams layoutParams) {
            this.f2103a.updateViewLayout(view, layoutParams);
        }
    }

    public b(Context context, Toast toast) {
        super(context);
        this.f2100a = toast;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        return new a(getBaseContext().getApplicationContext());
    }
}
