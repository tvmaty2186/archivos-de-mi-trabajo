package io.adjoe.foundation;

import io.adjoe.logging.SDKLoggingService;
import io.adjoe.utils.ShakeDetector;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j1 extends Lambda implements Function0 {
    public final /* synthetic */ SDKLoggingService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(SDKLoggingService sDKLoggingService) {
        super(0);
        this.a = sDKLoggingService;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C3047u0 c3047u0Access$getLogDiskWriter = SDKLoggingService.access$getLogDiskWriter(this.a);
        c3047u0Access$getLogDiskWriter.getClass();
        Time timeNow = TimeKt.now();
        c3047u0Access$getLogDiskWriter.f = timeNow;
        c3047u0Access$getLogDiskWriter.d.io(C3047u0.g, new C3043s0(c3047u0Access$getLogDiskWriter, timeNow));
        C0 c0Access$getLogFileStore = SDKLoggingService.access$getLogFileStore(this.a);
        c0Access$getLogFileStore.getClass();
        Time timeNow2 = TimeKt.now();
        c0Access$getLogFileStore.e = timeNow2;
        c0Access$getLogFileStore.c.io(C0.f3073h, new B0(c0Access$getLogFileStore, timeNow2));
        C3041r0 c3041r0Access$getLogBackendSender = SDKLoggingService.access$getLogBackendSender(this.a);
        c3041r0Access$getLogBackendSender.getClass();
        Time timeNow3 = TimeKt.now();
        c3041r0Access$getLogBackendSender.j = timeNow3;
        c3041r0Access$getLogBackendSender.c.io(C3041r0.m, new C3040q0(c3041r0Access$getLogBackendSender, timeNow3));
        ShakeDetector shakeDetectorAccess$getShakeDetector = SDKLoggingService.access$getShakeDetector(this.a);
        if (shakeDetectorAccess$getShakeDetector != null) {
            shakeDetectorAccess$getShakeDetector.start();
        }
        return Unit.a;
    }
}
