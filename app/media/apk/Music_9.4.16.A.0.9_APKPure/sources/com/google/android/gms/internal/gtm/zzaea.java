package com.google.android.gms.internal.gtm;

import java.util.Collections;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
final class zzaea extends zzaef {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzaea() {
        super(null);
    }

    @Override // com.google.android.gms.internal.gtm.zzaef
    public final void zza() {
        if (!zzj()) {
            for (int i = 0; i < zzc(); i++) {
                Map.Entry zzg = zzg(i);
                if (((zzabu) ((zzaeb) zzg).zza()).zzg()) {
                    zzg.setValue(Collections.unmodifiableList((List) zzg.getValue()));
                }
            }
            for (Map.Entry entry : zzd()) {
                if (((zzabu) entry.getKey()).zzg()) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
        }
        super.zza();
    }
}
