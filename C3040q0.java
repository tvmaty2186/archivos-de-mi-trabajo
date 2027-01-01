package io.adjoe.foundation;

import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3040q0 extends Lambda implements Function0 {
    public final /* synthetic */ C3041r0 a;
    public final /* synthetic */ Time b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3040q0(C3041r0 c3041r0, Time time) {
        super(0);
        this.a = c3041r0;
        this.b = time;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (Intrinsics.b(this.a.j, this.b)) {
            C3041r0 c3041r0 = this.a;
            c3041r0.j = null;
            c3041r0.a(false);
            C3041r0 c3041r1 = this.a;
            c3041r1.getClass();
            Time timeNow = TimeKt.now();
            c3041r1.j = timeNow;
            c3041r1.c.io(C3041r0.m, new C3040q0(c3041r1, timeNow));
        }
        return Unit.a;
    }
}
