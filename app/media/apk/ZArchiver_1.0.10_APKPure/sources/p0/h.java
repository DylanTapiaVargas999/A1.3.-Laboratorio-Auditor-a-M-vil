package p0;

import android.content.res.Resources;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final int f1218a;

    public h(int i2) {
        this.f1218a = i2;
    }

    public final String toString() {
        ZApp zApp = ZApp.f1281c;
        if (zApp == null) {
            return "";
        }
        if (this.f1218a == 0) {
            return zApp.getString(R.string.MES_EMPTY);
        }
        Resources resources = zApp.getResources();
        int i2 = this.f1218a;
        return resources.getQuantityString(R.plurals.FINFO_ITEM_COUNT, i2, Integer.valueOf(i2));
    }
}
