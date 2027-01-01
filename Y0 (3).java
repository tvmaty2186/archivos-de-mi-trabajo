package io.adjoe.foundation;

import io.adjoe.joshi.Joshi;
import io.adjoe.logging.SDKLoggingService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class Y0 extends Lambda implements Function0 {
    public final /* synthetic */ SDKLoggingService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y0(SDKLoggingService sDKLoggingService) {
        super(0);
        this.a = sDKLoggingService;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SDKLoggingService sDKLoggingService = this.a;
        Joshi joshi = sDKLoggingService.a;
        A0 a0 = (A0) sDKLoggingService.j.getValue();
        C0 c0Access$getLogFileStore = SDKLoggingService.access$getLogFileStore(this.a);
        SDKLoggingService sDKLoggingService2 = this.a;
        return new C3047u0(joshi, a0, c0Access$getLogFileStore, sDKLoggingService2.d, sDKLoggingService2.f);
    }
}
