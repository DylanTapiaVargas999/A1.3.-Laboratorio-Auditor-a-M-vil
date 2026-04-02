package com.google.android.gms.cast;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.cast.MediaQueueContainerMetadata;
import com.google.android.gms.cast.internal.CastUtils;
import com.google.android.gms.cast.internal.media.MediaCommon;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class MediaQueueData extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MediaQueueData> CREATOR = new zzcg();
    private String zza;
    private String zzb;
    private int zzc;
    private String zzd;
    private MediaQueueContainerMetadata zze;
    private int zzf;
    private List zzg;
    private int zzh;
    private long zzi;
    private boolean zzj;

    /* loaded from: classes.dex */
    public static class Builder {
        private final MediaQueueData zza = new MediaQueueData(null);

        public MediaQueueData build() {
            return new MediaQueueData(this.zza, null);
        }

        public final Builder zza(JSONObject jSONObject) {
            MediaQueueData.zzb(this.zza, jSONObject);
            return this;
        }
    }

    /* synthetic */ MediaQueueData(MediaQueueData mediaQueueData, zzcf zzcfVar) {
        this.zza = mediaQueueData.zza;
        this.zzb = mediaQueueData.zzb;
        this.zzc = mediaQueueData.zzc;
        this.zzd = mediaQueueData.zzd;
        this.zze = mediaQueueData.zze;
        this.zzf = mediaQueueData.zzf;
        this.zzg = mediaQueueData.zzg;
        this.zzh = mediaQueueData.zzh;
        this.zzi = mediaQueueData.zzi;
        this.zzj = mediaQueueData.zzj;
    }

    /* synthetic */ MediaQueueData(zzcf zzcfVar) {
        zzl();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaQueueData(String str, String str2, int i, String str3, MediaQueueContainerMetadata mediaQueueContainerMetadata, int i2, List list, int i3, long j, boolean z) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i;
        this.zzd = str3;
        this.zze = mediaQueueContainerMetadata;
        this.zzf = i2;
        this.zzg = list;
        this.zzh = i3;
        this.zzi = j;
        this.zzj = z;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static /* bridge */ /* synthetic */ void zzb(MediaQueueData mediaQueueData, JSONObject jSONObject) {
        char c;
        mediaQueueData.zzl();
        if (jSONObject == null) {
            return;
        }
        mediaQueueData.zza = CastUtils.optStringOrNull(jSONObject, "id");
        mediaQueueData.zzb = CastUtils.optStringOrNull(jSONObject, "entity");
        String optString = jSONObject.optString("queueType");
        switch (optString.hashCode()) {
            case -1803151310:
                if (optString.equals("PODCAST_SERIES")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1758903120:
                if (optString.equals("RADIO_STATION")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1632865838:
                if (optString.equals("PLAYLIST")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1319760993:
                if (optString.equals("AUDIOBOOK")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1088524588:
                if (optString.equals("TV_SERIES")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 62359119:
                if (optString.equals("ALBUM")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 73549584:
                if (optString.equals("MOVIE")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 393100598:
                if (optString.equals("VIDEO_PLAYLIST")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 902303413:
                if (optString.equals("LIVE_TV")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                mediaQueueData.zzc = 1;
                break;
            case 1:
                mediaQueueData.zzc = 2;
                break;
            case 2:
                mediaQueueData.zzc = 3;
                break;
            case 3:
                mediaQueueData.zzc = 4;
                break;
            case 4:
                mediaQueueData.zzc = 5;
                break;
            case 5:
                mediaQueueData.zzc = 6;
                break;
            case 6:
                mediaQueueData.zzc = 7;
                break;
            case 7:
                mediaQueueData.zzc = 8;
                break;
            case '\b':
                mediaQueueData.zzc = 9;
                break;
        }
        mediaQueueData.zzd = CastUtils.optStringOrNull(jSONObject, "name");
        JSONObject optJSONObject = jSONObject.has("containerMetadata") ? jSONObject.optJSONObject("containerMetadata") : null;
        if (optJSONObject != null) {
            MediaQueueContainerMetadata.Builder builder = new MediaQueueContainerMetadata.Builder();
            builder.zza(optJSONObject);
            mediaQueueData.zze = builder.build();
        }
        Integer mediaRepeatModeFromString = MediaCommon.mediaRepeatModeFromString(jSONObject.optString("repeatMode"));
        if (mediaRepeatModeFromString != null) {
            mediaQueueData.zzf = mediaRepeatModeFromString.intValue();
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("items");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            mediaQueueData.zzg = arrayList;
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                if (optJSONObject2 != null) {
                    try {
                        arrayList.add(new MediaQueueItem(optJSONObject2));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        mediaQueueData.zzh = jSONObject.optInt("startIndex", mediaQueueData.zzh);
        if (jSONObject.has("startTime")) {
            mediaQueueData.zzi = CastUtils.secToMillisec(jSONObject.optDouble("startTime", mediaQueueData.zzi));
        }
        mediaQueueData.zzj = jSONObject.optBoolean("shuffle");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzl() {
        this.zza = null;
        this.zzb = null;
        this.zzc = 0;
        this.zzd = null;
        this.zzf = 0;
        this.zzg = null;
        this.zzh = 0;
        this.zzi = -1L;
        this.zzj = false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MediaQueueData) {
            MediaQueueData mediaQueueData = (MediaQueueData) obj;
            return TextUtils.equals(this.zza, mediaQueueData.zza) && TextUtils.equals(this.zzb, mediaQueueData.zzb) && this.zzc == mediaQueueData.zzc && TextUtils.equals(this.zzd, mediaQueueData.zzd) && Objects.equal(this.zze, mediaQueueData.zze) && this.zzf == mediaQueueData.zzf && Objects.equal(this.zzg, mediaQueueData.zzg) && this.zzh == mediaQueueData.zzh && this.zzi == mediaQueueData.zzi && this.zzj == mediaQueueData.zzj;
        }
        return false;
    }

    public MediaQueueContainerMetadata getContainerMetadata() {
        return this.zze;
    }

    public String getEntity() {
        return this.zzb;
    }

    public List getItems() {
        List list = this.zzg;
        if (list == null) {
            return null;
        }
        return Collections.unmodifiableList(list);
    }

    public String getName() {
        return this.zzd;
    }

    public String getQueueId() {
        return this.zza;
    }

    public int getQueueType() {
        return this.zzc;
    }

    public int getRepeatMode() {
        return this.zzf;
    }

    public int getStartIndex() {
        return this.zzh;
    }

    public long getStartTime() {
        return this.zzi;
    }

    public int hashCode() {
        return Objects.hashCode(this.zza, this.zzb, Integer.valueOf(this.zzc), this.zzd, this.zze, Integer.valueOf(this.zzf), this.zzg, Integer.valueOf(this.zzh), Long.valueOf(this.zzi), Boolean.valueOf(this.zzj));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int beginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, getQueueId(), false);
        SafeParcelWriter.writeString(parcel, 3, getEntity(), false);
        SafeParcelWriter.writeInt(parcel, 4, getQueueType());
        SafeParcelWriter.writeString(parcel, 5, getName(), false);
        SafeParcelWriter.writeParcelable(parcel, 6, getContainerMetadata(), i, false);
        SafeParcelWriter.writeInt(parcel, 7, getRepeatMode());
        SafeParcelWriter.writeTypedList(parcel, 8, getItems(), false);
        SafeParcelWriter.writeInt(parcel, 9, getStartIndex());
        SafeParcelWriter.writeLong(parcel, 10, getStartTime());
        SafeParcelWriter.writeBoolean(parcel, 11, this.zzj);
        SafeParcelWriter.finishObjectHeader(parcel, beginObjectHeader);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0051 A[Catch: JSONException -> 0x00c3, TryCatch #0 {JSONException -> 0x00c3, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0014, B:8:0x001c, B:9:0x0023, B:14:0x002d, B:23:0x0049, B:25:0x0051, B:26:0x0058, B:28:0x005c, B:29:0x0065, B:31:0x0071, B:32:0x0076, B:34:0x007a, B:36:0x0080, B:37:0x008b, B:39:0x0091, B:40:0x009f, B:41:0x00a4, B:43:0x00b3, B:44:0x00bc), top: B:47:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c A[Catch: JSONException -> 0x00c3, TryCatch #0 {JSONException -> 0x00c3, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0014, B:8:0x001c, B:9:0x0023, B:14:0x002d, B:23:0x0049, B:25:0x0051, B:26:0x0058, B:28:0x005c, B:29:0x0065, B:31:0x0071, B:32:0x0076, B:34:0x007a, B:36:0x0080, B:37:0x008b, B:39:0x0091, B:40:0x009f, B:41:0x00a4, B:43:0x00b3, B:44:0x00bc), top: B:47:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071 A[Catch: JSONException -> 0x00c3, TryCatch #0 {JSONException -> 0x00c3, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0014, B:8:0x001c, B:9:0x0023, B:14:0x002d, B:23:0x0049, B:25:0x0051, B:26:0x0058, B:28:0x005c, B:29:0x0065, B:31:0x0071, B:32:0x0076, B:34:0x007a, B:36:0x0080, B:37:0x008b, B:39:0x0091, B:40:0x009f, B:41:0x00a4, B:43:0x00b3, B:44:0x00bc), top: B:47:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a A[Catch: JSONException -> 0x00c3, TryCatch #0 {JSONException -> 0x00c3, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0014, B:8:0x001c, B:9:0x0023, B:14:0x002d, B:23:0x0049, B:25:0x0051, B:26:0x0058, B:28:0x005c, B:29:0x0065, B:31:0x0071, B:32:0x0076, B:34:0x007a, B:36:0x0080, B:37:0x008b, B:39:0x0091, B:40:0x009f, B:41:0x00a4, B:43:0x00b3, B:44:0x00bc), top: B:47:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0091 A[Catch: JSONException -> 0x00c3, LOOP:0: B:37:0x008b->B:39:0x0091, LOOP_END, TryCatch #0 {JSONException -> 0x00c3, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0014, B:8:0x001c, B:9:0x0023, B:14:0x002d, B:23:0x0049, B:25:0x0051, B:26:0x0058, B:28:0x005c, B:29:0x0065, B:31:0x0071, B:32:0x0076, B:34:0x007a, B:36:0x0080, B:37:0x008b, B:39:0x0091, B:40:0x009f, B:41:0x00a4, B:43:0x00b3, B:44:0x00bc), top: B:47:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b3 A[Catch: JSONException -> 0x00c3, TryCatch #0 {JSONException -> 0x00c3, blocks: (B:3:0x0005, B:5:0x000d, B:6:0x0014, B:8:0x001c, B:9:0x0023, B:14:0x002d, B:23:0x0049, B:25:0x0051, B:26:0x0058, B:28:0x005c, B:29:0x0065, B:31:0x0071, B:32:0x0076, B:34:0x007a, B:36:0x0080, B:37:0x008b, B:39:0x0091, B:40:0x009f, B:41:0x00a4, B:43:0x00b3, B:44:0x00bc), top: B:47:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject zza() {
        /*
            r5 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = r5.zza     // Catch: org.json.JSONException -> Lc3
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> Lc3
            if (r1 != 0) goto L14
            java.lang.String r1 = "id"
            java.lang.String r2 = r5.zza     // Catch: org.json.JSONException -> Lc3
            r0.put(r1, r2)     // Catch: org.json.JSONException -> Lc3
        L14:
            java.lang.String r1 = r5.zzb     // Catch: org.json.JSONException -> Lc3
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> Lc3
            if (r1 != 0) goto L23
            java.lang.String r1 = "entity"
            java.lang.String r2 = r5.zzb     // Catch: org.json.JSONException -> Lc3
            r0.put(r1, r2)     // Catch: org.json.JSONException -> Lc3
        L23:
            int r1 = r5.zzc     // Catch: org.json.JSONException -> Lc3
            java.lang.String r2 = "queueType"
            switch(r1) {
                case 1: goto L46;
                case 2: goto L43;
                case 3: goto L40;
                case 4: goto L3d;
                case 5: goto L3a;
                case 6: goto L37;
                case 7: goto L34;
                case 8: goto L31;
                case 9: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L49
        L2b:
            java.lang.String r1 = "MOVIE"
        L2d:
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lc3
            goto L49
        L31:
            java.lang.String r1 = "LIVE_TV"
            goto L2d
        L34:
            java.lang.String r1 = "VIDEO_PLAYLIST"
            goto L2d
        L37:
            java.lang.String r1 = "TV_SERIES"
            goto L2d
        L3a:
            java.lang.String r1 = "PODCAST_SERIES"
            goto L2d
        L3d:
            java.lang.String r1 = "RADIO_STATION"
            goto L2d
        L40:
            java.lang.String r1 = "AUDIOBOOK"
            goto L2d
        L43:
            java.lang.String r1 = "PLAYLIST"
            goto L2d
        L46:
            java.lang.String r1 = "ALBUM"
            goto L2d
        L49:
            java.lang.String r1 = r5.zzd     // Catch: org.json.JSONException -> Lc3
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: org.json.JSONException -> Lc3
            if (r1 != 0) goto L58
            java.lang.String r1 = "name"
            java.lang.String r2 = r5.zzd     // Catch: org.json.JSONException -> Lc3
            r0.put(r1, r2)     // Catch: org.json.JSONException -> Lc3
        L58:
            com.google.android.gms.cast.MediaQueueContainerMetadata r1 = r5.zze     // Catch: org.json.JSONException -> Lc3
            if (r1 == 0) goto L65
            java.lang.String r2 = "containerMetadata"
            org.json.JSONObject r1 = r1.zza()     // Catch: org.json.JSONException -> Lc3
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lc3
        L65:
            int r1 = r5.zzf     // Catch: org.json.JSONException -> Lc3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)     // Catch: org.json.JSONException -> Lc3
            java.lang.String r1 = com.google.android.gms.cast.internal.media.MediaCommon.zza(r1)     // Catch: org.json.JSONException -> Lc3
            if (r1 == 0) goto L76
            java.lang.String r2 = "repeatMode"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lc3
        L76:
            java.util.List r1 = r5.zzg     // Catch: org.json.JSONException -> Lc3
            if (r1 == 0) goto La4
            boolean r1 = r1.isEmpty()     // Catch: org.json.JSONException -> Lc3
            if (r1 != 0) goto La4
            org.json.JSONArray r1 = new org.json.JSONArray     // Catch: org.json.JSONException -> Lc3
            r1.<init>()     // Catch: org.json.JSONException -> Lc3
            java.util.List r2 = r5.zzg     // Catch: org.json.JSONException -> Lc3
            java.util.Iterator r2 = r2.iterator()     // Catch: org.json.JSONException -> Lc3
        L8b:
            boolean r3 = r2.hasNext()     // Catch: org.json.JSONException -> Lc3
            if (r3 == 0) goto L9f
            java.lang.Object r3 = r2.next()     // Catch: org.json.JSONException -> Lc3
            com.google.android.gms.cast.MediaQueueItem r3 = (com.google.android.gms.cast.MediaQueueItem) r3     // Catch: org.json.JSONException -> Lc3
            org.json.JSONObject r3 = r3.toJson()     // Catch: org.json.JSONException -> Lc3
            r1.put(r3)     // Catch: org.json.JSONException -> Lc3
            goto L8b
        L9f:
            java.lang.String r2 = "items"
            r0.put(r2, r1)     // Catch: org.json.JSONException -> Lc3
        La4:
            java.lang.String r1 = "startIndex"
            int r2 = r5.zzh     // Catch: org.json.JSONException -> Lc3
            r0.put(r1, r2)     // Catch: org.json.JSONException -> Lc3
            long r1 = r5.zzi     // Catch: org.json.JSONException -> Lc3
            r3 = -1
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto Lbc
            java.lang.String r3 = "startTime"
            double r1 = com.google.android.gms.cast.internal.CastUtils.millisecToSec(r1)     // Catch: org.json.JSONException -> Lc3
            r0.put(r3, r1)     // Catch: org.json.JSONException -> Lc3
        Lbc:
            java.lang.String r1 = "shuffle"
            boolean r2 = r5.zzj     // Catch: org.json.JSONException -> Lc3
            r0.put(r1, r2)     // Catch: org.json.JSONException -> Lc3
        Lc3:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.cast.MediaQueueData.zza():org.json.JSONObject");
    }

    public final boolean zzk() {
        return this.zzj;
    }
}
