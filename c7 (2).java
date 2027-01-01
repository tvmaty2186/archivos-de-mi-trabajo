package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogLevel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c7 extends Lambda implements Function1 {
    public static final c7 a = new c7();

    public c7() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        JoeLogger.LogItem logItem = (JoeLogger.LogItem) obj;
        logItem.getClass();
        return Boolean.valueOf(logItem.getLevel() == LogLevel.INFO);
    }
}
