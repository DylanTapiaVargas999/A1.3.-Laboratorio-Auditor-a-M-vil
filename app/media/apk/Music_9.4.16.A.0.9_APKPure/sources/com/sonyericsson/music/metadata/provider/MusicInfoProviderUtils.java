package com.sonyericsson.music.metadata.provider;
/* loaded from: classes.dex */
final class MusicInfoProviderUtils {
    private MusicInfoProviderUtils() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int parseFileMode(String str) {
        if ("r".equals(str)) {
            return 268435456;
        }
        if ("w".equals(str) || "wt".equals(str)) {
            return 738197504;
        }
        if ("wa".equals(str)) {
            return 704643072;
        }
        if ("rw".equals(str)) {
            return 939524096;
        }
        if ("rwt".equals(str)) {
            return 1006632960;
        }
        throw new IllegalArgumentException("Bad mode '" + str + "'");
    }
}
