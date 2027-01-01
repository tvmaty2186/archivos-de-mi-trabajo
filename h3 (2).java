package io.adjoe.core.net;

import io.adjoe.localization.Localization;
import io.adjoe.monitoring.SDKMonitor;
import io.adjoe.storage.Storage;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h3 extends Lambda implements Function0 {
    public static final h3 a = new h3();

    public h3() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new j4((q4) z3.q.getValue(), (Localization) z3.r.getValue(), (j0) z3.o.getValue(), (Storage) z3.f3070i.getValue(), (x1) z3.p.getValue(), (z4) z3.G.getValue(), (i0) z3.H.getValue(), (dd) z3.B.getValue(), (SDKMonitor) z3.N.getValue());
    }
}
