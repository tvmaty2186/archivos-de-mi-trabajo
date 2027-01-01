package io.adjoe.foundation;

import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.s0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3043s0 extends Lambda implements Function0 {
    public final /* synthetic */ C3047u0 a;
    public final /* synthetic */ Time b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3043s0(C3047u0 c3047u0, Time time) {
        super(0);
        this.a = c3047u0;
        this.b = time;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (Intrinsics.b(this.a.f, this.b)) {
            this.a.a();
            C3047u0 c3047u0 = this.a;
            c3047u0.getClass();
            Time timeNow = TimeKt.now();
            c3047u0.f = timeNow;
            c3047u0.d.io(C3047u0.g, new C3043s0(c3047u0, timeNow));
        }
        return Unit.a;
    }
}
