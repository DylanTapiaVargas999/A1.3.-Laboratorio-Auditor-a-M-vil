package a1;

import ru.zdevs.zarchiver.ui.ctrl.fab.FloatingActionMenu;
/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f40a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FloatingActionMenu f41b;

    public b(FloatingActionMenu floatingActionMenu, boolean z2) {
        this.f41b = floatingActionMenu;
        this.f40a = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = FloatingActionMenu.f1631t;
        this.f41b.b(this.f40a);
    }
}
