package ru.zdevs.zarchiver.activity;

import android.app.ActionBar;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.preference.Preference;
import android.preference.PreferenceActivity;
import android.preference.PreferenceFragment;
import android.preference.PreferenceManager;
import android.preference.PreferenceScreen;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import b.d;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import ru.zdevs.zarchiver.R;
import ru.zdevs.zarchiver.ZApp;
import w0.g;
import y0.e;
/* loaded from: classes.dex */
public class SettingsDlg extends PreferenceActivity implements SharedPreferences.OnSharedPreferenceChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public SharedPreferences f1452a;

    /* loaded from: classes.dex */
    public static class PluginFragment extends PreferenceFragment {
        @Override // android.preference.PreferenceFragment, android.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            Activity activity = getActivity();
            String[] strArr = k0.c.f985a;
            PackageManager packageManager = activity.getPackageManager();
            Intent intent = new Intent("ru.zdevs.zarchiver.plugin.PLUGIN_APPLICATION");
            PreferenceScreen createPreferenceScreen = getPreferenceManager().createPreferenceScreen(activity);
            for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intent, 0)) {
                Intent intent2 = new Intent(intent);
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                intent2.setComponent(new ComponentName(activityInfo.packageName, activityInfo.name));
                intent2.setPackage(resolveInfo.activityInfo.packageName);
                intent2.putExtra("LOCALE", s0.b.f1884e);
                Preference preference = new Preference(activity);
                preference.setTitle(resolveInfo.loadLabel(packageManager));
                preference.getExtras().putParcelable("intent", intent2);
                preference.setOnPreferenceClickListener(new k0.a());
                createPreferenceScreen.addPreference(preference);
            }
            Preference preference2 = new Preference(activity);
            preference2.setTitle(R.string.OPT_PLUGINS_SEARCH);
            preference2.setOnPreferenceClickListener(new k0.b());
            createPreferenceScreen.addPreference(preference2);
            setPreferenceScreen(createPreferenceScreen);
        }
    }

    /* loaded from: classes.dex */
    public static class SettingsFragment extends PreferenceFragment {
        @Override // android.preference.PreferenceFragment, android.app.Fragment
        public final void onActivityCreated(Bundle bundle) {
            super.onActivityCreated(bundle);
            if (u0.b.f()) {
                a.a(getView(), 16908304, R.attr.defaultTextColorFileListSub);
            }
        }

        @Override // android.preference.PreferenceFragment, android.app.Fragment
        public final void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            String string = getArguments().getString("settings");
            if ("general".equals(string)) {
                addPreferencesFromResource(R.xml.pref_general);
            } else if ("gui".equals(string)) {
                addPreferencesFromResource(R.xml.pref_gui);
                if (e.c(ZApp.c(getContext()))) {
                    findPreference("iTwoTab").setEnabled(false);
                }
            } else if ("fm".equals(string)) {
                addPreferencesFromResource(R.xml.pref_fm);
            } else if ("compression".equals(string)) {
                addPreferencesFromResource(R.xml.pref_compression);
            } else if ("root".equals(string)) {
                addPreferencesFromResource(R.xml.pref_root);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class a extends BaseAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final ListAdapter f1453a;

        /* renamed from: b  reason: collision with root package name */
        public final int f1454b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1455c;

        public a(ListAdapter listAdapter, int i2, int i3) {
            this.f1453a = listAdapter;
            this.f1454b = i2;
            this.f1455c = i3;
        }

        public static void a(View view, int i2, int i3) {
            ListView listView;
            ListAdapter adapter;
            if (view != null && (listView = (ListView) view.findViewById(16908298)) != null && (adapter = listView.getAdapter()) != null) {
                listView.setAdapter((ListAdapter) new a(adapter, i2, y0.c.c(view.getContext(), i3)));
                listView.setItemChecked(0, true);
            }
        }

        @Override // android.widget.Adapter
        public final int getCount() {
            return this.f1453a.getCount();
        }

        @Override // android.widget.Adapter
        public final Object getItem(int i2) {
            return this.f1453a.getItem(i2);
        }

        @Override // android.widget.Adapter
        public final long getItemId(int i2) {
            return this.f1453a.getItemId(i2);
        }

        @Override // android.widget.Adapter
        public final View getView(int i2, View view, ViewGroup viewGroup) {
            View view2 = this.f1453a.getView(i2, view, viewGroup);
            TextView textView = (TextView) view2.findViewById(this.f1454b);
            if (textView != null) {
                textView.setTextColor(this.f1455c);
            }
            return view2;
        }
    }

    /* loaded from: classes.dex */
    public static class b extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final OutputStream f1456e;

        public b(OutputStream outputStream) {
            this.f1456e = outputStream;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
        @Override // v0.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final v0.a.b f() {
            /*
                r5 = this;
                java.io.OutputStream r0 = r5.f1456e
                ru.zdevs.zarchiver.ZApp r1 = ru.zdevs.zarchiver.ZApp.f1281c
                android.content.SharedPreferences r1 = android.preference.PreferenceManager.getDefaultSharedPreferences(r1)
                r2 = 0
                java.io.ObjectOutputStream r3 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L30
                r3.<init>(r0)     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L30
                java.lang.String r4 = "ZA 1.0.10"
                r3.writeObject(r4)     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L31
                java.util.Map r1 = r1.getAll()     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L31
                r3.writeObject(r1)     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L31
                r3.close()     // Catch: java.lang.Throwable -> L25 java.io.IOException -> L31
                m0.d.d(r3)
                m0.d.d(r0)
                r0 = 1
                goto L38
            L25:
                r1 = move-exception
                r2 = r3
                goto L29
            L28:
                r1 = move-exception
            L29:
                m0.d.d(r2)
                m0.d.d(r0)
                throw r1
            L30:
                r3 = r2
            L31:
                m0.d.d(r3)
                m0.d.d(r0)
                r0 = 0
            L38:
                if (r0 == 0) goto L3e
                r0 = 2131493124(0x7f0c0104, float:1.860972E38)
                goto L41
            L3e:
                r0 = 2131493095(0x7f0c00e7, float:1.860966E38)
            L41:
                ru.zdevs.zarchiver.ZApp.i(r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.activity.SettingsDlg.b.f():v0.a$b");
        }
    }

    /* loaded from: classes.dex */
    public static class c extends v0.c {

        /* renamed from: e  reason: collision with root package name */
        public final InputStream f1457e;

        public c(InputStream inputStream) {
            this.f1457e = inputStream;
        }

        /* JADX WARN: Removed duplicated region for block: B:34:0x00bf  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
        @Override // v0.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final v0.a.b f() {
            /*
                r8 = this;
                java.io.InputStream r0 = r8.f1457e
                r1 = 0
                r2 = 1
                r3 = 2
                r4 = 0
                java.io.ObjectInputStream r5 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
                r5.<init>(r0)     // Catch: java.lang.Throwable -> La8 java.lang.Exception -> Lb0
                java.lang.Object r6 = r5.readObject()     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> Lb1
                java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> Lb1
                java.lang.String r7 = "ZA"
                boolean r4 = r6.startsWith(r7)     // Catch: java.lang.Throwable -> La4 java.lang.Exception -> Lb1
                if (r4 != 0) goto L1f
                m0.d.d(r5)
                r4 = r3
                goto Lb9
            L1f:
                java.lang.Object r4 = r5.readObject()     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> La4
                java.util.Map r4 = (java.util.Map) r4     // Catch: java.lang.Exception -> La2 java.lang.Throwable -> La4
                m0.d.d(r5)
                m0.d.d(r0)
                ru.zdevs.zarchiver.ZApp r0 = ru.zdevs.zarchiver.ZApp.f1281c
                android.content.SharedPreferences r0 = android.preference.PreferenceManager.getDefaultSharedPreferences(r0)
                android.content.SharedPreferences$Editor r0 = r0.edit()
                r0.clear()
                java.util.Set r4 = r4.entrySet()
                java.util.Iterator r4 = r4.iterator()
            L40:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L9c
                java.lang.Object r5 = r4.next()
                java.util.Map$Entry r5 = (java.util.Map.Entry) r5
                java.lang.Object r6 = r5.getValue()
                boolean r6 = r6 instanceof java.lang.Boolean
                if (r6 == 0) goto L68
                java.lang.Object r6 = r5.getKey()
                java.lang.String r6 = (java.lang.String) r6
                java.lang.Object r5 = r5.getValue()
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                r0.putBoolean(r6, r5)
                goto L40
            L68:
                java.lang.Object r6 = r5.getValue()
                boolean r6 = r6 instanceof java.lang.String
                if (r6 == 0) goto L80
                java.lang.Object r6 = r5.getKey()
                java.lang.String r6 = (java.lang.String) r6
                java.lang.Object r5 = r5.getValue()
                java.lang.String r5 = (java.lang.String) r5
                r0.putString(r6, r5)
                goto L40
            L80:
                java.lang.Object r6 = r5.getValue()
                boolean r6 = r6 instanceof java.lang.Integer
                if (r6 == 0) goto L40
                java.lang.Object r6 = r5.getKey()
                java.lang.String r6 = (java.lang.String) r6
                java.lang.Object r5 = r5.getValue()
                java.lang.Integer r5 = (java.lang.Integer) r5
                int r5 = r5.intValue()
                r0.putInt(r6, r5)
                goto L40
            L9c:
                boolean r0 = r0.commit()
                r0 = r0 ^ r2
                goto Lbd
            La2:
                r4 = r2
                goto Lb1
            La4:
                r1 = move-exception
                r2 = r1
                r1 = r5
                goto La9
            La8:
                r2 = move-exception
            La9:
                m0.d.d(r1)
                m0.d.d(r0)
                throw r2
            Lb0:
                r5 = r1
            Lb1:
                if (r4 == 0) goto Lb5
                r4 = r2
                goto Lb6
            Lb5:
                r4 = r3
            Lb6:
                m0.d.d(r5)
            Lb9:
                m0.d.d(r0)
                r0 = r4
            Lbd:
                if (r0 == 0) goto Ld1
                if (r0 == r2) goto Lca
                if (r0 == r3) goto Lc4
                goto Ld7
            Lc4:
                java.lang.String r0 = "Invalid format"
                ru.zdevs.zarchiver.ZApp.j(r0)
                goto Ld7
            Lca:
                r0 = 2131493095(0x7f0c00e7, float:1.860966E38)
                ru.zdevs.zarchiver.ZApp.i(r0)
                goto Ld7
            Ld1:
                r0 = 2131493124(0x7f0c0104, float:1.860972E38)
                ru.zdevs.zarchiver.ZApp.i(r0)
            Ld7:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.zdevs.zarchiver.activity.SettingsDlg.c.f():v0.a$b");
        }
    }

    @Override // android.app.Activity
    public final void finishAndRemoveTask() {
        super.finishAndRemoveTask();
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        return super.getMenuInflater();
    }

    @Override // android.preference.PreferenceActivity
    public final boolean isValidFragment(String str) {
        return true;
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        Uri uri;
        if (i3 != -1) {
            return;
        }
        if (intent != null) {
            uri = intent.getData();
        } else {
            uri = null;
        }
        try {
            if (i2 == 400 && uri != null) {
                uri.toString();
                new b(getContentResolver().openOutputStream(uri)).g(null, null);
            } else if (i2 == 401 && uri != null) {
                uri.toString();
                new c(getContentResolver().openInputStream(uri)).g(null, null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.preference.PreferenceActivity
    public final void onBuildHeaders(List<PreferenceActivity.Header> list) {
        loadHeadersFromResource(R.xml.pref_header, list);
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ListView listView;
        ActionBar actionBar;
        e.m(this, false);
        e.i(this, s0.b.f1884e);
        super.onCreate(bundle);
        setTitle(R.string.OPT_TTL_SETTINGS);
        if (!e.c(this) && (actionBar = getActionBar()) != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }
        this.f1452a = PreferenceManager.getDefaultSharedPreferences(this);
        if (u0.b.f()) {
            a.a(getWindow().getDecorView(), 16908310, R.attr.defaultTextColorFileList);
        }
        if (s0.b.k(1536) && (listView = (ListView) findViewById(16908298)) != null) {
            listView.setSelector(17170445);
        }
        Intent intent = getIntent();
        if (bundle == null && intent != null && intent.hasExtra("settings")) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("settings", intent.getStringExtra("settings"));
            switchToHeader("ru.zdevs.zarchiver.activity.SettingsDlg$SettingsFragment", bundle2);
            setTitle(intent.getStringExtra("title"));
        }
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        if (menu == null) {
            return false;
        }
        getMenuInflater().inflate(R.menu.menu_settings, menu);
        return true;
    }

    @Override // android.preference.PreferenceActivity, android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        int i2 = Build.VERSION.SDK_INT;
        if (itemId == R.id.backup) {
            g.f(this, "za_settings.txt", true, 400);
            return true;
        } else if (itemId == R.id.restore) {
            g.f(this, null, false, 401);
            return true;
        } else if (i2 < 26 && itemId == 16908332) {
            finishAndRemoveTask();
            return true;
        } else {
            return super.onOptionsItemSelected(menuItem);
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f1452a.unregisterOnSharedPreferenceChangeListener(this);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.f1452a.registerOnSharedPreferenceChangeListener(this);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        boolean z2;
        if (("bRoot".equals(str) || "bRootAndroidDir".equals(str)) && sharedPreferences.getBoolean(str, false)) {
            int i02 = d.i0(0, sharedPreferences.getString("iRootType", null)) + 1;
            if (n0.a.g(i02)) {
                z2 = false;
            } else {
                if (i02 == 1) {
                    ZApp.i(R.string.OPT_ROOT_NOT_FOUND);
                } else if (i02 == 2) {
                    ZApp.j("Shizuku v11+ / SUI not found!");
                }
                z2 = true;
            }
            if (z2) {
                sharedPreferences.edit().putBoolean(str, false).apply();
                Bundle bundle = new Bundle();
                bundle.putString("settings", "root");
                switchToHeader("ru.zdevs.zarchiver.activity.SettingsDlg$SettingsFragment", bundle);
                return;
            }
        }
        if ("iRootType".equals(str)) {
            sharedPreferences.edit().putBoolean("bRoot", false).putBoolean("bRootAndroidDir", false).apply();
            Bundle bundle2 = new Bundle();
            bundle2.putString("settings", "root");
            switchToHeader("ru.zdevs.zarchiver.activity.SettingsDlg$SettingsFragment", bundle2);
        }
        s0.b.f1882c |= 1;
    }
}
