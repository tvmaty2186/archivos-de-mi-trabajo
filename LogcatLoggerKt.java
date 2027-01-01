package io.adjoe.logger;

import android.util.Log;
import defpackage.pi5;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¨\u0006\t"}, d2 = {"withLogCatLogging", "", "Lio/adjoe/logger/JoeLogger;", "logcatTag", "", "predicate", "Lkotlin/Function1;", "Lio/adjoe/logger/JoeLogger$LogItem;", "", "joelogger_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class LogcatLoggerKt {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogLevel.values().length];
            try {
                iArr[LogLevel.TRACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LogLevel.DEBUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LogLevel.INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LogLevel.WARN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LogLevel.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[LogLevel.CRITICAL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final void withLogCatLogging(JoeLogger joeLogger, String str, Function1<? super JoeLogger.LogItem, Boolean> function1) {
        joeLogger.getClass();
        str.getClass();
        function1.getClass();
        joeLogger.addListener(new pi5(function1, str, 1));
    }

    public static /* synthetic */ void withLogCatLogging$default(JoeLogger joeLogger, String str, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function1 = new Function1<JoeLogger.LogItem, Boolean>() { // from class: io.adjoe.logger.LogcatLoggerKt.withLogCatLogging.1
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(JoeLogger.LogItem logItem) {
                    logItem.getClass();
                    return Boolean.TRUE;
                }
            };
        }
        withLogCatLogging(joeLogger, str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void withLogCatLogging$lambda$2(Function1 function1, String str, JoeLogger.LogItem logItem) {
        function1.getClass();
        str.getClass();
        logItem.getClass();
        if (((Boolean) function1.invoke(logItem)).booleanValue()) {
            StringBuilder sb = new StringBuilder();
            Set<LogTag> tags = logItem.getTags();
            Set<LogTag> set = !tags.isEmpty() ? tags : null;
            sb.append(set != null ? CollectionsKt.U(set, ", ", "[", "] ", new Function1<LogTag, CharSequence>() { // from class: io.adjoe.logger.LogcatLoggerKt$withLogCatLogging$2$message$2
                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(LogTag logTag) {
                    logTag.getClass();
                    return logTag.getFullLabel();
                }
            }, 24) : "");
            sb.append(logItem.getMessage());
            sb.append(' ');
            Map<String, Object> logData = logItem.getLogData();
            if (logData.isEmpty()) {
                logData = null;
            }
            String string = logData != null ? logData.toString() : null;
            sb.append(string != null ? string : "");
            String string2 = sb.toString();
            Throwable throwable = logItem.getThrowable();
            int i2 = WhenMappings.$EnumSwitchMapping$0[logItem.getLevel().ordinal()];
            if (i2 == 3) {
                Log.i(str, string2, throwable);
            } else if (i2 == 5) {
                Log.e(str, string2, throwable);
            } else {
                if (i2 != 6) {
                    return;
                }
                Log.wtf(str, string2, throwable);
            }
        }
    }
}
