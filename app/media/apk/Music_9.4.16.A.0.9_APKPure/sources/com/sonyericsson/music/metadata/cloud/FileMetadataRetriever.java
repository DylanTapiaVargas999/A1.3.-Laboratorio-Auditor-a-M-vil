package com.sonyericsson.music.metadata.cloud;

import android.content.Context;
/* loaded from: classes.dex */
class FileMetadataRetriever {
    private static final String MIME_TYPE_FOLDER = "application/vnd.google-apps.folder";
    private final int mAccountId;
    private final Context mContext;
    private final String mToken;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileMetadataRetriever(Context context, int i, String str) {
        this.mContext = context;
        this.mAccountId = i;
        this.mToken = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Can't wrap try/catch for region: R(8:40|(1:(6:43|44|45|46|47|48))(1:53)|52|44|45|46|47|48) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x010d, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010e, code lost:
        r0.printStackTrace();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void retrieveAndUpdate(java.util.List<com.sonyericsson.music.metadata.cloud.db.CloudFile> r12) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sonyericsson.music.metadata.cloud.FileMetadataRetriever.retrieveAndUpdate(java.util.List):void");
    }
}
