package com.google.android.gms.internal.gtm;
/* loaded from: classes.dex */
final class zztw extends zzto {
    final transient Object[] zza;
    private final transient Object zzb;

    private zztw(Object obj, Object[] objArr, int i) {
        this.zzb = obj;
        this.zza = objArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
        if (r1 == 6) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
        r11 = new java.lang.Object[]{r11, java.lang.Integer.valueOf(r1), r2};
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d3, code lost:
        if (r1 == 6) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0128, code lost:
        if (r1 == 6) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v3, types: [int[]] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.gtm.zztw zzg(int r11, java.lang.Object[] r12, com.google.android.gms.internal.gtm.zztn r13) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zztw.zzg(int, java.lang.Object[], com.google.android.gms.internal.gtm.zztn):com.google.android.gms.internal.gtm.zztw");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0082 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083 A[RETURN] */
    @Override // com.google.android.gms.internal.gtm.zzto, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object get(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 0
            if (r9 != 0) goto L6
        L3:
            r9 = r0
            goto L80
        L6:
            java.lang.Object[] r1 = r8.zza
            java.lang.Object r2 = r8.zzb
            boolean r3 = r2 instanceof byte[]
            r4 = -1
            if (r3 == 0) goto L36
            r3 = r2
            byte[] r3 = (byte[]) r3
            int r2 = r3.length
            int r5 = r2 + (-1)
            int r2 = r9.hashCode()
            int r2 = com.google.android.gms.internal.gtm.zzth.zza(r2)
        L1d:
            r2 = r2 & r5
            r4 = r3[r2]
            r6 = 255(0xff, float:3.57E-43)
            r4 = r4 & r6
            if (r4 != r6) goto L26
            goto L3
        L26:
            r6 = r1[r4]
            boolean r6 = r9.equals(r6)
            if (r6 == 0) goto L33
            r9 = r4 ^ 1
            r9 = r1[r9]
            goto L80
        L33:
            int r2 = r2 + 1
            goto L1d
        L36:
            boolean r3 = r2 instanceof short[]
            if (r3 == 0) goto L62
            r3 = r2
            short[] r3 = (short[]) r3
            int r2 = r3.length
            int r5 = r2 + (-1)
            int r2 = r9.hashCode()
            int r2 = com.google.android.gms.internal.gtm.zzth.zza(r2)
        L48:
            r2 = r2 & r5
            short r4 = r3[r2]
            char r4 = (char) r4
            r6 = 65535(0xffff, float:9.1834E-41)
            if (r4 != r6) goto L52
            goto L3
        L52:
            r6 = r1[r4]
            boolean r6 = r9.equals(r6)
            if (r6 == 0) goto L5f
            r9 = r4 ^ 1
            r9 = r1[r9]
            goto L80
        L5f:
            int r2 = r2 + 1
            goto L48
        L62:
            int[] r2 = (int[]) r2
            int r3 = r2.length
            int r3 = r3 + r4
            int r5 = r9.hashCode()
            int r5 = com.google.android.gms.internal.gtm.zzth.zza(r5)
        L6e:
            r5 = r5 & r3
            r6 = r2[r5]
            if (r6 != r4) goto L74
            goto L3
        L74:
            r7 = r1[r6]
            boolean r7 = r9.equals(r7)
            if (r7 == 0) goto L84
            r9 = r6 ^ 1
            r9 = r1[r9]
        L80:
            if (r9 != 0) goto L83
            return r0
        L83:
            return r9
        L84:
            int r5 = r5 + 1
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gtm.zztw.get(java.lang.Object):java.lang.Object");
    }

    @Override // java.util.Map
    public final int size() {
        return 6;
    }

    @Override // com.google.android.gms.internal.gtm.zzto
    final zzti zza() {
        return new zztv(this.zza, 1, 6);
    }

    @Override // com.google.android.gms.internal.gtm.zzto
    final zztp zzd() {
        return new zztt(this, this.zza, 0, 6);
    }

    @Override // com.google.android.gms.internal.gtm.zzto
    final zztp zze() {
        return new zztu(this, new zztv(this.zza, 0, 6));
    }
}
