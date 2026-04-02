package com.sonyericsson.music.metadata;

import android.media.MediaMetadataRetriever;
import android.os.Build;
import java.lang.reflect.Field;
/* loaded from: classes.dex */
public class HighResMetadataKeys {
    public static int METADATA_BITS_PER_SAMPLE_KEY = -1;
    public static int METADATA_SAMPLE_RATE_KEY = -1;

    static {
        int i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 == 28) {
            METADATA_SAMPLE_RATE_KEY = 1000;
            i = 1001;
        } else if (i2 <= 28) {
            return;
        } else {
            METADATA_SAMPLE_RATE_KEY = 38;
            i = 39;
        }
        METADATA_BITS_PER_SAMPLE_KEY = i;
    }

    private static int getMediaMetadataRetrieverHiddenKey(String str, int i) {
        try {
            Field declaredField = MediaMetadataRetriever.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            return ((Integer) declaredField.get(null)).intValue();
        } catch (Exception unused) {
            return i;
        }
    }
}
