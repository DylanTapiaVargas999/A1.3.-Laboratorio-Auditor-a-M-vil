package com.google.android.gms.cast.internal;

import android.os.SystemClock;
import com.google.android.gms.cast.MediaError;
import com.google.android.gms.cast.MediaInfo;
import com.google.android.gms.cast.MediaLiveSeekableRange;
import com.google.android.gms.cast.MediaLoadRequestData;
import com.google.android.gms.cast.MediaStatus;
import com.sonyericsson.music.proxyservice.aidl.MediaPlaybackConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public final class zzar extends zzd {
    public static final String zzb;
    final zzav zzc;
    final zzav zzd;
    final zzav zze;
    final zzav zzf;
    final zzav zzg;
    final zzav zzh;
    final zzav zzi;
    final zzav zzj;
    final zzav zzk;
    final zzav zzl;
    final zzav zzm;
    final zzav zzn;
    final zzav zzo;
    final zzav zzp;
    final zzav zzq;
    final zzav zzr;
    final zzav zzs;
    final zzav zzt;
    final zzav zzu;
    private long zzv;
    private MediaStatus zzw;
    private Long zzx;
    private zzao zzy;
    private int zzz;

    static {
        int i = CastUtils.$r8$clinit;
        zzb = "urn:x-cast:com.google.cast.media";
    }

    public zzar(String str) {
        super(zzb, "MediaControlChannel", null);
        this.zzz = -1;
        zzav zzavVar = new zzav(86400000L, "load");
        this.zzc = zzavVar;
        zzav zzavVar2 = new zzav(86400000L, MediaPlaybackConstants.CMDPAUSE);
        this.zzd = zzavVar2;
        zzav zzavVar3 = new zzav(86400000L, "play");
        this.zze = zzavVar3;
        zzav zzavVar4 = new zzav(86400000L, "stop");
        this.zzf = zzavVar4;
        zzav zzavVar5 = new zzav(10000L, "seek");
        this.zzg = zzavVar5;
        zzav zzavVar6 = new zzav(86400000L, "volume");
        this.zzh = zzavVar6;
        zzav zzavVar7 = new zzav(86400000L, "mute");
        this.zzi = zzavVar7;
        zzav zzavVar8 = new zzav(86400000L, "status");
        this.zzj = zzavVar8;
        zzav zzavVar9 = new zzav(86400000L, "activeTracks");
        this.zzk = zzavVar9;
        zzav zzavVar10 = new zzav(86400000L, "trackStyle");
        this.zzl = zzavVar10;
        zzav zzavVar11 = new zzav(86400000L, "queueInsert");
        this.zzm = zzavVar11;
        zzav zzavVar12 = new zzav(86400000L, "queueUpdate");
        this.zzn = zzavVar12;
        zzav zzavVar13 = new zzav(86400000L, "queueRemove");
        this.zzo = zzavVar13;
        zzav zzavVar14 = new zzav(86400000L, "queueReorder");
        this.zzp = zzavVar14;
        zzav zzavVar15 = new zzav(86400000L, "queueFetchItemIds");
        this.zzq = zzavVar15;
        zzav zzavVar16 = new zzav(86400000L, "queueFetchItemRange");
        this.zzs = zzavVar16;
        this.zzr = new zzav(86400000L, "queueFetchItems");
        zzav zzavVar17 = new zzav(86400000L, "setPlaybackRate");
        this.zzt = zzavVar17;
        zzav zzavVar18 = new zzav(86400000L, "skipAd");
        this.zzu = zzavVar18;
        zzc(zzavVar);
        zzc(zzavVar2);
        zzc(zzavVar3);
        zzc(zzavVar4);
        zzc(zzavVar5);
        zzc(zzavVar6);
        zzc(zzavVar7);
        zzc(zzavVar8);
        zzc(zzavVar9);
        zzc(zzavVar10);
        zzc(zzavVar11);
        zzc(zzavVar12);
        zzc(zzavVar13);
        zzc(zzavVar14);
        zzc(zzavVar15);
        zzc(zzavVar16);
        zzc(zzavVar16);
        zzc(zzavVar17);
        zzc(zzavVar18);
        zzT();
    }

    private final long zzR(double d, long j, long j2) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.zzv;
        if (elapsedRealtime < 0) {
            elapsedRealtime = 0;
        }
        if (elapsedRealtime == 0) {
            return j;
        }
        long j3 = j + ((long) (elapsedRealtime * d));
        if (j2 <= 0 || j3 <= j2) {
            if (j3 >= 0) {
                return j3;
            }
            return 0L;
        }
        return j2;
    }

    private static zzaq zzS(JSONObject jSONObject) {
        MediaError zza = MediaError.zza(jSONObject);
        zzaq zzaqVar = new zzaq();
        int i = CastUtils.$r8$clinit;
        zzaqVar.zza = jSONObject.has("customData") ? jSONObject.optJSONObject("customData") : null;
        zzaqVar.zzb = zza;
        return zzaqVar;
    }

    private final void zzT() {
        this.zzv = 0L;
        this.zzw = null;
        for (zzav zzavVar : zza()) {
            zzavVar.zzc(2002);
        }
    }

    private final void zzU(JSONObject jSONObject, String str) {
        if (jSONObject.has("sequenceNumber")) {
            this.zzz = jSONObject.optInt("sequenceNumber", -1);
        } else {
            this.zza.w(str.concat(" message is missing a sequence number."), new Object[0]);
        }
    }

    private final void zzV() {
        zzao zzaoVar = this.zzy;
        if (zzaoVar != null) {
            zzaoVar.zzc();
        }
    }

    private final void zzW() {
        zzao zzaoVar = this.zzy;
        if (zzaoVar != null) {
            zzaoVar.zzd();
        }
    }

    private final void zzX() {
        zzao zzaoVar = this.zzy;
        if (zzaoVar != null) {
            zzaoVar.zzk();
        }
    }

    private final void zzY() {
        zzao zzaoVar = this.zzy;
        if (zzaoVar != null) {
            zzaoVar.zzm();
        }
    }

    private static int[] zzaa(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        int[] iArr = new int[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            iArr[i] = jSONArray.getInt(i);
        }
        return iArr;
    }

    public final long zzB(zzat zzatVar) {
        JSONObject jSONObject = new JSONObject();
        long zzd = zzd();
        try {
            jSONObject.put("requestId", zzd);
            jSONObject.put("type", "GET_STATUS");
            MediaStatus mediaStatus = this.zzw;
            if (mediaStatus != null) {
                jSONObject.put("mediaSessionId", mediaStatus.zzb());
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject.toString(), zzd, null);
        this.zzj.zzb(zzd, zzatVar);
        return zzd;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056 A[Catch: JSONException -> 0x005f, TRY_LEAVE, TryCatch #0 {JSONException -> 0x005f, blocks: (B:6:0x0019, B:10:0x0042, B:14:0x0050, B:16:0x0056, B:11:0x0046), top: B:20:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long zzC(com.google.android.gms.cast.internal.zzat r9, com.google.android.gms.cast.MediaSeekOptions r10) {
        /*
            r8 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            long r1 = r8.zzd()
            boolean r3 = r10.isSeekToInfinite()
            if (r3 == 0) goto L15
            r3 = 4294967296000(0x3e800000000, double:2.1219957909653E-311)
            goto L19
        L15:
            long r3 = r10.getPosition()
        L19:
            java.lang.String r5 = "requestId"
            r0.put(r5, r1)     // Catch: org.json.JSONException -> L5f
            java.lang.String r5 = "type"
            java.lang.String r6 = "SEEK"
            r0.put(r5, r6)     // Catch: org.json.JSONException -> L5f
            java.lang.String r5 = "mediaSessionId"
            long r6 = r8.zzn()     // Catch: org.json.JSONException -> L5f
            r0.put(r5, r6)     // Catch: org.json.JSONException -> L5f
            java.lang.String r5 = "currentTime"
            double r6 = com.google.android.gms.cast.internal.CastUtils.millisecToSec(r3)     // Catch: org.json.JSONException -> L5f
            r0.put(r5, r6)     // Catch: org.json.JSONException -> L5f
            int r5 = r10.getResumeState()     // Catch: org.json.JSONException -> L5f
            r6 = 1
            java.lang.String r7 = "resumeState"
            if (r5 != r6) goto L46
            java.lang.String r5 = "PLAYBACK_START"
        L42:
            r0.put(r7, r5)     // Catch: org.json.JSONException -> L5f
            goto L50
        L46:
            int r5 = r10.getResumeState()     // Catch: org.json.JSONException -> L5f
            r6 = 2
            if (r5 != r6) goto L50
            java.lang.String r5 = "PLAYBACK_PAUSE"
            goto L42
        L50:
            org.json.JSONObject r5 = r10.getCustomData()     // Catch: org.json.JSONException -> L5f
            if (r5 == 0) goto L5f
            java.lang.String r5 = "customData"
            org.json.JSONObject r10 = r10.getCustomData()     // Catch: org.json.JSONException -> L5f
            r0.put(r5, r10)     // Catch: org.json.JSONException -> L5f
        L5f:
            java.lang.String r10 = r0.toString()
            r0 = 0
            r8.zzg(r10, r1, r0)
            java.lang.Long r10 = java.lang.Long.valueOf(r3)
            r8.zzx = r10
            com.google.android.gms.cast.internal.zzav r10 = r8.zzg
            com.google.android.gms.cast.internal.zzam r0 = new com.google.android.gms.cast.internal.zzam
            r0.<init>(r8, r9)
            r10.zzb(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.cast.internal.zzar.zzC(com.google.android.gms.cast.internal.zzat, com.google.android.gms.cast.MediaSeekOptions):long");
    }

    public final MediaInfo zzK() {
        MediaStatus mediaStatus = this.zzw;
        if (mediaStatus == null) {
            return null;
        }
        return mediaStatus.getMediaInfo();
    }

    public final MediaStatus zzL() {
        return this.zzw;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02ce, code lost:
        if (r14 != false) goto L134;
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x025e A[Catch: JSONException -> 0x00c4, TryCatch #0 {JSONException -> 0x00c4, blocks: (B:3:0x0011, B:38:0x0094, B:40:0x00a0, B:41:0x00ac, B:43:0x00b2, B:46:0x00c7, B:48:0x00cd, B:50:0x00d9, B:52:0x00ed, B:73:0x0128, B:75:0x013d, B:77:0x0159, B:79:0x015f, B:81:0x0165, B:83:0x016b, B:85:0x0171, B:87:0x017d, B:89:0x0187, B:91:0x018d, B:92:0x0195, B:94:0x019b, B:95:0x01ab, B:98:0x01b1, B:100:0x01bb, B:101:0x01cc, B:103:0x01d2, B:104:0x01e2, B:106:0x01ee, B:108:0x01fa, B:109:0x020b, B:111:0x0211, B:112:0x0221, B:114:0x022d, B:116:0x023f, B:127:0x025e, B:130:0x0263, B:132:0x0277, B:134:0x027b, B:136:0x0287, B:138:0x028b, B:140:0x0293, B:142:0x0297, B:143:0x029d, B:145:0x02a1, B:146:0x02a4, B:148:0x02a8, B:149:0x02ab, B:151:0x02af, B:152:0x02b2, B:154:0x02b6, B:156:0x02c0, B:157:0x02c3, B:159:0x02c7, B:161:0x02d0, B:163:0x02e2, B:164:0x02ea, B:166:0x02f0, B:131:0x0268, B:120:0x024a, B:122:0x0252, B:162:0x02d4), top: B:171:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x027b A[Catch: JSONException -> 0x00c4, TryCatch #0 {JSONException -> 0x00c4, blocks: (B:3:0x0011, B:38:0x0094, B:40:0x00a0, B:41:0x00ac, B:43:0x00b2, B:46:0x00c7, B:48:0x00cd, B:50:0x00d9, B:52:0x00ed, B:73:0x0128, B:75:0x013d, B:77:0x0159, B:79:0x015f, B:81:0x0165, B:83:0x016b, B:85:0x0171, B:87:0x017d, B:89:0x0187, B:91:0x018d, B:92:0x0195, B:94:0x019b, B:95:0x01ab, B:98:0x01b1, B:100:0x01bb, B:101:0x01cc, B:103:0x01d2, B:104:0x01e2, B:106:0x01ee, B:108:0x01fa, B:109:0x020b, B:111:0x0211, B:112:0x0221, B:114:0x022d, B:116:0x023f, B:127:0x025e, B:130:0x0263, B:132:0x0277, B:134:0x027b, B:136:0x0287, B:138:0x028b, B:140:0x0293, B:142:0x0297, B:143:0x029d, B:145:0x02a1, B:146:0x02a4, B:148:0x02a8, B:149:0x02ab, B:151:0x02af, B:152:0x02b2, B:154:0x02b6, B:156:0x02c0, B:157:0x02c3, B:159:0x02c7, B:161:0x02d0, B:163:0x02e2, B:164:0x02ea, B:166:0x02f0, B:131:0x0268, B:120:0x024a, B:122:0x0252, B:162:0x02d4), top: B:171:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x028b A[Catch: JSONException -> 0x00c4, TryCatch #0 {JSONException -> 0x00c4, blocks: (B:3:0x0011, B:38:0x0094, B:40:0x00a0, B:41:0x00ac, B:43:0x00b2, B:46:0x00c7, B:48:0x00cd, B:50:0x00d9, B:52:0x00ed, B:73:0x0128, B:75:0x013d, B:77:0x0159, B:79:0x015f, B:81:0x0165, B:83:0x016b, B:85:0x0171, B:87:0x017d, B:89:0x0187, B:91:0x018d, B:92:0x0195, B:94:0x019b, B:95:0x01ab, B:98:0x01b1, B:100:0x01bb, B:101:0x01cc, B:103:0x01d2, B:104:0x01e2, B:106:0x01ee, B:108:0x01fa, B:109:0x020b, B:111:0x0211, B:112:0x0221, B:114:0x022d, B:116:0x023f, B:127:0x025e, B:130:0x0263, B:132:0x0277, B:134:0x027b, B:136:0x0287, B:138:0x028b, B:140:0x0293, B:142:0x0297, B:143:0x029d, B:145:0x02a1, B:146:0x02a4, B:148:0x02a8, B:149:0x02ab, B:151:0x02af, B:152:0x02b2, B:154:0x02b6, B:156:0x02c0, B:157:0x02c3, B:159:0x02c7, B:161:0x02d0, B:163:0x02e2, B:164:0x02ea, B:166:0x02f0, B:131:0x0268, B:120:0x024a, B:122:0x0252, B:162:0x02d4), top: B:171:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0297 A[Catch: JSONException -> 0x00c4, TryCatch #0 {JSONException -> 0x00c4, blocks: (B:3:0x0011, B:38:0x0094, B:40:0x00a0, B:41:0x00ac, B:43:0x00b2, B:46:0x00c7, B:48:0x00cd, B:50:0x00d9, B:52:0x00ed, B:73:0x0128, B:75:0x013d, B:77:0x0159, B:79:0x015f, B:81:0x0165, B:83:0x016b, B:85:0x0171, B:87:0x017d, B:89:0x0187, B:91:0x018d, B:92:0x0195, B:94:0x019b, B:95:0x01ab, B:98:0x01b1, B:100:0x01bb, B:101:0x01cc, B:103:0x01d2, B:104:0x01e2, B:106:0x01ee, B:108:0x01fa, B:109:0x020b, B:111:0x0211, B:112:0x0221, B:114:0x022d, B:116:0x023f, B:127:0x025e, B:130:0x0263, B:132:0x0277, B:134:0x027b, B:136:0x0287, B:138:0x028b, B:140:0x0293, B:142:0x0297, B:143:0x029d, B:145:0x02a1, B:146:0x02a4, B:148:0x02a8, B:149:0x02ab, B:151:0x02af, B:152:0x02b2, B:154:0x02b6, B:156:0x02c0, B:157:0x02c3, B:159:0x02c7, B:161:0x02d0, B:163:0x02e2, B:164:0x02ea, B:166:0x02f0, B:131:0x0268, B:120:0x024a, B:122:0x0252, B:162:0x02d4), top: B:171:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02a1 A[Catch: JSONException -> 0x00c4, TryCatch #0 {JSONException -> 0x00c4, blocks: (B:3:0x0011, B:38:0x0094, B:40:0x00a0, B:41:0x00ac, B:43:0x00b2, B:46:0x00c7, B:48:0x00cd, B:50:0x00d9, B:52:0x00ed, B:73:0x0128, B:75:0x013d, B:77:0x0159, B:79:0x015f, B:81:0x0165, B:83:0x016b, B:85:0x0171, B:87:0x017d, B:89:0x0187, B:91:0x018d, B:92:0x0195, B:94:0x019b, B:95:0x01ab, B:98:0x01b1, B:100:0x01bb, B:101:0x01cc, B:103:0x01d2, B:104:0x01e2, B:106:0x01ee, B:108:0x01fa, B:109:0x020b, B:111:0x0211, B:112:0x0221, B:114:0x022d, B:116:0x023f, B:127:0x025e, B:130:0x0263, B:132:0x0277, B:134:0x027b, B:136:0x0287, B:138:0x028b, B:140:0x0293, B:142:0x0297, B:143:0x029d, B:145:0x02a1, B:146:0x02a4, B:148:0x02a8, B:149:0x02ab, B:151:0x02af, B:152:0x02b2, B:154:0x02b6, B:156:0x02c0, B:157:0x02c3, B:159:0x02c7, B:161:0x02d0, B:163:0x02e2, B:164:0x02ea, B:166:0x02f0, B:131:0x0268, B:120:0x024a, B:122:0x0252, B:162:0x02d4), top: B:171:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02a8 A[Catch: JSONException -> 0x00c4, TryCatch #0 {JSONException -> 0x00c4, blocks: (B:3:0x0011, B:38:0x0094, B:40:0x00a0, B:41:0x00ac, B:43:0x00b2, B:46:0x00c7, B:48:0x00cd, B:50:0x00d9, B:52:0x00ed, B:73:0x0128, B:75:0x013d, B:77:0x0159, B:79:0x015f, B:81:0x0165, B:83:0x016b, B:85:0x0171, B:87:0x017d, B:89:0x0187, B:91:0x018d, B:92:0x0195, B:94:0x019b, B:95:0x01ab, B:98:0x01b1, B:100:0x01bb, B:101:0x01cc, B:103:0x01d2, B:104:0x01e2, B:106:0x01ee, B:108:0x01fa, B:109:0x020b, B:111:0x0211, B:112:0x0221, B:114:0x022d, B:116:0x023f, B:127:0x025e, B:130:0x0263, B:132:0x0277, B:134:0x027b, B:136:0x0287, B:138:0x028b, B:140:0x0293, B:142:0x0297, B:143:0x029d, B:145:0x02a1, B:146:0x02a4, B:148:0x02a8, B:149:0x02ab, B:151:0x02af, B:152:0x02b2, B:154:0x02b6, B:156:0x02c0, B:157:0x02c3, B:159:0x02c7, B:161:0x02d0, B:163:0x02e2, B:164:0x02ea, B:166:0x02f0, B:131:0x0268, B:120:0x024a, B:122:0x0252, B:162:0x02d4), top: B:171:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02af A[Catch: JSONException -> 0x00c4, TryCatch #0 {JSONException -> 0x00c4, blocks: (B:3:0x0011, B:38:0x0094, B:40:0x00a0, B:41:0x00ac, B:43:0x00b2, B:46:0x00c7, B:48:0x00cd, B:50:0x00d9, B:52:0x00ed, B:73:0x0128, B:75:0x013d, B:77:0x0159, B:79:0x015f, B:81:0x0165, B:83:0x016b, B:85:0x0171, B:87:0x017d, B:89:0x0187, B:91:0x018d, B:92:0x0195, B:94:0x019b, B:95:0x01ab, B:98:0x01b1, B:100:0x01bb, B:101:0x01cc, B:103:0x01d2, B:104:0x01e2, B:106:0x01ee, B:108:0x01fa, B:109:0x020b, B:111:0x0211, B:112:0x0221, B:114:0x022d, B:116:0x023f, B:127:0x025e, B:130:0x0263, B:132:0x0277, B:134:0x027b, B:136:0x0287, B:138:0x028b, B:140:0x0293, B:142:0x0297, B:143:0x029d, B:145:0x02a1, B:146:0x02a4, B:148:0x02a8, B:149:0x02ab, B:151:0x02af, B:152:0x02b2, B:154:0x02b6, B:156:0x02c0, B:157:0x02c3, B:159:0x02c7, B:161:0x02d0, B:163:0x02e2, B:164:0x02ea, B:166:0x02f0, B:131:0x0268, B:120:0x024a, B:122:0x0252, B:162:0x02d4), top: B:171:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02b6 A[Catch: JSONException -> 0x00c4, TryCatch #0 {JSONException -> 0x00c4, blocks: (B:3:0x0011, B:38:0x0094, B:40:0x00a0, B:41:0x00ac, B:43:0x00b2, B:46:0x00c7, B:48:0x00cd, B:50:0x00d9, B:52:0x00ed, B:73:0x0128, B:75:0x013d, B:77:0x0159, B:79:0x015f, B:81:0x0165, B:83:0x016b, B:85:0x0171, B:87:0x017d, B:89:0x0187, B:91:0x018d, B:92:0x0195, B:94:0x019b, B:95:0x01ab, B:98:0x01b1, B:100:0x01bb, B:101:0x01cc, B:103:0x01d2, B:104:0x01e2, B:106:0x01ee, B:108:0x01fa, B:109:0x020b, B:111:0x0211, B:112:0x0221, B:114:0x022d, B:116:0x023f, B:127:0x025e, B:130:0x0263, B:132:0x0277, B:134:0x027b, B:136:0x0287, B:138:0x028b, B:140:0x0293, B:142:0x0297, B:143:0x029d, B:145:0x02a1, B:146:0x02a4, B:148:0x02a8, B:149:0x02ab, B:151:0x02af, B:152:0x02b2, B:154:0x02b6, B:156:0x02c0, B:157:0x02c3, B:159:0x02c7, B:161:0x02d0, B:163:0x02e2, B:164:0x02ea, B:166:0x02f0, B:131:0x0268, B:120:0x024a, B:122:0x0252, B:162:0x02d4), top: B:171:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02c7 A[Catch: JSONException -> 0x00c4, TryCatch #0 {JSONException -> 0x00c4, blocks: (B:3:0x0011, B:38:0x0094, B:40:0x00a0, B:41:0x00ac, B:43:0x00b2, B:46:0x00c7, B:48:0x00cd, B:50:0x00d9, B:52:0x00ed, B:73:0x0128, B:75:0x013d, B:77:0x0159, B:79:0x015f, B:81:0x0165, B:83:0x016b, B:85:0x0171, B:87:0x017d, B:89:0x0187, B:91:0x018d, B:92:0x0195, B:94:0x019b, B:95:0x01ab, B:98:0x01b1, B:100:0x01bb, B:101:0x01cc, B:103:0x01d2, B:104:0x01e2, B:106:0x01ee, B:108:0x01fa, B:109:0x020b, B:111:0x0211, B:112:0x0221, B:114:0x022d, B:116:0x023f, B:127:0x025e, B:130:0x0263, B:132:0x0277, B:134:0x027b, B:136:0x0287, B:138:0x028b, B:140:0x0293, B:142:0x0297, B:143:0x029d, B:145:0x02a1, B:146:0x02a4, B:148:0x02a8, B:149:0x02ab, B:151:0x02af, B:152:0x02b2, B:154:0x02b6, B:156:0x02c0, B:157:0x02c3, B:159:0x02c7, B:161:0x02d0, B:163:0x02e2, B:164:0x02ea, B:166:0x02f0, B:131:0x0268, B:120:0x024a, B:122:0x0252, B:162:0x02d4), top: B:171:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzO(java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.cast.internal.zzar.zzO(java.lang.String):void");
    }

    public final void zzP(long j, int i) {
        for (zzav zzavVar : zza()) {
            zzavVar.zzd(j, i, null);
        }
    }

    public final void zzQ(zzao zzaoVar) {
        this.zzy = zzaoVar;
    }

    @Override // com.google.android.gms.cast.internal.zzq
    public final void zzf() {
        zzb();
        zzT();
    }

    public final long zzk() {
        MediaLiveSeekableRange liveSeekableRange;
        MediaStatus mediaStatus = this.zzw;
        if (mediaStatus == null || (liveSeekableRange = mediaStatus.getLiveSeekableRange()) == null) {
            return 0L;
        }
        long endTime = liveSeekableRange.getEndTime();
        return !liveSeekableRange.isLiveDone() ? zzR(1.0d, endTime, -1L) : endTime;
    }

    public final long zzm() {
        MediaStatus mediaStatus;
        MediaInfo zzK = zzK();
        if (zzK == null || (mediaStatus = this.zzw) == null) {
            return 0L;
        }
        Long l = this.zzx;
        if (l == null) {
            if (this.zzv == 0) {
                return 0L;
            }
            double playbackRate = mediaStatus.getPlaybackRate();
            long streamPosition = mediaStatus.getStreamPosition();
            return (playbackRate == 0.0d || mediaStatus.getPlayerState() != 2) ? streamPosition : zzR(playbackRate, streamPosition, zzK.getStreamDuration());
        }
        if (l.equals(4294967296000L)) {
            if (this.zzw.getLiveSeekableRange() != null) {
                return Math.min(l.longValue(), zzk());
            }
            if (zzo() >= 0) {
                return Math.min(l.longValue(), zzo());
            }
        }
        return l.longValue();
    }

    public final long zzn() {
        MediaStatus mediaStatus = this.zzw;
        if (mediaStatus != null) {
            return mediaStatus.zzb();
        }
        throw new zzap();
    }

    public final long zzo() {
        MediaInfo zzK = zzK();
        if (zzK != null) {
            return zzK.getStreamDuration();
        }
        return 0L;
    }

    public final long zzp(zzat zzatVar, MediaLoadRequestData mediaLoadRequestData) {
        if (mediaLoadRequestData.getMediaInfo() == null && mediaLoadRequestData.getQueueData() == null) {
            throw new IllegalArgumentException("MediaInfo and MediaQueueData should not be both null");
        }
        JSONObject json = mediaLoadRequestData.toJson();
        if (json != null) {
            long zzd = zzd();
            try {
                json.put("requestId", zzd);
                json.put("type", "LOAD");
            } catch (JSONException unused) {
            }
            zzg(json.toString(), zzd, null);
            this.zzc.zzb(zzd, zzatVar);
            return zzd;
        }
        throw new IllegalArgumentException("Failed to jsonify the load request due to malformed request");
    }

    public final long zzq(zzat zzatVar, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        long zzd = zzd();
        try {
            jSONObject2.put("requestId", zzd);
            jSONObject2.put("type", "PAUSE");
            jSONObject2.put("mediaSessionId", zzn());
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject2.toString(), zzd, null);
        this.zzd.zzb(zzd, zzatVar);
        return zzd;
    }

    public final long zzr(zzat zzatVar, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        long zzd = zzd();
        try {
            jSONObject2.put("requestId", zzd);
            jSONObject2.put("type", "PLAY");
            jSONObject2.put("mediaSessionId", zzn());
            if (jSONObject != null) {
                jSONObject2.put("customData", jSONObject);
            }
        } catch (JSONException unused) {
        }
        zzg(jSONObject2.toString(), zzd, null);
        this.zze.zzb(zzd, zzatVar);
        return zzd;
    }
}
