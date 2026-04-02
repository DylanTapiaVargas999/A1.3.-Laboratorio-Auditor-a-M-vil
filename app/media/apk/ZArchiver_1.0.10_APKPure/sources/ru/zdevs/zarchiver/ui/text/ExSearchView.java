package ru.zdevs.zarchiver.ui.text;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.SearchView;
import android.widget.TextView;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ui.layout.a;
import u0.h;
/* loaded from: classes.dex */
public class ExSearchView extends SearchView implements View.OnFocusChangeListener, SearchView.OnQueryTextListener, SearchView.OnCloseListener {

    /* renamed from: i  reason: collision with root package name */
    public static final a.C0037a[] f1827i = {new a.C0037a("[SF]", R.drawable.ic_subfolder, R.drawable.ic_subfolder_off, 0, -769226), new a.C0037a("[APK]", R.drawable.ic_app, 0, R.string.SC_APK, -31433), new a.C0037a("[ARC]", R.drawable.ic_archive, 0, R.string.SC_ARCHIVE, -684283), new a.C0037a("[MP3]", R.drawable.ic_music, 0, R.string.SC_AUDIO, -2817799), new a.C0037a("[DOC]", R.drawable.ic_document_file, 0, R.string.SC_DOCUMENT, -14059009), new a.C0037a("[IMG]", R.drawable.ic_picture, 0, R.string.SC_IMAGE, -13130933), new a.C0037a("[VID]", R.drawable.ic_video, 0, R.string.SC_VIDEO, -10149889)};

    /* renamed from: a  reason: collision with root package name */
    public EditText f1828a;

    /* renamed from: b  reason: collision with root package name */
    public SearchView.OnCloseListener f1829b;

    /* renamed from: c  reason: collision with root package name */
    public c f1830c;

    /* renamed from: d  reason: collision with root package name */
    public String[] f1831d;

    /* renamed from: e  reason: collision with root package name */
    public String f1832e;

    /* renamed from: f  reason: collision with root package name */
    public PopupWindow f1833f;

    /* renamed from: g  reason: collision with root package name */
    public ru.zdevs.zarchiver.ui.layout.a f1834g;

    /* renamed from: h  reason: collision with root package name */
    public final b f1835h;

    /* loaded from: classes.dex */
    public class a implements TextView.OnEditorActionListener {
        public a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
            ExSearchView exSearchView = ExSearchView.this;
            if (ExSearchView.a(exSearchView)) {
                exSearchView.clearFocus();
                return true;
            }
            return true;
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z2;
            int i2;
            ExSearchView exSearchView = ExSearchView.this;
            EditText editText = exSearchView.f1828a;
            if (editText != null) {
                if (exSearchView.f1831d == null) {
                    editText.setText(exSearchView.f1832e);
                    return;
                }
                a.C0037a[] c0037aArr = ExSearchView.f1827i;
                String str = null;
                int i3 = 0;
                for (int i4 = 0; i4 < 7; i4++) {
                    a.C0037a c0037a = c0037aArr[i4];
                    String[] strArr = exSearchView.f1831d;
                    String str2 = c0037a.f1777a;
                    if (strArr != null) {
                        for (String str3 : strArr) {
                            if (h.f(str3, str2)) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    z2 = false;
                    if (z2 && (i2 = c0037a.f1780d) != 0) {
                        i3++;
                        if (i3 > 1) {
                            str = "... " + i3;
                        } else {
                            str = exSearchView.getResources().getString(i2);
                        }
                    }
                }
                if (str == null) {
                    exSearchView.f1828a.setText(exSearchView.f1832e);
                    return;
                }
                f1.a aVar = new f1.a(y0.c.c(exSearchView.getContext(), R.attr.colorPrimaryDark));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) str).append(' ').append((CharSequence) exSearchView.f1832e).setSpan(aVar, 0, str.length(), 33);
                exSearchView.f1828a.setText(spannableStringBuilder);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        void a(String str, String[] strArr);
    }

    public ExSearchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a aVar = new a();
        this.f1835h = new b();
        EditText c2 = c(this);
        this.f1828a = c2;
        if (c2 != null) {
            c2.setOnFocusChangeListener(this);
            this.f1828a.setOnEditorActionListener(aVar);
            this.f1828a.setImeOptions(268435456);
        }
        if (u0.b.f() && !y0.c.b(getContext(), R.attr.isLightTheme)) {
            EditText editText = this.f1828a;
            if (editText != null) {
                editText.setTextColor(-1);
            }
            ImageView d2 = d(this);
            if (d2 != null) {
                d2.setColorFilter(-1, PorterDuff.Mode.SRC_IN);
            }
        }
        setOnQueryTextListener(this);
    }

    public static boolean a(ExSearchView exSearchView) {
        String charSequence;
        Editable text = exSearchView.f1828a.getText();
        String[] chips = exSearchView.getChips();
        if ((text == null || TextUtils.getTrimmedLength(text) <= 0) && (chips == null || (chips.length <= 1 && (chips.length != 1 || "[SF]".equals(chips[0]))))) {
            return false;
        }
        c cVar = exSearchView.f1830c;
        if (cVar == null) {
            return true;
        }
        if (text == null) {
            charSequence = "";
        } else {
            charSequence = text.toString();
        }
        cVar.a(charSequence, chips);
        return true;
    }

    public static EditText c(LinearLayout linearLayout) {
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof EditText) {
                return (EditText) childAt;
            }
            if (childAt instanceof LinearLayout) {
                return c((LinearLayout) childAt);
            }
        }
        return null;
    }

    public static ImageView d(LinearLayout linearLayout) {
        int childCount = linearLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = linearLayout.getChildAt(i2);
            if (childAt instanceof ImageView) {
                return (ImageView) childAt;
            }
            if (childAt instanceof LinearLayout) {
                return d((LinearLayout) childAt);
            }
        }
        return null;
    }

    private synchronized String[] getChips() {
        ru.zdevs.zarchiver.ui.layout.a aVar = this.f1834g;
        if (aVar != null) {
            this.f1831d = aVar.getChips();
        }
        return this.f1831d;
    }

    public final void b() {
        super.setOnCloseListener(null);
        synchronized (this) {
            PopupWindow popupWindow = this.f1833f;
            if (popupWindow != null) {
                popupWindow.dismiss();
                this.f1833f = null;
                this.f1834g = null;
            }
        }
        this.f1831d = null;
        EditText editText = this.f1828a;
        if (editText != null) {
            this.f1832e = "";
            editText.setText("");
            setIconified(true);
        } else {
            for (int i2 = 0; !isIconified() && i2 < 5; i2++) {
                setIconified(true);
            }
        }
        super.setOnCloseListener(this);
    }

    public final void e(String str, String[] strArr) {
        if (this.f1828a == null) {
            this.f1828a = c(this);
        }
        EditText editText = this.f1828a;
        if (editText != null) {
            editText.setVisibility(4);
            this.f1828a.setEnabled(false);
            this.f1828a.setOnFocusChangeListener(null);
        }
        this.f1831d = strArr;
        this.f1832e = str;
        setIconified(false);
        clearFocus();
        if (this.f1828a != null) {
            this.f1835h.run();
            this.f1828a.setVisibility(0);
            this.f1828a.setEnabled(true);
            this.f1828a.setOnFocusChangeListener(this);
            return;
        }
        setQuery(str, false);
    }

    @Override // android.widget.SearchView.OnCloseListener
    public final boolean onClose() {
        synchronized (this) {
            PopupWindow popupWindow = this.f1833f;
            if (popupWindow != null) {
                popupWindow.dismiss();
                this.f1833f = null;
                this.f1834g = null;
            }
        }
        this.f1831d = null;
        SearchView.OnCloseListener onCloseListener = this.f1829b;
        if (onCloseListener != null) {
            return onCloseListener.onClose();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.widget.FrameLayout, android.view.View, android.view.ViewGroup] */
    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z2) {
        String charSequence;
        int c2;
        Drawable drawable;
        Handler handler = getHandler();
        synchronized (this) {
            if (z2) {
                if (handler != null) {
                    handler.removeCallbacks(this.f1835h);
                }
                if (this.f1833f == null) {
                    ru.zdevs.zarchiver.ui.layout.a aVar = new ru.zdevs.zarchiver.ui.layout.a(getContext());
                    this.f1834g = aVar;
                    aVar.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                    this.f1834g.a(f1827i, this.f1831d);
                    HorizontalScrollView horizontalScrollView = new HorizontalScrollView(getContext());
                    horizontalScrollView.setHorizontalScrollBarEnabled(false);
                    horizontalScrollView.addView(this.f1834g);
                    if (!s0.b.k(1536)) {
                        Context context = getContext();
                        try {
                            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(new int[]{16843470});
                            int resourceId = obtainStyledAttributes.getResourceId(0, 0);
                            obtainStyledAttributes.recycle();
                            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, new int[]{16842964});
                            drawable = obtainStyledAttributes2.getDrawable(0);
                            obtainStyledAttributes2.recycle();
                        } catch (Exception unused) {
                            drawable = null;
                        }
                        horizontalScrollView.setBackground(drawable);
                        ?? frameLayout = new FrameLayout(getContext());
                        frameLayout.addView(horizontalScrollView);
                        frameLayout.setMinimumHeight(((int) getResources().getDimension(R.dimen.chips_item_height)) + 50);
                        horizontalScrollView.setElevation(25.0f);
                        horizontalScrollView = frameLayout;
                    } else {
                        if (s0.b.k(768)) {
                            c2 = getContext().getResources().getColor(R.color.background_holo_dark);
                        } else {
                            c2 = y0.c.c(getContext(), 16842801);
                        }
                        horizontalScrollView.setBackgroundDrawable(new ColorDrawable(c2));
                    }
                    PopupWindow popupWindow = new PopupWindow(horizontalScrollView, -1, -2);
                    this.f1833f = popupWindow;
                    popupWindow.setBackgroundDrawable(null);
                    this.f1833f.setWindowLayoutType(1002);
                    try {
                        this.f1833f.showAsDropDown(this, 0, 0);
                    } catch (WindowManager.BadTokenException unused2) {
                    }
                }
                if (!h.e(this.f1828a.getText().toString())) {
                    this.f1828a.setText(this.f1832e);
                }
            } else {
                if (this.f1833f != null) {
                    this.f1831d = this.f1834g.getChips();
                    this.f1833f.dismiss();
                    this.f1833f = null;
                    this.f1834g = null;
                }
                CharSequence query = getQuery();
                if (query == null) {
                    charSequence = "";
                } else {
                    charSequence = query.toString();
                }
                this.f1832e = charSequence;
                if (handler != null) {
                    handler.postDelayed(this.f1835h, 20L);
                }
            }
        }
    }

    @Override // android.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextChange(String str) {
        return false;
    }

    @Override // android.widget.SearchView.OnQueryTextListener
    public final boolean onQueryTextSubmit(String str) {
        c cVar = this.f1830c;
        if (cVar == null) {
            return false;
        }
        cVar.a(str, getChips());
        return true;
    }

    @Override // android.widget.SearchView
    public void setOnCloseListener(SearchView.OnCloseListener onCloseListener) {
        this.f1829b = onCloseListener;
        super.setOnCloseListener(onCloseListener);
    }

    public void setOnQueryListener(c cVar) {
        this.f1830c = cVar;
    }
}
