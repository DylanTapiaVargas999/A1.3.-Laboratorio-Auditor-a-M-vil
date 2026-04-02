package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Pair;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzfw;
import com.google.android.gms.internal.measurement.zzgg;
import com.google.android.gms.measurement.internal.zzju;
import com.sonyericsson.music.common.DBUtils;
import com.sonyericsson.music.common.SettingsStore;
import com.sonyericsson.music.landingpage.provider.RecentlyPlayedStore;
import com.sonyericsson.music.metadata.provider.MusicInfoStore;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzap extends zzpf {
    private final zzax zzm;
    private final zzot zzn;
    private static final String[] zzb = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    static final String[] zza = {"associated_row_id", "ALTER TABLE upload_queue ADD COLUMN associated_row_id INTEGER;", "last_upload_timestamp", "ALTER TABLE upload_queue ADD COLUMN last_upload_timestamp INTEGER;"};
    private static final String[] zzc = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    private static final String[] zzd = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;", "session_stitching_token_hash", "ALTER TABLE apps ADD COLUMN session_stitching_token_hash INTEGER;", "ad_services_version", "ALTER TABLE apps ADD COLUMN ad_services_version INTEGER;", "unmatched_first_open_without_ad_id", "ALTER TABLE apps ADD COLUMN unmatched_first_open_without_ad_id INTEGER;", "npa_metadata_value", "ALTER TABLE apps ADD COLUMN npa_metadata_value INTEGER;", "attribution_eligibility_status", "ALTER TABLE apps ADD COLUMN attribution_eligibility_status INTEGER;", "sgtm_preview_key", "ALTER TABLE apps ADD COLUMN sgtm_preview_key TEXT;", "dma_consent_state", "ALTER TABLE apps ADD COLUMN dma_consent_state INTEGER;", "daily_realtime_dcu_count", "ALTER TABLE apps ADD COLUMN daily_realtime_dcu_count INTEGER;", "bundle_delivery_index", "ALTER TABLE apps ADD COLUMN bundle_delivery_index INTEGER;", "serialized_npa_metadata", "ALTER TABLE apps ADD COLUMN serialized_npa_metadata TEXT;", "unmatched_pfo", "ALTER TABLE apps ADD COLUMN unmatched_pfo INTEGER;", "unmatched_uwa", "ALTER TABLE apps ADD COLUMN unmatched_uwa INTEGER;", "ad_campaign_info", "ALTER TABLE apps ADD COLUMN ad_campaign_info BLOB;", "daily_registered_triggers_count", "ALTER TABLE apps ADD COLUMN daily_registered_triggers_count INTEGER;", "client_upload_eligibility", "ALTER TABLE apps ADD COLUMN client_upload_eligibility INTEGER;"};
    private static final String[] zze = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    private static final String[] zzf = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", MusicInfoStore.CloudFiles.Columns.METADATA_RETRY_COUNT, "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    private static final String[] zzh = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] zzi = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] zzj = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    private static final String[] zzk = {"consent_source", "ALTER TABLE consent_settings ADD COLUMN consent_source INTEGER;", "dma_consent_settings", "ALTER TABLE consent_settings ADD COLUMN dma_consent_settings TEXT;", "storage_consent_at_bundling", "ALTER TABLE consent_settings ADD COLUMN storage_consent_at_bundling TEXT;"};
    private static final String[] zzl = {"idempotent", "CREATE INDEX IF NOT EXISTS trigger_uris_index ON trigger_uris (app_id);"};

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzap(zzpk zzpkVar) {
        super(zzpkVar);
        this.zzn = new zzot(zzb());
        this.zzm = new zzax(this, zza(), "google_app_measurement.db");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long zza(String str, String[] strArr, long j) {
        Cursor cursor = null;
        try {
            try {
                cursor = f_().rawQuery(str, strArr);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return j;
                }
                long j2 = cursor.getLong(0);
                cursor.close();
                return j2;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    private final zzpu zza(String str, long j, byte[] bArr, String str2, String str3, int i, int i2, long j2, long j3, long j4) {
        zzmf zzmfVar;
        if (TextUtils.isEmpty(str2)) {
            zzj().zzc().zza("Upload uri is null or empty. Destination is unknown. Dropping batch. ");
            return null;
        }
        try {
            zzgg.zzj.zza zzaVar = (zzgg.zzj.zza) zzpz.zza(zzgg.zzj.zzb(), bArr);
            zzmf[] values = zzmf.values();
            int length = values.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    zzmfVar = zzmf.UNKNOWN;
                    break;
                }
                zzmfVar = values[i3];
                if (zzmfVar.zza() == i) {
                    break;
                }
                i3++;
            }
            if (zzmfVar != zzmf.GOOGLE_SIGNAL && zzmfVar != zzmf.GOOGLE_SIGNAL_PENDING && i2 > 0) {
                ArrayList arrayList = new ArrayList();
                for (zzgg.zzk zzkVar : zzaVar.zzd()) {
                    zzgg.zzk.zza zzch = zzkVar.zzch();
                    zzch.zzi(i2);
                    arrayList.add((zzgg.zzk) ((com.google.android.gms.internal.measurement.zzki) zzch.zzaj()));
                }
                zzaVar.zzb();
                zzaVar.zza(arrayList);
            }
            HashMap hashMap = new HashMap();
            if (str3 != null) {
                String[] split = str3.split("\r\n");
                int length2 = split.length;
                int i4 = 0;
                while (true) {
                    if (i4 >= length2) {
                        break;
                    }
                    String str4 = split[i4];
                    if (str4.isEmpty()) {
                        break;
                    }
                    String[] split2 = str4.split("=", 2);
                    if (split2.length != 2) {
                        zzj().zzg().zza("Invalid upload header: ", str4);
                        break;
                    }
                    hashMap.put(split2[0], split2[1]);
                    i4++;
                }
            }
            return new zzpx().zzd(j).zza((zzgg.zzj) ((com.google.android.gms.internal.measurement.zzki) zzaVar.zzaj())).zza(str2).zza(hashMap).zza(zzmfVar).zzb(j2).zza(j3).zzc(j4).zza(i2).zza();
        } catch (IOException e) {
            zzj().zzg().zza("Failed to queued MeasurementBatch from upload_queue. appId", str, e);
            return null;
        }
    }

    private final Object zza(Cursor cursor, int i) {
        int type = cursor.getType(i);
        if (type == 0) {
            zzj().zzg().zza("Loaded invalid null value from database");
            return null;
        } else if (type != 1) {
            if (type != 2) {
                if (type != 3) {
                    if (type != 4) {
                        zzj().zzg().zza("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
                        return null;
                    }
                    zzj().zzg().zza("Loaded invalid blob type value, ignoring it");
                    return null;
                }
                return cursor.getString(i);
            }
            return Double.valueOf(cursor.getDouble(i));
        } else {
            return Long.valueOf(cursor.getLong(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object zza(java.lang.String r3, java.lang.String[] r4, com.google.android.gms.measurement.internal.zzay r5) {
        /*
            r2 = this;
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r2.f_()     // Catch: java.lang.Throwable -> L2d android.database.sqlite.SQLiteException -> L2f
            android.database.Cursor r3 = r1.rawQuery(r3, r4)     // Catch: java.lang.Throwable -> L2d android.database.sqlite.SQLiteException -> L2f
            boolean r4 = r3.moveToFirst()     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L23
            if (r4 != 0) goto L25
            com.google.android.gms.measurement.internal.zzhc r4 = r2.zzj()     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L23
            com.google.android.gms.measurement.internal.zzhe r4 = r4.zzq()     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L23
            java.lang.String r5 = "No data found"
            r4.zza(r5)     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L23
            r3.close()
            return r0
        L20:
            r4 = move-exception
            r0 = r3
            goto L44
        L23:
            r4 = move-exception
            goto L31
        L25:
            java.lang.Object r4 = r5.zza(r3)     // Catch: java.lang.Throwable -> L20 android.database.sqlite.SQLiteException -> L23
            r3.close()
            return r4
        L2d:
            r4 = move-exception
            goto L44
        L2f:
            r4 = move-exception
            r3 = r0
        L31:
            com.google.android.gms.measurement.internal.zzhc r5 = r2.zzj()     // Catch: java.lang.Throwable -> L20
            com.google.android.gms.measurement.internal.zzhe r5 = r5.zzg()     // Catch: java.lang.Throwable -> L20
            java.lang.String r1 = "Error querying database."
            r5.zza(r1, r4)     // Catch: java.lang.Throwable -> L20
            if (r3 == 0) goto L43
            r3.close()
        L43:
            return r0
        L44:
            if (r0 == 0) goto L49
            r0.close()
        L49:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zza(java.lang.String, java.lang.String[], com.google.android.gms.measurement.internal.zzay):java.lang.Object");
    }

    private final String zza(String str, String[] strArr, String str2) {
        Cursor cursor = null;
        try {
            try {
                cursor = f_().rawQuery(str, strArr);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return str2;
                }
                String string = cursor.getString(0);
                cursor.close();
                return string;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    private static void zza(ContentValues contentValues, String str, Object obj) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(obj);
        if (obj instanceof String) {
            contentValues.put(str, (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put(str, (Long) obj);
        } else if (!(obj instanceof Double)) {
            throw new IllegalArgumentException("Invalid value type");
        } else {
            contentValues.put(str, (Double) obj);
        }
    }

    private final void zza(String str, zzbf zzbfVar) {
        Preconditions.checkNotNull(zzbfVar);
        zzv();
        zzam();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzbfVar.zza);
        contentValues.put("name", zzbfVar.zzb);
        contentValues.put("lifetime_count", Long.valueOf(zzbfVar.zzc));
        contentValues.put("current_bundle_count", Long.valueOf(zzbfVar.zzd));
        contentValues.put("last_fire_timestamp", Long.valueOf(zzbfVar.zzf));
        contentValues.put("last_bundled_timestamp", Long.valueOf(zzbfVar.zzg));
        contentValues.put("last_bundled_day", zzbfVar.zzh);
        contentValues.put("last_sampled_complex_event_id", zzbfVar.zzi);
        contentValues.put("last_sampling_rate", zzbfVar.zzj);
        contentValues.put("current_session_count", Long.valueOf(zzbfVar.zze));
        Boolean bool = zzbfVar.zzk;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (f_().insertWithOnConflict(str, null, contentValues, 5) == -1) {
                zzj().zzg().zza("Failed to insert/update event aggregates (got -1). appId", zzhc.zza(zzbfVar.zza));
            }
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing event aggregates. appId", zzhc.zza(zzbfVar.zza), e);
        }
    }

    private final void zza(String str, String str2, ContentValues contentValues) {
        try {
            SQLiteDatabase f_ = f_();
            String asString = contentValues.getAsString(str2);
            if (asString == null) {
                zzj().zzm().zza("Value of the primary key is not set.", zzhc.zza(str2));
                return;
            }
            if (f_.update(str, contentValues, str2 + DBUtils.WHERE_QUESTION, new String[]{asString}) == 0 && f_.insertWithOnConflict(str, null, contentValues, 5) == -1) {
                zzj().zzg().zza("Failed to insert/update table (got -1). key", zzhc.zza(str), zzhc.zza(str2));
            }
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing into table. key", zzhc.zza(str), zzhc.zza(str2), e);
        }
    }

    private final boolean zza(long j, zzbg zzbgVar, long j2, boolean z) {
        zzv();
        zzam();
        Preconditions.checkNotNull(zzbgVar);
        Preconditions.checkNotEmpty(zzbgVar.zza);
        byte[] zzce = h_().zza(zzbgVar).zzce();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzbgVar.zza);
        contentValues.put("name", zzbgVar.zzb);
        contentValues.put(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_TIMESTAMP, Long.valueOf(zzbgVar.zzd));
        contentValues.put("metadata_fingerprint", Long.valueOf(j2));
        contentValues.put(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_DATA, zzce);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            long update = f_().update("raw_events", contentValues, "rowid = ?", new String[]{String.valueOf(j)});
            if (update != 1) {
                zzj().zzg().zza("Failed to update raw event. appId, updatedRows", zzhc.zza(zzbgVar.zza), Long.valueOf(update));
                return false;
            }
            return true;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error updating raw event. appId", zzhc.zza(zzbgVar.zza), e);
            return false;
        }
    }

    private final boolean zza(String str, int i, zzfw.zzb zzbVar) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzbVar);
        if (zzbVar.zzf().isEmpty()) {
            zzj().zzr().zza("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", zzhc.zza(str), Integer.valueOf(i), String.valueOf(zzbVar.zzl() ? Integer.valueOf(zzbVar.zzb()) : null));
            return false;
        }
        byte[] zzce = zzbVar.zzce();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i));
        contentValues.put("filter_id", zzbVar.zzl() ? Integer.valueOf(zzbVar.zzb()) : null);
        contentValues.put("event_name", zzbVar.zzf());
        contentValues.put("session_scoped", zzbVar.zzm() ? Boolean.valueOf(zzbVar.zzj()) : null);
        contentValues.put(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_DATA, zzce);
        try {
            if (f_().insertWithOnConflict("event_filters", null, contentValues, 5) == -1) {
                zzj().zzg().zza("Failed to insert event filter (got -1). appId", zzhc.zza(str));
                return true;
            }
            return true;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing event filter. appId", zzhc.zza(str), e);
            return false;
        }
    }

    private final boolean zza(String str, int i, zzfw.zze zzeVar) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzeVar);
        if (zzeVar.zze().isEmpty()) {
            zzj().zzr().zza("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", zzhc.zza(str), Integer.valueOf(i), String.valueOf(zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null));
            return false;
        }
        byte[] zzce = zzeVar.zzce();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i));
        contentValues.put("filter_id", zzeVar.zzi() ? Integer.valueOf(zzeVar.zza()) : null);
        contentValues.put("property_name", zzeVar.zze());
        contentValues.put("session_scoped", zzeVar.zzj() ? Boolean.valueOf(zzeVar.zzh()) : null);
        contentValues.put(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_DATA, zzce);
        try {
            if (f_().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                zzj().zzg().zza("Failed to insert property filter (got -1). appId", zzhc.zza(str));
                return false;
            }
            return true;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing property filter. appId", zzhc.zza(str), e);
            return false;
        }
    }

    private final String zzap() {
        long currentTimeMillis = zzb().currentTimeMillis();
        Locale locale = Locale.US;
        zzmf zzmfVar = zzmf.GOOGLE_SIGNAL;
        Integer valueOf = Integer.valueOf(zzmfVar.zza());
        Long valueOf2 = Long.valueOf(currentTimeMillis);
        Long l = (Long) zzbl.zzar.zza(null);
        l.longValue();
        String format = String.format(locale, "(upload_type = %d AND ABS(creation_timestamp - %d) > %d)", valueOf, valueOf2, l);
        String format2 = String.format(locale, "(upload_type != %d AND ABS(creation_timestamp - %d) > %d)", Integer.valueOf(zzmfVar.zza()), Long.valueOf(currentTimeMillis), Long.valueOf(zzak.zzm()));
        return "(" + format + " OR " + format2 + ")";
    }

    private final long zzb(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = f_().rawQuery(str, strArr);
                if (rawQuery.moveToFirst()) {
                    long j = rawQuery.getLong(0);
                    rawQuery.close();
                    return j;
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e) {
                zzj().zzg().zza("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    private final zzgg.zzk zzb(String str, long j) {
        zzgg.zzk zzkVar;
        Cursor cursor = null;
        try {
            try {
                Cursor query = f_().query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{str, Long.toString(j)}, null, null, "rowid", "2");
                try {
                    try {
                        if (!query.moveToFirst()) {
                            zzj().zzg().zza("Raw event metadata record is missing. appId", zzhc.zza(str));
                            query.close();
                            return null;
                        }
                        try {
                            zzgg.zzk zzkVar2 = (zzgg.zzk) ((com.google.android.gms.internal.measurement.zzki) ((zzgg.zzk.zza) zzpz.zza(zzgg.zzk.zzx(), query.getBlob(0))).zzaj());
                            try {
                                if (query.moveToNext()) {
                                    zzj().zzr().zza("Get multiple raw event metadata records, expected one. appId", zzhc.zza(str));
                                }
                                query.close();
                                query.close();
                                return zzkVar2;
                            } catch (SQLiteException e) {
                                cursor = query;
                                zzkVar = zzkVar2;
                                e = e;
                                zzj().zzg().zza("Data loss. Error selecting raw event. appId", zzhc.zza(str), e);
                                if (cursor != null) {
                                    cursor.close();
                                }
                                return zzkVar;
                            }
                        } catch (IOException e2) {
                            zzj().zzg().zza("Data loss. Failed to merge raw event metadata. appId", zzhc.zza(str), e2);
                            query.close();
                            return null;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        cursor = query;
                        zzkVar = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = query;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e4) {
                e = e4;
                zzkVar = null;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static String zzb(List list) {
        return list.isEmpty() ? GoogleAnalyticsConstants.EMPTY_LABEL : String.format(" AND (upload_type IN (%s))", TextUtils.join(", ", list));
    }

    private final boolean zzb(String str, List list) {
        Preconditions.checkNotEmpty(str);
        zzam();
        zzv();
        SQLiteDatabase f_ = f_();
        try {
            long zzb2 = zzb("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int max = Math.max(0, Math.min(2000, zze().zzb(str, zzbl.zzat)));
            if (zzb2 <= max) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                Integer num = (Integer) list.get(i);
                if (num == null) {
                    return false;
                }
                arrayList.add(Integer.toString(num.intValue()));
            }
            StringBuilder sb = new StringBuilder("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
            sb.append("(" + TextUtils.join(",", arrayList) + ")");
            sb.append(" order by rowid desc limit -1 offset ?)");
            return f_.delete("audience_filter_values", sb.toString(), new String[]{str, Integer.toString(max)}) > 0;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Database error querying filters. appId", zzhc.zza(str), e);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.google.android.gms.measurement.internal.zzbf zzc(java.lang.String r29, java.lang.String r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zzc(java.lang.String, java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.zzbf");
    }

    private final void zzj(String str, String str2) {
        Preconditions.checkNotEmpty(str2);
        zzv();
        zzam();
        try {
            f_().delete(str, "app_id=?", new String[]{str2});
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error deleting snapshot. appId", zzhc.zza(str2), e);
        }
    }

    private final int zzr(String str) {
        Preconditions.checkNotEmpty(str);
        zzv();
        zzam();
        try {
            int zzb2 = zze().zzb(str, zzbl.zzz);
            if (zzb2 <= 0) {
                return 0;
            }
            return f_().delete("upload_queue", "rowid in (SELECT rowid FROM upload_queue WHERE app_id=? ORDER BY rowid DESC LIMIT -1 OFFSET ?)", new String[]{str, String.valueOf(zzb2)});
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error deleting over the limit queued batches. appId", zzhc.zza(str), e);
            return 0;
        }
    }

    public final long c_() {
        Cursor cursor = null;
        try {
            try {
                cursor = f_().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return -1L;
                }
                long j = cursor.getLong(0);
                cursor.close();
                return j;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error querying raw events", e);
                if (cursor != null) {
                    cursor.close();
                }
                return -1L;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final long d_() {
        return zza("select max(bundle_end_timestamp) from queue", (String[]) null, 0L);
    }

    public final long e_() {
        return zza("select max(timestamp) from raw_events", (String[]) null, 0L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final SQLiteDatabase f_() {
        zzv();
        try {
            return this.zzm.getWritableDatabase();
        } catch (SQLiteException e) {
            zzj().zzr().zza("Error opening database", e);
            throw e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String g_() {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.f_()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L22 android.database.sqlite.SQLiteException -> L27
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1c
            if (r2 == 0) goto L1e
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch: java.lang.Throwable -> L1a android.database.sqlite.SQLiteException -> L1c
            r0.close()
            return r1
        L1a:
            r1 = move-exception
            goto L3c
        L1c:
            r2 = move-exception
            goto L29
        L1e:
            r0.close()
            return r1
        L22:
            r0 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
            goto L3c
        L27:
            r2 = move-exception
            r0 = r1
        L29:
            com.google.android.gms.measurement.internal.zzhc r3 = r6.zzj()     // Catch: java.lang.Throwable -> L1a
            com.google.android.gms.measurement.internal.zzhe r3 = r3.zzg()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.zza(r4, r2)     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L3b
            r0.close()
        L3b:
            return r1
        L3c:
            if (r0 == 0) goto L41
            r0.close()
        L41:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.g_():java.lang.String");
    }

    public final int zza(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzv();
        zzam();
        try {
            return f_().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error deleting conditional property", zzhc.zza(str), zzi().zzc(str2), e);
            return 0;
        }
    }

    public final long zza(zzgg.zzk zzkVar) {
        zzv();
        zzam();
        Preconditions.checkNotNull(zzkVar);
        Preconditions.checkNotEmpty(zzkVar.zzab());
        byte[] zzce = zzkVar.zzce();
        long zza2 = h_().zza(zzce);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzkVar.zzab());
        contentValues.put("metadata_fingerprint", Long.valueOf(zza2));
        contentValues.put("metadata", zzce);
        try {
            f_().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return zza2;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing raw event metadata. appId", zzhc.zza(zzkVar.zzab()), e);
            throw e;
        }
    }

    public final long zza(String str) {
        Preconditions.checkNotEmpty(str);
        zzv();
        zzam();
        try {
            return f_().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, zze().zzb(str, zzbl.zzp))))});
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error deleting over the limit events. appId", zzhc.zza(str), e);
            return 0L;
        }
    }

    public final long zza(String str, zzgg.zzj zzjVar, String str2, Map map, zzmf zzmfVar, Long l) {
        int delete;
        zzv();
        zzam();
        Preconditions.checkNotNull(zzjVar);
        Preconditions.checkNotEmpty(str);
        if (zze().zza(zzbl.zzcl)) {
            zzv();
            zzam();
            if (zzab()) {
                long zza2 = zzo().zzb.zza();
                long elapsedRealtime = zzb().elapsedRealtime();
                if (Math.abs(elapsedRealtime - zza2) > zzak.zzo()) {
                    zzo().zzb.zza(elapsedRealtime);
                    zzv();
                    zzam();
                    if (zzab() && (delete = f_().delete("upload_queue", zzap(), new String[0])) > 0) {
                        zzj().zzq().zza("Deleted stale MeasurementBatch rows from upload_queue. rowsDeleted", Integer.valueOf(delete));
                    }
                    if (zze().zza(zzbl.zzco)) {
                        zzr(str);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                arrayList.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
            }
            byte[] zzce = zzjVar.zzce();
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("measurement_batch", zzce);
            contentValues.put("upload_uri", str2);
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            if (size > 0) {
                sb.append((CharSequence) arrayList.get(0));
                int i = 1;
                while (i < size) {
                    sb.append((CharSequence) "\r\n");
                    Object obj = arrayList.get(i);
                    i++;
                    sb.append((CharSequence) obj);
                }
            }
            contentValues.put("upload_headers", sb.toString());
            contentValues.put("upload_type", Integer.valueOf(zzmfVar.zza()));
            contentValues.put("creation_timestamp", Long.valueOf(zzb().currentTimeMillis()));
            contentValues.put(MusicInfoStore.CloudFiles.Columns.METADATA_RETRY_COUNT, (Integer) 0);
            if (l != null) {
                contentValues.put("associated_row_id", l);
            }
            try {
                long insert = f_().insert("upload_queue", null, contentValues);
                if (insert == -1) {
                    zzj().zzg().zza("Failed to insert MeasurementBatch (got -1) to upload_queue. appId", str);
                }
                return insert;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error storing MeasurementBatch to upload_queue. appId", str, e);
                return -1L;
            }
        }
        return -1L;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0036: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:10:0x0036 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.util.Pair zza(java.lang.String r8, java.lang.Long r9) {
        /*
            r7 = this;
            r7.zzv()
            r7.zzam()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r7.f_()     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L78
            java.lang.String r2 = "select main_event, children_to_process from main_event_params where app_id=? and event_id=?"
            r3 = 2
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L78
            r4 = 0
            r3[r4] = r8     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L78
            java.lang.String r5 = java.lang.String.valueOf(r9)     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L78
            r6 = 1
            r3[r6] = r5     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L78
            android.database.Cursor r1 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> L76 android.database.sqlite.SQLiteException -> L78
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38
            if (r2 != 0) goto L3a
            com.google.android.gms.measurement.internal.zzhc r8 = r7.zzj()     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38
            com.google.android.gms.measurement.internal.zzhe r8 = r8.zzq()     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38
            java.lang.String r9 = "Main event not found"
            r8.zza(r9)     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38
            r1.close()
            return r0
        L35:
            r8 = move-exception
            r0 = r1
            goto L8d
        L38:
            r8 = move-exception
            goto L7a
        L3a:
            byte[] r2 = r1.getBlob(r4)     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38
            long r3 = r1.getLong(r6)     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38
            com.google.android.gms.internal.measurement.zzgg$zzf$zza r4 = com.google.android.gms.internal.measurement.zzgg.zzf.zze()     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38 java.io.IOException -> L60
            com.google.android.gms.internal.measurement.zzlq r2 = com.google.android.gms.measurement.internal.zzpz.zza(r4, r2)     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38 java.io.IOException -> L60
            com.google.android.gms.internal.measurement.zzgg$zzf$zza r2 = (com.google.android.gms.internal.measurement.zzgg.zzf.zza) r2     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38 java.io.IOException -> L60
            com.google.android.gms.internal.measurement.zzlr r2 = r2.zzaj()     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38 java.io.IOException -> L60
            com.google.android.gms.internal.measurement.zzki r2 = (com.google.android.gms.internal.measurement.zzki) r2     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38 java.io.IOException -> L60
            com.google.android.gms.internal.measurement.zzgg$zzf r2 = (com.google.android.gms.internal.measurement.zzgg.zzf) r2     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38 java.io.IOException -> L60
            android.util.Pair r8 = android.util.Pair.create(r2, r3)     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38
            r1.close()
            return r8
        L60:
            r2 = move-exception
            com.google.android.gms.measurement.internal.zzhc r3 = r7.zzj()     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38
            com.google.android.gms.measurement.internal.zzhe r3 = r3.zzg()     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38
            java.lang.String r4 = "Failed to merge main event. appId, eventId"
            java.lang.Object r8 = com.google.android.gms.measurement.internal.zzhc.zza(r8)     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38
            r3.zza(r4, r8, r9, r2)     // Catch: java.lang.Throwable -> L35 android.database.sqlite.SQLiteException -> L38
            r1.close()
            return r0
        L76:
            r8 = move-exception
            goto L8d
        L78:
            r8 = move-exception
            r1 = r0
        L7a:
            com.google.android.gms.measurement.internal.zzhc r9 = r7.zzj()     // Catch: java.lang.Throwable -> L35
            com.google.android.gms.measurement.internal.zzhe r9 = r9.zzg()     // Catch: java.lang.Throwable -> L35
            java.lang.String r2 = "Error selecting main event"
            r9.zza(r2, r8)     // Catch: java.lang.Throwable -> L35
            if (r1 == 0) goto L8c
            r1.close()
        L8c:
            return r0
        L8d:
            if (r0 == 0) goto L92
            r0.close()
        L92:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zza(java.lang.String, java.lang.Long):android.util.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzau zza(long r23, java.lang.String r25, long r26, boolean r28, boolean r29, boolean r30, boolean r31, boolean r32, boolean r33, boolean r34) {
        /*
            Method dump skipped, instructions count: 370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zza(long, java.lang.String, long, boolean, boolean, boolean, boolean, boolean, boolean, boolean):com.google.android.gms.measurement.internal.zzau");
    }

    public final zzau zza(long j, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        return zza(j, str, 1L, false, false, z3, false, z5, z6, z7);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzpu zza(long r36) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zza(long):com.google.android.gms.measurement.internal.zzpu");
    }

    public final List zza(String str, int i, int i2) {
        zzhe zzg;
        String str2;
        Object zza2;
        byte[] zzc2;
        long j;
        long j2;
        zzv();
        zzam();
        int i3 = 1;
        Preconditions.checkArgument(i > 0);
        Preconditions.checkArgument(i2 > 0);
        Preconditions.checkNotEmpty(str);
        Cursor cursor = null;
        try {
            try {
                Cursor query = f_().query("queue", new String[]{"rowid", RecentlyPlayedStore.Columns.RECENTLY_PLAYED_DATA, MusicInfoStore.CloudFiles.Columns.METADATA_RETRY_COUNT}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i));
                if (!query.moveToFirst()) {
                    List emptyList = Collections.emptyList();
                    query.close();
                    return emptyList;
                }
                ArrayList arrayList = new ArrayList();
                int i4 = 0;
                while (true) {
                    long j3 = query.getLong(0);
                    try {
                        zzc2 = h_().zzc(query.getBlob(i3));
                    } catch (IOException e) {
                        e = e;
                        zzg = zzj().zzg();
                        str2 = "Failed to unzip queued bundle. appId";
                        zza2 = zzhc.zza(str);
                    }
                    if (!arrayList.isEmpty() && zzc2.length + i4 > i2) {
                        break;
                    }
                    try {
                        zzgg.zzk.zza zzaVar = (zzgg.zzk.zza) zzpz.zza(zzgg.zzk.zzx(), zzc2);
                        if (!arrayList.isEmpty()) {
                            zzgg.zzk zzkVar = (zzgg.zzk) ((Pair) arrayList.get(0)).first;
                            zzgg.zzk zzkVar2 = (zzgg.zzk) ((com.google.android.gms.internal.measurement.zzki) zzaVar.zzaj());
                            if (!zzkVar.zzag().equals(zzkVar2.zzag()) || !zzkVar.zzaf().equals(zzkVar2.zzaf()) || zzkVar.zzaw() != zzkVar2.zzaw() || !zzkVar.zzah().equals(zzkVar2.zzah())) {
                                break;
                            }
                            Iterator<zzgg.zzp> it = zzkVar.zzau().iterator();
                            while (true) {
                                j = -1;
                                if (!it.hasNext()) {
                                    j2 = -1;
                                    break;
                                }
                                zzgg.zzp next = it.next();
                                if ("_npa".equals(next.zzg())) {
                                    j2 = next.zzc();
                                    break;
                                }
                            }
                            Iterator<zzgg.zzp> it2 = zzkVar2.zzau().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                zzgg.zzp next2 = it2.next();
                                if ("_npa".equals(next2.zzg())) {
                                    j = next2.zzc();
                                    break;
                                }
                            }
                            if (j2 != j) {
                                break;
                            }
                        }
                        if (!query.isNull(2)) {
                            zzaVar.zzi(query.getInt(2));
                        }
                        i4 += zzc2.length;
                        arrayList.add(Pair.create((zzgg.zzk) ((com.google.android.gms.internal.measurement.zzki) zzaVar.zzaj()), Long.valueOf(j3)));
                    } catch (IOException e2) {
                        e = e2;
                        zzg = zzj().zzg();
                        str2 = "Failed to merge queued bundle. appId";
                        zza2 = zzhc.zza(str);
                        zzg.zza(str2, zza2, e);
                        if (query.moveToNext()) {
                            break;
                        }
                        i3 = 1;
                        query.close();
                        return arrayList;
                    }
                    if (query.moveToNext() || i4 > i2) {
                        break;
                        break;
                    }
                    i3 = 1;
                }
                query.close();
                return arrayList;
            } catch (SQLiteException e3) {
                zzj().zzg().zza("Error querying bundles. appId", zzhc.zza(str), e3);
                List emptyList2 = Collections.emptyList();
                if (0 != 0) {
                    cursor.close();
                }
                return emptyList2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0103  */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.measurement.internal.zzgi] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.database.Cursor] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List zza(java.lang.String r34, com.google.android.gms.measurement.internal.zzpb r35, int r36) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zza(java.lang.String, com.google.android.gms.measurement.internal.zzpb, int):java.util.List");
    }

    public final List zza(String str, String str2, String str3) {
        Preconditions.checkNotEmpty(str);
        zzv();
        zzam();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(str3 + "*");
            sb.append(" and name glob ?");
        }
        return zza(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x008a, code lost:
        zzj().zzg().zza("Read more than the max allowed conditional properties, ignoring extra", 1000);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List zza(java.lang.String r40, java.lang.String[] r41) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zza(java.lang.String, java.lang.String[]):java.util.List");
    }

    public final void zza(zzbf zzbfVar) {
        zza("events", zzbfVar);
    }

    public final void zza(zzg zzgVar, boolean z, boolean z2) {
        Preconditions.checkNotNull(zzgVar);
        zzv();
        zzam();
        String zzac = zzgVar.zzac();
        Preconditions.checkNotNull(zzac);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzac);
        if (z) {
            contentValues.put("app_instance_id", (String) null);
        } else if (this.zzg.zzb(zzac).zza(zzju.zza.ANALYTICS_STORAGE)) {
            contentValues.put("app_instance_id", zzgVar.zzad());
        }
        contentValues.put("gmp_app_id", zzgVar.zzah());
        if (this.zzg.zzb(zzac).zza(zzju.zza.AD_STORAGE)) {
            contentValues.put("resettable_device_id_hash", zzgVar.zzaj());
        }
        contentValues.put("last_bundle_index", Long.valueOf(zzgVar.zzt()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(zzgVar.zzu()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(zzgVar.zzs()));
        contentValues.put("app_version", zzgVar.zzaf());
        contentValues.put("app_store", zzgVar.zzae());
        contentValues.put("gmp_version", Long.valueOf(zzgVar.zzq()));
        contentValues.put("dev_cert_hash", Long.valueOf(zzgVar.zzn()));
        contentValues.put("measurement_enabled", Boolean.valueOf(zzgVar.zzar()));
        contentValues.put("day", Long.valueOf(zzgVar.zzm()));
        contentValues.put("daily_public_events_count", Long.valueOf(zzgVar.zzk()));
        contentValues.put("daily_events_count", Long.valueOf(zzgVar.zzj()));
        contentValues.put("daily_conversions_count", Long.valueOf(zzgVar.zzh()));
        contentValues.put("config_fetched_time", Long.valueOf(zzgVar.zzg()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(zzgVar.zzp()));
        contentValues.put("app_version_int", Long.valueOf(zzgVar.zze()));
        contentValues.put("firebase_instance_id", zzgVar.zzag());
        contentValues.put("daily_error_events_count", Long.valueOf(zzgVar.zzi()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(zzgVar.zzl()));
        contentValues.put("health_monitor_sample", zzgVar.zzai());
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(zzgVar.zzaq()));
        contentValues.put("admob_app_id", zzgVar.zzaa());
        contentValues.put("dynamite_version", Long.valueOf(zzgVar.zzo()));
        if (this.zzg.zzb(zzac).zza(zzju.zza.ANALYTICS_STORAGE)) {
            contentValues.put("session_stitching_token", zzgVar.zzal());
        }
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(zzgVar.zzat()));
        contentValues.put("target_os_version", Long.valueOf(zzgVar.zzw()));
        contentValues.put("session_stitching_token_hash", Long.valueOf(zzgVar.zzv()));
        if (com.google.android.gms.internal.measurement.zzpf.zza() && zze().zze(zzac, zzbl.zzcu)) {
            contentValues.put("ad_services_version", Integer.valueOf(zzgVar.zza()));
            contentValues.put("attribution_eligibility_status", Long.valueOf(zzgVar.zzf()));
        }
        contentValues.put("unmatched_first_open_without_ad_id", Boolean.valueOf(zzgVar.zzau()));
        contentValues.put("npa_metadata_value", zzgVar.zzx());
        contentValues.put("bundle_delivery_index", Long.valueOf(zzgVar.zzr()));
        contentValues.put("sgtm_preview_key", zzgVar.zzam());
        contentValues.put("dma_consent_state", Integer.valueOf(zzgVar.zzd()));
        contentValues.put("daily_realtime_dcu_count", Integer.valueOf(zzgVar.zzc()));
        contentValues.put("serialized_npa_metadata", zzgVar.zzak());
        if (zze().zze(zzac, zzbl.zzco)) {
            contentValues.put("client_upload_eligibility", Integer.valueOf(zzgVar.zzb()));
        }
        List zzan = zzgVar.zzan();
        if (zzan != null) {
            if (zzan.isEmpty()) {
                zzj().zzr().zza("Safelisted events should not be an empty list. appId", zzac);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", zzan));
            }
        }
        if (com.google.android.gms.internal.measurement.zzoh.zza() && zze().zza(zzbl.zzci) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        contentValues.put("unmatched_pfo", zzgVar.zzy());
        contentValues.put("unmatched_uwa", zzgVar.zzz());
        contentValues.put("ad_campaign_info", zzgVar.zzav());
        try {
            SQLiteDatabase f_ = f_();
            if (f_.update("apps", contentValues, "app_id = ?", new String[]{zzac}) == 0 && f_.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                zzj().zzg().zza("Failed to insert/update app (got -1). appId", zzhc.zza(zzac));
            }
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing app. appId", zzhc.zza(zzac), e);
        }
    }

    public final void zza(Long l) {
        zzv();
        zzam();
        Preconditions.checkNotNull(l);
        if (zze().zza(zzbl.zzcl)) {
            try {
                if (f_().delete("upload_queue", "rowid=?", new String[]{String.valueOf(l)}) != 1) {
                    zzj().zzr().zza("Deleted fewer rows from upload_queue than expected");
                }
            } catch (SQLiteException e) {
                zzj().zzg().zza("Failed to delete a MeasurementBatch in a upload_queue table", e);
                throw e;
            }
        }
    }

    public final void zza(String str, zzbb zzbbVar) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(zzbbVar);
        zzv();
        zzam();
        zzju zzh2 = zzh(str);
        zzju zzjuVar = zzju.zza;
        if (zzh2 == zzjuVar) {
            zzb(str, zzjuVar);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("dma_consent_settings", zzbbVar.zzf());
        zza("consent_settings", "app_id", contentValues);
    }

    public final void zza(String str, zzju zzjuVar) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(zzjuVar);
        zzv();
        zzam();
        zzb(str, zzh(str));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("storage_consent_at_bundling", zzjuVar.zzf());
        zza("consent_settings", "app_id", contentValues);
    }

    public final void zza(String str, Long l, String str2, Bundle bundle) {
        zzgg.zzk zzb2;
        String str3 = str;
        Preconditions.checkNotNull(bundle);
        zzv();
        zzam();
        zzav zzavVar = (!zze().zza(zzbl.zzde) || l == null) ? new zzav(this, str3) : new zzav(this, str3, l.longValue());
        List<zzat> zza2 = zzavVar.zza();
        while (!zza2.isEmpty()) {
            for (zzat zzatVar : zza2) {
                if (!TextUtils.isEmpty(str2) && (zzb2 = zzb(str3, zzatVar.zzb)) != null) {
                    for (zzgg.zzp zzpVar : zzb2.zzau()) {
                        if (zzpVar.zzg().equals(str2)) {
                            break;
                        }
                    }
                }
                zzpz h_ = h_();
                zzgg.zzf zzfVar = zzatVar.zzd;
                Bundle bundle2 = new Bundle();
                for (zzgg.zzh zzhVar : zzfVar.zzh()) {
                    if (zzhVar.zzj()) {
                        bundle2.putDouble(zzhVar.zzg(), zzhVar.zza());
                    } else if (zzhVar.zzk()) {
                        bundle2.putFloat(zzhVar.zzg(), zzhVar.zzb());
                    } else if (zzhVar.zzl()) {
                        bundle2.putLong(zzhVar.zzg(), zzhVar.zzd());
                    } else if (zzhVar.zzn()) {
                        bundle2.putString(zzhVar.zzg(), zzhVar.zzh());
                    } else if (zzhVar.zzi().isEmpty()) {
                        h_.zzj().zzg().zza("Unexpected parameter type for parameter", zzhVar);
                    } else {
                        bundle2.putParcelableArray(zzhVar.zzg(), zzpz.zzb(zzhVar.zzi()));
                    }
                }
                String string = bundle2.getString("_o");
                bundle2.remove("_o");
                String zzg = zzfVar.zzg();
                if (string == null) {
                    string = GoogleAnalyticsConstants.EMPTY_LABEL;
                }
                zzhg zzhgVar = new zzhg(zzg, string, bundle2, zzfVar.zzd());
                zzs().zza(zzhgVar.zzc, bundle);
                zza(zzatVar.zza, new zzbg(this.zzu, zzhgVar.zzb, str, zzatVar.zzd.zzg(), zzatVar.zzd.zzd(), zzatVar.zzd.zzc(), zzhgVar.zzc), zzatVar.zzb, zzatVar.zzc);
                str3 = str;
            }
            zza2 = zzavVar.zza();
            str3 = str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0166, code lost:
        r8.zza(r10, r11, r9);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(java.lang.String r18, java.util.List r19) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zza(java.lang.String, java.util.List):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zza(List list) {
        zzv();
        zzam();
        Preconditions.checkNotNull(list);
        Preconditions.checkNotZero(list.size());
        if (zzab()) {
            String str = "(" + TextUtils.join(",", list) + ")";
            if (zzb("SELECT COUNT(1) FROM queue WHERE rowid IN " + str + " AND retry_count =  2147483647 LIMIT 1", (String[]) null) > 0) {
                zzj().zzr().zza("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                f_().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + str + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error incrementing retry count. error", e);
            }
        }
    }

    public final boolean zza(zzgg.zzk zzkVar, boolean z) {
        zzhe zzg;
        Object zza2;
        String str;
        ContentValues contentValues;
        zzv();
        zzam();
        Preconditions.checkNotNull(zzkVar);
        Preconditions.checkNotEmpty(zzkVar.zzab());
        Preconditions.checkState(zzkVar.zzbm());
        zzw();
        long currentTimeMillis = zzb().currentTimeMillis();
        if (zzkVar.zzn() < currentTimeMillis - zzak.zzm() || zzkVar.zzn() > zzak.zzm() + currentTimeMillis) {
            zzj().zzr().zza("Storing bundle outside of the max uploading time span. appId, now, timestamp", zzhc.zza(zzkVar.zzab()), Long.valueOf(currentTimeMillis), Long.valueOf(zzkVar.zzn()));
        }
        try {
            byte[] zzb2 = h_().zzb(zzkVar.zzce());
            zzj().zzq().zza("Saving bundle, size", Integer.valueOf(zzb2.length));
            contentValues = new ContentValues();
            contentValues.put("app_id", zzkVar.zzab());
            contentValues.put("bundle_end_timestamp", Long.valueOf(zzkVar.zzn()));
            contentValues.put(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_DATA, zzb2);
            contentValues.put("has_realtime", Integer.valueOf(z ? 1 : 0));
            if (zzkVar.zzbt()) {
                contentValues.put(MusicInfoStore.CloudFiles.Columns.METADATA_RETRY_COUNT, Integer.valueOf(zzkVar.zzg()));
            }
        } catch (IOException e) {
            e = e;
            zzg = zzj().zzg();
            zza2 = zzhc.zza(zzkVar.zzab());
            str = "Data loss. Failed to serialize bundle. appId";
        }
        try {
            if (f_().insert("queue", null, contentValues) == -1) {
                zzj().zzg().zza("Failed to insert bundle (got -1). appId", zzhc.zza(zzkVar.zzab()));
                return false;
            }
            return true;
        } catch (SQLiteException e2) {
            e = e2;
            zzg = zzj().zzg();
            zza2 = zzhc.zza(zzkVar.zzab());
            str = "Error storing bundle. appId";
            zzg.zza(str, zza2, e);
            return false;
        }
    }

    public final boolean zza(zzai zzaiVar) {
        Preconditions.checkNotNull(zzaiVar);
        zzv();
        zzam();
        String str = zzaiVar.zza;
        Preconditions.checkNotNull(str);
        if (zze(str, zzaiVar.zzc.zza) != null || zzb("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str}) < 1000) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("origin", zzaiVar.zzb);
            contentValues.put("name", zzaiVar.zzc.zza);
            zza(contentValues, SettingsStore.Preferences.Columns.VALUE, Preconditions.checkNotNull(zzaiVar.zzc.zza()));
            contentValues.put("active", Boolean.valueOf(zzaiVar.zze));
            contentValues.put("trigger_event_name", zzaiVar.zzf);
            contentValues.put("trigger_timeout", Long.valueOf(zzaiVar.zzh));
            zzs();
            contentValues.put("timed_out_event", zzqd.zza((Parcelable) zzaiVar.zzg));
            contentValues.put("creation_timestamp", Long.valueOf(zzaiVar.zzd));
            zzs();
            contentValues.put("triggered_event", zzqd.zza((Parcelable) zzaiVar.zzi));
            contentValues.put("triggered_timestamp", Long.valueOf(zzaiVar.zzc.zzb));
            contentValues.put("time_to_live", Long.valueOf(zzaiVar.zzj));
            zzs();
            contentValues.put("expired_event", zzqd.zza((Parcelable) zzaiVar.zzk));
            try {
                if (f_().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                    zzj().zzg().zza("Failed to insert/update conditional user property (got -1)", zzhc.zza(str));
                    return true;
                }
                return true;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error storing conditional user property", zzhc.zza(str), e);
                return true;
            }
        }
        return false;
    }

    public final boolean zza(zzbg zzbgVar, long j, boolean z) {
        zzv();
        zzam();
        Preconditions.checkNotNull(zzbgVar);
        Preconditions.checkNotEmpty(zzbgVar.zza);
        byte[] zzce = h_().zza(zzbgVar).zzce();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzbgVar.zza);
        contentValues.put("name", zzbgVar.zzb);
        contentValues.put(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_TIMESTAMP, Long.valueOf(zzbgVar.zzd));
        contentValues.put("metadata_fingerprint", Long.valueOf(j));
        contentValues.put(RecentlyPlayedStore.Columns.RECENTLY_PLAYED_DATA, zzce);
        contentValues.put("realtime", Integer.valueOf(z ? 1 : 0));
        try {
            if (f_().insert("raw_events", null, contentValues) == -1) {
                zzj().zzg().zza("Failed to insert raw event (got -1). appId", zzhc.zza(zzbgVar.zza));
                return false;
            }
            return true;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing raw event. appId", zzhc.zza(zzbgVar.zza), e);
            return false;
        }
    }

    public final boolean zza(zzqa zzqaVar) {
        Preconditions.checkNotNull(zzqaVar);
        zzv();
        zzam();
        if (zze(zzqaVar.zza, zzqaVar.zzc) == null) {
            if (zzqd.zzg(zzqaVar.zzc)) {
                if (zzb("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{zzqaVar.zza}) >= zze().zza(zzqaVar.zza, zzbl.zzau, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(zzqaVar.zzc) && zzb("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{zzqaVar.zza, zzqaVar.zzb}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", zzqaVar.zza);
        contentValues.put("origin", zzqaVar.zzb);
        contentValues.put("name", zzqaVar.zzc);
        contentValues.put("set_timestamp", Long.valueOf(zzqaVar.zzd));
        zza(contentValues, SettingsStore.Preferences.Columns.VALUE, zzqaVar.zze);
        try {
            if (f_().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                zzj().zzg().zza("Failed to insert/update user property (got -1). appId", zzhc.zza(zzqaVar.zza));
                return true;
            }
            return true;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing user property. appId", zzhc.zza(zzqaVar.zza), e);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zza(String str, long j) {
        if (zze().zza(zzbl.zzde) || zzb().currentTimeMillis() <= 15000 + j) {
            try {
                if (zza("select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j)}, 0L) > 0) {
                    return false;
                }
                return zza("select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", new String[]{str, String.valueOf(j)}, 0L) > 0;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error checking backfill conditions", e);
                return false;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean zza(String str, Bundle bundle) {
        zzv();
        zzam();
        byte[] zzce = h_().zza(new zzbg(this.zzu, GoogleAnalyticsConstants.EMPTY_LABEL, str, "dep", 0L, 0L, bundle)).zzce();
        zzj().zzq().zza("Saving default event parameters, appId, data size", zzi().zza(str), Integer.valueOf(zzce.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", zzce);
        try {
            if (f_().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                zzj().zzg().zza("Failed to insert default event parameters (got -1). appId", zzhc.zza(str));
                return false;
            }
            return true;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing default event parameters. appId", zzhc.zza(str), e);
            return false;
        }
    }

    public final boolean zza(String str, zzow zzowVar) {
        zzv();
        zzam();
        Preconditions.checkNotNull(zzowVar);
        Preconditions.checkNotEmpty(str);
        long currentTimeMillis = zzb().currentTimeMillis();
        long j = zzowVar.zzb;
        zzgi zzgiVar = zzbl.zzbt;
        if (j < currentTimeMillis - ((Long) zzgiVar.zza(null)).longValue() || zzowVar.zzb > ((Long) zzgiVar.zza(null)).longValue() + currentTimeMillis) {
            zzj().zzr().zza("Storing trigger URI outside of the max retention time span. appId, now, timestamp", zzhc.zza(str), Long.valueOf(currentTimeMillis), Long.valueOf(zzowVar.zzb));
        }
        zzj().zzq().zza("Saving trigger URI");
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("trigger_uri", zzowVar.zza);
        contentValues.put("source", Integer.valueOf(zzowVar.zzc));
        contentValues.put("timestamp_millis", Long.valueOf(zzowVar.zzb));
        try {
            if (f_().insert("trigger_uris", null, contentValues) == -1) {
                zzj().zzg().zza("Failed to insert trigger URI (got -1). appId", zzhc.zza(str));
                return false;
            }
            return true;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing trigger URI. appId", zzhc.zza(str), e);
            return false;
        }
    }

    public final boolean zza(String str, Long l, long j, zzgg.zzf zzfVar) {
        zzv();
        zzam();
        Preconditions.checkNotNull(zzfVar);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(l);
        byte[] zzce = zzfVar.zzce();
        zzj().zzq().zza("Saving complex main event, appId, data size", zzi().zza(str), Integer.valueOf(zzce.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", zzce);
        try {
            if (f_().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                zzj().zzg().zza("Failed to insert complex main event (got -1). appId", zzhc.zza(str));
                return false;
            }
            return true;
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error storing complex main event. appId", zzhc.zza(str), e);
            return false;
        }
    }

    public final boolean zzaa() {
        return zzb("select count(1) > 0 from raw_events where realtime = 1", (String[]) null) != 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean zzab() {
        return zza().getDatabasePath("google_app_measurement.db").exists();
    }

    public final long zzb(String str) {
        Preconditions.checkNotEmpty(str);
        return zza("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final long zzb(String str, String str2) {
        long zza2;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzv();
        zzam();
        SQLiteDatabase f_ = f_();
        f_.beginTransaction();
        long j = 0;
        try {
            try {
                zza2 = zza("select " + str2 + " from app2 where app_id=?", new String[]{str}, -1L);
                if (zza2 == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (f_.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        zzj().zzg().zza("Failed to insert column (got -1). appId", zzhc.zza(str), str2);
                        return -1L;
                    }
                    zza2 = 0;
                }
            } finally {
                f_.endTransaction();
            }
        } catch (SQLiteException e) {
            e = e;
        }
        try {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("app_id", str);
            contentValues2.put(str2, Long.valueOf(1 + zza2));
            if (f_.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                zzj().zzg().zza("Failed to update column (got 0). appId", zzhc.zza(str), str2);
                return -1L;
            }
            f_.setTransactionSuccessful();
            return zza2;
        } catch (SQLiteException e2) {
            long j2 = zza2;
            e = e2;
            j = j2;
            zzj().zzg().zza("Error inserting column. appId", zzhc.zza(str), str2, e);
            f_.endTransaction();
            return j;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String zzb(long r5) {
        /*
            r4 = this;
            r4.zzv()
            r4.zzam()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r4.f_()     // Catch: java.lang.Throwable -> L3f android.database.sqlite.SQLiteException -> L41
            java.lang.String r2 = "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;"
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L3f android.database.sqlite.SQLiteException -> L41
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> L3f android.database.sqlite.SQLiteException -> L41
            r6 = 0
            r3[r6] = r5     // Catch: java.lang.Throwable -> L3f android.database.sqlite.SQLiteException -> L41
            android.database.Cursor r5 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> L3f android.database.sqlite.SQLiteException -> L41
            boolean r1 = r5.moveToFirst()     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L35
            if (r1 != 0) goto L37
            com.google.android.gms.measurement.internal.zzhc r6 = r4.zzj()     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L35
            com.google.android.gms.measurement.internal.zzhe r6 = r6.zzq()     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L35
            java.lang.String r1 = "No expired configs for apps with pending events"
            r6.zza(r1)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L35
            r5.close()
            return r0
        L32:
            r6 = move-exception
            r0 = r5
            goto L56
        L35:
            r6 = move-exception
            goto L43
        L37:
            java.lang.String r6 = r5.getString(r6)     // Catch: java.lang.Throwable -> L32 android.database.sqlite.SQLiteException -> L35
            r5.close()
            return r6
        L3f:
            r6 = move-exception
            goto L56
        L41:
            r6 = move-exception
            r5 = r0
        L43:
            com.google.android.gms.measurement.internal.zzhc r1 = r4.zzj()     // Catch: java.lang.Throwable -> L32
            com.google.android.gms.measurement.internal.zzhe r1 = r1.zzg()     // Catch: java.lang.Throwable -> L32
            java.lang.String r2 = "Error selecting expired configs"
            r1.zza(r2, r6)     // Catch: java.lang.Throwable -> L32
            if (r5 == 0) goto L55
            r5.close()
        L55:
            return r0
        L56:
            if (r0 == 0) goto L5b
            r0.close()
        L5b:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zzb(long):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ab, code lost:
        zzj().zzg().zza("Read more than the max allowed user properties, ignoring excess", 1000);
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List zzb(java.lang.String r23, java.lang.String r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zzb(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzb(Long l) {
        String str;
        zzv();
        zzam();
        Preconditions.checkNotNull(l);
        if (zze().zza(zzbl.zzcl) && zzab()) {
            if (zzb("SELECT COUNT(1) FROM upload_queue WHERE rowid = " + l + " AND retry_count =  2147483647 LIMIT 1", (String[]) null) > 0) {
                zzj().zzr().zza("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase f_ = f_();
                if (zze().zza(zzbl.zzco)) {
                    str = " SET retry_count = retry_count + 1, last_upload_timestamp = " + zzb().currentTimeMillis();
                } else {
                    str = " SET retry_count = retry_count + 1 ";
                }
                f_.execSQL("UPDATE upload_queue" + str + " WHERE rowid = " + l + " AND retry_count < 2147483647");
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error incrementing retry count. error", e);
            }
        }
    }

    public final void zzb(String str, zzju zzjuVar) {
        Preconditions.checkNotNull(str);
        Preconditions.checkNotNull(zzjuVar);
        zzv();
        zzam();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", zzjuVar.zzf());
        contentValues.put("consent_source", Integer.valueOf(zzjuVar.zza()));
        zza("consent_settings", "app_id", contentValues);
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x002d: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:10:0x002d */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle zzc(java.lang.String r6) {
        /*
            r5 = this;
            r5.zzv()
            r5.zzam()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r5.f_()     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            java.lang.String r2 = "select parameters from default_event_params where app_id=?"
            java.lang.String[] r3 = new java.lang.String[]{r6}     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            android.database.Cursor r1 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> L6d android.database.sqlite.SQLiteException -> L6f
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            if (r2 != 0) goto L31
            com.google.android.gms.measurement.internal.zzhc r6 = r5.zzj()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            com.google.android.gms.measurement.internal.zzhe r6 = r6.zzq()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            java.lang.String r2 = "Default event parameters not found"
            r6.zza(r2)     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            r1.close()
            return r0
        L2c:
            r6 = move-exception
            r0 = r1
            goto L84
        L2f:
            r6 = move-exception
            goto L71
        L31:
            r2 = 0
            byte[] r2 = r1.getBlob(r2)     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            com.google.android.gms.internal.measurement.zzgg$zzf$zza r3 = com.google.android.gms.internal.measurement.zzgg.zzf.zze()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f java.io.IOException -> L57
            com.google.android.gms.internal.measurement.zzlq r2 = com.google.android.gms.measurement.internal.zzpz.zza(r3, r2)     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f java.io.IOException -> L57
            com.google.android.gms.internal.measurement.zzgg$zzf$zza r2 = (com.google.android.gms.internal.measurement.zzgg.zzf.zza) r2     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f java.io.IOException -> L57
            com.google.android.gms.internal.measurement.zzlr r2 = r2.zzaj()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f java.io.IOException -> L57
            com.google.android.gms.internal.measurement.zzki r2 = (com.google.android.gms.internal.measurement.zzki) r2     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f java.io.IOException -> L57
            com.google.android.gms.internal.measurement.zzgg$zzf r2 = (com.google.android.gms.internal.measurement.zzgg.zzf) r2     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f java.io.IOException -> L57
            r5.h_()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            java.util.List r6 = r2.zzh()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            android.os.Bundle r6 = com.google.android.gms.measurement.internal.zzpz.zza(r6)     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            r1.close()
            return r6
        L57:
            r2 = move-exception
            com.google.android.gms.measurement.internal.zzhc r3 = r5.zzj()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            com.google.android.gms.measurement.internal.zzhe r3 = r3.zzg()     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            java.lang.String r4 = "Failed to retrieve default event parameters. appId"
            java.lang.Object r6 = com.google.android.gms.measurement.internal.zzhc.zza(r6)     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            r3.zza(r4, r6, r2)     // Catch: java.lang.Throwable -> L2c android.database.sqlite.SQLiteException -> L2f
            r1.close()
            return r0
        L6d:
            r6 = move-exception
            goto L84
        L6f:
            r6 = move-exception
            r1 = r0
        L71:
            com.google.android.gms.measurement.internal.zzhc r2 = r5.zzj()     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.measurement.internal.zzhe r2 = r2.zzg()     // Catch: java.lang.Throwable -> L2c
            java.lang.String r3 = "Error selecting default event parameters"
            r2.zza(r3, r6)     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L83
            r1.close()
        L83:
            return r0
        L84:
            if (r0 == 0) goto L89
            r0.close()
        L89:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zzc(java.lang.String):android.os.Bundle");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzai zzc(java.lang.String r36, java.lang.String r37) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zzc(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.zzai");
    }

    @Override // com.google.android.gms.measurement.internal.zzpf
    protected final boolean zzc() {
        return false;
    }

    public final zzbf zzd(String str, String str2) {
        return zzc("events", str, str2);
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0168: MOVE  (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:12:0x0168 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0219 A[Catch: all -> 0x0167, SQLiteException -> 0x016b, TryCatch #0 {all -> 0x0167, blocks: (B:4:0x013c, B:8:0x0146, B:10:0x015f, B:15:0x016e, B:17:0x0183, B:18:0x018a, B:20:0x01ca, B:25:0x01d4, B:29:0x021e, B:31:0x024d, B:36:0x0257, B:40:0x0272, B:42:0x027d, B:43:0x028f, B:45:0x029b, B:46:0x02a4, B:48:0x02ac, B:52:0x02b5, B:54:0x02e2, B:56:0x02ee, B:57:0x0300, B:59:0x0308, B:63:0x0311, B:70:0x0329, B:74:0x0353, B:76:0x035e, B:77:0x0369, B:79:0x0371, B:80:0x037c, B:82:0x0391, B:84:0x0399, B:85:0x03a0, B:87:0x03a9, B:73:0x0349, B:66:0x031e, B:69:0x0325, B:39:0x026e, B:28:0x0219, B:94:0x03c2), top: B:101:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x026e A[Catch: all -> 0x0167, SQLiteException -> 0x016b, TryCatch #0 {all -> 0x0167, blocks: (B:4:0x013c, B:8:0x0146, B:10:0x015f, B:15:0x016e, B:17:0x0183, B:18:0x018a, B:20:0x01ca, B:25:0x01d4, B:29:0x021e, B:31:0x024d, B:36:0x0257, B:40:0x0272, B:42:0x027d, B:43:0x028f, B:45:0x029b, B:46:0x02a4, B:48:0x02ac, B:52:0x02b5, B:54:0x02e2, B:56:0x02ee, B:57:0x0300, B:59:0x0308, B:63:0x0311, B:70:0x0329, B:74:0x0353, B:76:0x035e, B:77:0x0369, B:79:0x0371, B:80:0x037c, B:82:0x0391, B:84:0x0399, B:85:0x03a0, B:87:0x03a9, B:73:0x0349, B:66:0x031e, B:69:0x0325, B:39:0x026e, B:28:0x0219, B:94:0x03c2), top: B:101:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x027d A[Catch: all -> 0x0167, SQLiteException -> 0x016b, TryCatch #0 {all -> 0x0167, blocks: (B:4:0x013c, B:8:0x0146, B:10:0x015f, B:15:0x016e, B:17:0x0183, B:18:0x018a, B:20:0x01ca, B:25:0x01d4, B:29:0x021e, B:31:0x024d, B:36:0x0257, B:40:0x0272, B:42:0x027d, B:43:0x028f, B:45:0x029b, B:46:0x02a4, B:48:0x02ac, B:52:0x02b5, B:54:0x02e2, B:56:0x02ee, B:57:0x0300, B:59:0x0308, B:63:0x0311, B:70:0x0329, B:74:0x0353, B:76:0x035e, B:77:0x0369, B:79:0x0371, B:80:0x037c, B:82:0x0391, B:84:0x0399, B:85:0x03a0, B:87:0x03a9, B:73:0x0349, B:66:0x031e, B:69:0x0325, B:39:0x026e, B:28:0x0219, B:94:0x03c2), top: B:101:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x029b A[Catch: all -> 0x0167, SQLiteException -> 0x016b, TryCatch #0 {all -> 0x0167, blocks: (B:4:0x013c, B:8:0x0146, B:10:0x015f, B:15:0x016e, B:17:0x0183, B:18:0x018a, B:20:0x01ca, B:25:0x01d4, B:29:0x021e, B:31:0x024d, B:36:0x0257, B:40:0x0272, B:42:0x027d, B:43:0x028f, B:45:0x029b, B:46:0x02a4, B:48:0x02ac, B:52:0x02b5, B:54:0x02e2, B:56:0x02ee, B:57:0x0300, B:59:0x0308, B:63:0x0311, B:70:0x0329, B:74:0x0353, B:76:0x035e, B:77:0x0369, B:79:0x0371, B:80:0x037c, B:82:0x0391, B:84:0x0399, B:85:0x03a0, B:87:0x03a9, B:73:0x0349, B:66:0x031e, B:69:0x0325, B:39:0x026e, B:28:0x0219, B:94:0x03c2), top: B:101:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02ac A[Catch: all -> 0x0167, SQLiteException -> 0x016b, TryCatch #0 {all -> 0x0167, blocks: (B:4:0x013c, B:8:0x0146, B:10:0x015f, B:15:0x016e, B:17:0x0183, B:18:0x018a, B:20:0x01ca, B:25:0x01d4, B:29:0x021e, B:31:0x024d, B:36:0x0257, B:40:0x0272, B:42:0x027d, B:43:0x028f, B:45:0x029b, B:46:0x02a4, B:48:0x02ac, B:52:0x02b5, B:54:0x02e2, B:56:0x02ee, B:57:0x0300, B:59:0x0308, B:63:0x0311, B:70:0x0329, B:74:0x0353, B:76:0x035e, B:77:0x0369, B:79:0x0371, B:80:0x037c, B:82:0x0391, B:84:0x0399, B:85:0x03a0, B:87:0x03a9, B:73:0x0349, B:66:0x031e, B:69:0x0325, B:39:0x026e, B:28:0x0219, B:94:0x03c2), top: B:101:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02e2 A[Catch: all -> 0x0167, SQLiteException -> 0x016b, TryCatch #0 {all -> 0x0167, blocks: (B:4:0x013c, B:8:0x0146, B:10:0x015f, B:15:0x016e, B:17:0x0183, B:18:0x018a, B:20:0x01ca, B:25:0x01d4, B:29:0x021e, B:31:0x024d, B:36:0x0257, B:40:0x0272, B:42:0x027d, B:43:0x028f, B:45:0x029b, B:46:0x02a4, B:48:0x02ac, B:52:0x02b5, B:54:0x02e2, B:56:0x02ee, B:57:0x0300, B:59:0x0308, B:63:0x0311, B:70:0x0329, B:74:0x0353, B:76:0x035e, B:77:0x0369, B:79:0x0371, B:80:0x037c, B:82:0x0391, B:84:0x0399, B:85:0x03a0, B:87:0x03a9, B:73:0x0349, B:66:0x031e, B:69:0x0325, B:39:0x026e, B:28:0x0219, B:94:0x03c2), top: B:101:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0308 A[Catch: all -> 0x0167, SQLiteException -> 0x016b, TryCatch #0 {all -> 0x0167, blocks: (B:4:0x013c, B:8:0x0146, B:10:0x015f, B:15:0x016e, B:17:0x0183, B:18:0x018a, B:20:0x01ca, B:25:0x01d4, B:29:0x021e, B:31:0x024d, B:36:0x0257, B:40:0x0272, B:42:0x027d, B:43:0x028f, B:45:0x029b, B:46:0x02a4, B:48:0x02ac, B:52:0x02b5, B:54:0x02e2, B:56:0x02ee, B:57:0x0300, B:59:0x0308, B:63:0x0311, B:70:0x0329, B:74:0x0353, B:76:0x035e, B:77:0x0369, B:79:0x0371, B:80:0x037c, B:82:0x0391, B:84:0x0399, B:85:0x03a0, B:87:0x03a9, B:73:0x0349, B:66:0x031e, B:69:0x0325, B:39:0x026e, B:28:0x0219, B:94:0x03c2), top: B:101:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x031e A[Catch: all -> 0x0167, SQLiteException -> 0x016b, TryCatch #0 {all -> 0x0167, blocks: (B:4:0x013c, B:8:0x0146, B:10:0x015f, B:15:0x016e, B:17:0x0183, B:18:0x018a, B:20:0x01ca, B:25:0x01d4, B:29:0x021e, B:31:0x024d, B:36:0x0257, B:40:0x0272, B:42:0x027d, B:43:0x028f, B:45:0x029b, B:46:0x02a4, B:48:0x02ac, B:52:0x02b5, B:54:0x02e2, B:56:0x02ee, B:57:0x0300, B:59:0x0308, B:63:0x0311, B:70:0x0329, B:74:0x0353, B:76:0x035e, B:77:0x0369, B:79:0x0371, B:80:0x037c, B:82:0x0391, B:84:0x0399, B:85:0x03a0, B:87:0x03a9, B:73:0x0349, B:66:0x031e, B:69:0x0325, B:39:0x026e, B:28:0x0219, B:94:0x03c2), top: B:101:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0349 A[Catch: all -> 0x0167, SQLiteException -> 0x016b, TryCatch #0 {all -> 0x0167, blocks: (B:4:0x013c, B:8:0x0146, B:10:0x015f, B:15:0x016e, B:17:0x0183, B:18:0x018a, B:20:0x01ca, B:25:0x01d4, B:29:0x021e, B:31:0x024d, B:36:0x0257, B:40:0x0272, B:42:0x027d, B:43:0x028f, B:45:0x029b, B:46:0x02a4, B:48:0x02ac, B:52:0x02b5, B:54:0x02e2, B:56:0x02ee, B:57:0x0300, B:59:0x0308, B:63:0x0311, B:70:0x0329, B:74:0x0353, B:76:0x035e, B:77:0x0369, B:79:0x0371, B:80:0x037c, B:82:0x0391, B:84:0x0399, B:85:0x03a0, B:87:0x03a9, B:73:0x0349, B:66:0x031e, B:69:0x0325, B:39:0x026e, B:28:0x0219, B:94:0x03c2), top: B:101:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x035e A[Catch: all -> 0x0167, SQLiteException -> 0x016b, TryCatch #0 {all -> 0x0167, blocks: (B:4:0x013c, B:8:0x0146, B:10:0x015f, B:15:0x016e, B:17:0x0183, B:18:0x018a, B:20:0x01ca, B:25:0x01d4, B:29:0x021e, B:31:0x024d, B:36:0x0257, B:40:0x0272, B:42:0x027d, B:43:0x028f, B:45:0x029b, B:46:0x02a4, B:48:0x02ac, B:52:0x02b5, B:54:0x02e2, B:56:0x02ee, B:57:0x0300, B:59:0x0308, B:63:0x0311, B:70:0x0329, B:74:0x0353, B:76:0x035e, B:77:0x0369, B:79:0x0371, B:80:0x037c, B:82:0x0391, B:84:0x0399, B:85:0x03a0, B:87:0x03a9, B:73:0x0349, B:66:0x031e, B:69:0x0325, B:39:0x026e, B:28:0x0219, B:94:0x03c2), top: B:101:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0371 A[Catch: all -> 0x0167, SQLiteException -> 0x016b, TryCatch #0 {all -> 0x0167, blocks: (B:4:0x013c, B:8:0x0146, B:10:0x015f, B:15:0x016e, B:17:0x0183, B:18:0x018a, B:20:0x01ca, B:25:0x01d4, B:29:0x021e, B:31:0x024d, B:36:0x0257, B:40:0x0272, B:42:0x027d, B:43:0x028f, B:45:0x029b, B:46:0x02a4, B:48:0x02ac, B:52:0x02b5, B:54:0x02e2, B:56:0x02ee, B:57:0x0300, B:59:0x0308, B:63:0x0311, B:70:0x0329, B:74:0x0353, B:76:0x035e, B:77:0x0369, B:79:0x0371, B:80:0x037c, B:82:0x0391, B:84:0x0399, B:85:0x03a0, B:87:0x03a9, B:73:0x0349, B:66:0x031e, B:69:0x0325, B:39:0x026e, B:28:0x0219, B:94:0x03c2), top: B:101:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0391 A[Catch: all -> 0x0167, SQLiteException -> 0x016b, TryCatch #0 {all -> 0x0167, blocks: (B:4:0x013c, B:8:0x0146, B:10:0x015f, B:15:0x016e, B:17:0x0183, B:18:0x018a, B:20:0x01ca, B:25:0x01d4, B:29:0x021e, B:31:0x024d, B:36:0x0257, B:40:0x0272, B:42:0x027d, B:43:0x028f, B:45:0x029b, B:46:0x02a4, B:48:0x02ac, B:52:0x02b5, B:54:0x02e2, B:56:0x02ee, B:57:0x0300, B:59:0x0308, B:63:0x0311, B:70:0x0329, B:74:0x0353, B:76:0x035e, B:77:0x0369, B:79:0x0371, B:80:0x037c, B:82:0x0391, B:84:0x0399, B:85:0x03a0, B:87:0x03a9, B:73:0x0349, B:66:0x031e, B:69:0x0325, B:39:0x026e, B:28:0x0219, B:94:0x03c2), top: B:101:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x03a9 A[Catch: all -> 0x0167, SQLiteException -> 0x016b, TRY_LEAVE, TryCatch #0 {all -> 0x0167, blocks: (B:4:0x013c, B:8:0x0146, B:10:0x015f, B:15:0x016e, B:17:0x0183, B:18:0x018a, B:20:0x01ca, B:25:0x01d4, B:29:0x021e, B:31:0x024d, B:36:0x0257, B:40:0x0272, B:42:0x027d, B:43:0x028f, B:45:0x029b, B:46:0x02a4, B:48:0x02ac, B:52:0x02b5, B:54:0x02e2, B:56:0x02ee, B:57:0x0300, B:59:0x0308, B:63:0x0311, B:70:0x0329, B:74:0x0353, B:76:0x035e, B:77:0x0369, B:79:0x0371, B:80:0x037c, B:82:0x0391, B:84:0x0399, B:85:0x03a0, B:87:0x03a9, B:73:0x0349, B:66:0x031e, B:69:0x0325, B:39:0x026e, B:28:0x0219, B:94:0x03c2), top: B:101:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x03db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzg zzd(java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 991
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zzd(java.lang.String):com.google.android.gms.measurement.internal.zzg");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzar zze(java.lang.String r13) {
        /*
            r12 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r13)
            r12.zzv()
            r12.zzam()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r12.f_()     // Catch: java.lang.Throwable -> L71 android.database.sqlite.SQLiteException -> L73
            java.lang.String r2 = "apps"
            r3 = 3
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L71 android.database.sqlite.SQLiteException -> L73
            java.lang.String r4 = "remote_config"
            r9 = 0
            r3[r9] = r4     // Catch: java.lang.Throwable -> L71 android.database.sqlite.SQLiteException -> L73
            java.lang.String r4 = "config_last_modified_time"
            r10 = 1
            r3[r10] = r4     // Catch: java.lang.Throwable -> L71 android.database.sqlite.SQLiteException -> L73
            java.lang.String r4 = "e_tag"
            r11 = 2
            r3[r11] = r4     // Catch: java.lang.Throwable -> L71 android.database.sqlite.SQLiteException -> L73
            java.lang.String r4 = "app_id=?"
            java.lang.String[] r5 = new java.lang.String[]{r13}     // Catch: java.lang.Throwable -> L71 android.database.sqlite.SQLiteException -> L73
            r7 = 0
            r8 = 0
            r6 = 0
            android.database.Cursor r1 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L71 android.database.sqlite.SQLiteException -> L73
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L5d android.database.sqlite.SQLiteException -> L60
            if (r2 != 0) goto L39
            r1.close()
            return r0
        L39:
            byte[] r2 = r1.getBlob(r9)     // Catch: java.lang.Throwable -> L5d android.database.sqlite.SQLiteException -> L60
            java.lang.String r3 = r1.getString(r10)     // Catch: java.lang.Throwable -> L5d android.database.sqlite.SQLiteException -> L60
            java.lang.String r4 = r1.getString(r11)     // Catch: java.lang.Throwable -> L5d android.database.sqlite.SQLiteException -> L60
            boolean r5 = r1.moveToNext()     // Catch: java.lang.Throwable -> L5d android.database.sqlite.SQLiteException -> L60
            if (r5 == 0) goto L62
            com.google.android.gms.measurement.internal.zzhc r5 = r12.zzj()     // Catch: java.lang.Throwable -> L5d android.database.sqlite.SQLiteException -> L60
            com.google.android.gms.measurement.internal.zzhe r5 = r5.zzg()     // Catch: java.lang.Throwable -> L5d android.database.sqlite.SQLiteException -> L60
            java.lang.String r6 = "Got multiple records for app config, expected one. appId"
            java.lang.Object r7 = com.google.android.gms.measurement.internal.zzhc.zza(r13)     // Catch: java.lang.Throwable -> L5d android.database.sqlite.SQLiteException -> L60
            r5.zza(r6, r7)     // Catch: java.lang.Throwable -> L5d android.database.sqlite.SQLiteException -> L60
            goto L62
        L5d:
            r13 = move-exception
            r0 = r1
            goto L8c
        L60:
            r2 = move-exception
            goto L75
        L62:
            if (r2 != 0) goto L68
            r1.close()
            return r0
        L68:
            com.google.android.gms.measurement.internal.zzar r5 = new com.google.android.gms.measurement.internal.zzar     // Catch: java.lang.Throwable -> L5d android.database.sqlite.SQLiteException -> L60
            r5.<init>(r2, r3, r4)     // Catch: java.lang.Throwable -> L5d android.database.sqlite.SQLiteException -> L60
            r1.close()
            return r5
        L71:
            r13 = move-exception
            goto L8c
        L73:
            r2 = move-exception
            r1 = r0
        L75:
            com.google.android.gms.measurement.internal.zzhc r3 = r12.zzj()     // Catch: java.lang.Throwable -> L5d
            com.google.android.gms.measurement.internal.zzhe r3 = r3.zzg()     // Catch: java.lang.Throwable -> L5d
            java.lang.String r4 = "Error querying remote config. appId"
            java.lang.Object r13 = com.google.android.gms.measurement.internal.zzhc.zza(r13)     // Catch: java.lang.Throwable -> L5d
            r3.zza(r4, r13, r2)     // Catch: java.lang.Throwable -> L5d
            if (r1 == 0) goto L8b
            r1.close()
        L8b:
            return r0
        L8c:
            if (r0 == 0) goto L91
            r0.close()
        L91:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zze(java.lang.String):com.google.android.gms.measurement.internal.zzar");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzqa zze(java.lang.String r14, java.lang.String r15) {
        /*
            r13 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r14)
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r15)
            r13.zzv()
            r13.zzam()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r13.f_()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            java.lang.String r3 = "user_attributes"
            r0 = 3
            java.lang.String[] r4 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            java.lang.String r0 = "set_timestamp"
            r10 = 0
            r4[r10] = r0     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            java.lang.String r0 = "value"
            r11 = 1
            r4[r11] = r0     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            java.lang.String r0 = "origin"
            r12 = 2
            r4[r12] = r0     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            java.lang.String r5 = "app_id=? and name=?"
            java.lang.String[] r6 = new java.lang.String[]{r14, r15}     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            r8 = 0
            r9 = 0
            r7 = 0
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            boolean r0 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            if (r0 != 0) goto L3c
            r2.close()
            return r1
        L3c:
            long r7 = r2.getLong(r10)     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            java.lang.Object r9 = r13.zza(r2, r11)     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            if (r9 != 0) goto L4a
            r2.close()
            return r1
        L4a:
            java.lang.String r5 = r2.getString(r12)     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            com.google.android.gms.measurement.internal.zzqa r0 = new com.google.android.gms.measurement.internal.zzqa     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            r3 = r0
            r4 = r14
            r6 = r15
            r3.<init>(r4, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            boolean r3 = r2.moveToNext()     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            if (r3 == 0) goto L73
            com.google.android.gms.measurement.internal.zzhc r3 = r13.zzj()     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            com.google.android.gms.measurement.internal.zzhe r3 = r3.zzg()     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            java.lang.String r4 = "Got multiple records for user property, expected one. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.zzhc.zza(r14)     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            r3.zza(r4, r5)     // Catch: java.lang.Throwable -> L6e android.database.sqlite.SQLiteException -> L71
            goto L73
        L6e:
            r0 = move-exception
            r1 = r2
            goto L9a
        L71:
            r0 = move-exception
            goto L7b
        L73:
            r2.close()
            return r0
        L77:
            r0 = move-exception
            goto L9a
        L79:
            r0 = move-exception
            r2 = r1
        L7b:
            com.google.android.gms.measurement.internal.zzhc r3 = r13.zzj()     // Catch: java.lang.Throwable -> L6e
            com.google.android.gms.measurement.internal.zzhe r3 = r3.zzg()     // Catch: java.lang.Throwable -> L6e
            java.lang.String r4 = "Error querying user property. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.zzhc.zza(r14)     // Catch: java.lang.Throwable -> L6e
            com.google.android.gms.measurement.internal.zzgv r6 = r13.zzi()     // Catch: java.lang.Throwable -> L6e
            java.lang.String r6 = r6.zzc(r15)     // Catch: java.lang.Throwable -> L6e
            r3.zza(r4, r5, r6, r0)     // Catch: java.lang.Throwable -> L6e
            if (r2 == 0) goto L99
            r2.close()
        L99:
            return r1
        L9a:
            if (r1 == 0) goto L9f
            r1.close()
        L9f:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zze(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.zzqa");
    }

    public final zzbb zzf(String str) {
        Preconditions.checkNotNull(str);
        zzv();
        zzam();
        return zzbb.zza(zza("select dma_consent_settings from consent_settings where app_id=? limit 1;", new String[]{str}, GoogleAnalyticsConstants.EMPTY_LABEL));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map zzf(String str, String str2) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        ArrayMap arrayMap = new ArrayMap();
        Cursor cursor = null;
        try {
            try {
                Cursor query = f_().query("event_filters", new String[]{"audience_id", RecentlyPlayedStore.Columns.RECENTLY_PLAYED_DATA}, "app_id=? AND event_name=?", new String[]{str, str2}, null, null, null);
                if (!query.moveToFirst()) {
                    Map emptyMap = Collections.emptyMap();
                    query.close();
                    return emptyMap;
                }
                do {
                    try {
                        zzfw.zzb zzbVar = (zzfw.zzb) ((com.google.android.gms.internal.measurement.zzki) ((zzfw.zzb.zza) zzpz.zza(zzfw.zzb.zzc(), query.getBlob(1))).zzaj());
                        int i = query.getInt(0);
                        List list = (List) arrayMap.get(Integer.valueOf(i));
                        if (list == null) {
                            list = new ArrayList();
                            arrayMap.put(Integer.valueOf(i), list);
                        }
                        list.add(zzbVar);
                    } catch (IOException e) {
                        zzj().zzg().zza("Failed to merge filter. appId", zzhc.zza(str), e);
                    }
                } while (query.moveToNext());
                query.close();
                return arrayMap;
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            zzj().zzg().zza("Database error querying filters. appId", zzhc.zza(str), e2);
            Map emptyMap2 = Collections.emptyMap();
            if (0 != 0) {
                cursor.close();
            }
            return emptyMap2;
        }
    }

    public final zzju zzg(String str) {
        Preconditions.checkNotNull(str);
        zzv();
        zzam();
        return zzju.zzb(zza("select storage_consent_at_bundling from consent_settings where app_id=? limit 1;", new String[]{str}, GoogleAnalyticsConstants.EMPTY_LABEL));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map zzg(String str, String str2) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        ArrayMap arrayMap = new ArrayMap();
        Cursor cursor = null;
        try {
            try {
                Cursor query = f_().query("property_filters", new String[]{"audience_id", RecentlyPlayedStore.Columns.RECENTLY_PLAYED_DATA}, "app_id=? AND property_name=?", new String[]{str, str2}, null, null, null);
                if (!query.moveToFirst()) {
                    Map emptyMap = Collections.emptyMap();
                    query.close();
                    return emptyMap;
                }
                do {
                    try {
                        zzfw.zze zzeVar = (zzfw.zze) ((com.google.android.gms.internal.measurement.zzki) ((zzfw.zze.zza) zzpz.zza(zzfw.zze.zzc(), query.getBlob(1))).zzaj());
                        int i = query.getInt(0);
                        List list = (List) arrayMap.get(Integer.valueOf(i));
                        if (list == null) {
                            list = new ArrayList();
                            arrayMap.put(Integer.valueOf(i), list);
                        }
                        list.add(zzeVar);
                    } catch (IOException e) {
                        zzj().zzg().zza("Failed to merge filter", zzhc.zza(str), e);
                    }
                } while (query.moveToNext());
                query.close();
                return arrayMap;
            } catch (Throwable th) {
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            zzj().zzg().zza("Database error querying filters. appId", zzhc.zza(str), e2);
            Map emptyMap2 = Collections.emptyMap();
            if (0 != 0) {
                cursor.close();
            }
            return emptyMap2;
        }
    }

    public final zzju zzh(String str) {
        Preconditions.checkNotNull(str);
        zzv();
        zzam();
        zzju zzjuVar = (zzju) zza("select consent_state, consent_source from consent_settings where app_id=? limit 1;", new String[]{str}, new zzay() { // from class: com.google.android.gms.measurement.internal.zzas
            @Override // com.google.android.gms.measurement.internal.zzay
            public final Object zza(Cursor cursor) {
                zzju zza2;
                zza2 = zzju.zza(cursor.getString(0), cursor.getInt(1));
                return zza2;
            }
        });
        return zzjuVar == null ? zzju.zza : zzjuVar;
    }

    public final void zzh(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        zzv();
        zzam();
        try {
            f_().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            zzj().zzg().zza("Error deleting user property. appId", zzhc.zza(str), zzi().zzc(str2), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.measurement.internal.zzpu zzi(java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zzi(java.lang.String):com.google.android.gms.measurement.internal.zzpu");
    }

    public final boolean zzi(String str, String str2) {
        return zzb("select count(1) from raw_events where app_id = ? and name = ?", new String[]{str, str2}) > 0;
    }

    public final List zzj(String str) {
        Preconditions.checkNotEmpty(str);
        zzv();
        zzam();
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            try {
                cursor = f_().query("trigger_uris", new String[]{"trigger_uri", "timestamp_millis", "source"}, "app_id=?", new String[]{str}, null, null, "rowid", null);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return arrayList;
                }
                do {
                    String string = cursor.getString(0);
                    if (string == null) {
                        string = GoogleAnalyticsConstants.EMPTY_LABEL;
                    }
                    arrayList.add(new zzow(string, cursor.getLong(1), cursor.getInt(2)));
                } while (cursor.moveToNext());
                cursor.close();
                return arrayList;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error querying trigger uris. appId", zzhc.zza(str), e);
                List emptyList = Collections.emptyList();
                if (cursor != null) {
                    cursor.close();
                }
                return emptyList;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List zzk(java.lang.String r16) {
        /*
            r15 = this;
            com.google.android.gms.common.internal.Preconditions.checkNotEmpty(r16)
            r15.zzv()
            r15.zzam()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r15.f_()     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            java.lang.String r3 = "user_attributes"
            r4 = 4
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            java.lang.String r5 = "name"
            r11 = 0
            r4[r11] = r5     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            java.lang.String r5 = "origin"
            r12 = 1
            r4[r12] = r5     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            java.lang.String r5 = "set_timestamp"
            r13 = 2
            r4[r13] = r5     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            java.lang.String r5 = "value"
            r14 = 3
            r4[r14] = r5     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            java.lang.String r5 = "app_id=?"
            java.lang.String[] r6 = new java.lang.String[]{r16}     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            java.lang.String r9 = "rowid"
            java.lang.String r10 = "1000"
            r7 = 0
            r8 = 0
            android.database.Cursor r1 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            if (r2 != 0) goto L46
            r1.close()
            return r0
        L46:
            java.lang.String r6 = r1.getString(r11)     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            java.lang.String r2 = r1.getString(r12)     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            if (r2 != 0) goto L52
            java.lang.String r2 = ""
        L52:
            r5 = r2
            goto L5a
        L54:
            r0 = move-exception
            r2 = r15
            goto Lab
        L57:
            r0 = move-exception
            r2 = r15
            goto L90
        L5a:
            long r7 = r1.getLong(r13)     // Catch: java.lang.Throwable -> L54 android.database.sqlite.SQLiteException -> L57
            r2 = r15
            java.lang.Object r9 = r15.zza(r1, r14)     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            if (r9 != 0) goto L7b
            com.google.android.gms.measurement.internal.zzhc r3 = r15.zzj()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            com.google.android.gms.measurement.internal.zzhe r3 = r3.zzg()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            java.lang.String r4 = "Read invalid user property value, ignoring it. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.zzhc.zza(r16)     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            r3.zza(r4, r5)     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            goto L86
        L77:
            r0 = move-exception
            goto Lab
        L79:
            r0 = move-exception
            goto L90
        L7b:
            com.google.android.gms.measurement.internal.zzqa r10 = new com.google.android.gms.measurement.internal.zzqa     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            r3 = r10
            r4 = r16
            r3.<init>(r4, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            r0.add(r10)     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
        L86:
            boolean r3 = r1.moveToNext()     // Catch: java.lang.Throwable -> L77 android.database.sqlite.SQLiteException -> L79
            if (r3 != 0) goto L46
            r1.close()
            return r0
        L90:
            com.google.android.gms.measurement.internal.zzhc r3 = r15.zzj()     // Catch: java.lang.Throwable -> L77
            com.google.android.gms.measurement.internal.zzhe r3 = r3.zzg()     // Catch: java.lang.Throwable -> L77
            java.lang.String r4 = "Error querying user properties. appId"
            java.lang.Object r5 = com.google.android.gms.measurement.internal.zzhc.zza(r16)     // Catch: java.lang.Throwable -> L77
            r3.zza(r4, r5, r0)     // Catch: java.lang.Throwable -> L77
            java.util.List r0 = java.util.Collections.emptyList()     // Catch: java.lang.Throwable -> L77
            if (r1 == 0) goto Laa
            r1.close()
        Laa:
            return r0
        Lab:
            if (r1 == 0) goto Lb0
            r1.close()
        Lb0:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zzk(java.lang.String):java.util.List");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map zzl(String str) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        Cursor cursor = null;
        try {
            try {
                Cursor query = f_().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{str}, null, null, null);
                if (!query.moveToFirst()) {
                    Map emptyMap = Collections.emptyMap();
                    query.close();
                    return emptyMap;
                }
                ArrayMap arrayMap = new ArrayMap();
                do {
                    int i = query.getInt(0);
                    try {
                        arrayMap.put(Integer.valueOf(i), (zzgg.zzm) ((com.google.android.gms.internal.measurement.zzki) ((zzgg.zzm.zza) zzpz.zza(zzgg.zzm.zze(), query.getBlob(1))).zzaj()));
                    } catch (IOException e) {
                        zzj().zzg().zza("Failed to merge filter results. appId, audienceId, error", zzhc.zza(str), Integer.valueOf(i), e);
                    }
                } while (query.moveToNext());
                query.close();
                return arrayMap;
            } catch (SQLiteException e2) {
                zzj().zzg().zza("Database error querying filter results. appId", zzhc.zza(str), e2);
                Map emptyMap2 = Collections.emptyMap();
                if (0 != 0) {
                    cursor.close();
                }
                return emptyMap2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map zzm(String str) {
        Preconditions.checkNotEmpty(str);
        ArrayMap arrayMap = new ArrayMap();
        Cursor cursor = null;
        try {
            try {
                Cursor query = f_().query("event_filters", new String[]{"audience_id", RecentlyPlayedStore.Columns.RECENTLY_PLAYED_DATA}, "app_id=?", new String[]{str}, null, null, null);
                if (!query.moveToFirst()) {
                    Map emptyMap = Collections.emptyMap();
                    query.close();
                    return emptyMap;
                }
                do {
                    try {
                        zzfw.zzb zzbVar = (zzfw.zzb) ((com.google.android.gms.internal.measurement.zzki) ((zzfw.zzb.zza) zzpz.zza(zzfw.zzb.zzc(), query.getBlob(1))).zzaj());
                        if (zzbVar.zzk()) {
                            int i = query.getInt(0);
                            List list = (List) arrayMap.get(Integer.valueOf(i));
                            if (list == null) {
                                list = new ArrayList();
                                arrayMap.put(Integer.valueOf(i), list);
                            }
                            list.add(zzbVar);
                        }
                    } catch (IOException e) {
                        zzj().zzg().zza("Failed to merge filter. appId", zzhc.zza(str), e);
                    }
                } while (query.moveToNext());
                query.close();
                return arrayMap;
            } catch (SQLiteException e2) {
                zzj().zzg().zza("Database error querying filters. appId", zzhc.zza(str), e2);
                Map emptyMap2 = Collections.emptyMap();
                if (0 != 0) {
                    cursor.close();
                }
                return emptyMap2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final Map zzn(String str) {
        zzam();
        zzv();
        Preconditions.checkNotEmpty(str);
        ArrayMap arrayMap = new ArrayMap();
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = f_().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str, str});
                if (!rawQuery.moveToFirst()) {
                    Map emptyMap = Collections.emptyMap();
                    rawQuery.close();
                    return emptyMap;
                }
                do {
                    int i = rawQuery.getInt(0);
                    List list = (List) arrayMap.get(Integer.valueOf(i));
                    if (list == null) {
                        list = new ArrayList();
                        arrayMap.put(Integer.valueOf(i), list);
                    }
                    list.add(Integer.valueOf(rawQuery.getInt(1)));
                } while (rawQuery.moveToNext());
                rawQuery.close();
                return arrayMap;
            } catch (SQLiteException e) {
                zzj().zzg().zza("Database error querying scoped filters. appId", zzhc.zza(str), e);
                Map emptyMap2 = Collections.emptyMap();
                if (0 != 0) {
                    cursor.close();
                }
                return emptyMap2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final void zzo(String str) {
        zzbf zzd2;
        zzj("events_snapshot", str);
        Cursor cursor = null;
        try {
            try {
                cursor = f_().query("events", (String[]) Collections.singletonList("name").toArray(new String[0]), "app_id=?", new String[]{str}, null, null, null);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return;
                }
                do {
                    String string = cursor.getString(0);
                    if (string != null && (zzd2 = zzd(str, string)) != null) {
                        zza("events_snapshot", zzd2);
                    }
                } while (cursor.moveToNext());
                cursor.close();
            } catch (SQLiteException e) {
                zzj().zzg().zza("Error creating snapshot. appId", zzhc.zza(str), e);
                if (cursor != null) {
                    cursor.close();
                }
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzp(java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.zzap.zzp(java.lang.String):void");
    }

    public final void zzq() {
        zzam();
        f_().beginTransaction();
    }

    public final boolean zzq(String str) {
        if (zze().zza(zzbl.zzcl)) {
            if (!zze().zza(zzbl.zzco)) {
                String zzap = zzap();
                StringBuilder sb = new StringBuilder("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=? AND NOT ");
                sb.append(zzap);
                return zzb(sb.toString(), new String[]{str}) != 0;
            }
            zzmf[] zzmfVarArr = {zzmf.GOOGLE_SIGNAL};
            ArrayList arrayList = new ArrayList(1);
            for (int i = 0; i <= 0; i++) {
                arrayList.add(Integer.valueOf(zzmfVarArr[0].zza()));
            }
            String zzb2 = zzb(arrayList);
            String zzap2 = zzap();
            StringBuilder sb2 = new StringBuilder("SELECT COUNT(1) > 0 FROM upload_queue WHERE app_id=?");
            sb2.append(zzb2);
            sb2.append(" AND NOT ");
            sb2.append(zzap2);
            return zzb(sb2.toString(), new String[]{str}) != 0;
        }
        return false;
    }

    public final void zzr() {
        zzam();
        f_().endTransaction();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void zzw() {
        int delete;
        zzv();
        zzam();
        if (zzab()) {
            long zza2 = zzo().zza.zza();
            long elapsedRealtime = zzb().elapsedRealtime();
            if (Math.abs(elapsedRealtime - zza2) > zzak.zzo()) {
                zzo().zza.zza(elapsedRealtime);
                zzv();
                zzam();
                if (!zzab() || (delete = f_().delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(zzb().currentTimeMillis()), String.valueOf(zzak.zzm())})) <= 0) {
                    return;
                }
                zzj().zzq().zza("Deleted stale rows. rowsDeleted", Integer.valueOf(delete));
            }
        }
    }

    public final void zzx() {
        zzam();
        f_().setTransactionSuccessful();
    }

    public final boolean zzy() {
        return zzb("select count(1) > 0 from raw_events", (String[]) null) != 0;
    }

    public final boolean zzz() {
        return zzb("select count(1) > 0 from queue where has_realtime = 1", (String[]) null) != 0;
    }
}
