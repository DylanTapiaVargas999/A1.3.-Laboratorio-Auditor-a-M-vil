package k0;

import android.content.Intent;
import android.preference.Preference;
import g1.h;
/* loaded from: classes.dex */
public final class a implements Preference.OnPreferenceClickListener {
    @Override // android.preference.Preference.OnPreferenceClickListener
    public final boolean onPreferenceClick(Preference preference) {
        Intent intent = (Intent) preference.getExtras().getParcelable("intent");
        if (intent != null) {
            h.d(preference.getContext(), intent);
            return true;
        }
        return true;
    }
}
