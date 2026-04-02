package ru.zdevs.zarchiver.ui.editor;

import android.app.RemoteAction;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Selection;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.MetaKeyKeyListener;
import android.text.method.TextKeyListener;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContentInfo;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassification;
import android.widget.TextView;
import java.util.Iterator;
import java.util.Objects;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
import ru.zdevs.zarchiver.ZTextEditor;
import ru.zdevs.zarchiver.ui.editor.b;
import ru.zdevs.zarchiver.ui.editor.d;
/* loaded from: classes.dex */
public class EditableView extends View implements b1.a, ru.zdevs.zarchiver.ui.editor.e, MenuItem.OnMenuItemClickListener, d.b {

    /* renamed from: y  reason: collision with root package name */
    public static final /* synthetic */ int f1657y = 0;

    /* renamed from: a  reason: collision with root package name */
    public final int f1658a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1659b;

    /* renamed from: c  reason: collision with root package name */
    public final int[] f1660c;

    /* renamed from: d  reason: collision with root package name */
    public final int[] f1661d;

    /* renamed from: e  reason: collision with root package name */
    public final ru.zdevs.zarchiver.ui.editor.b f1662e;

    /* renamed from: f  reason: collision with root package name */
    public final ru.zdevs.zarchiver.ui.editor.c f1663f;

    /* renamed from: g  reason: collision with root package name */
    public final b1.b f1664g;

    /* renamed from: h  reason: collision with root package name */
    public final TextKeyListener f1665h;

    /* renamed from: i  reason: collision with root package name */
    public final ru.zdevs.zarchiver.ui.editor.f f1666i;

    /* renamed from: j  reason: collision with root package name */
    public final InputMethodManager f1667j;

    /* renamed from: k  reason: collision with root package name */
    public final b1.e f1668k;

    /* renamed from: l  reason: collision with root package name */
    public final Paint f1669l;

    /* renamed from: m  reason: collision with root package name */
    public ActionMode f1670m;

    /* renamed from: n  reason: collision with root package name */
    public int f1671n;

    /* renamed from: o  reason: collision with root package name */
    public final ru.zdevs.zarchiver.ui.editor.d f1672o;

    /* renamed from: p  reason: collision with root package name */
    public final Rect f1673p;

    /* renamed from: q  reason: collision with root package name */
    public final c f1674q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f1675r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f1676s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f1677t;

    /* renamed from: u  reason: collision with root package name */
    public e f1678u;

    /* renamed from: v  reason: collision with root package name */
    public int f1679v;

    /* renamed from: w  reason: collision with root package name */
    public b1.d f1680w;

    /* renamed from: x  reason: collision with root package name */
    public final a f1681x;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b1.d dVar = EditableView.this.f1680w;
            if (dVar != null) {
                dVar.c();
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends ActionMode.Callback2 {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f1683a;

        /* renamed from: b  reason: collision with root package name */
        public final Object f1684b;

        public b(int i2, Object obj) {
            boolean z2;
            if (i2 == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f1683a = z2;
            this.f1684b = obj;
            EditableView.this.f1663f.g(z2 ? 2 : 1);
            EditableView.this.invalidate();
        }

        public final void a(Menu menu, RemoteAction remoteAction, int i2, int i3) {
            MenuItem showAsActionFlags = menu.add(16908353, 0, i2, remoteAction.getTitle()).setContentDescription(remoteAction.getContentDescription()).setShowAsActionFlags(i3);
            if (Build.VERSION.SDK_INT >= 28 && remoteAction.shouldShowIcon()) {
                showAsActionFlags.setIcon(remoteAction.getIcon().loadDrawable(EditableView.this.getContext()));
            }
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            boolean z2;
            Object obj;
            if (menuItem.getGroupId() == 16908353) {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 26 && (obj = this.f1684b) != null) {
                    TextClassification textClassification = (TextClassification) obj;
                    if (menuItem.getItemId() == 16908353) {
                        View.OnClickListener onClickListener = textClassification.getOnClickListener();
                        if (onClickListener != null) {
                            onClickListener.onClick(menuItem.getActionView());
                        }
                    } else if (i2 >= 28) {
                        try {
                            textClassification.getActions().get(menuItem.getOrder() - 20).getActionIntent().send();
                        } catch (Exception unused) {
                        }
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return true;
                }
            }
            return EditableView.this.onMenuItemClick(menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            boolean z2;
            Object obj;
            actionMode.setTitle((CharSequence) null);
            actionMode.setSubtitle((CharSequence) null);
            actionMode.setTitleOptionalHint(true);
            int i2 = EditableView.f1657y;
            EditableView editableView = EditableView.this;
            editableView.d(menu);
            MenuItem findItem = menu.findItem(16908319);
            if (editableView.getSelectionStart() == 0 && editableView.getSelectionEnd() == editableView.f1662e.f1702c) {
                z2 = false;
            } else {
                z2 = true;
            }
            findItem.setVisible(z2);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 26 && (obj = this.f1684b) != null) {
                TextClassification textClassification = (TextClassification) obj;
                if (i3 >= 28 && !textClassification.getActions().isEmpty()) {
                    a(menu, textClassification.getActions().get(0), 20, 2);
                } else if ((textClassification.getIcon() != null || !TextUtils.isEmpty(textClassification.getLabel())) && (textClassification.getIntent() != null || textClassification.getOnClickListener() != null)) {
                    menu.add(16908353, 16908353, 10, textClassification.getLabel()).setIcon(textClassification.getIcon()).setShowAsActionFlags(2).setIntent(textClassification.getIntent());
                }
                if (i3 >= 28) {
                    int size = textClassification.getActions().size();
                    for (int i4 = 1; i4 < size; i4++) {
                        a(menu, textClassification.getActions().get(i4), i4 + 20, 0);
                    }
                }
            }
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
            EditableView editableView = EditableView.this;
            editableView.f1663f.g(0);
            editableView.f1670m = null;
            editableView.postInvalidate();
        }

        @Override // android.view.ActionMode.Callback2
        public final void onGetContentRect(ActionMode actionMode, View view, Rect rect) {
            int i2;
            int i3;
            int i4;
            int i5;
            int[] iArr;
            int i6;
            EditableView editableView = EditableView.this;
            boolean z2 = false;
            if (editableView.f1662e.f1706g[0] == -1) {
                return;
            }
            int b2 = editableView.f1668k.b();
            int[] iArr2 = editableView.f1661d;
            int i7 = iArr2[0];
            if (i7 != -1 && (i6 = iArr2[1]) != -1) {
                i2 = i6 - b2;
            } else {
                i7 = iArr2[2];
                if (i7 != -1 && (i3 = iArr2[3]) != -1) {
                    i2 = i3 - b2;
                    z2 = true;
                } else {
                    i7 = editableView.getWidth() / 2;
                    i2 = -b2;
                }
            }
            if (!this.f1683a || z2 || (i4 = (iArr = editableView.f1661d)[2]) == -1 || (i5 = iArr[3]) == -1) {
                i4 = i7 + 1;
                i5 = i2 + b2;
            }
            rect.set(i7, i2, i4, i5);
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            boolean z2;
            int i2 = EditableView.f1657y;
            EditableView editableView = EditableView.this;
            editableView.getClass();
            MenuItem findItem = menu.findItem(16908319);
            if (editableView.getSelectionStart() == 0 && editableView.getSelectionEnd() == editableView.f1662e.f1702c) {
                z2 = false;
            } else {
                z2 = true;
            }
            findItem.setVisible(z2);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public boolean f1686a = true;

        /* renamed from: b  reason: collision with root package name */
        public boolean f1687b = true;

        /* renamed from: c  reason: collision with root package name */
        public boolean f1688c = true;

        public c() {
        }

        public final void a() {
            if (!this.f1686a) {
                EditableView.this.removeCallbacks(this);
                this.f1686a = true;
                this.f1688c = true;
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f1686a) {
                return;
            }
            EditableView editableView = EditableView.this;
            editableView.removeCallbacks(this);
            Rect rect = editableView.f1673p;
            if (rect.right != -1 && rect.top != -1 && this.f1687b) {
                this.f1688c = !this.f1688c;
                editableView.invalidate(rect);
                editableView.postDelayed(this, 500L);
                return;
            }
            this.f1686a = true;
        }
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final EditableView f1690a;

        /* renamed from: b  reason: collision with root package name */
        public final int f1691b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1692c;

        public d(EditableView editableView, int i2, int i3) {
            this.f1690a = editableView;
            this.f1691b = i2;
            this.f1692c = i3;
        }
    }

    /* loaded from: classes.dex */
    public interface e {
    }

    /* loaded from: classes.dex */
    public static class f extends View.BaseSavedState {
        public static final Parcelable.Creator<f> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        public ru.zdevs.zarchiver.ui.editor.b f1693a;

        /* renamed from: b  reason: collision with root package name */
        public final b.a f1694b;

        /* renamed from: c  reason: collision with root package name */
        public int f1695c;

        /* renamed from: d  reason: collision with root package name */
        public int f1696d;

        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator<f> {
            @Override // android.os.Parcelable.Creator
            public final f createFromParcel(Parcel parcel) {
                return new f(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final f[] newArray(int i2) {
                return new f[i2];
            }
        }

        public f(Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            return "SavedState";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeInt(this.f1695c);
            parcel.writeInt(this.f1696d);
            ru.zdevs.zarchiver.ui.editor.b bVar = this.f1693a;
            synchronized (bVar) {
                parcel.writeInt(bVar.f1701b.size());
                Iterator it = bVar.f1701b.iterator();
                while (true) {
                    if (it.hasNext()) {
                        b.d dVar = (b.d) it.next();
                        parcel.writeInt(dVar.f1726d);
                        parcel.writeInt(dVar.f1724b);
                        int i3 = dVar.f1726d;
                        int i4 = i3 % 2;
                        int i5 = i3 - i4;
                        for (int i6 = 0; i6 < i5; i6 += 2) {
                            char[] cArr = dVar.f1725c;
                            parcel.writeInt((cArr[i6 + 1] << 16) | cArr[i6]);
                        }
                        if (i4 == 1) {
                            parcel.writeInt(dVar.f1725c[i5]);
                        }
                    } else {
                        parcel.writeInt(bVar.f1706g[0]);
                        parcel.writeInt(bVar.f1706g[1]);
                    }
                }
            }
        }

        public f(Parcel parcel) {
            super(parcel);
            this.f1695c = parcel.readInt();
            this.f1696d = parcel.readInt();
            int readInt = parcel.readInt();
            b.a aVar = new b.a(readInt);
            int i2 = 0;
            for (int i3 = 0; i3 < readInt; i3++) {
                int readInt2 = parcel.readInt();
                int i4 = readInt2 % 2;
                int i5 = readInt2 - i4;
                b.d dVar = new b.d(readInt2, parcel.readInt());
                for (int i6 = 0; i6 < i5; i6 += 2) {
                    int readInt3 = parcel.readInt();
                    char[] cArr = dVar.f1725c;
                    cArr[i6] = (char) readInt3;
                    cArr[i6 + 1] = (char) (readInt3 >> 16);
                }
                if (i4 == 1) {
                    dVar.f1725c[i5] = (char) parcel.readInt();
                }
                dVar.f1726d = readInt2;
                aVar.f1713a.add(dVar);
                i2 += readInt2;
            }
            aVar.f1715c = i2;
            int readInt4 = parcel.readInt();
            int[] iArr = aVar.f1714b;
            iArr[0] = readInt4;
            iArr[1] = parcel.readInt();
            this.f1694b = aVar;
        }
    }

    public EditableView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f1681x = new a();
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.f1658a = (int) TypedValue.applyDimension(1, 1.0f, Resources.getSystem().getDisplayMetrics());
        this.f1659b = (int) TypedValue.applyDimension(1, 1.5f, Resources.getSystem().getDisplayMetrics());
        this.f1660c = new int[2];
        this.f1661d = new int[4];
        b1.e eVar = new b1.e(context);
        this.f1668k = eVar;
        ru.zdevs.zarchiver.ui.editor.b bVar = new ru.zdevs.zarchiver.ui.editor.b(this);
        this.f1662e = bVar;
        this.f1663f = new ru.zdevs.zarchiver.ui.editor.c(context, this, eVar);
        this.f1664g = new b1.b(this, bVar);
        this.f1665h = TextKeyListener.getInstance();
        this.f1666i = new ru.zdevs.zarchiver.ui.editor.f();
        this.f1667j = (InputMethodManager) context.getSystemService("input_method");
        Paint paint = new Paint();
        this.f1669l = paint;
        paint.setAntiAlias(true);
        this.f1672o = new ru.zdevs.zarchiver.ui.editor.d(this);
        this.f1673p = new Rect(-1, -1, -1, -1);
        this.f1674q = new c();
        this.f1676s = false;
        this.f1675r = false;
    }

    private ClipboardManager getClipboardManager() {
        return (ClipboardManager) getContext().getSystemService("clipboard");
    }

    private DisplayMetrics getDisplayMetricsOrSystem() {
        Resources resources;
        Context context = getContext();
        if (context == null) {
            resources = Resources.getSystem();
        } else {
            resources = context.getResources();
        }
        return resources.getDisplayMetrics();
    }

    private int getLineNumberWidth() {
        if (this.f1676s) {
            return (int) (this.f1669l.measureText(String.valueOf(this.f1662e.f1701b.size() + 1)) + (this.f1658a * 12));
        }
        return 0;
    }

    @Override // ru.zdevs.zarchiver.ui.editor.d.b
    public final int a() {
        return getLineNumberWidth();
    }

    public final boolean b() {
        if (this.f1662e.f1702c > 0 && i()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        ClipboardManager clipboardManager = getClipboardManager();
        if (getSelectionStart() >= 0 && getSelectionEnd() >= 0 && clipboardManager != null && clipboardManager.hasPrimaryClip()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View, ru.zdevs.zarchiver.ui.editor.d.b
    public final int computeHorizontalScrollOffset() {
        return this.f1663f.b();
    }

    @Override // android.view.View, ru.zdevs.zarchiver.ui.editor.d.b
    public final int computeHorizontalScrollRange() {
        return getWidth() + this.f1663f.f1742g;
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.f1663f.f1740e.computeScrollOffset()) {
            ru.zdevs.zarchiver.ui.editor.d dVar = this.f1672o;
            if (dVar.f1767m != 2) {
                dVar.a(1);
            }
            postInvalidate();
        }
    }

    @Override // android.view.View, ru.zdevs.zarchiver.ui.editor.d.b
    public final int computeVerticalScrollOffset() {
        return this.f1663f.c();
    }

    @Override // android.view.View, ru.zdevs.zarchiver.ui.editor.d.b
    public final int computeVerticalScrollRange() {
        return getHeight() + this.f1663f.f1743h;
    }

    public final void d(Menu menu) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{16843537, 16843538, 16843539, 16843646, 16843897});
        boolean z2 = false;
        if (b()) {
            menu.add(1, 16908320, 4, 17039363).setAlphabeticShortcut('x').setIcon(obtainStyledAttributes.getDrawable(0)).setShowAsActionFlags(2);
            menu.add(1, 16908321, 5, 17039361).setAlphabeticShortcut('c').setIcon(obtainStyledAttributes.getDrawable(1)).setShowAsActionFlags(2);
        }
        if (c()) {
            menu.add(1, 16908322, 6, 17039371).setAlphabeticShortcut('v').setIcon(obtainStyledAttributes.getDrawable(2)).setShowAsActionFlags(2);
        }
        MenuItem alphabeticShortcut = menu.add(1, 16908319, 7, 17039373).setAlphabeticShortcut('a');
        if (getSelectionStart() != 0 || getSelectionEnd() != this.f1662e.f1702c) {
            z2 = true;
        }
        alphabeticShortcut.setVisible(z2).setIcon(obtainStyledAttributes.getDrawable(3)).setShowAsActionFlags(2);
        menu.add(2, 16908341, 8, R.string.MENU_SHARE).setVisible(b()).setIcon(obtainStyledAttributes.getDrawable(4));
        obtainStyledAttributes.recycle();
    }

    public final void e(Canvas canvas) {
        int[] iArr = this.f1661d;
        int i2 = iArr[0];
        int i3 = this.f1659b;
        int i4 = iArr[1];
        b1.e eVar = this.f1668k;
        int b2 = i4 - eVar.b();
        int i5 = iArr[0] + i3;
        int i6 = iArr[1];
        Rect rect = this.f1673p;
        rect.set(i2 - (i3 / 2), b2, i5, i6);
        c cVar = this.f1674q;
        if (cVar.f1688c) {
            Paint paint = eVar.f213a;
            paint.setColor(eVar.a((byte) 10));
            eVar.f214b = (byte) 10;
            canvas.drawRect(rect.left, rect.top, rect.right, rect.bottom, paint);
        }
        b1.d dVar = this.f1680w;
        if (dVar != null && this.f1679v == 0) {
            dVar.b(rect.centerX(), rect.centerY());
        }
        if (cVar.f1686a && cVar.f1687b) {
            cVar.f1688c = true;
            cVar.f1686a = false;
            EditableView.this.postDelayed(cVar, 500L);
        }
    }

    public final void f(Canvas canvas, b.d dVar, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        int i11;
        int i12;
        if (i5 >= i6) {
            return;
        }
        b1.e eVar = this.f1668k;
        byte b2 = 0;
        if (i7 == -1 || i7 > i6 || i8 < i5) {
            i11 = -1;
            i12 = -1;
        } else {
            int[] iArr = this.f1661d;
            if (i7 >= i5) {
                i12 = i7 > i5 ? dVar.h(eVar, i5, i7 - i5) : 0;
                if ((i9 & 1) == 1) {
                    iArr[0] = i3 + i12;
                    if (eVar.f215c == 0) {
                        eVar.b();
                    }
                    iArr[1] = eVar.f216d + i4;
                }
                if (i8 == i7) {
                    e(canvas);
                }
            } else {
                i12 = 0;
            }
            if (i8 == i7) {
                i11 = -1;
            } else if (i6 >= i8) {
                i11 = i6 > i8 ? dVar.h(eVar, i5, i8 - i5) : i10;
                if ((i9 & 2) == 2) {
                    iArr[2] = i3 + i11;
                    if (eVar.f215c == 0) {
                        eVar.b();
                    }
                    iArr[3] = eVar.f216d + i4;
                }
            } else {
                i11 = i10;
            }
        }
        if (i11 != -1) {
            float f2 = i3 + i12;
            if (eVar.f215c == 0) {
                eVar.b();
            }
            float f3 = eVar.f215c + i4;
            float f4 = i11 + i3;
            if (eVar.f215c == 0) {
                eVar.b();
            }
            float f5 = eVar.f216d + i4;
            byte b3 = eVar.f214b;
            Paint paint = eVar.f213a;
            if (9 != b3) {
                paint.setColor(eVar.a((byte) 9));
                eVar.f214b = (byte) 9;
            }
            canvas.drawRect(f2, f3, f4, f5, paint);
        }
        c1.b bVar = this.f1662e.f1711l;
        char[] cArr = dVar.f1725c;
        if (cArr[i5] == '\t') {
            return;
        }
        int i13 = (i6 - i5) - ((i6 <= 0 || cArr[i6 + (-1)] != '\n') ? 0 : 1);
        byte[] bArr = dVar.f1731i;
        if (bArr != null && bVar != null && (b2 = bArr[i2]) == 0) {
            int[] iArr2 = dVar.f1730h;
            b2 = bVar.f(cArr, iArr2[i2] & 8388607, iArr2[i2 + 1] & 8388607);
            bArr[i2] = b2;
        }
        char[] cArr2 = dVar.f1725c;
        float f6 = i3;
        float f7 = i4;
        byte b4 = (byte) (b2 & 15);
        byte b5 = eVar.f214b;
        Paint paint2 = eVar.f213a;
        if (b4 != b5) {
            paint2.setColor(eVar.a(b4));
            eVar.f214b = b4;
        }
        canvas.drawText(cArr2, i5, i13, f6, f7, paint2);
    }

    public final int g(float f2, float f3) {
        int i2;
        int a2;
        ru.zdevs.zarchiver.ui.editor.b bVar = this.f1662e;
        int[] iArr = this.f1660c;
        int g2 = bVar.g((int) f3, iArr);
        int i3 = 0;
        int i4 = iArr[0];
        b.d d2 = bVar.d(g2);
        if (d2 == null) {
            b.d d3 = bVar.d(bVar.f1701b.size() - 1);
            if (d3 == null) {
                return 0;
            }
            return (d3.f1723a + d3.f1726d) - (d3.f1724b & 1);
        } else if (d2.f1726d < (d2.f1724b & 1) + 1) {
            return d2.f1723a;
        } else {
            int lineNumberWidth = getLineNumberWidth();
            if (this.f1676s) {
                float f4 = lineNumberWidth;
                if (f2 > f4) {
                    f2 -= f4;
                } else {
                    f2 = 0.0f;
                }
            }
            int i5 = d2.f1729g - 1;
            boolean z2 = this.f1675r;
            b1.e eVar = this.f1668k;
            if (z2) {
                int b2 = eVar.b();
                int width = getWidth() - lineNumberWidth;
                int i6 = 0;
                int i7 = 0;
                for (int i8 = 0; i8 < i5; i8++) {
                    int g3 = d2.g(eVar, i8);
                    if (i7 + g3 > width) {
                        if (i7 != 0) {
                            if (i4 < b2) {
                                a2 = d2.b(i8 - 1);
                                i3 = a2;
                                break;
                            }
                            i4 -= b2;
                            i7 = 0;
                        }
                        if (g3 > width) {
                            int c2 = d2.c(i8);
                            int b3 = d2.b(i8);
                            while (true) {
                                int a3 = d2.a(eVar, c2, b3, width);
                                if (a3 >= b3) {
                                    break;
                                } else if (i4 < b2) {
                                    i6 = d2.a(eVar, c2, a3, f2);
                                    break;
                                } else {
                                    i4 -= b2;
                                    c2 = a3;
                                }
                            }
                            int h2 = d2.h(eVar, c2, b3 - c2);
                            if (i4 < b2 && f2 < h2) {
                                a2 = d2.a(eVar, c2, b3, f2);
                                i3 = a2;
                                break;
                            }
                            i7 = h2;
                        }
                    }
                    if ((i4 < b2 && i7 <= f2 && f2 < i7 + g3) || i8 + 1 == i5) {
                        int[] iArr2 = d2.f1730h;
                        a2 = d2.a(eVar, iArr2[i8] & 8388607, iArr2[i8 + 1] & 8388607, f2 - i7);
                        i3 = a2;
                        break;
                    }
                    i7 += g3;
                }
                i3 = i6;
            } else {
                int i9 = 0;
                int i10 = 0;
                while (i9 < i5) {
                    int g4 = d2.g(eVar, i9);
                    float f5 = i10;
                    if ((f5 <= f2 && f2 < i10 + g4) || (i2 = i9 + 1) == i5) {
                        int[] iArr3 = d2.f1730h;
                        i3 = d2.a(eVar, iArr3[i9] & 8388607, iArr3[i9 + 1] & 8388607, f2 - f5);
                        break;
                    }
                    i10 += g4;
                    i9 = i2;
                }
            }
            return d2.f1723a + i3;
        }
    }

    @Override // b1.a
    public ru.zdevs.zarchiver.ui.editor.b getEditable() {
        return this.f1662e;
    }

    @Override // b1.a
    public b1.b getInputConnection() {
        return this.f1664g;
    }

    public KeyListener getKeyListener() {
        return this.f1665h;
    }

    @Override // b1.a
    public int getLineHeight() {
        return this.f1668k.b();
    }

    public String getSelectedText() {
        CharSequence subSequence;
        if (!i()) {
            return null;
        }
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        ru.zdevs.zarchiver.ui.editor.b bVar = this.f1662e;
        if (selectionStart > selectionEnd) {
            subSequence = bVar.subSequence(selectionEnd, selectionStart);
        } else {
            subSequence = bVar.subSequence(selectionStart, selectionEnd);
        }
        return String.valueOf(subSequence);
    }

    @Override // b1.a
    public int getSelectionEnd() {
        return Selection.getSelectionEnd(this.f1662e);
    }

    @Override // b1.a
    public int getSelectionStart() {
        return Selection.getSelectionStart(this.f1662e);
    }

    public int getSyntax() {
        c1.b bVar = this.f1662e.f1711l;
        if (bVar == null) {
            return 0;
        }
        return bVar.c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
        r2[0] = r6;
        r2[1] = r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int[] h(int r18, int[] r19) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ui.editor.EditableView.h(int, int[]):int[]");
    }

    public final boolean i() {
        int[] iArr = this.f1662e.f1706g;
        int i2 = iArr[0];
        int i3 = iArr[1];
        if (i3 == i2) {
            i3 = -1;
        }
        if (i2 < 0 || i3 <= 0 || i2 == i3) {
            return false;
        }
        return true;
    }

    public final void j(int i2) {
        ActionMode actionMode = this.f1670m;
        if (actionMode != null) {
            if (i2 == -3) {
                actionMode.invalidateContentRect();
            } else if (i2 == -2) {
                actionMode.onWindowFocusChanged(false);
            } else if (i2 == -1) {
                actionMode.onWindowFocusChanged(true);
                this.f1670m.invalidateContentRect();
            } else {
                actionMode.hide(i2);
            }
        }
    }

    public final void k() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.f1667j.invalidateInput(this);
        }
        this.f1663f.e();
        this.f1662e.r(false, this.f1675r, false);
        m(4);
    }

    public final void l(b.d dVar) {
        int i2;
        int i3 = dVar.f1729g - 1;
        b1.e eVar = this.f1668k;
        int b2 = eVar.b();
        if (this.f1675r) {
            i2 = getMeasuredWidth() - getLineNumberWidth();
            if (i2 <= 0) {
                dVar.f1728f = 0;
                dVar.f1727e = 0;
                return;
            }
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                int g2 = dVar.g(eVar, i6);
                if (i5 + g2 > i2) {
                    if (i5 != 0) {
                        i4 += b2;
                        i5 = 0;
                    }
                    if (g2 > i2) {
                        int c2 = dVar.c(i6);
                        int b3 = dVar.b(i6);
                        while (true) {
                            int a2 = dVar.a(eVar, c2, b3, i2);
                            if (a2 >= b3) {
                                break;
                            }
                            i4 += b2;
                            c2 = a2;
                        }
                        i5 = dVar.h(eVar, c2, b3 - c2);
                    }
                }
                i5 += g2;
            }
            b2 += i4;
        } else {
            i2 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                i2 += dVar.g(eVar, i7);
            }
        }
        dVar.f1728f = i2;
        dVar.f1727e = b2;
    }

    public final void m(int i2) {
        int i3;
        e eVar;
        boolean z2;
        boolean z3;
        int[] h2;
        int i4;
        if (this.f1675r) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        if (((i3 | 4) & i2) != 0) {
            ru.zdevs.zarchiver.ui.editor.b bVar = this.f1662e;
            int[] iArr = this.f1660c;
            synchronized (bVar) {
                Iterator it = bVar.f1701b.iterator();
                int i5 = 0;
                int i6 = 0;
                while (it.hasNext()) {
                    b.d dVar = (b.d) it.next();
                    i6 += dVar.f1727e;
                    int i7 = dVar.f1728f;
                    if (i7 > i5) {
                        i5 = i7;
                    }
                }
                iArr[0] = i5;
                iArr[1] = i6;
            }
            int[] iArr2 = this.f1660c;
            iArr2[0] = iArr2[0] - getWidth();
            int[] iArr3 = this.f1660c;
            iArr3[0] = iArr3[0] + getLineNumberWidth();
            int[] iArr4 = this.f1660c;
            if (iArr4[0] < 0) {
                iArr4[0] = 0;
            }
            iArr4[1] = iArr4[1] - getHeight();
            int[] iArr5 = this.f1660c;
            iArr5[1] = (this.f1668k.b() / 2) + iArr5[1];
            int[] iArr6 = this.f1660c;
            if (iArr6[1] < 0) {
                iArr6[1] = 0;
            }
            ru.zdevs.zarchiver.ui.editor.c cVar = this.f1663f;
            cVar.getClass();
            cVar.f1742g = iArr6[0];
            cVar.f1743h = iArr6[1];
            if (cVar.c() > cVar.f1743h) {
                cVar.f1740e.startScroll(cVar.b(), cVar.c(), 0, cVar.f1743h - cVar.c(), 0);
                cVar.f1736a.invalidate();
            }
        }
        if ((i2 & 64) != 0) {
            t();
            this.f1663f.g(3);
        }
        if ((i2 & 256) != 0) {
            int[] iArr7 = this.f1662e.f1706g;
            int i8 = iArr7[0];
            int i9 = iArr7[1];
            if (i9 == i8) {
                i9 = -1;
            }
            if (i9 != -1 && (i2 & 512) != 0) {
                h2 = h(i9, this.f1660c);
            } else {
                h2 = h(i8, this.f1660c);
            }
            if (h2 != null) {
                int b2 = this.f1668k.b() * 2;
                int lineNumberWidth = getLineNumberWidth();
                int b3 = this.f1663f.b();
                int width = getWidth();
                int c2 = this.f1663f.c();
                int height = getHeight();
                int i10 = h2[0];
                int i11 = i10 - b2;
                if (i11 < b3 + lineNumberWidth) {
                    i4 = i11 - lineNumberWidth;
                } else if (i10 + b2 > b3 + width) {
                    i4 = (i10 - width) + b2;
                } else {
                    i4 = b3;
                }
                int i12 = h2[1];
                int i13 = i12 - b2;
                if (i13 >= c2) {
                    if (i12 + b2 > c2 + height) {
                        i13 = (i12 - height) + b2;
                    } else {
                        i13 = c2;
                    }
                }
                if (c2 != i13 || b3 != i4) {
                    this.f1663f.f(i4, i13, false);
                }
            }
        }
        if ((i2 & 7) != 0) {
            if ((i2 & 1) != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.f1677t = z3;
            postInvalidate();
        }
        if ((i2 & 1) != 0) {
            int spanStart = this.f1662e.getSpanStart(Selection.SELECTION_START);
            int spanStart2 = this.f1662e.getSpanStart(Selection.SELECTION_END);
            this.f1667j.updateSelection(this, spanStart, spanStart2, BaseInputConnection.getComposingSpanStart(this.f1662e), BaseInputConnection.getComposingSpanEnd(this.f1662e));
            if (spanStart == spanStart2) {
                if (this.f1670m != null && this.f1671n == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    t();
                }
            }
        }
        if ((i2 & 16) != 0 && i()) {
            s(0);
        }
        if ((i2 & 2) != 0 && (eVar = this.f1678u) != null) {
            ZTextEditor zTextEditor = (ZTextEditor) eVar;
            if (!zTextEditor.f1346d) {
                zTextEditor.h(true);
            }
        }
    }

    public final boolean n(int i2) {
        int i3;
        ClipData primaryClip;
        ru.zdevs.zarchiver.ui.editor.b bVar = this.f1662e;
        int i4 = bVar.f1702c;
        boolean z2 = false;
        if (isFocused()) {
            int selectionStart = getSelectionStart();
            int selectionEnd = getSelectionEnd();
            i3 = Math.max(0, Math.min(selectionStart, selectionEnd));
            i4 = Math.max(0, Math.max(selectionStart, selectionEnd));
        } else {
            i3 = 0;
        }
        if (i2 != 16908341) {
            switch (i2) {
                case 16908319:
                    j(500);
                    Selection.setSelection(bVar, 0, bVar.f1702c);
                    return true;
                case 16908320:
                    ClipData newPlainText = ClipData.newPlainText(null, bVar.subSequence(i3, i4));
                    try {
                        ClipboardManager clipboardManager = getClipboardManager();
                        if (clipboardManager != null) {
                            clipboardManager.setPrimaryClip(newPlainText);
                            z2 = true;
                        }
                    } catch (Throwable unused) {
                    }
                    if (z2) {
                        bVar.delete(i3, i4);
                    }
                    t();
                    return true;
                case 16908321:
                    int selectionStart2 = getSelectionStart();
                    int selectionEnd2 = getSelectionEnd();
                    ClipData newPlainText2 = ClipData.newPlainText(null, bVar.subSequence(Math.max(0, Math.min(selectionStart2, selectionEnd2)), Math.max(0, Math.max(selectionStart2, selectionEnd2))));
                    try {
                        ClipboardManager clipboardManager2 = getClipboardManager();
                        if (clipboardManager2 != null) {
                            clipboardManager2.setPrimaryClip(newPlainText2);
                            z2 = true;
                        }
                    } catch (Throwable unused2) {
                    }
                    if (z2) {
                        t();
                    }
                    return true;
                case 16908322:
                    ClipboardManager clipboardManager3 = getClipboardManager();
                    if (clipboardManager3 != null && (primaryClip = clipboardManager3.getPrimaryClip()) != null) {
                        if (Build.VERSION.SDK_INT >= 31) {
                            performReceiveContent(new ContentInfo.Builder(primaryClip, 1).build());
                        } else {
                            o(primaryClip);
                        }
                    }
                    t();
                    return true;
                default:
                    return false;
            }
        }
        String selectedText = getSelectedText();
        if (selectedText != null && !selectedText.isEmpty()) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            if (selectedText.length() > 100000) {
                selectedText = selectedText.substring(0, 100000);
            }
            intent.putExtra("android.intent.extra.TEXT", selectedText);
            getContext().startActivity(Intent.createChooser(intent, null));
            Selection.setSelection(bVar, getSelectionEnd());
        }
        return true;
    }

    public final int o(ClipData clipData) {
        Context context = getContext();
        b1.b bVar = this.f1664g;
        bVar.beginBatchEdit();
        int i2 = 0;
        boolean z2 = true;
        for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
            try {
                CharSequence coerceToText = clipData.getItemAt(i3).coerceToText(context);
                if (coerceToText instanceof Spanned) {
                    coerceToText = coerceToText.toString();
                }
                if (coerceToText != null) {
                    ru.zdevs.zarchiver.ui.editor.b bVar2 = this.f1662e;
                    if (z2) {
                        int selectionStart = getSelectionStart();
                        int selectionEnd = getSelectionEnd();
                        int max = Math.max(0, Math.min(selectionStart, selectionEnd));
                        int max2 = Math.max(0, Math.max(selectionStart, selectionEnd));
                        Selection.setSelection(bVar2, max2);
                        bVar2.replace(max, max2, coerceToText);
                        i2 += coerceToText.length() - (max2 - max);
                        z2 = false;
                    } else {
                        bVar2.insert(getSelectionStart(), "\n");
                        bVar2.insert(getSelectionStart(), coerceToText);
                        i2 += coerceToText.length() + 1;
                    }
                }
            } catch (Throwable th) {
                String message = th.getMessage();
                if (!TextUtils.isEmpty(message)) {
                    ZApp.j(message);
                }
            }
        }
        bVar.endBatchEdit();
        return i2;
    }

    @Override // android.view.View
    public final void onCreateContextMenu(ContextMenu contextMenu) {
        d(contextMenu);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        Object obj = Selection.SELECTION_START;
        ru.zdevs.zarchiver.ui.editor.b bVar = this.f1662e;
        editorInfo.initialSelStart = bVar.getSpanStart(obj);
        editorInfo.initialSelEnd = bVar.getSpanStart(Selection.SELECTION_END);
        editorInfo.inputType = 131073;
        editorInfo.imeOptions |= 1073741825;
        return this.f1664g;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onDragEvent(android.view.DragEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getAction()
            r1 = 2
            r2 = 1
            if (r0 == r1) goto L60
            r1 = 3
            if (r0 == r1) goto L13
            r7 = 5
            if (r0 == r7) goto Lf
            return r2
        Lf:
            r6.requestFocus()
            return r2
        L13:
            float r0 = r7.getX()
            float r1 = r7.getY()
            int r0 = r6.g(r0, r1)
            java.lang.Object r1 = r7.getLocalState()
            boolean r3 = r1 instanceof ru.zdevs.zarchiver.ui.editor.EditableView.d
            if (r3 == 0) goto L36
            ru.zdevs.zarchiver.ui.editor.EditableView$d r1 = (ru.zdevs.zarchiver.ui.editor.EditableView.d) r1
            ru.zdevs.zarchiver.ui.editor.EditableView r3 = r1.f1690a
            if (r3 != r6) goto L36
            int r3 = r1.f1691b
            if (r0 < r3) goto L37
            int r3 = r1.f1692c
            if (r0 > r3) goto L37
            return r2
        L36:
            r1 = 0
        L37:
            ru.zdevs.zarchiver.ui.editor.b r3 = r6.f1662e
            int r4 = r3.f1702c
            if (r0 <= r4) goto L3e
            r0 = r4
        L3e:
            b1.b r4 = r6.f1664g
            r4.beginBatchEdit()
            r6.q(r0, r0)
            android.content.ClipData r7 = r7.getClipData()
            int r7 = r6.o(r7)
            if (r1 == 0) goto L5c
            int r5 = r1.f1692c
            if (r0 < r5) goto L55
            r7 = 0
        L55:
            int r0 = r1.f1691b
            int r0 = r0 + r7
            int r5 = r5 + r7
            r3.delete(r0, r5)
        L5c:
            r4.endBatchEdit()
            return r2
        L60:
            float r0 = r7.getX()
            float r7 = r7.getY()
            int r7 = r6.g(r0, r7)
            r6.q(r7, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ui.editor.EditableView.onDragEvent(android.view.DragEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x033d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016c  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r43) {
        /*
            Method dump skipped, instructions count: 1202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ui.editor.EditableView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z2, int i2, Rect rect) {
        c cVar = this.f1674q;
        if (z2) {
            cVar.run();
        } else {
            cVar.a();
        }
        if (z2) {
            cVar.run();
            MetaKeyKeyListener.resetMetaState(this.f1662e);
        } else {
            cVar.a();
        }
        super.onFocusChanged(z2, i2, rect);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01d6, code lost:
        if (r0 != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
        if (n(16908322) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004d, code lost:
        if (n(16908321) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0061, code lost:
        if (n(16908320) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x009d, code lost:
        if (n(16908320) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ab, code lost:
        if (r9.hasModifiers(1) == false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cc  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onKeyDown(int r8, android.view.KeyEvent r9) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ui.editor.EditableView.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public final boolean onKeyPreIme(int i2, KeyEvent keyEvent) {
        if (i2 == 4 && this.f1670m != null) {
            t();
            return true;
        }
        return super.onKeyPreIme(i2, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        if (isEnabled() && this.f1665h.onKeyUp(this, this.f1662e, i2, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i2, keyEvent);
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        return n(menuItem.getItemId());
    }

    @Override // android.view.View
    public final ContentInfo onReceiveContent(ContentInfo contentInfo) {
        Objects.toString(contentInfo);
        int source = contentInfo.getSource();
        if (source != 2 && source != 4) {
            o(contentInfo.getClip());
            return null;
        }
        return contentInfo;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof f) {
            f fVar = (f) parcelable;
            super.onRestoreInstanceState(fVar.getSuperState());
            b.a aVar = fVar.f1694b;
            if (aVar != null) {
                ru.zdevs.zarchiver.ui.editor.b bVar = this.f1662e;
                synchronized (bVar) {
                    bVar.f1701b.clear();
                    bVar.f1701b.addAll(aVar.f1713a);
                    bVar.f1702c = aVar.f1715c;
                    int[] iArr = bVar.f1706g;
                    int[] iArr2 = aVar.f1714b;
                    iArr[0] = iArr2[0];
                    iArr[1] = iArr2[1];
                    bVar.r(false, false, false);
                }
                this.f1663f.h(fVar.f1695c, fVar.f1696d, true);
                return;
            }
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z2;
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        ru.zdevs.zarchiver.ui.editor.b bVar = this.f1662e;
        int i2 = bVar.f1702c;
        if (i2 != 0) {
            if (i2 < 1047552) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                f fVar = new f(onSaveInstanceState);
                ru.zdevs.zarchiver.ui.editor.c cVar = this.f1663f;
                fVar.f1695c = cVar.b();
                fVar.f1696d = cVar.c();
                fVar.f1693a = bVar;
                return fVar;
            }
        }
        return onSaveInstanceState;
    }

    @Override // android.view.View
    public final void onScreenStateChanged(int i2) {
        super.onScreenStateChanged(i2);
        c cVar = this.f1674q;
        if (i2 != 0) {
            if (i2 == 1) {
                cVar.run();
                return;
            }
            return;
        }
        cVar.a();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        int i6;
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4 && this.f1675r) {
            this.f1662e.r(false, true, false);
        }
        if (i5 > i3 && this.f1673p.top > i3) {
            i6 = 260;
        } else {
            i6 = 4;
        }
        m(i6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
        if (r7 != 3) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            boolean r0 = r9.isEnabled()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            ru.zdevs.zarchiver.ui.editor.d r0 = r9.f1672o
            int r2 = r0.f1767m
            r3 = 1
            if (r2 != 0) goto L10
            goto L77
        L10:
            android.view.View r2 = r0.f1755a
            r4 = r2
            ru.zdevs.zarchiver.ui.editor.d$b r4 = (ru.zdevs.zarchiver.ui.editor.d.b) r4
            float r5 = r10.getX()
            float r6 = r10.getY()
            int r7 = r10.getAction()
            r8 = 2
            if (r7 == 0) goto L62
            if (r7 == r3) goto L5a
            if (r7 == r8) goto L2c
            r2 = 3
            if (r7 == r2) goto L5a
            goto L71
        L2c:
            int r5 = r0.f1767m
            if (r5 == r8) goto L31
            goto L77
        L31:
            float r5 = r0.f1768n
            float r5 = r5 - r6
            float r5 = java.lang.Math.abs(r5)
            int r7 = r0.f1756b
            float r7 = (float) r7
            int r5 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r5 <= 0) goto L71
            int r4 = r4.computeVerticalScrollRange()
            int r5 = r2.getHeight()
            int r4 = r4 - r5
            float r4 = (float) r4
            float r4 = r4 * r6
            int r5 = r2.getHeight()
            int r7 = r0.f1764j
            int r5 = r5 - r7
            float r5 = (float) r5
            float r4 = r4 / r5
            int r4 = (int) r4
            r2.setScrollY(r4)
            r0.f1768n = r6
            goto L71
        L5a:
            int r2 = r0.f1767m
            if (r2 != r8) goto L71
            r0.a(r3)
            goto L71
        L62:
            int r2 = (int) r5
            int r4 = (int) r6
            android.graphics.Rect r5 = r0.f1765k
            boolean r2 = r5.contains(r2, r4)
            if (r2 == 0) goto L71
            r0.f1768n = r6
            r0.a(r8)
        L71:
            int r0 = r0.f1767m
            if (r0 != r8) goto L77
            r0 = r3
            goto L78
        L77:
            r0 = r1
        L78:
            if (r0 == 0) goto L7b
            return r3
        L7b:
            ru.zdevs.zarchiver.ui.editor.c r0 = r9.f1663f
            ru.zdevs.zarchiver.ui.editor.c$a r2 = r0.f1737b
            if (r2 == 0) goto L88
            boolean r2 = r2.onTouchEvent(r10)
            if (r2 == 0) goto L88
            goto La2
        L88:
            boolean r2 = r0.f1744i
            if (r2 == 0) goto L9c
            int r2 = r10.getActionMasked()
            if (r2 != r3) goto L9c
            b1.a r2 = r0.f1736a
            ru.zdevs.zarchiver.ui.editor.EditableView r2 = (ru.zdevs.zarchiver.ui.editor.EditableView) r2
            r3 = -3
            r2.j(r3)
            r0.f1744i = r1
        L9c:
            android.view.GestureDetector r0 = r0.f1741f
            boolean r3 = r0.onTouchEvent(r10)
        La2:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.ui.editor.EditableView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z2) {
        c cVar = this.f1674q;
        if (z2) {
            cVar.run();
        } else {
            cVar.a();
        }
        super.onWindowFocusChanged(z2);
    }

    public final void p(int i2, boolean z2) {
        if (Build.VERSION.SDK_INT < 29) {
            return;
        }
        if (z2) {
            if (this.f1680w == null) {
                this.f1680w = new b1.d(this, getLineHeight());
            }
            this.f1679v = i2;
            return;
        }
        b1.d dVar = this.f1680w;
        if (dVar != null) {
            dVar.a();
            this.f1680w = null;
        }
    }

    @Override // android.view.View, b1.a
    public final void postInvalidate() {
        super.postInvalidate();
        awakenScrollBars();
    }

    public final void q(int i2, int i3) {
        int[] iArr = this.f1662e.f1706g;
        if (i2 != iArr[0] || i3 != iArr[1]) {
            this.f1664g.setSelection(i2, i3);
        }
    }

    public final void r(int i2, int i3, int i4) {
        ru.zdevs.zarchiver.ui.editor.b bVar = this.f1662e;
        int[] iArr = bVar.f1706g;
        int i5 = 0;
        if (i2 == iArr[0] && i3 == iArr[1]) {
            return;
        }
        b1.b bVar2 = this.f1664g;
        bVar2.beginBatchEdit();
        q(i2, i3);
        if (i4 == 1) {
            i5 = 512;
        }
        bVar.n(i5 | 256);
        bVar2.endBatchEdit();
    }

    public final void s(int i2) {
        CharSequence charSequence;
        if (this.f1670m != null) {
            t();
        }
        if (i2 == 2) {
            if (Build.VERSION.SDK_INT >= 24) {
                int selectionStart = getSelectionStart();
                int selectionEnd = getSelectionEnd();
                if (selectionStart != -1 && selectionEnd != -1 && selectionEnd != selectionStart) {
                    if (selectionStart <= selectionEnd) {
                        selectionEnd = selectionStart;
                        selectionStart = selectionEnd;
                    }
                    if (selectionStart - selectionEnd <= 1047552) {
                        ru.zdevs.zarchiver.ui.editor.b bVar = this.f1662e;
                        String valueOf = String.valueOf(bVar.subSequence(selectionEnd, selectionStart));
                        if (valueOf.length() > 20) {
                            charSequence = bVar.subSequence(selectionEnd, bVar.j(selectionEnd + 20)[1]);
                        } else {
                            charSequence = valueOf;
                        }
                        TextView textView = new TextView(getContext());
                        textView.setText(charSequence);
                        textView.setTextAppearance(16973890);
                        textView.setGravity(17);
                        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        textView.measure(makeMeasureSpec, makeMeasureSpec);
                        textView.layout(0, 0, textView.getMeasuredWidth(), textView.getMeasuredHeight());
                        textView.postInvalidate();
                        try {
                            startDragAndDrop(ClipData.newPlainText(null, valueOf), new View.DragShadowBuilder(textView), new d(this, selectionEnd, selectionStart), 256);
                            t();
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        this.f1671n = i2;
        if (Build.VERSION.SDK_INT >= 26 && i()) {
            new b1.f(getContext(), this).execute(new Void[0]);
        } else {
            this.f1670m = startActionMode(new b(i2, null), 1);
        }
    }

    @Override // b1.a
    public void setCursorBlink(boolean z2) {
        c cVar = this.f1674q;
        cVar.f1687b = z2;
        cVar.f1688c = true;
        if (z2 && cVar.f1686a && z2) {
            cVar.f1688c = true;
            cVar.f1686a = false;
            EditableView.this.postDelayed(cVar, 500L);
        }
    }

    public void setFont(int i2) {
        Typeface typeface;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        typeface = Typeface.SERIF;
                    } else {
                        typeface = Typeface.create("sans-serif-condensed", 0);
                    }
                } else {
                    typeface = Typeface.create("sans-serif-light", 0);
                }
            } else {
                typeface = Typeface.MONOSPACE;
            }
        } else {
            typeface = Typeface.SANS_SERIF;
        }
        b1.e eVar = this.f1668k;
        eVar.f213a.setTypeface(typeface);
        eVar.f215c = 0;
        eVar.f217e = 0;
        this.f1669l.setTypeface(typeface);
        this.f1662e.r(false, false, true);
        m(4);
    }

    public void setFontSize(float f2) {
        float applyDimension = TypedValue.applyDimension(2, f2, getDisplayMetricsOrSystem());
        b1.e eVar = this.f1668k;
        eVar.f213a.setTextSize(applyDimension);
        eVar.f215c = 0;
        eVar.f217e = 0;
        this.f1669l.setTextSize(applyDimension);
        this.f1662e.r(false, false, true);
        m(4);
    }

    public void setLineNumber(boolean z2) {
        if (z2 != this.f1676s) {
            this.f1676s = z2;
            ru.zdevs.zarchiver.ui.editor.b bVar = this.f1662e;
            if (bVar.f1702c != 0) {
                if (this.f1675r) {
                    bVar.r(false, true, false);
                }
                m(4);
            }
        }
    }

    public void setOnTextChangeChange(e eVar) {
        this.f1678u = eVar;
    }

    @Override // android.view.View
    public void setScrollY(int i2) {
        ru.zdevs.zarchiver.ui.editor.c cVar = this.f1663f;
        cVar.f(cVar.b(), i2, true);
        postInvalidate();
    }

    public void setSyntax(int i2) {
        if (this.f1662e.p(i2)) {
            postInvalidate();
        }
    }

    public void setWordWrap(boolean z2) {
        if (z2 != this.f1675r) {
            this.f1675r = z2;
            ru.zdevs.zarchiver.ui.editor.b bVar = this.f1662e;
            if (bVar.f1702c != 0) {
                bVar.r(false, true, false);
                m(4);
            }
        }
    }

    public final void t() {
        ActionMode actionMode = this.f1670m;
        if (actionMode != null) {
            actionMode.finish();
        }
    }
}
