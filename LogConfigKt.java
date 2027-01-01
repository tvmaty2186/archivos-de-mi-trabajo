package io.adjoe.logger;

import com.crazymaple.im.config.CmImConfig;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.fq;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001a\u0010\u0000\u001a\b\u0018\u00010\u0001R\u00020\u0002*\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u001a\u0010\u0006\u001a\b\u0018\u00010\u0001R\u00020\u0002*\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u001a\u0010\u0007\u001a\b\u0018\u00010\u0001R\u00020\u0002*\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u001a\u0010\b\u001a\b\u0018\u00010\u0001R\u00020\u0002*\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u001a\u0010\t\u001a\b\u0018\u00010\u0001R\u00020\u0002*\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u001a\u0010\n\u001a\b\u0018\u00010\u0001R\u00020\u0002*\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001ae\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\f*\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u0002H\f2\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u00060\u0011j\u0002`\u00120\u00100\u000f2\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0014\"\u00020\u00152\u000e\b\u0004\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\f0\u0017H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001aa\u0010\u000b\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f*\u0004\u0018\u00010\u00032\u001a\b\u0002\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u00060\u0011j\u0002`\u00120\u00100\u000f2\u0012\u0010\u0013\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u0014\"\u00020\u00152\u0010\b\u0004\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\f0\u0017H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0019\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001a"}, d2 = {"critical", "Lio/adjoe/logger/JoeLogger$Log;", "Lio/adjoe/logger/JoeLogger;", "Lio/adjoe/logger/LogConfig;", "message", "", CmImConfig.ENV_DEBUG, "error", "info", "trace", "warn", "withErrorReporting", RequestConfiguration.MAX_AD_CONTENT_RATING_T, com.unity3d.ads.BuildConfig.FLAVOR, "ignoredErrors", "", "Ljava/lang/Class;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "tags", "", "Lio/adjoe/logger/LogTag;", "block", "Lkotlin/Function0;", "(Lio/adjoe/logger/LogConfig;Ljava/lang/Object;Ljava/util/List;[Lio/adjoe/logger/LogTag;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "(Lio/adjoe/logger/LogConfig;Ljava/util/List;[Lio/adjoe/logger/LogTag;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "joelogger_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class LogConfigKt {
    public static final JoeLogger.Log critical(LogConfig logConfig, String str) {
        JoeLogger logger;
        str.getClass();
        if (logConfig == null || (logger = logConfig.getLogger()) == null) {
            return null;
        }
        JoeLogger.Log log = new JoeLogger.Log(logger, LogLevel.CRITICAL, str, null, 4, null);
        log.withTag(logConfig.getLogTag());
        return log;
    }

    public static final JoeLogger.Log debug(LogConfig logConfig, String str) {
        JoeLogger logger;
        str.getClass();
        if (logConfig == null || (logger = logConfig.getLogger()) == null) {
            return null;
        }
        JoeLogger.Log log = new JoeLogger.Log(logger, LogLevel.DEBUG, str, null, 4, null);
        log.withTag(logConfig.getLogTag());
        return log;
    }

    public static final JoeLogger.Log error(LogConfig logConfig, String str) {
        JoeLogger logger;
        str.getClass();
        if (logConfig == null || (logger = logConfig.getLogger()) == null) {
            return null;
        }
        JoeLogger.Log log = new JoeLogger.Log(logger, LogLevel.ERROR, str, null, 4, null);
        log.withTag(logConfig.getLogTag());
        return log;
    }

    public static final JoeLogger.Log info(LogConfig logConfig, String str) {
        JoeLogger logger;
        str.getClass();
        if (logConfig == null || (logger = logConfig.getLogger()) == null) {
            return null;
        }
        JoeLogger.Log log = new JoeLogger.Log(logger, LogLevel.INFO, str, null, 4, null);
        log.withTag(logConfig.getLogTag());
        return log;
    }

    public static final JoeLogger.Log trace(LogConfig logConfig, String str) {
        JoeLogger logger;
        str.getClass();
        if (logConfig == null || (logger = logConfig.getLogger()) == null) {
            return null;
        }
        JoeLogger.Log log = new JoeLogger.Log(logger, LogLevel.TRACE, str, null, 4, null);
        log.withTag(logConfig.getLogTag());
        return log;
    }

    public static final JoeLogger.Log warn(LogConfig logConfig, String str) {
        JoeLogger logger;
        str.getClass();
        if (logConfig == null || (logger = logConfig.getLogger()) == null) {
            return null;
        }
        JoeLogger.Log log = new JoeLogger.Log(logger, LogLevel.WARN, str, null, 4, null);
        log.withTag(logConfig.getLogTag());
        return log;
    }

    public static final <T> T withErrorReporting(LogConfig logConfig, List<? extends Class<? extends Exception>> list, LogTag[] logTagArr, Function0<? extends T> function0) {
        JoeLogger logger;
        list.getClass();
        logTagArr.getClass();
        function0.getClass();
        try {
            return (T) function0.invoke();
        } catch (Exception e) {
            if (logConfig == null || (logger = logConfig.getLogger()) == null) {
                return null;
            }
            fq fqVar = new fq();
            fqVar.c(logTagArr);
            LogTag logTag = logConfig.getLogTag();
            ArrayList arrayList = fqVar.a;
            arrayList.add(logTag);
            JoeLoggerExtKt.logErrorIfNotIgnored(logger, e, list, (LogTag[]) arrayList.toArray(new LogTag[arrayList.size()]));
            return null;
        }
    }

    public static Object withErrorReporting$default(LogConfig logConfig, List list, LogTag[] logTagArr, Function0 function0, int i2, Object obj) {
        JoeLogger logger;
        if ((i2 & 1) != 0) {
            list = EmptyList.INSTANCE;
        }
        list.getClass();
        logTagArr.getClass();
        function0.getClass();
        try {
            return function0.invoke();
        } catch (Exception e) {
            if (logConfig == null || (logger = logConfig.getLogger()) == null) {
                return null;
            }
            fq fqVar = new fq();
            fqVar.c(logTagArr);
            LogTag logTag = logConfig.getLogTag();
            ArrayList arrayList = fqVar.a;
            arrayList.add(logTag);
            JoeLoggerExtKt.logErrorIfNotIgnored(logger, e, list, (LogTag[]) arrayList.toArray(new LogTag[arrayList.size()]));
            return null;
        }
    }

    public static final <T> T withErrorReporting(LogConfig logConfig, T t, List<? extends Class<? extends Exception>> list, LogTag[] logTagArr, Function0<? extends T> function0) {
        JoeLogger logger;
        list.getClass();
        logTagArr.getClass();
        function0.getClass();
        try {
            return (T) function0.invoke();
        } catch (Exception e) {
            if (logConfig != null && (logger = logConfig.getLogger()) != null) {
                fq fqVar = new fq();
                fqVar.c(logTagArr);
                LogTag logTag = logConfig.getLogTag();
                ArrayList arrayList = fqVar.a;
                arrayList.add(logTag);
                JoeLoggerExtKt.logErrorIfNotIgnored(logger, e, list, (LogTag[]) arrayList.toArray(new LogTag[arrayList.size()]));
            }
            return t;
        }
    }

    public static Object withErrorReporting$default(LogConfig logConfig, Object obj, List list, LogTag[] logTagArr, Function0 function0, int i2, Object obj2) {
        JoeLogger logger;
        if ((i2 & 2) != 0) {
            list = EmptyList.INSTANCE;
        }
        list.getClass();
        logTagArr.getClass();
        function0.getClass();
        try {
            return function0.invoke();
        } catch (Exception e) {
            if (logConfig != null && (logger = logConfig.getLogger()) != null) {
                fq fqVar = new fq();
                fqVar.c(logTagArr);
                LogTag logTag = logConfig.getLogTag();
                ArrayList arrayList = fqVar.a;
                arrayList.add(logTag);
                JoeLoggerExtKt.logErrorIfNotIgnored(logger, e, list, (LogTag[]) arrayList.toArray(new LogTag[arrayList.size()]));
            }
            return obj;
        }
    }
}
