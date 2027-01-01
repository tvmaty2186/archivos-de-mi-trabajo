package com.cicada.player.utils;

import android.content.Context;
import com.aliyun.utils.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class Logger {
    private static String TAG = "Logger";
    private static Context sAppContext;
    private static volatile Logger sInstance;
    private final Object logCallbackLock = new Object();
    private OnLogCallback mLogCallback = null;
    private boolean mEnableConsoleLog = true;
    private LogLevel mCurrentLogLevel = LogLevel.AF_LOG_LEVEL_INFO;

    /* JADX INFO: renamed from: com.cicada.player.utils.Logger$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$cicada$player$utils$Logger$LogOption;

        static {
            int[] iArr = new int[LogOption.values().length];
            $SwitchMap$com$cicada$player$utils$Logger$LogOption = iArr;
            try {
                iArr[LogOption.FRAME_LEVEL_LOGGING_ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum LogLevel {
        AF_LOG_LEVEL_NONE(0),
        AF_LOG_LEVEL_FATAL(8),
        AF_LOG_LEVEL_ERROR(16),
        AF_LOG_LEVEL_WARNING(24),
        AF_LOG_LEVEL_INFO(32),
        AF_LOG_LEVEL_DEBUG(48),
        AF_LOG_LEVEL_TRACE(56);

        private int mValue;

        LogLevel(int i2) {
            this.mValue = i2;
        }

        public static LogLevel convert(int i2) {
            LogLevel logLevel = AF_LOG_LEVEL_NONE;
            for (LogLevel logLevel2 : values()) {
                if (logLevel2.getValue() == i2) {
                    return logLevel2;
                }
            }
            return logLevel;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes4.dex */
    public enum LogOption {
        FRAME_LEVEL_LOGGING_ENABLED(1);

        private final int key;

        LogOption(int i2) {
            this.key = i2;
        }

        public int getKey() {
            return this.key;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public interface OnLogCallback {
        void onLog(LogLevel logLevel, String str);
    }

    static {
        f.f();
        sInstance = null;
        sAppContext = null;
    }

    private Logger() {
    }

    private void callback(LogLevel logLevel, String str) {
        synchronized (this.logCallbackLock) {
            try {
                OnLogCallback onLogCallback = this.mLogCallback;
                if (onLogCallback != null) {
                    onLogCallback.onLog(logLevel, str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_DEBUG, str, str2);
    }

    public static void e(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_ERROR, str, str2);
    }

    public static Logger getInstance(Context context) {
        if (sInstance == null) {
            synchronized (Logger.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new Logger();
                        sInstance.setLogLevel(LogLevel.AF_LOG_LEVEL_INFO);
                        if (context != null) {
                            sAppContext = context.getApplicationContext();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    private static LogLevel getLevel(int i2) {
        if (i2 == 0) {
            return LogLevel.AF_LOG_LEVEL_NONE;
        }
        if (i2 == 8) {
            return LogLevel.AF_LOG_LEVEL_FATAL;
        }
        if (i2 == 16) {
            return LogLevel.AF_LOG_LEVEL_ERROR;
        }
        if (i2 == 24) {
            return LogLevel.AF_LOG_LEVEL_WARNING;
        }
        if (i2 == 32) {
            return LogLevel.AF_LOG_LEVEL_INFO;
        }
        if (i2 != 48) {
            return i2 != 56 ? LogLevel.AF_LOG_LEVEL_DEBUG : LogLevel.AF_LOG_LEVEL_TRACE;
        }
        return LogLevel.AF_LOG_LEVEL_DEBUG;
    }

    public static void i(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_INFO, str, str2);
    }

    private static void log(LogLevel logLevel, String str, String str2) {
        if (f.b()) {
            LogLevel logLevel2 = getInstance(sAppContext).mCurrentLogLevel;
            boolean z = getInstance(sAppContext).mEnableConsoleLog;
            if (logLevel2 == LogLevel.AF_LOG_LEVEL_NONE || logLevel2.getValue() < logLevel.getValue() || !z) {
                return;
            }
            nLogPrint(logLevel.getValue(), str, str2.replace("%", "%%"));
        }
    }

    private static native void nEnableConsoleLog(boolean z);

    private static native int nGetLogLevel();

    private static native void nLogPrint(int i2, String str, String str2);

    private static void nOnLogCallback(int i2, byte[] bArr) {
        LogLevel level = getLevel(i2);
        String strTrim = new String(bArr).trim();
        Context context = sAppContext;
        if (context != null) {
            getInstance(context).callback(level, strTrim);
        }
    }

    private static native void nSetLogLevel(int i2);

    private static native void nSetLogOption(String str, int i2);

    public static void v(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_TRACE, str, str2);
    }

    public static void w(String str, String str2) {
        log(LogLevel.AF_LOG_LEVEL_WARNING, str, str2);
    }

    public void enableConsoleLog(boolean z) {
        if (f.b()) {
            this.mEnableConsoleLog = z;
            nEnableConsoleLog(z);
        }
    }

    public OnLogCallback getLogCallback() {
        OnLogCallback onLogCallback;
        synchronized (this.logCallbackLock) {
            onLogCallback = this.mLogCallback;
        }
        return onLogCallback;
    }

    public LogLevel getLogLevel() {
        return !f.b() ? LogLevel.AF_LOG_LEVEL_INFO : LogLevel.convert(nGetLogLevel());
    }

    public void setLogCallback(OnLogCallback onLogCallback) {
        synchronized (this.logCallbackLock) {
            this.mLogCallback = onLogCallback;
        }
    }

    public void setLogLevel(LogLevel logLevel) {
        if (f.b()) {
            this.mCurrentLogLevel = logLevel;
            nSetLogLevel(logLevel.getValue());
        }
    }

    public void setLogOption(LogOption logOption, int i2) {
        if (f.b() && AnonymousClass1.$SwitchMap$com$cicada$player$utils$Logger$LogOption[logOption.ordinal()] == 1) {
            nSetLogOption("frame_level_logging_enabled", i2);
        }
    }

    public static void loadClass() {
    }
}
