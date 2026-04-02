package com.sonyericsson.music.common;

import com.sonyericsson.music.Constants;
import com.sonymobile.music.debug.DebugBase;
/* loaded from: classes.dex */
public final class Debug extends DebugBase {
    public static final Debug DEBUG = new Debug();
    public static final boolean DOLOGGING = false;

    private Debug() {
        super(Constants.LOG_TAG, false);
    }
}
