package ru.zdevs.zarchiver.ui.preference;

import android.app.AlertDialog;
import android.app.LocaleManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.LocaleList;
import android.preference.DialogPreference;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import java.util.Locale;
/* loaded from: classes.dex */
public class LanguagePreference extends DialogPreference {

    /* renamed from: a  reason: collision with root package name */
    public final LocaleManager f1803a;

    /* renamed from: b  reason: collision with root package name */
    public final LocaleList f1804b;

    /* renamed from: c  reason: collision with root package name */
    public Locale f1805c;

    /* loaded from: classes.dex */
    public class a implements DialogInterface.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ b f1806a;

        public a(b bVar) {
            this.f1806a = bVar;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i2) {
            Locale a2 = this.f1806a.a(i2);
            LanguagePreference languagePreference = LanguagePreference.this;
            languagePreference.f1805c = a2;
            languagePreference.onClick(dialogInterface, -1);
            dialogInterface.dismiss();
        }
    }

    /* loaded from: classes.dex */
    public static class b extends BaseAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final LayoutInflater f1808a;

        /* renamed from: b  reason: collision with root package name */
        public final LocaleList f1809b;

        /* loaded from: classes.dex */
        public class a {

            /* renamed from: a  reason: collision with root package name */
            public CheckedTextView f1810a;
        }

        public b(Context context, LocaleList localeList) {
            this.f1808a = (LayoutInflater) context.getSystemService("layout_inflater");
            this.f1809b = localeList;
        }

        public final Locale a(int i2) {
            if (i2 == 0) {
                return null;
            }
            return this.f1809b.get(i2 - 1);
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            return this.f1809b.size() + 1;
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i2) {
            if (i2 == 0) {
                return null;
            }
            return this.f1809b.get(i2 - 1);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i2) {
            return i2;
        }

        @Override // android.widget.Adapter
        public final View getView(int i2, View view, ViewGroup viewGroup) {
            a aVar;
            if (view == null) {
                view = this.f1808a.inflate(17367055, viewGroup, false);
                aVar = new a();
                aVar.f1810a = (CheckedTextView) view.findViewById(16908308);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            aVar.f1810a.setText(LanguagePreference.a(a(i2)));
            return view;
        }
    }

    public LanguagePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Locale locale;
        LocaleManager localeManager = (LocaleManager) context.getSystemService("locale");
        this.f1803a = localeManager;
        this.f1804b = LocaleList.forLanguageTags("ar,az,bg,zh_CN,zh_TW,hr,cs,da,en,fr,ka_GE,de,el,hi,hu,in,it,ja,ky,ko,lt,fa,pl,pt_BR,ru,sr,sk,es,th_TH,tr,ug,uk,uz,vi".replace("_", "-"));
        LocaleList applicationLocales = localeManager.getApplicationLocales();
        if (applicationLocales.isEmpty()) {
            locale = null;
        } else {
            locale = applicationLocales.get(0);
        }
        this.f1805c = locale;
    }

    public static String a(Locale locale) {
        if (locale == null) {
            return "Default";
        }
        return locale.getDisplayName(new Locale("en"));
    }

    @Override // android.preference.Preference
    public final void onBindView(View view) {
        setSummary(a(this.f1805c));
        super.onBindView(view);
    }

    @Override // android.preference.DialogPreference
    public final void onDialogClosed(boolean z2) {
        LocaleList forLanguageTags;
        super.onDialogClosed(z2);
        Locale locale = this.f1805c;
        if (locale == null) {
            forLanguageTags = LocaleList.getEmptyLocaleList();
        } else {
            forLanguageTags = LocaleList.forLanguageTags(locale.toLanguageTag());
        }
        this.f1803a.setApplicationLocales(forLanguageTags);
        setSummary(a(this.f1805c));
        notifyChanged();
    }

    @Override // android.preference.DialogPreference
    public final void onPrepareDialogBuilder(AlertDialog.Builder builder) {
        super.onPrepareDialogBuilder(builder);
        Context context = getContext();
        LocaleList localeList = this.f1804b;
        b bVar = new b(context, localeList);
        builder.setSingleChoiceItems(bVar, localeList.indexOf(this.f1805c) + 1, new a(bVar));
        builder.setPositiveButton((CharSequence) null, (DialogInterface.OnClickListener) null);
    }
}
