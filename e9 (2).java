package io.adjoe.core.net;

import defpackage.u44;
import io.adjoe.executor.JoExecutor;
import io.adjoe.logger.JoeLogger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e9 extends Lambda implements u44 {
    public static final e9 a = new e9();

    public e9() {
        super(3);
    }

    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        JoExecutor.Type type = (JoExecutor.Type) obj;
        String str = (String) obj2;
        Throwable th = (Throwable) obj3;
        type.getClass();
        str.getClass();
        th.getClass();
        JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Uncaught exception in executor scope");
        logInfo.withData(new Pair("Type", type), new Pair("Name", str));
        logInfo.withError(th);
        logInfo.log();
        return Unit.a;
    }
}
