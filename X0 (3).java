package io.adjoe.foundation;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.LogConfig;
import io.adjoe.logging.SDKLoggingService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class X0 extends Lambda implements Function0 {
    public final /* synthetic */ SDKLoggingService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X0(SDKLoggingService sDKLoggingService) {
        super(0);
        this.a = sDKLoggingService;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SDKLoggingService sDKLoggingService = this.a;
        LogConfig logConfig = sDKLoggingService.f3079h;
        C0 c0 = (C0) sDKLoggingService.l.getValue();
        SDKLoggingService sDKLoggingService2 = this.a;
        JoExecutorScope joExecutorScope = sDKLoggingService2.d;
        A0 a0 = (A0) sDKLoggingService2.j.getValue();
        C3055y0 c3055y0Access$getLogFileExporter = SDKLoggingService.access$getLogFileExporter(this.a);
        SDKLoggingService sDKLoggingService3 = this.a;
        return new C3041r0(logConfig, c0, joExecutorScope, a0, c3055y0Access$getLogFileExporter, new C3022h0(this.a.f), sDKLoggingService3.f, (I0) sDKLoggingService3.n.getValue(), new C3032m0(this.a.a));
    }
}
