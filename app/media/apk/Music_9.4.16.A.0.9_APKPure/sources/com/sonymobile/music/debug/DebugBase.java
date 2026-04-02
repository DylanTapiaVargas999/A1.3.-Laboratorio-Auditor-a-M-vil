package com.sonymobile.music.debug;

import android.os.SystemClock;
import android.util.Log;
import com.sonymobile.music.common.GoogleAnalyticsConstants;
import java.util.HashMap;
/* loaded from: classes.dex */
public abstract class DebugBase {
    private static final HashMap<String, Long> mPerformanceDebugLoggingList = new HashMap<>();
    private final String mLogTag;
    private final Logger mLogD = new Logger() { // from class: com.sonymobile.music.debug.DebugBase.1
        @Override // com.sonymobile.music.debug.DebugBase.Logger
        public void line(Class<?> cls, String str) {
            DebugBase.this.logD(cls, str);
        }
    };
    private final Logger mLogW = new Logger() { // from class: com.sonymobile.music.debug.DebugBase.2
        @Override // com.sonymobile.music.debug.DebugBase.Logger
        public void line(Class<?> cls, String str) {
            DebugBase.this.logW(cls, str);
        }
    };
    private final Logger mLogE = new Logger() { // from class: com.sonymobile.music.debug.DebugBase.3
        @Override // com.sonymobile.music.debug.DebugBase.Logger
        public void line(Class<?> cls, String str) {
            DebugBase.this.logE(cls, str);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface Logger {
        void line(Class<?> cls, String str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public DebugBase(String str, boolean z) {
        this.mLogTag = str;
    }

    private static String getDeclaringClassHierarchy(Class<?> cls) {
        Class<?> enclosingClass;
        if (!cls.isAnonymousClass() || (enclosingClass = cls.getEnclosingClass()) == null) {
            Class<?> declaringClass = cls.getDeclaringClass();
            if (declaringClass != null) {
                return getDeclaringClassHierarchy(declaringClass) + ">" + cls.getSimpleName();
            }
            return cls.getSimpleName();
        }
        return getDeclaringClassHierarchy(enclosingClass);
    }

    private static void logHuge(Logger logger, Class<?> cls, String str, String str2) {
        int length = str2.length();
        int i = 0;
        while (i < length) {
            int indexOf = str2.indexOf(10, i);
            if (indexOf != -1) {
                logger.line(cls, str + ": " + str2.substring(i, indexOf));
                i = indexOf + 1;
            } else {
                logger.line(cls, str + ": " + str2.substring(i, length));
                i = length;
            }
        }
    }

    private static void logTrace(Logger logger, Class<?> cls, String str, Throwable th) {
        StackTraceElement[] stackTrace;
        String message = th.getMessage();
        String str2 = GoogleAnalyticsConstants.EMPTY_LABEL;
        String str3 = str != null ? str + " " : GoogleAnalyticsConstants.EMPTY_LABEL;
        StringBuilder sb = new StringBuilder();
        sb.append(str3);
        sb.append(th.getClass().getName());
        if (message != null) {
            str2 = ": " + message;
        }
        sb.append(str2);
        logger.line(cls, sb.toString());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            logger.line(cls, str3 + "  at " + stackTraceElement.getClassName() + "(" + stackTraceElement.getFileName() + ": " + stackTraceElement.getLineNumber() + ")");
        }
        Throwable cause = th.getCause();
        if (cause != null) {
            logger.line(cls, str3 + "Caused by:");
            logTrace(logger, cls, str, cause);
        }
    }

    private static void logTraceHere(Logger logger, Class<?> cls, String str) {
        logTrace(logger, cls, str, new Exception());
    }

    private static String setMessage(Class<?> cls, String str) {
        String declaringClassHierarchy = getDeclaringClassHierarchy(cls);
        if (declaringClassHierarchy != null) {
            return "[" + declaringClassHierarchy + "]: " + str;
        }
        return str;
    }

    public void log(Class<?> cls, String str) {
        logD(cls, str);
    }

    public void logD(Class<?> cls, String str) {
        Log.d(this.mLogTag, setMessage(cls, str));
    }

    public void logDHuge(Class<?> cls, String str, String str2) {
        logHuge(this.mLogD, cls, str, str2);
    }

    public void logDTrace(Class<?> cls, String str, Throwable th) {
        logTrace(this.mLogD, cls, str, th);
    }

    public void logDTraceHere(Class<?> cls, String str) {
        logTraceHere(this.mLogD, cls, str);
    }

    public void logE(Class<?> cls, String str) {
        Log.e(this.mLogTag, setMessage(cls, str));
    }

    public void logE(Class<?> cls, String str, Throwable th) {
        Log.e(this.mLogTag, setMessage(cls, str) + ":" + th.toString());
        logTrace(this.mLogE, cls, null, th);
    }

    public void logE(Class<?> cls, Throwable th) {
        logTrace(this.mLogE, cls, null, th);
    }

    public void logW(Class<?> cls, String str) {
        Log.w(this.mLogTag, setMessage(cls, str));
    }

    public void logW(Class<?> cls, String str, Throwable th) {
        Log.w(this.mLogTag, setMessage(cls, str) + ":" + th.toString());
        logTrace(this.mLogW, cls, null, th);
    }

    public void startPerformanceLog(String str) {
        HashMap<String, Long> hashMap = mPerformanceDebugLoggingList;
        if (hashMap.get(str) != null) {
            String str2 = this.mLogTag;
            Log.d(str2, "PerformanceLogging - " + str + " = INTERRUPTED");
        }
        hashMap.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
    }

    public void stopPerformanceLog(String str) {
        Long remove = mPerformanceDebugLoggingList.remove(str);
        if (remove != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime() - remove.longValue();
            String str2 = this.mLogTag;
            Log.d(str2, "PerformanceLogging - " + str + " = " + elapsedRealtime);
        }
    }
}
