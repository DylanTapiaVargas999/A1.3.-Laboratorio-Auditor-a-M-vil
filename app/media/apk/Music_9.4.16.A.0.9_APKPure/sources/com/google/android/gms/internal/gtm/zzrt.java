package com.google.android.gms.internal.gtm;

import com.sonyericsson.music.proxyservice.worker.Task;
/* loaded from: classes.dex */
final class zzrt implements zzacj {
    static final zzacj zza = new zzrt();

    private zzrt() {
    }

    @Override // com.google.android.gms.internal.gtm.zzacj
    public final boolean zza(int i) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case Task.PLAYQUEUE_UPDATED /* 23 */:
            case Task.RELEASE_PLAYER /* 24 */:
            case Task.AUDIO_FOCUS_CHANGED /* 25 */:
            case Task.SHUFFLE_NEXT /* 26 */:
            case Task.ENQUEUE_TRACK /* 27 */:
            case Task.UPDATE_TRACK /* 28 */:
                return true;
            case 8:
            case 14:
            default:
                return false;
        }
    }
}
