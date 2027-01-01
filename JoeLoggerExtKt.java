package io.adjoe.logger;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.pi5;
import defpackage.qub;
import defpackage.t76;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\u001aE\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\u0010\u0003\u001a\u00060\u0004j\u0002`\u00052\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u00060\u0004j\u0002`\u00050\b0\u00072\u000e\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\f\u001a2\u0010\r\u001a\u00020\u0001*\u00020\u00022\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000f\u001ac\u0010\u0013\u001a\u0002H\u0014\"\u0004\b\u0000\u0010\u0014*\u00020\u00022\u0006\u0010\u0015\u001a\u0002H\u00142\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u00060\u0004j\u0002`\u00050\b0\u00072\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000b2\u000e\b\u0004\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0017H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001a_\u0010\u0013\u001a\u0004\u0018\u0001H\u0014\"\u0004\b\u0000\u0010\u0014*\u00020\u00022\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u00060\u0004j\u0002`\u00050\b0\u00072\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000b2\u0010\b\u0004\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00140\u0017H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0019\u001a7\u0010\u001a\u001a\u0004\u0018\u0001H\u0014\"\u0004\b\u0000\u0010\u0014*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00112\u0010\b\u0004\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00140\u0017H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001ak\u0010\u001d\u001a\u0002H\u0014\"\u0004\b\u0000\u0010\u0014*\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000b2\"\b\u0006\u0010 \u001a\u001c\u0012\u0004\u0012\u0002H\u0014\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010\"0!0\u000f2\u000e\b\u0004\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0017H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010#\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006$"}, d2 = {"logErrorIfNotIgnored", "", "Lio/adjoe/logger/JoeLogger;", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "ignoredErrors", "", "Ljava/lang/Class;", "tags", "", "Lio/adjoe/logger/LogTag;", "(Lio/adjoe/logger/JoeLogger;Ljava/lang/Exception;Ljava/util/List;[Lio/adjoe/logger/LogTag;)V", "withCustomListener", "predicate", "Lkotlin/Function1;", "Lio/adjoe/logger/JoeLogger$LogItem;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "withErrorReporting", RequestConfiguration.MAX_AD_CONTENT_RATING_T, com.unity3d.ads.BuildConfig.FLAVOR, "block", "Lkotlin/Function0;", "(Lio/adjoe/logger/JoeLogger;Ljava/lang/Object;Ljava/util/List;[Lio/adjoe/logger/LogTag;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "(Lio/adjoe/logger/JoeLogger;Ljava/util/List;[Lio/adjoe/logger/LogTag;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "withErrorReportingIf", "logErrors", "(Lio/adjoe/logger/JoeLogger;ZLkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "withTimedTracing", "name", "", "data", "", "", "(Lio/adjoe/logger/JoeLogger;Ljava/lang/String;[Lio/adjoe/logger/LogTag;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "joelogger_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class JoeLoggerExtKt {
    public static final void logErrorIfNotIgnored(JoeLogger joeLogger, Exception exc, List<? extends Class<? extends Exception>> list, LogTag[] logTagArr) {
        joeLogger.getClass();
        exc.getClass();
        list.getClass();
        logTagArr.getClass();
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((Class) it.next()).isAssignableFrom(exc.getClass())) {
                    return;
                }
            }
        }
        JoeLogger.Log logError = joeLogger.error("Unknown error happened");
        logError.withTag(CommonTags.INSTANCE.getUnknown());
        qub.r(logError, (LogTag[]) Arrays.copyOf(logTagArr, logTagArr.length), exc);
    }

    public static final void withCustomListener(JoeLogger joeLogger, Function1<? super JoeLogger.LogItem, Boolean> function1, Function1<? super JoeLogger.LogItem, Unit> function2) {
        joeLogger.getClass();
        function1.getClass();
        function2.getClass();
        joeLogger.addListener(new pi5(function1, function2, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void withCustomListener$lambda$3(Function1 function1, Function1 function2, JoeLogger.LogItem logItem) {
        function1.getClass();
        function2.getClass();
        logItem.getClass();
        if (((Boolean) function1.invoke(logItem)).booleanValue()) {
            function2.invoke(logItem);
        }
    }

    public static final <T> T withErrorReporting(JoeLogger joeLogger, List<? extends Class<? extends Exception>> list, LogTag[] logTagArr, Function0<? extends T> function0) {
        joeLogger.getClass();
        list.getClass();
        logTagArr.getClass();
        function0.getClass();
        try {
            return (T) function0.invoke();
        } catch (Exception e) {
            logErrorIfNotIgnored(joeLogger, e, list, logTagArr);
            return null;
        }
    }

    public static Object withErrorReporting$default(JoeLogger joeLogger, List list, LogTag[] logTagArr, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = EmptyList.INSTANCE;
        }
        joeLogger.getClass();
        list.getClass();
        logTagArr.getClass();
        function0.getClass();
        try {
            return function0.invoke();
        } catch (Exception e) {
            logErrorIfNotIgnored(joeLogger, e, list, logTagArr);
            return null;
        }
    }

    public static final <T> T withErrorReportingIf(JoeLogger joeLogger, boolean z, Function0<? extends T> function0) {
        joeLogger.getClass();
        function0.getClass();
        if (!z) {
            try {
                return (T) function0.invoke();
            } catch (Exception unused) {
                return null;
            }
        }
        LogTag[] logTagArr = new LogTag[0];
        EmptyList emptyList = EmptyList.INSTANCE;
        try {
            return (T) function0.invoke();
        } catch (Exception e) {
            logErrorIfNotIgnored(joeLogger, e, emptyList, logTagArr);
            return null;
        }
    }

    public static final <T> T withTimedTracing(JoeLogger joeLogger, String str, LogTag[] logTagArr, Function1<? super T, ? extends Map<String, ? extends Object>> function1, Function0<? extends T> function0) throws Exception {
        joeLogger.getClass();
        str.getClass();
        logTagArr.getClass();
        function1.getClass();
        function0.getClass();
        Time timeNow = TimeKt.now();
        JoeLogger.Log logTrace = joeLogger.trace(str.concat(" was started"));
        logTrace.withTag((LogTag[]) Arrays.copyOf(logTagArr, logTagArr.length));
        logTrace.withData(t76.c(new Pair(CommonDataKey.START_TIME, timeNow)));
        logTrace.log();
        try {
            T t = (T) function0.invoke();
            JoeLogger.Log logTrace2 = joeLogger.trace(str.concat(" was finished"));
            logTrace2.withTag((LogTag[]) Arrays.copyOf(logTagArr, logTagArr.length));
            logTrace2.withData(b.k((Map) function1.invoke(t), b.h(new Pair(CommonDataKey.START_TIME, timeNow), new Pair(CommonDataKey.TOTAL_TIME, TimeKt.now().minus(timeNow)))));
            logTrace2.log();
            return t;
        } catch (Exception e) {
            JoeLogger.Log logError = joeLogger.error(str.concat(" was finished with an error"));
            logError.withTag(CommonTags.INSTANCE.getUnknown());
            logError.withTag((LogTag[]) Arrays.copyOf(logTagArr, logTagArr.length));
            logError.withData(b.h(new Pair(CommonDataKey.START_TIME, timeNow), new Pair(CommonDataKey.TOTAL_TIME, TimeKt.now().minus(timeNow))));
            logError.withError(e);
            logError.log();
            throw e;
        }
    }

    public static Object withTimedTracing$default(JoeLogger joeLogger, String str, LogTag[] logTagArr, Function1 function1, Function0 function0, int i2, Object obj) throws Exception {
        if ((i2 & 4) != 0) {
            function1 = new Function1() { // from class: io.adjoe.logger.JoeLoggerExtKt.withTimedTracing.1
                @Override // kotlin.jvm.functions.Function1
                public final Map invoke(Object obj2) {
                    return b.d();
                }
            };
        }
        joeLogger.getClass();
        str.getClass();
        logTagArr.getClass();
        function1.getClass();
        function0.getClass();
        Time timeNow = TimeKt.now();
        JoeLogger.Log logTrace = joeLogger.trace(str.concat(" was started"));
        logTrace.withTag((LogTag[]) Arrays.copyOf(logTagArr, logTagArr.length));
        logTrace.withData(t76.c(new Pair(CommonDataKey.START_TIME, timeNow)));
        logTrace.log();
        try {
            Object objInvoke = function0.invoke();
            JoeLogger.Log logTrace2 = joeLogger.trace(str.concat(" was finished"));
            logTrace2.withTag((LogTag[]) Arrays.copyOf(logTagArr, logTagArr.length));
            logTrace2.withData(b.k((Map) function1.invoke(objInvoke), b.h(new Pair(CommonDataKey.START_TIME, timeNow), new Pair(CommonDataKey.TOTAL_TIME, TimeKt.now().minus(timeNow)))));
            logTrace2.log();
            return objInvoke;
        } catch (Exception e) {
            JoeLogger.Log logError = joeLogger.error(str.concat(" was finished with an error"));
            logError.withTag(CommonTags.INSTANCE.getUnknown());
            logError.withTag((LogTag[]) Arrays.copyOf(logTagArr, logTagArr.length));
            logError.withData(b.h(new Pair(CommonDataKey.START_TIME, timeNow), new Pair(CommonDataKey.TOTAL_TIME, TimeKt.now().minus(timeNow))));
            logError.withError(e);
            logError.log();
            throw e;
        }
    }

    public static final <T> T withErrorReporting(JoeLogger joeLogger, T t, List<? extends Class<? extends Exception>> list, LogTag[] logTagArr, Function0<? extends T> function0) {
        joeLogger.getClass();
        list.getClass();
        logTagArr.getClass();
        function0.getClass();
        try {
            return (T) function0.invoke();
        } catch (Exception e) {
            logErrorIfNotIgnored(joeLogger, e, list, logTagArr);
            return t;
        }
    }

    public static Object withErrorReporting$default(JoeLogger joeLogger, Object obj, List list, LogTag[] logTagArr, Function0 function0, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            list = EmptyList.INSTANCE;
        }
        joeLogger.getClass();
        list.getClass();
        logTagArr.getClass();
        function0.getClass();
        try {
            return function0.invoke();
        } catch (Exception e) {
            logErrorIfNotIgnored(joeLogger, e, list, logTagArr);
            return obj;
        }
    }
}
