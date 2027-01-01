package io.adjoe.foundation;

import io.adjoe.logging.SDKLoggingService;
import io.adjoe.utils.ShakeDetector;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k1 extends Lambda implements Function0 {
    public final /* synthetic */ SDKLoggingService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(SDKLoggingService sDKLoggingService) {
        super(0);
        this.a = sDKLoggingService;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SDKLoggingService.access$getLogDiskWriter(this.a).a();
        SDKLoggingService.access$getLogFileStore(this.a).a();
        C3041r0 c3041r0Access$getLogBackendSender = SDKLoggingService.access$getLogBackendSender(this.a);
        c3041r0Access$getLogBackendSender.j = null;
        c3041r0Access$getLogBackendSender.a(false);
        ShakeDetector shakeDetectorAccess$getShakeDetector = SDKLoggingService.access$getShakeDetector(this.a);
        if (shakeDetectorAccess$getShakeDetector != null) {
            shakeDetectorAccess$getShakeDetector.stop();
        }
        return Unit.a;
    }
}
