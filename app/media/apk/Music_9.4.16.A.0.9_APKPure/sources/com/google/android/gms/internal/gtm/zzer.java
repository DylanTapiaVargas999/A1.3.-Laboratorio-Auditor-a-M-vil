package com.google.android.gms.internal.gtm;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import com.google.android.gms.common.internal.Preconditions;
import com.sonyericsson.music.common.IntentConstants;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Locale;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class zzer extends zzbr {
    private static final byte[] zza = "\n".getBytes();
    private final String zzb;
    private final zzfb zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzer(zzbu zzbuVar) {
        super(zzbuVar);
        this.zzb = String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", "GoogleAnalytics", zzbs.zza, Build.VERSION.RELEASE, zzff.zzd(Locale.getDefault()), Build.MODEL, Build.ID);
        this.zzc = new zzfb(zzbuVar.zzr());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0082 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int zzg(java.net.URL r5, byte[] r6, int r7) {
        /*
            r4 = this;
            java.lang.String r7 = "Error closing http post connection output stream"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r5)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r6)
            int r0 = r6.length
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = "POST bytes, url"
            r4.zzG(r2, r1, r5)
            boolean r1 = com.google.android.gms.internal.gtm.zzbq.zzU()
            if (r1 == 0) goto L22
            java.lang.String r1 = new java.lang.String
            r1.<init>(r6)
            java.lang.String r2 = "Post payload\n"
            r4.zzO(r2, r1)
        L22:
            r1 = 0
            java.net.HttpURLConnection r5 = r4.zzb(r5)     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L61
            r2 = 1
            r5.setDoOutput(r2)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            r5.setFixedLengthStreamingMode(r0)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            r5.connect()     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            java.io.OutputStream r1 = r5.getOutputStream()     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            r1.write(r6)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            r4.zzk(r5)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            int r6 = r5.getResponseCode()     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            r0 = 200(0xc8, float:2.8E-43)
            if (r6 != r0) goto L50
            com.google.android.gms.internal.gtm.zzbp r6 = r4.zzs()     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            r6.zzi()     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            r6 = r0
            goto L50
        L4c:
            r6 = move-exception
            goto L80
        L4e:
            r6 = move-exception
            goto L5a
        L50:
            java.lang.String r0 = "POST status"
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            r4.zzF(r0, r2)     // Catch: java.lang.Throwable -> L4c java.io.IOException -> L4e
            goto L6c
        L5a:
            r3 = r1
            r1 = r5
            r5 = r3
            goto L63
        L5e:
            r6 = move-exception
            r5 = r1
            goto L80
        L61:
            r6 = move-exception
            r5 = r1
        L63:
            java.lang.String r0 = "Network POST connection error"
            r4.zzR(r0, r6)     // Catch: java.lang.Throwable -> L7c
            r6 = 0
            r3 = r1
            r1 = r5
            r5 = r3
        L6c:
            if (r1 == 0) goto L76
            r1.close()     // Catch: java.io.IOException -> L72
            goto L76
        L72:
            r0 = move-exception
            r4.zzJ(r7, r0)
        L76:
            if (r5 == 0) goto L7b
            r5.disconnect()
        L7b:
            return r6
        L7c:
            r6 = move-exception
            r3 = r1
            r1 = r5
            r5 = r3
        L80:
            if (r1 == 0) goto L8a
            r1.close()     // Catch: java.io.IOException -> L86
            goto L8a
        L86:
            r0 = move-exception
            r4.zzJ(r7, r0)
        L8a:
            if (r5 == 0) goto L8f
            r5.disconnect()
        L8f:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzer.zzg(java.net.URL, byte[], int):int");
    }

    private final URL zzh() {
        zzw();
        String zzi = zzcs.zzi();
        zzw();
        try {
            return new URL(zzi.concat((String) zzeh.zzn.zzb()));
        } catch (MalformedURLException e) {
            zzJ("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    private final URL zzi(zzek zzekVar) {
        boolean zzh = zzekVar.zzh();
        zzw();
        String zzi = zzh ? zzcs.zzi() : zzcs.zzk();
        zzw();
        try {
            return new URL(zzi.concat(zzcs.zzj()));
        } catch (MalformedURLException e) {
            zzJ("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    private final URL zzj(zzek zzekVar, String str) {
        String zzk;
        String zzj;
        StringBuilder sb;
        boolean zzh = zzekVar.zzh();
        zzw();
        if (zzh) {
            zzk = zzcs.zzi();
            zzw();
            zzj = zzcs.zzj();
            sb = new StringBuilder();
        } else {
            zzk = zzcs.zzk();
            zzw();
            zzj = zzcs.zzj();
            sb = new StringBuilder();
        }
        sb.append(zzk);
        sb.append(zzj);
        sb.append("?");
        sb.append(str);
        try {
            return new URL(sb.toString());
        } catch (MalformedURLException e) {
            zzJ("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    private final void zzk(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream;
        try {
            inputStream = httpURLConnection.getInputStream();
            try {
                do {
                } while (inputStream.read(new byte[IntentConstants.KEYCODE_VENDOR_1]) > 0);
                try {
                    inputStream.close();
                } catch (IOException e) {
                    zzJ("Error closing http connection input stream", e);
                }
            } catch (Throwable th) {
                th = th;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e2) {
                        zzJ("Error closing http connection input stream", e2);
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
    }

    private static final void zzl(StringBuilder sb, String str, String str2) throws UnsupportedEncodingException {
        if (sb.length() != 0) {
            sb.append('&');
        }
        sb.append(URLEncoder.encode(str, "UTF-8"));
        sb.append('=');
        sb.append(URLEncoder.encode(str2, "UTF-8"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final String zza(zzek zzekVar, boolean z) {
        Preconditions.checkNotNull(zzekVar);
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry entry : zzekVar.zzg().entrySet()) {
                String str = (String) entry.getKey();
                if (!"ht".equals(str) && !"qt".equals(str) && !"AppUID".equals(str) && !"z".equals(str) && !"_gmsv".equals(str)) {
                    zzl(sb, str, (String) entry.getValue());
                }
            }
            zzl(sb, "ht", String.valueOf(zzekVar.zzd()));
            zzl(sb, "qt", String.valueOf(zzC().currentTimeMillis() - zzekVar.zzd()));
            zzw();
            if (z) {
                long zzc = zzekVar.zzc();
                zzl(sb, "z", zzc != 0 ? String.valueOf(zzc) : String.valueOf(zzekVar.zzb()));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            zzJ("Failed to encode name or value", e);
            return null;
        }
    }

    final HttpURLConnection zzb(URL url) throws IOException {
        URLConnection openConnection = url.openConnection();
        if (openConnection instanceof HttpURLConnection) {
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setDefaultUseCaches(false);
            zzw();
            httpURLConnection.setConnectTimeout(((Integer) zzeh.zzw.zzb()).intValue());
            zzw();
            httpURLConnection.setReadTimeout(((Integer) zzeh.zzx.zzb()).intValue());
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setRequestProperty("User-Agent", this.zzb);
            httpURLConnection.setDoInput(true);
            return httpURLConnection;
        }
        throw new IOException("Failed to obtain http connection");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01d7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0321 A[EDGE_INSN: B:187:0x0321->B:161:0x0321 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List zzc(java.util.List r20) {
        /*
            Method dump skipped, instructions count: 802
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zzer.zzc(java.util.List):java.util.List");
    }

    @Override // com.google.android.gms.internal.gtm.zzbr
    protected final void zzd() {
        zzO("Network initialized. User agent", this.zzb);
    }

    public final boolean zze() {
        NetworkInfo networkInfo;
        com.google.android.gms.analytics.zzr.zzh();
        zzV();
        try {
            networkInfo = ((ConnectivityManager) zzo().getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (SecurityException unused) {
            networkInfo = null;
        }
        if (networkInfo == null || !networkInfo.isConnected()) {
            zzN("No network connectivity");
            return false;
        }
        return true;
    }
}
