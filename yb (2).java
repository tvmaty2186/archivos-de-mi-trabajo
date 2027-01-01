package io.adjoe.core.net;

import io.adjoe.sdk.connect.RewardsConnectResetListener;
import io.adjoe.sdk.studio.PlaytimeStudio;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class yb extends Lambda implements Function0 {
    public final /* synthetic */ RewardsConnectResetListener a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb(RewardsConnectResetListener rewardsConnectResetListener) {
        super(0);
        this.a = rewardsConnectResetListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        io.adjoe.sdk.internal.j jVar = PlaytimeStudio.a;
        RewardsConnectResetListener rewardsConnectResetListener = this.a;
        jVar.getClass();
        rewardsConnectResetListener.getClass();
        jVar.a();
        j0 j0Var = (j0) z3.o.getValue();
        j0Var.a.set("iua", false);
        j0Var.b = false;
        rewardsConnectResetListener.onSuccess();
        return Unit.a;
    }
}
