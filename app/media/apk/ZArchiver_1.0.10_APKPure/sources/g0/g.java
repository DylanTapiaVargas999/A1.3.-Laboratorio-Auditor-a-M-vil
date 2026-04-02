package g0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import f0.v;
import java.util.ArrayList;
import ru.zdevs.zarchiver.R;
/* loaded from: classes.dex */
public final class g {

    /* renamed from: g  reason: collision with root package name */
    public static boolean f913g = false;

    /* renamed from: h  reason: collision with root package name */
    public static d[] f914h;

    /* renamed from: a  reason: collision with root package name */
    public final Context f915a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f916b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList<b0.h> f917c;

    /* renamed from: d  reason: collision with root package name */
    public String f918d;

    /* renamed from: e  reason: collision with root package name */
    public int f919e;

    /* renamed from: f  reason: collision with root package name */
    public String f920f;

    public g(Context context) {
        this.f915a = context;
        this.f916b = s0.b.k(768) ? new ContextThemeWrapper(context, 2131558481) : context;
        this.f917c = new ArrayList<>();
        this.f918d = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c5, code lost:
        r15 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(android.content.Context r24, ru.zdevs.zarchiver.d r25, ru.zdevs.zarchiver.b r26, int r27, int[] r28, android.graphics.Point r29) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g0.g.c(android.content.Context, ru.zdevs.zarchiver.d, ru.zdevs.zarchiver.b, int, int[], android.graphics.Point):void");
    }

    public final void a(int i2) {
        b(i2, "");
    }

    public final void b(int i2, String str) {
        b0.h hVar;
        b0.h hVar2;
        Context context = this.f916b;
        Resources resources = context.getResources();
        Drawable drawable = null;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 3) {
                    if (i2 != 18) {
                        if (i2 != 20) {
                            if (i2 != 56) {
                                if (i2 != 57) {
                                    switch (i2) {
                                        case 5:
                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_EXTRACT_TO), y0.c.f(context, R.attr.menuIconExtract));
                                            break;
                                        case 6:
                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_EXTRACT_TO_CURRENT_DIR), y0.c.f(context, R.attr.menuIconExtract));
                                            break;
                                        case 7:
                                            hVar2 = new b0.h(i2, resources.getString(R.string.MENU_EXTRACT_TO_DIR) + " " + str, y0.c.f(context, R.attr.menuIconExtract));
                                            hVar = hVar2;
                                            break;
                                        case 8:
                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_COMPRESS_TO), y0.c.f(context, R.attr.menuIconCompress));
                                            break;
                                        case 9:
                                        case 10:
                                            hVar2 = new b0.h(i2, resources.getString(R.string.MENU_COMPRESS_AS) + " " + str, y0.c.f(context, R.attr.menuIconCompress));
                                            hVar = hVar2;
                                            break;
                                        case 11:
                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_TEST), y0.c.f(context, R.attr.menuIconTest));
                                            break;
                                        case 12:
                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_INSTALL), y0.c.f(context, R.attr.menuIconOpen));
                                            break;
                                        default:
                                            switch (i2) {
                                                case 14:
                                                    hVar = new b0.h(i2, resources.getString(R.string.MENU_ALL_SELECT), y0.c.f(context, R.attr.menuIconSelectAll));
                                                    break;
                                                case 15:
                                                    hVar = new b0.h(i2, resources.getString(R.string.MENU_CLEAR_SELECT), y0.c.f(context, R.attr.menuIconSelectClear));
                                                    break;
                                                case 16:
                                                    hVar = new b0.h(i2, resources.getString(R.string.MENU_INVERT_SELECT), y0.c.f(context, R.attr.menuIconSelectInvert));
                                                    break;
                                                default:
                                                    switch (i2) {
                                                        case 22:
                                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_INFO), y0.c.f(context, R.attr.menuIconInfo));
                                                            break;
                                                        case 23:
                                                            break;
                                                        case 24:
                                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_COPY), y0.c.f(context, R.attr.menuIconCopy));
                                                            break;
                                                        case 25:
                                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_CUT), y0.c.f(context, R.attr.menuIconCut));
                                                            break;
                                                        case 26:
                                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_PAST), y0.c.f(context, R.attr.menuIconPast));
                                                            break;
                                                        case 27:
                                                            break;
                                                        default:
                                                            switch (i2) {
                                                                case 70:
                                                                    hVar = new b0.h(i2, resources.getString(R.string.MENU_FAVORITE_ADD), y0.c.f(context, R.attr.menuIconAddToFavorite));
                                                                    break;
                                                                case 71:
                                                                    break;
                                                                case 72:
                                                                    break;
                                                                case 73:
                                                                    hVar = new b0.h(i2, resources.getString(R.string.MENU_MOVE_UP), y0.c.f(context, R.attr.menuIconMoveUp));
                                                                    break;
                                                                default:
                                                                    switch (i2) {
                                                                        case 90:
                                                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_SETTINGS), y0.c.f(context, R.attr.menuIconSettings));
                                                                            break;
                                                                        case 91:
                                                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_MULTISELECT), y0.c.f(context, R.attr.menuIconMultiSelect));
                                                                            break;
                                                                        case 92:
                                                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_EXTRACT_TO_CURRENT_DIR), y0.c.f(context, R.attr.menuIconTo));
                                                                            break;
                                                                        case 93:
                                                                            hVar2 = new b0.h(i2, resources.getString(R.string.MENU_PAST), y0.c.f(context, R.attr.menuIconTo));
                                                                            hVar = hVar2;
                                                                            break;
                                                                        case 94:
                                                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_NEW), y0.c.f(context, R.attr.menuIconCompress));
                                                                            break;
                                                                        case 95:
                                                                            hVar = new b0.h(i2, resources.getString(R.string.BTN_OK), y0.c.f(context, R.attr.menuIconOk));
                                                                            break;
                                                                        case 96:
                                                                            hVar = new b0.h(i2, resources.getString(R.string.BTN_CANCEL), y0.c.f(context, R.attr.menuIconCancel));
                                                                            break;
                                                                        case 97:
                                                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_EXIT), y0.c.f(context, R.attr.menuIconClose));
                                                                            break;
                                                                        case 98:
                                                                            hVar = new b0.h(i2, resources.getString(R.string.MENU_PERMISSIONS), y0.c.f(context, R.attr.menuIconPermission));
                                                                            break;
                                                                        default:
                                                                            return;
                                                                    }
                                                            }
                                                    }
                                            }
                                    }
                                }
                                hVar = new b0.h(i2, resources.getString(R.string.MENU_RENAME), y0.c.f(context, R.attr.menuIconRename));
                            }
                            hVar = new b0.h(i2, resources.getString(R.string.MENU_DELETE), y0.c.f(context, R.attr.menuIconDelete));
                        } else {
                            hVar = new b0.h(i2, resources.getString(R.string.MENU_SHARE), y0.c.f(context, R.attr.menuIconSend));
                        }
                    } else {
                        String string = resources.getString(R.string.MENU_OPEN_AS_ARC);
                        Drawable f2 = y0.c.f(context, R.attr.menuIconView);
                        if (s0.b.l(4096)) {
                            drawable = y0.c.f(context, R.attr.menuIconExtend);
                        }
                        hVar = new b0.h(i2, string, f2, drawable);
                    }
                } else {
                    String string2 = resources.getString(R.string.MENU_OPEN);
                    Drawable f3 = y0.c.f(context, R.attr.menuIconOpen);
                    if (!s0.b.l(4096)) {
                        drawable = y0.c.f(context, R.attr.menuIconExtend);
                    }
                    hVar = new b0.h(i2, string2, f3, drawable);
                }
            } else {
                hVar = new b0.h(i2, resources.getString(R.string.MENU_VIEW), y0.c.f(context, R.attr.menuIconView), y0.c.f(context, R.attr.menuIconExtend));
            }
        } else {
            hVar = new b0.h(1, resources.getString(R.string.MENU_VIEW), y0.c.f(context, R.attr.menuIconView), null);
        }
        this.f917c.add(hVar);
    }

    public final void d(ru.zdevs.zarchiver.d dVar, int i2, Point point) {
        int i3 = 2;
        if (b.d.K(i2, 2) && f913g && point != null) {
            i3 = 4;
        }
        v vVar = new v(dVar, this.f915a, this.f917c, this.f918d, i3, point);
        vVar.f669b = dVar.f1530c;
        String str = this.f920f;
        if (str != null) {
            vVar.n(this.f919e, str);
        }
        vVar.t();
    }
}
