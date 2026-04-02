package okhttp3.internal.http;

import okhttp3.Interceptor;
/* loaded from: classes2.dex */
public final class CallServerInterceptor implements Interceptor {
    private final boolean forWebSocket;

    public CallServerInterceptor(boolean z) {
        this.forWebSocket = z;
    }

    private final boolean shouldIgnoreAndWaitForRealResponse(int i) {
        if (i == 100) {
            return true;
        }
        return 102 <= i && i < 200;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0153, code lost:
        if (r0 != false) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e5 A[Catch: IOException -> 0x00b8, TryCatch #2 {IOException -> 0x00b8, blocks: (B:39:0x00aa, B:41:0x00b3, B:44:0x00bb, B:46:0x00e5, B:48:0x00ee, B:49:0x00f1, B:50:0x0115, B:54:0x0120, B:55:0x012a, B:57:0x013c, B:59:0x014a, B:66:0x0160, B:68:0x0166, B:72:0x0173, B:74:0x018d, B:75:0x0195, B:76:0x019f, B:61:0x0155, B:56:0x012f), top: B:88:0x00aa }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014a A[Catch: IOException -> 0x00b8, TryCatch #2 {IOException -> 0x00b8, blocks: (B:39:0x00aa, B:41:0x00b3, B:44:0x00bb, B:46:0x00e5, B:48:0x00ee, B:49:0x00f1, B:50:0x0115, B:54:0x0120, B:55:0x012a, B:57:0x013c, B:59:0x014a, B:66:0x0160, B:68:0x0166, B:72:0x0173, B:74:0x018d, B:75:0x0195, B:76:0x019f, B:61:0x0155, B:56:0x012f), top: B:88:0x00aa }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0166 A[Catch: IOException -> 0x00b8, TryCatch #2 {IOException -> 0x00b8, blocks: (B:39:0x00aa, B:41:0x00b3, B:44:0x00bb, B:46:0x00e5, B:48:0x00ee, B:49:0x00f1, B:50:0x0115, B:54:0x0120, B:55:0x012a, B:57:0x013c, B:59:0x014a, B:66:0x0160, B:68:0x0166, B:72:0x0173, B:74:0x018d, B:75:0x0195, B:76:0x019f, B:61:0x0155, B:56:0x012f), top: B:88:0x00aa }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0173 A[Catch: IOException -> 0x00b8, TryCatch #2 {IOException -> 0x00b8, blocks: (B:39:0x00aa, B:41:0x00b3, B:44:0x00bb, B:46:0x00e5, B:48:0x00ee, B:49:0x00f1, B:50:0x0115, B:54:0x0120, B:55:0x012a, B:57:0x013c, B:59:0x014a, B:66:0x0160, B:68:0x0166, B:72:0x0173, B:74:0x018d, B:75:0x0195, B:76:0x019f, B:61:0x0155, B:56:0x012f), top: B:88:0x00aa }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00aa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public okhttp3.Response intercept(okhttp3.Interceptor.Chain r14) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.CallServerInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
