package f0;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.system.Os;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ScrollView;
import android.widget.TextView;
import d0.b;
import f0.i;
import g0.e;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executors;
import p0.c;
import p0.e;
import p0.f;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.archiver.C2JBridge;
import ru.zdevs.zarchiver.archiver.NArc;
import v0.a;
import w0.a;
/* loaded from: classes.dex */
public final class o extends f0.i implements DialogInterface.OnCancelListener, DialogInterface.OnClickListener, CompoundButton.OnCheckedChangeListener, View.OnClickListener, a.c {

    /* renamed from: p  reason: collision with root package name */
    public static final int[] f688p = {R.id.trMedia1, R.id.trMedia2, R.id.trMedia3, R.id.trMedia4, R.id.trMedia5};

    /* renamed from: q  reason: collision with root package name */
    public static final int[] f689q = {R.id.tvTitlMedia1, R.id.tvTitlMedia2, R.id.tvTitlMedia3, R.id.tvTitlMedia4, R.id.tvTitlMedia5};

    /* renamed from: r  reason: collision with root package name */
    public static final int[] f690r = {R.id.tvMedia1, R.id.tvMedia2, R.id.tvMedia3, R.id.tvMedia4, R.id.tvMedia5};

    /* renamed from: g  reason: collision with root package name */
    public AlertDialog f691g;

    /* renamed from: h  reason: collision with root package name */
    public int f692h;

    /* renamed from: i  reason: collision with root package name */
    public ScrollView f693i;

    /* renamed from: j  reason: collision with root package name */
    public final v0.a f694j = new v0.a();

    /* renamed from: k  reason: collision with root package name */
    public final g0.h[] f695k;

    /* renamed from: l  reason: collision with root package name */
    public final String[] f696l;

    /* renamed from: m  reason: collision with root package name */
    public final boolean f697m;

    /* renamed from: n  reason: collision with root package name */
    public int f698n;

    /* renamed from: o  reason: collision with root package name */
    public int f699o;

    /* loaded from: classes.dex */
    public class a implements DialogInterface.OnShowListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            Resources resources;
            o oVar = o.this;
            AlertDialog alertDialog = oVar.f691g;
            if (alertDialog != null && (resources = alertDialog.getContext().getResources()) != null && resources.getConfiguration() != null) {
                oVar.t(resources.getConfiguration());
            }
            Button button = ((AlertDialog) dialogInterface).getButton(-3);
            if (button != null) {
                button.setOnClickListener(oVar);
            }
        }
    }

    /* loaded from: classes.dex */
    public class b implements View.OnLongClickListener {
        public b() {
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            String str;
            String[] strArr;
            o oVar = o.this;
            String[] strArr2 = oVar.f696l;
            if (strArr2.length > 1) {
                StringBuilder sb = new StringBuilder();
                for (String str2 : oVar.f696l) {
                    if (sb.length() != 0) {
                        sb.append('\n');
                    }
                    sb.append(str2);
                }
                str = sb.toString();
            } else {
                str = strArr2[0];
            }
            u0.a.a(oVar.f691g.getContext(), "ZA File", str);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static class c implements a.b {

        /* renamed from: a  reason: collision with root package name */
        public final int f702a;

        /* renamed from: b  reason: collision with root package name */
        public final int[] f703b;

        /* renamed from: c  reason: collision with root package name */
        public final String[] f704c;

        public c(int i2, String[] strArr, int[] iArr) {
            this.f702a = i2;
            this.f703b = iArr;
            this.f704c = strArr;
        }

        @Override // v0.a.b
        public final int a() {
            return this.f702a;
        }
    }

    /* loaded from: classes.dex */
    public static class d implements a.b {

        /* renamed from: a  reason: collision with root package name */
        public final g0.h f705a;

        /* renamed from: b  reason: collision with root package name */
        public final e.b f706b;

        public d(e.b bVar, g0.h hVar) {
            this.f706b = bVar;
            this.f705a = hVar;
        }

        @Override // v0.a.b
        public final int a() {
            return 0;
        }
    }

    /* loaded from: classes.dex */
    public static class e implements a.b {

        /* renamed from: a  reason: collision with root package name */
        public final int f707a;

        /* renamed from: b  reason: collision with root package name */
        public int f708b = 0;

        /* renamed from: c  reason: collision with root package name */
        public String f709c;

        public e(int i2) {
            this.f707a = i2;
        }

        @Override // v0.a.b
        public final int a() {
            return this.f707a;
        }
    }

    /* loaded from: classes.dex */
    public static class f extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final String f710e;

        public f(Dialog dialog, String str) {
            int i2;
            this.f710e = str;
            if ("7z".equals(b.d.s(str))) {
                i2 = 5;
            } else {
                i2 = 4;
            }
            o.r(dialog, i2);
        }

        @Override // v0.c
        public final void e() {
            d0.b.f407a = null;
            if (C2JBridge.f1460c) {
                C2JBridge.cSetStatus(5, 15);
            }
            super.e();
        }

        @Override // v0.c
        public final a.b f() {
            b.a aVar;
            long j2;
            String str;
            String str2 = this.f710e;
            try {
                aVar = d0.b.c(str2);
            } catch (b.C0008b unused) {
                aVar = null;
            }
            if (aVar == null) {
                return null;
            }
            String[] strArr = new String[5];
            strArr[0] = aVar.f408a;
            int i2 = aVar.f411d;
            if ((i2 & 3) != 0) {
                if ((i2 & 1) != 0) {
                    str = "+";
                } else {
                    str = "-";
                }
                strArr[1] = str;
            }
            if (aVar.f409b >= 0) {
                strArr[2] = "" + aVar.f409b;
            }
            long j3 = aVar.f410c;
            if (j3 >= 0) {
                strArr[3] = u0.h.b(j3, 2, null);
                try {
                    j2 = Os.lstat(str2).st_size;
                } catch (Exception unused2) {
                    j2 = -1;
                }
                if (j2 > 0 && aVar.f410c > j2) {
                    strArr[4] = ((int) ((j2 * 100) / aVar.f410c)) + "%";
                }
            }
            return new c(1, strArr, new int[]{R.string.FINFO_ARCHIVE_TYPE, R.string.FINFO_ARCHIVE_SOLID, R.string.FINFO_ARCHIVE_FILE_COUNT, R.string.FINFO_ARCHIVE_SIZE, R.string.FINFO_COMPRESSION_RATIO});
        }
    }

    /* loaded from: classes.dex */
    public static class g extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final g0.h f711e;

        /* renamed from: f  reason: collision with root package name */
        public final g0.h[] f712f;

        /* renamed from: g  reason: collision with root package name */
        public final String[] f713g;

        public g(g0.h[] hVarArr, String[] strArr) {
            if (hVarArr.length == 1) {
                this.f711e = hVarArr[0];
                this.f712f = null;
            } else {
                this.f711e = null;
                this.f712f = hVarArr;
            }
            this.f713g = strArr;
        }

        @Override // v0.c
        public final a.b f() {
            e.b bVar;
            String[] strArr = this.f713g;
            g0.h hVar = this.f711e;
            if (hVar != null) {
                bVar = g0.e.f(hVar, strArr, this);
            } else {
                g0.h[] hVarArr = this.f712f;
                if (hVarArr != null && strArr != null && hVarArr.length != 0 && hVarArr.length == strArr.length) {
                    for (g0.b bVar2 : g0.e.b()) {
                        e.b g2 = bVar2.g(hVarArr, strArr, this);
                        if (g2 != null) {
                            bVar = g2;
                            break;
                        } else if (isCancelled()) {
                            break;
                        }
                    }
                }
                bVar = null;
            }
            return new c(2, bVar != null ? new String[]{u0.h.b(bVar.f905c, 2, null), String.format(Locale.ENGLISH, "%d", Integer.valueOf(bVar.f906d))} : new String[]{"-", "-"}, new int[]{R.id.tvFileSize, R.id.tvFileCount});
        }
    }

    /* loaded from: classes.dex */
    public static class h extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public NArc f714e = null;

        /* renamed from: f  reason: collision with root package name */
        public final g0.h f715f;

        /* renamed from: g  reason: collision with root package name */
        public final int f716g;

        public h(Dialog dialog, g0.h hVar, int i2, String str) {
            int i3;
            this.f715f = hVar;
            this.f716g = i2;
            if ("epub".equals(str)) {
                i3 = 2;
            } else {
                i3 = 3;
            }
            o.r(dialog, i3);
        }

        @Override // v0.c
        public final void e() {
            NArc nArc = this.f714e;
            if (nArc != null) {
                nArc.a();
            }
            super.e();
        }

        @Override // v0.c
        public final a.b f() {
            InputStream inputStream;
            g0.h hVar = this.f715f;
            String[] strArr = new String[4];
            try {
                if (hVar.g()) {
                    NArc l2 = NArc.l(hVar.f923c);
                    this.f714e = l2;
                    if (l2 == null) {
                        if (l2 != null) {
                            l2.b(null);
                            this.f714e = null;
                        }
                        return null;
                    }
                    inputStream = this.f714e.h(b.d.i0(-1, hVar.f924d), hVar.f925e);
                } else if (hVar.m()) {
                    inputStream = g0.f.u(hVar).w();
                } else {
                    inputStream = new FileInputStream(hVar.f923c);
                }
            } catch (Exception unused) {
                inputStream = null;
            } catch (Throwable th) {
                th = th;
                inputStream = null;
            }
            try {
            } catch (Exception unused2) {
                NArc nArc = this.f714e;
                if (nArc != null) {
                    nArc.b(inputStream);
                    this.f714e = null;
                }
                return new c(1, strArr, new int[]{R.string.FINFO_BOOK_AUTOR, R.string.FINFO_BOOK_TITLE, R.string.FINFO_MEDIA_GENRE, R.string.FINFO_BOOK_PAGES});
            } catch (Throwable th2) {
                th = th2;
                NArc nArc2 = this.f714e;
                if (nArc2 != null) {
                    nArc2.b(inputStream);
                    this.f714e = null;
                }
                throw th;
            }
            if (inputStream == null) {
                Objects.toString(hVar);
                NArc nArc3 = this.f714e;
                if (nArc3 != null) {
                    nArc3.b(inputStream);
                    this.f714e = null;
                }
                return null;
            }
            if (this.f716g == R.string.FINFO_BOOK_INFO) {
                b.c cVar = new b.c(1);
                cVar.b(inputStream, b.d.s(hVar.e()), false);
                strArr[0] = cVar.a(0);
                strArr[1] = cVar.a(2);
                strArr[2] = cVar.a(3);
            } else {
                c.a a2 = p0.c.a(inputStream);
                if (a2 != null) {
                    strArr[0] = a2.f1178a;
                    strArr[1] = a2.f1179b;
                    strArr[3] = a2.f1180c;
                }
            }
            inputStream.close();
            NArc nArc4 = this.f714e;
            if (nArc4 != null) {
                nArc4.b(null);
                this.f714e = null;
            }
            return new c(1, strArr, new int[]{R.string.FINFO_BOOK_AUTOR, R.string.FINFO_BOOK_TITLE, R.string.FINFO_MEDIA_GENRE, R.string.FINFO_BOOK_PAGES});
        }
    }

    /* loaded from: classes.dex */
    public static class i extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final g0.h f717e;

        public i(g0.h hVar) {
            this.f717e = hVar;
        }

        @Override // v0.c
        public final a.b f() {
            String str;
            e.a d2 = g0.e.d(this.f717e);
            if (d2 != null && (str = d2.f902c) != null) {
                e eVar = new e(5);
                eVar.f709c = str;
                return eVar;
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static class j extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final String f718e;

        public j(String str) {
            this.f718e = str;
        }

        @Override // v0.c
        public final a.b f() {
            FileInputStream fileInputStream;
            MessageDigest messageDigest;
            byte[] bArr;
            File file = new File(this.f718e);
            String str = null;
            str = null;
            str = null;
            str = null;
            FileInputStream fileInputStream2 = null;
            if (file.exists()) {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        messageDigest = MessageDigest.getInstance("MD5");
                        bArr = new byte[4096];
                    } catch (Exception unused) {
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileInputStream;
                        m0.d.d(fileInputStream2);
                        throw th;
                    }
                } catch (Exception unused2) {
                    fileInputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                do {
                    int read = fileInputStream.read(bArr);
                    if (read > 0 && !isCancelled()) {
                        messageDigest.update(bArr, 0, read);
                    } else {
                        BigInteger bigInteger = new BigInteger(1, messageDigest.digest());
                        StringBuilder sb = new StringBuilder();
                        sb.append(bigInteger.toString(16));
                        while (sb.length() < 32) {
                            sb.insert(0, "0");
                        }
                        str = sb.toString();
                    }
                    m0.d.d(fileInputStream);
                } while (!Thread.interrupted());
                m0.d.d(fileInputStream);
            }
            int[] iArr = {R.id.tvFileMD5};
            String[] strArr = new String[1];
            if (str == null) {
                str = "";
            }
            strArr[0] = str;
            return new c(2, strArr, iArr);
        }
    }

    /* loaded from: classes.dex */
    public static class k extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final g0.h f719e;

        /* renamed from: f  reason: collision with root package name */
        public final boolean f720f;

        public k(g0.h hVar, boolean z2) {
            this.f720f = z2;
            this.f719e = hVar;
        }

        @Override // v0.c
        public final a.b f() {
            e.b bVar;
            boolean z2 = this.f720f;
            g0.h hVar = this.f719e;
            if (z2 && s0.b.i(hVar.f923c)) {
                n0.a c2 = n0.a.c(s0.b.f1892m);
                bVar = i0.c.l(c2, hVar.toFile());
                c2.close();
            } else {
                bVar = null;
            }
            if (bVar == null) {
                bVar = g0.e.e(hVar, this);
            }
            return new d(bVar, hVar);
        }
    }

    /* loaded from: classes.dex */
    public static class l extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final g0.h f721e;

        /* renamed from: f  reason: collision with root package name */
        public final long f722f;

        /* renamed from: g  reason: collision with root package name */
        public final int f723g;

        public l(Dialog dialog, g0.h hVar, long j2, int i2) {
            int i3;
            this.f721e = hVar;
            this.f722f = j2;
            this.f723g = i2;
            if (i2 == 14) {
                i3 = 3;
            } else if (i2 == 9) {
                i3 = 1;
            } else {
                i3 = 4;
            }
            o.r(dialog, i3);
        }

        @Override // v0.c
        public final a.b f() {
            e.a f2 = p0.e.f(this.f721e, this.f722f, this.f723g, 2, 0, null);
            if (f2 == null) {
                return null;
            }
            return new c(1, f2.f1185c, f2.f1184b);
        }
    }

    /* loaded from: classes.dex */
    public static class m extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final g0.h f724e;

        /* renamed from: f  reason: collision with root package name */
        public final boolean f725f;

        public m(g0.h hVar, boolean z2) {
            this.f724e = hVar;
            this.f725f = z2;
        }

        @Override // v0.c
        public final a.b f() {
            e eVar = new e(3);
            try {
                boolean z2 = this.f725f;
                g0.h hVar = this.f724e;
                if (z2) {
                    if (g0.f.u(hVar).b(".nomedia") != null) {
                        eVar.f708b = 1;
                    }
                } else if (g0.f.u(new g0.h(".nomedia", hVar)).c()) {
                    eVar.f708b = -1;
                }
            } catch (Exception unused) {
            }
            return eVar;
        }
    }

    /* loaded from: classes.dex */
    public static class n extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final g0.h f726e;

        public n(g0.h hVar) {
            this.f726e = hVar;
        }

        @Override // v0.c
        public final a.b f() {
            e eVar = new e(4);
            File file = this.f726e.toFile();
            if (file != null) {
                eVar.f708b = new File(file, ".nomedia").exists() ? 1 : 0;
            } else {
                eVar.f708b = 2;
            }
            return eVar;
        }
    }

    public o(ru.zdevs.zarchiver.d dVar, Context context, g0.h hVar, String str, boolean z2) {
        this.f673f = dVar;
        this.f695k = new g0.h[]{hVar};
        this.f696l = new String[]{str};
        this.f697m = z2;
        this.f699o = 0;
        this.f698n = 0;
        s(context);
        a();
    }

    public static void r(Dialog dialog, int i2) {
        if (dialog != null && s0.b.l(32)) {
            for (int i3 = 0; i3 < i2; i3++) {
                try {
                    dialog.findViewById(f688p[i3]).setVisibility(4);
                } catch (Exception unused) {
                    return;
                }
            }
        }
    }

    @Override // f0.i
    public final void d() {
        v0.a aVar = this.f694j;
        aVar.d(this);
        aVar.f(Integer.MAX_VALUE, 1, -1);
        AlertDialog alertDialog = this.f691g;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f691g = null;
        }
        this.f693i = null;
        f();
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x0444  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:269:? A[RETURN, SYNTHETIC] */
    @Override // v0.a.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(v0.a.b r23) {
        /*
            Method dump skipped, instructions count: 1289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.o.g(v0.a$b):void");
    }

    @Override // f0.i
    public final int k() {
        return 6;
    }

    @Override // f0.i
    public final void m(Context context, Configuration configuration) {
        int i2;
        if (this.f691g == null) {
            return;
        }
        if (configuration.orientation != 2 && (configuration.screenLayout & 15) < 3) {
            i2 = R.layout.dlg_info;
        } else {
            i2 = R.layout.dlg_info_land;
        }
        if (this.f692h == i2) {
            return;
        }
        this.f692h = i2;
        v0.a aVar = this.f694j;
        aVar.d(this);
        View inflate = LayoutInflater.from(context).inflate(this.f692h, (ViewGroup) null, false);
        f0.i.l(this.f693i, inflate);
        inflate.findViewById(R.id.trMD5).setVisibility(this.f693i.findViewById(R.id.trMD5).getVisibility());
        ((CheckBox) inflate.findViewById(R.id.cbNomedia)).setOnCheckedChangeListener(this);
        this.f693i.removeAllViews();
        this.f693i.addView(inflate);
        t(configuration);
        aVar.a(this, null);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        i.b bVar = this.f668a;
        if (bVar != null) {
            bVar.a(this);
        }
        v0.a aVar = this.f694j;
        aVar.d(this);
        aVar.f(Integer.MAX_VALUE, 1, -1);
        this.f691g = null;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
        g0.h hVar;
        g0.h hVar2;
        if (compoundButton.getId() == R.id.cbNomedia) {
            g0.h[] hVarArr = this.f695k;
            if (hVarArr.length == 1 && (hVar = hVarArr[0]) != null && hVar.j()) {
                String[] strArr = this.f696l;
                if (strArr.length != 0 && !u0.h.e(strArr[0])) {
                    hVar2 = new g0.h(strArr[0], hVarArr[0]);
                } else {
                    hVar2 = hVarArr[0];
                }
                new m(hVar2, z2).g(null, this.f694j);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f691g == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        TextView textView = (TextView) this.f691g.findViewById(R.id.tvFileName);
        if (textView != null) {
            sb.append(textView.getText().toString());
            sb.append('\n');
        }
        View findViewById = this.f691g.findViewById(R.id.trFileCount);
        TextView textView2 = (TextView) this.f691g.findViewById(R.id.tvFileCount);
        if (textView2 != null && findViewById != null && findViewById.getVisibility() == 0) {
            sb.append(this.f691g.getContext().getString(R.string.FINFO_ARCHIVE_FILE_COUNT));
            sb.append(' ');
            sb.append(textView2.getText().toString());
            sb.append('\n');
        }
        TextView textView3 = (TextView) this.f691g.findViewById(R.id.tvFileSize);
        if (textView3 != null) {
            sb.append(this.f691g.getContext().getString(R.string.FINFO_SIZE));
            sb.append(' ');
            sb.append(textView3.getText().toString());
            sb.append('\n');
        }
        TextView textView4 = (TextView) this.f691g.findViewById(R.id.tvFileMD5);
        if (textView4 != null && textView4.getVisibility() == 0) {
            sb.append(this.f691g.getContext().getString(R.string.FINFO_MD5));
            sb.append(' ');
            sb.append(textView4.getText().toString());
            sb.append('\n');
        }
        if (this.f698n != 0) {
            for (int i2 = 0; i2 < 5; i2++) {
                View findViewById2 = this.f691g.findViewById(f688p[i2]);
                if (findViewById2 != null && findViewById2.getVisibility() == 0) {
                    TextView textView5 = (TextView) this.f691g.findViewById(f689q[i2]);
                    if (textView5 != null) {
                        sb.append(textView5.getText().toString());
                        sb.append(' ');
                    }
                    TextView textView6 = (TextView) this.f691g.findViewById(f690r[i2]);
                    if (textView6 != null) {
                        sb.append(textView6.getText().toString());
                        sb.append('\n');
                    }
                }
            }
        }
        u0.a.a(this.f691g.getContext(), "ZA File", sb.toString());
    }

    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final void s(Context context) {
        int i2;
        ?? r1;
        boolean z2;
        String str;
        g0.h hVar;
        AlertDialog.Builder builder = new AlertDialog.Builder(context);
        builder.setTitle(R.string.FINFO_TTL_FILE_INFO);
        Configuration configuration = context.getResources().getConfiguration();
        if (configuration.orientation != 2 && (configuration.screenLayout & 15) < 3) {
            i2 = R.layout.dlg_info;
        } else {
            i2 = R.layout.dlg_info_land;
        }
        this.f692h = i2;
        boolean z3 = false;
        View inflate = LayoutInflater.from(context).inflate(this.f692h, (ViewGroup) null, false);
        ScrollView scrollView = new ScrollView(context);
        this.f693i = scrollView;
        scrollView.addView(inflate);
        builder.setView(this.f693i);
        builder.setPositiveButton(R.string.BTN_OK, this);
        builder.setNeutralButton(R.string.BTN_COPY, this);
        builder.setOnCancelListener(this);
        AlertDialog create = builder.create();
        this.f691g = create;
        create.setOnShowListener(new a());
        TextView textView = (TextView) inflate.findViewById(R.id.tvFileName);
        TextView textView2 = (TextView) inflate.findViewById(R.id.tvFileType);
        TextView textView3 = (TextView) inflate.findViewById(R.id.tvFileLastMod);
        TextView textView4 = (TextView) inflate.findViewById(R.id.tvFSPath);
        TextView textView5 = (TextView) inflate.findViewById(R.id.tvFSType);
        TextView textView6 = (TextView) inflate.findViewById(R.id.tvFileMD5);
        View findViewById = inflate.findViewById(R.id.trMD5);
        String[] strArr = this.f696l;
        int length = strArr.length;
        boolean z4 = true;
        v0.a aVar = this.f694j;
        g0.h[] hVarArr = this.f695k;
        if (length == 1) {
            if (u0.h.e(strArr[0])) {
                hVar = hVarArr[0];
            } else {
                hVar = new g0.h(strArr[0], hVarArr[0]);
            }
            textView4.setText("-");
            textView5.setText("-");
            if (hVar.j()) {
                String r2 = hVarArr[0].r();
                if (w0.f.b(hVarArr[0]) != 2) {
                    z4 = false;
                }
                a.C0039a b2 = w0.a.b(r2, false);
                if (b2 != null) {
                    textView4.setText(b2.f2045b);
                    textView5.setText(b2.f2046c);
                }
                if (this.f697m && !z4 && r2.startsWith("/storage")) {
                    CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.cbNomedia);
                    checkBox.setEnabled(false);
                    checkBox.setVisibility(0);
                    checkBox.setOnCheckedChangeListener(this);
                    new n(hVar).g(null, aVar);
                }
                z3 = z4;
            } else {
                if (hVar.g()) {
                    textView4.setText(hVar.f923c);
                } else {
                    textView4.setText("-");
                }
                new i(hVar).g(null, aVar);
                textView5.setText("-");
            }
            if (!hVar.j() || hVar.l()) {
                textView6.setVisibility(8);
                findViewById.setVisibility(8);
            }
            textView.setText(hVar.e());
            new k(hVar, z3).g(null, aVar);
        } else {
            textView.setText(context.getResources().getQuantityString(R.plurals.FINFO_FILE_COUNT, strArr.length, Integer.valueOf(strArr.length)));
            textView2.setText(context.getString(R.string.FINFO_TYPE_FILE_GROUP));
            textView3.setText("-");
            textView4.setText("-");
            textView5.setText("-");
            int i3 = 1;
            while (true) {
                if (i3 < hVarArr.length) {
                    r1 = 0;
                    if (!hVarArr[0].equals(hVarArr[i3])) {
                        z2 = false;
                        break;
                    }
                    i3++;
                } else {
                    r1 = 0;
                    z2 = true;
                    break;
                }
            }
            if (z2) {
                if (hVarArr[r1].j()) {
                    a.C0039a b3 = w0.a.b(hVarArr[r1].r(), r1);
                    if (b3 != null) {
                        textView4.setText(b3.f2045b);
                        textView5.setText(b3.f2046c);
                    }
                } else {
                    if (hVarArr[r1].g()) {
                        textView4.setText(hVarArr[r1].f923c);
                    } else {
                        textView4.setText("-");
                    }
                    e.a d2 = g0.e.d(hVarArr[r1]);
                    if (d2 != null && (str = d2.f902c) != null) {
                        textView5.setText(str);
                    } else {
                        textView5.setText("-");
                    }
                }
            }
            textView6.setVisibility(8);
            findViewById.setVisibility(8);
            inflate.findViewById(R.id.trFileCount).setVisibility(0);
            new g(hVarArr, strArr).g(null, aVar);
        }
        textView.setOnLongClickListener(new b());
    }

    public final void t(Configuration configuration) {
        AlertDialog alertDialog;
        int i2;
        if ((configuration.screenLayout & 15) < 3 && (alertDialog = this.f691g) != null && alertDialog.getWindow() != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(this.f691g.getWindow().getAttributes());
            if (configuration.orientation == 1) {
                i2 = -1;
            } else {
                i2 = -2;
            }
            layoutParams.width = i2;
            this.f691g.getWindow().setAttributes(layoutParams);
        }
    }

    public final void u() {
        AlertDialog alertDialog = this.f691g;
        if (alertDialog != null && f0.i.q(alertDialog)) {
            this.f694j.a(this, null);
        }
    }

    public o(ru.zdevs.zarchiver.d dVar, Context context, g0.h hVar, String[] strArr, boolean z2) {
        this.f673f = dVar;
        this.f695k = new g0.h[]{hVar};
        this.f696l = strArr;
        this.f697m = z2;
        this.f699o = 0;
        this.f698n = 0;
        s(context);
        a();
    }

    public o(ru.zdevs.zarchiver.d dVar, Context context, g0.h[] hVarArr, String[] strArr, boolean z2) {
        this.f673f = dVar;
        this.f695k = hVarArr;
        this.f696l = strArr;
        this.f697m = z2;
        this.f699o = 0;
        this.f698n = 0;
        s(context);
        a();
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i2) {
        i.b bVar;
        i.c cVar;
        g0.h hVar;
        if (this.f699o != 0) {
            String[] strArr = this.f696l;
            int length = strArr.length;
            g0.h[] hVarArr = this.f695k;
            if (length != 0 && !u0.h.e(strArr[0])) {
                hVar = new g0.h(strArr[0], hVarArr[0]);
            } else {
                hVar = hVarArr[0];
            }
            if (hVar != null) {
                boolean z2 = this.f699o == 1;
                if (p0.f.b(hVar)) {
                    try {
                        String str = hVar.f923c;
                        int i3 = Build.VERSION.SDK_INT;
                        if (i3 < 29) {
                            str = u0.c.a(str);
                        }
                        if (z2) {
                            Executors.newSingleThreadExecutor().execute(new f.b(str));
                        } else {
                            File file = new File(str);
                            if (i3 < 29) {
                                new f.a(file);
                            } else {
                                Executors.newSingleThreadExecutor().execute(new f.d(file));
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (i2 == -1 && (cVar = this.f669b) != null) {
            cVar.b(this);
        }
        if (i2 == -2 && (bVar = this.f668a) != null) {
            bVar.a(this);
        }
        d();
    }
}
