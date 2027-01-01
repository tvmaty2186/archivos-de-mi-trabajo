package io.adjoe.foundation;

import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3036o0 extends Lambda implements Function1 {
    public final /* synthetic */ C3041r0 a;
    public final /* synthetic */ C3038p0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3036o0(C3041r0 c3041r0, C3038p0 c3038p0) {
        super(1);
        this.a = c3041r0;
        this.b = c3038p0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        T0 t0 = (T0) obj;
        t0.getClass();
        LogConfig logConfig = this.a.a;
        if (logConfig != null && logConfig.getLogger() != null) {
            C3041r0 c3041r0 = this.a;
            JoeLogger.Log logWarn = c3041r0.a.getLogger().warn("Failed to batch logs for sending.");
            logWarn.withTag(c3041r0.a.getLogTag());
            logWarn.withError(t0);
            logWarn.log();
        }
        this.b.invoke();
        return Unit.a;
    }
}
