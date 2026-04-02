package ru.zdevs.zarchiver.media;
/* loaded from: classes.dex */
public class MimeLib {
    static {
        try {
            System.loadLibrary("mime");
        } catch (UnsatisfiedLinkError unused) {
        }
    }

    public static native int cGetType(String str);
}
