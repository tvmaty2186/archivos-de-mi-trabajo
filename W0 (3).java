package io.adjoe.foundation;

import io.adjoe.internal.lifecycle.AppState;
import io.adjoe.logging.SDKLoggingService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class W0 extends Lambda implements Function1 {
    public final /* synthetic */ SDKLoggingService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W0(SDKLoggingService sDKLoggingService) {
        super(1);
        this.a = sDKLoggingService;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AppState appState = (AppState) obj;
        appState.getClass();
        int i2 = V0.a[appState.ordinal()];
        if (i2 == 1) {
            SDKLoggingService sDKLoggingService = this.a;
            sDKLoggingService.d.io(new j1(sDKLoggingService));
        } else if (i2 == 2) {
            SDKLoggingService sDKLoggingService2 = this.a;
            sDKLoggingService2.d.io(new k1(sDKLoggingService2));
        }
        return Unit.a;
    }
}
