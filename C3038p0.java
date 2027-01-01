package io.adjoe.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class C3038p0 extends Lambda implements Function0 {
    public final /* synthetic */ C3041r0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3038p0(C3041r0 c3041r0) {
        super(0);
        this.a = c3041r0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C0 c0 = this.a.b;
        synchronized (c0) {
            c0.g.set(false);
        }
        this.a.k.set(false);
        if (this.a.l.getAndSet(false)) {
            C3041r0 c3041r0 = this.a;
            c3041r0.j = null;
            c3041r0.a(true);
        }
        return Unit.a;
    }
}
