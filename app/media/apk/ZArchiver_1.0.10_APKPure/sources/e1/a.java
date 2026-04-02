package e1;

import android.content.Context;
import android.view.View;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ui.ctrl.MenuToggleButton;
/* loaded from: classes.dex */
public final class a extends e1.b {

    /* renamed from: j  reason: collision with root package name */
    public static final int[] f556j = {R.id.viewListDetail, R.id.viewList, R.id.viewGrid};

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f557k = {R.layout.item_file_detail, R.layout.item_file_compact, R.layout.item_file_grid};

    /* renamed from: l  reason: collision with root package name */
    public static final int[] f558l = {R.id.sortByName, R.id.sortByType, R.id.sortBySize, R.id.sortByDate};

    /* renamed from: m  reason: collision with root package name */
    public static final int[] f559m = {0, 16, 32, 48};

    /* renamed from: b  reason: collision with root package name */
    public int f560b;

    /* renamed from: c  reason: collision with root package name */
    public int f561c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f562d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f563e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f564f;

    /* renamed from: g  reason: collision with root package name */
    public e f565g;

    /* renamed from: h  reason: collision with root package name */
    public final c f566h;

    /* renamed from: i  reason: collision with root package name */
    public final d f567i;

    /* renamed from: e1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class View$OnClickListenerC0012a implements View.OnClickListener {
        public View$OnClickListenerC0012a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            boolean isChecked = ((MenuToggleButton) view).isChecked();
            a aVar = a.this;
            aVar.f562d = isChecked;
            aVar.f564f = true;
        }
    }

    /* loaded from: classes.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            boolean isChecked = ((MenuToggleButton) view).isChecked();
            a aVar = a.this;
            aVar.f563e = isChecked;
            aVar.f564f = true;
        }
    }

    /* loaded from: classes.dex */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a aVar = a.this;
            View contentView = aVar.f572a.getContentView();
            for (int i2 = 0; i2 < 3; i2++) {
                int i3 = a.f556j[i2];
                if (i3 == view.getId()) {
                    ((MenuToggleButton) view).setChecked(true);
                    aVar.f560b = a.f557k[i2];
                } else {
                    ((MenuToggleButton) contentView.findViewById(i3)).setChecked(false);
                }
            }
            aVar.f564f = true;
        }
    }

    /* loaded from: classes.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a aVar = a.this;
            View contentView = aVar.f572a.getContentView();
            for (int i2 = 0; i2 < 4; i2++) {
                int i3 = a.f558l[i2];
                if (i3 == view.getId()) {
                    ((MenuToggleButton) view).setChecked(true);
                    aVar.f561c = a.f559m[i2];
                } else {
                    ((MenuToggleButton) contentView.findViewById(i3)).setChecked(false);
                }
            }
            aVar.f564f = true;
        }
    }

    /* loaded from: classes.dex */
    public interface e {
        void a(int i2, int i3, boolean z2);
    }

    public a(Context context, int i2, boolean z2, int i3) {
        this(context, i2, z2, i3, 0);
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        e eVar;
        int i2;
        if (this.f564f && (eVar = this.f565g) != null) {
            int i3 = this.f560b;
            boolean z2 = this.f563e;
            int i4 = this.f561c;
            if (this.f562d) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            eVar.a(i3, i4 | i2, z2);
        }
    }

    public a(Context context, int i2, boolean z2, int i3, int i4) {
        super(context);
        this.f564f = false;
        this.f566h = new c();
        this.f567i = new d();
        this.f560b = i2;
        this.f563e = z2;
        this.f561c = i3 & 240;
        this.f562d = b.d.K(i3, 8);
        View contentView = this.f572a.getContentView();
        for (int i5 = 0; i5 < 3; i5++) {
            View findViewById = contentView.findViewById(f556j[i5]);
            findViewById.setOnClickListener(this.f566h);
            if (f557k[i5] == this.f560b) {
                ((MenuToggleButton) findViewById).setChecked(true);
            }
        }
        if (b.d.K(i4, 1)) {
            contentView.findViewById(R.id.viewGrid).setVisibility(4);
            contentView.findViewById(R.id.showGridLabel).setVisibility(4);
        }
        for (int i6 = 0; i6 < 4; i6++) {
            View findViewById2 = contentView.findViewById(f558l[i6]);
            findViewById2.setOnClickListener(this.f567i);
            if (f559m[i6] == this.f561c) {
                ((MenuToggleButton) findViewById2).setChecked(true);
            }
        }
        View findViewById3 = contentView.findViewById(R.id.sortDesc);
        if (this.f562d) {
            ((MenuToggleButton) findViewById3).setChecked(true);
        }
        findViewById3.setOnClickListener(new View$OnClickListenerC0012a());
        View findViewById4 = contentView.findViewById(R.id.showHidden);
        if (this.f563e) {
            ((MenuToggleButton) findViewById4).setChecked(true);
        }
        findViewById4.setOnClickListener(new b());
    }
}
