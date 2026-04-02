package ru.zdevs.zarchiver.ui.layout;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import ru.zdevs.zarchiver.R;
import u0.h;
import y0.c;
/* loaded from: classes.dex */
public final class a extends LinearLayout implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public int f1775a;

    /* renamed from: b  reason: collision with root package name */
    public int f1776b;

    /* renamed from: ru.zdevs.zarchiver.ui.layout.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0037a {

        /* renamed from: a  reason: collision with root package name */
        public final String f1777a;

        /* renamed from: b  reason: collision with root package name */
        public final int f1778b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1779c;

        /* renamed from: d  reason: collision with root package name */
        public final int f1780d;

        /* renamed from: e  reason: collision with root package name */
        public final int f1781e;

        public C0037a(String str, int i2, int i3, int i4, int i5) {
            this.f1777a = str;
            this.f1778b = i2;
            this.f1779c = i3;
            this.f1780d = i4;
            this.f1781e = i5;
        }
    }

    /* loaded from: classes.dex */
    public static class b extends TextView {

        /* renamed from: a  reason: collision with root package name */
        public String f1782a;

        /* renamed from: b  reason: collision with root package name */
        public final Drawable f1783b;

        /* renamed from: c  reason: collision with root package name */
        public final Drawable f1784c;

        /* renamed from: d  reason: collision with root package name */
        public Drawable f1785d;

        /* renamed from: e  reason: collision with root package name */
        public Drawable f1786e;

        /* renamed from: f  reason: collision with root package name */
        public final int f1787f;

        /* renamed from: g  reason: collision with root package name */
        public final int f1788g;

        public b(Context context, Drawable drawable, int i2, int i3, int i4) {
            super(context, null);
            setClickable(true);
            this.f1783b = drawable;
            this.f1787f = i3;
            if (i2 != 0) {
                this.f1784c = c.i(getResources(), null, i2);
            }
            this.f1788g = i4;
            setTextColor(i4);
            Drawable drawable2 = getResources().getDrawable(R.drawable.bg_chips);
            this.f1785d = drawable2;
            drawable2.setColorFilter(i3, PorterDuff.Mode.MULTIPLY);
            Drawable drawable3 = getResources().getDrawable(R.drawable.bg_chips_select);
            this.f1786e = drawable3;
            drawable3.setColorFilter(i3, PorterDuff.Mode.MULTIPLY);
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{16842913}, this.f1786e);
            stateListDrawable.addState(new int[]{16842910}, this.f1785d);
            setBackground(stateListDrawable);
        }

        @Override // android.widget.TextView, android.view.View
        public final void setSelected(boolean z2) {
            Drawable drawable;
            int i2;
            Drawable drawable2;
            super.setSelected(z2);
            if (!z2 || (drawable = this.f1784c) == null) {
                drawable = this.f1783b;
            }
            int i3 = -1;
            if (z2) {
                i2 = -1;
            } else {
                i2 = this.f1787f;
            }
            drawable.setTint(i2);
            boolean z3 = true;
            if (getResources().getConfiguration().getLayoutDirection() != 1) {
                z3 = false;
            }
            if (z3) {
                drawable2 = null;
            } else {
                drawable2 = drawable;
            }
            if (!z3) {
                drawable = null;
            }
            setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
            if (!z2) {
                i3 = this.f1788g;
            }
            setTextColor(i3);
        }
    }

    public a(Context context) {
        super(context, null);
        this.f1775a = 0;
        this.f1776b = 0;
        setOrientation(0);
        int a2 = c.a(4);
        setPadding(a2, 0, a2, a2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(C0037a[] c0037aArr, String[] strArr) {
        boolean z2;
        int i2;
        int i3;
        CharSequence string;
        C0037a[] c0037aArr2 = c0037aArr;
        String[] strArr2 = strArr;
        removeAllViews();
        int i4 = 1;
        this.f1775a = 1;
        this.f1776b = 1;
        Resources resources = getResources();
        int dimension = (int) resources.getDimension(R.dimen.chips_item_height);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, dimension);
        layoutParams.leftMargin = 2;
        layoutParams.rightMargin = 2;
        int c2 = c.c(getContext(), 16843617);
        int length = c0037aArr2.length;
        int i5 = 0;
        while (i5 < length) {
            C0037a c0037a = c0037aArr2[i5];
            Drawable i6 = c.i(resources, null, c0037a.f1778b);
            if (i6 == null) {
                i2 = length;
                i3 = i5;
            } else {
                String str = c0037a.f1777a;
                if (strArr2 != null) {
                    for (String str2 : strArr2) {
                        if (h.f(str2, str)) {
                            z2 = i4;
                            break;
                        }
                    }
                }
                z2 = 0;
                if (z2 != 0 && getChildCount() >= this.f1775a) {
                    this.f1776b += i4;
                }
                i2 = length;
                i3 = i5;
                b bVar = new b(getContext(), i6, c0037a.f1779c, c0037a.f1781e, c2);
                bVar.setLayoutParams(layoutParams);
                int i7 = dimension / 4;
                bVar.setPadding(i7, 0, i7, 0);
                int i8 = c0037a.f1780d;
                if (i8 == 0) {
                    string = "";
                } else {
                    string = resources.getString(i8);
                }
                bVar.setText(string);
                bVar.setSelected(z2);
                bVar.setGravity(17);
                bVar.setOnClickListener(this);
                bVar.f1782a = str;
                if (z2 != 0 && getChildCount() >= this.f1775a) {
                    addView(bVar, this.f1776b - 1);
                } else {
                    addView(bVar);
                }
            }
            i5 = i3 + 1;
            c0037aArr2 = c0037aArr;
            strArr2 = strArr;
            length = i2;
            i4 = 1;
        }
    }

    public String[] getChips() {
        int i2 = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            if (getChildAt(i3).isSelected()) {
                i2++;
            }
        }
        if (i2 == 0) {
            return null;
        }
        String[] strArr = new String[i2];
        int i4 = 0;
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            b bVar = (b) getChildAt(i5);
            if (bVar.isSelected()) {
                strArr[i4] = bVar.f1782a;
                i4++;
            }
        }
        return strArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2;
        view.setSelected(!view.isSelected());
        int indexOfChild = indexOfChild(view);
        if (indexOfChild < this.f1775a) {
            return;
        }
        if (view.isSelected()) {
            i2 = this.f1776b;
            int i3 = i2 + 1;
            this.f1776b = i3;
            if (indexOfChild < i3) {
                return;
            }
        } else {
            i2 = this.f1776b - 1;
            this.f1776b = i2;
            if (indexOfChild > i2) {
                return;
            }
        }
        removeViewAt(indexOfChild);
        addView(view, i2);
    }
}
