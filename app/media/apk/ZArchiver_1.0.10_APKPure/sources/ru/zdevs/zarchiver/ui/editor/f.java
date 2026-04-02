package ru.zdevs.zarchiver.ui.editor;

import java.util.ArrayList;
import ru.zdevs.zarchiver.ui.editor.b;
/* loaded from: classes.dex */
public final class f {
    public static boolean a(boolean z2, int[] iArr, int i2) {
        if (z2) {
            if (i2 < iArr[0]) {
                return false;
            }
            iArr[1] = i2;
        } else {
            iArr[1] = i2;
            iArr[0] = i2;
        }
        return true;
    }

    public static boolean b(b bVar, boolean z2) {
        boolean z3;
        int[] iArr = bVar.f1706g;
        int i2 = iArr[0];
        if (i2 == -1) {
            return false;
        }
        int i3 = iArr[1];
        if (i3 != -1 && i2 != i3) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2) {
            if (z3) {
                if (i2 > i3) {
                    iArr[1] = i3 - 1;
                    return true;
                }
            } else if (i2 > 0) {
                int i4 = i2 - 1;
                iArr[0] = i4;
                iArr[1] = i4;
                return true;
            }
        } else if (z3) {
            if (i3 < bVar.f1702c) {
                iArr[1] = i3 + 1;
                return true;
            }
        } else if (i2 < bVar.f1702c) {
            int i5 = i2 + 1;
            iArr[0] = i5;
            iArr[1] = i5;
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static boolean c(b bVar, boolean z2) {
        ?? r2;
        int[] iArr = bVar.f1706g;
        int i2 = 0;
        int i3 = iArr[0];
        if (i3 == -1) {
            return false;
        }
        int i4 = iArr[1];
        if (i4 != -1 && i3 != i4) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        b.d d2 = bVar.d(bVar.f(iArr[r2]));
        if (d2 == null) {
            return false;
        }
        int i5 = d2.f1723a;
        if (!z2) {
            if ((d2.f1724b & 1) != 0) {
                i2 = 1;
            }
            i2 = i5 - i2;
        }
        return a(r2, iArr, i5 + i2);
    }

    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean] */
    public static boolean d(EditableView editableView, b bVar, boolean z2) {
        int[] iArr = bVar.f1706g;
        if (iArr[0] == -1) {
            return false;
        }
        float lineHeight = editableView.getLineHeight();
        if (lineHeight <= 0.0f) {
            return false;
        }
        int height = (int) (editableView.getHeight() / lineHeight);
        ?? r2 = 1;
        int i2 = iArr[1];
        if (i2 == -1 || iArr[0] == i2) {
            r2 = 0;
        }
        int f2 = bVar.f(iArr[r2]);
        if (z2) {
            height = -height;
        }
        int i3 = f2 + height;
        if (i3 < 0) {
            i3 = 0;
        }
        ArrayList arrayList = bVar.f1701b;
        if (i3 >= arrayList.size()) {
            i3 = arrayList.size() - 1;
        }
        b.d d2 = bVar.d(i3);
        if (d2 == null) {
            return false;
        }
        return a(r2, iArr, d2.f1723a);
    }

    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static boolean e(b bVar, boolean z2) {
        ?? r2;
        int[] iArr = bVar.f1706g;
        int i2 = 0;
        int i3 = iArr[0];
        int i4 = -1;
        if (i3 == -1) {
            return false;
        }
        int i5 = iArr[1];
        if (i5 != -1 && i3 != i5) {
            r2 = 1;
        } else {
            r2 = 0;
        }
        int i6 = iArr[r2];
        int f2 = bVar.f(i6);
        b.d d2 = bVar.d(f2);
        if (!z2) {
            i4 = 1;
        }
        b.d d3 = bVar.d(f2 + i4);
        if (d2 == null || d3 == null) {
            return false;
        }
        int i7 = i6 - d2.f1723a;
        int i8 = d3.f1726d;
        if (i7 >= i8) {
            if ((d3.f1724b & 1) != 0) {
                i2 = 1;
            }
            i7 = i8 - i2;
        }
        return a(r2, iArr, d3.f1723a + i7);
    }
}
