package io.adjoe.foundation;

import android.content.Context;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logging.SDKLoggingService;
import io.adjoe.utils.ActivityTracker;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i1 extends Lambda implements Function0 {
    public final /* synthetic */ SDKLoggingService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(SDKLoggingService sDKLoggingService) {
        super(0);
        this.a = sDKLoggingService;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = AbstractC3011c.a;
        SDKLoggingService sDKLoggingService = this.a;
        Context context = sDKLoggingService.c;
        ActivityTracker activityTracker = sDKLoggingService.f3080i;
        JoExecutorScope joExecutorScope = sDKLoggingService.d;
        C3055y0 c3055y0 = (C3055y0) sDKLoggingService.p.getValue();
        context.getClass();
        activityTracker.getClass();
        joExecutorScope.getClass();
        c3055y0.getClass();
        return null;
    }
}
