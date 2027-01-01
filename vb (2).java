package io.adjoe.core.net;

import android.app.Activity;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class vb extends Lambda implements Function0 {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ RewardsConnectRegistrationListener b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb(Activity activity, RewardsConnectRegistrationListener rewardsConnectRegistrationListener) {
        super(0);
        this.a = activity;
        this.b = rewardsConnectRegistrationListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        q9 q9Var = (q9) z3.D.getValue();
        Activity activity = this.a;
        RewardsConnectRegistrationListener rewardsConnectRegistrationListener = this.b;
        aa aaVar = (aa) q9Var;
        aaVar.getClass();
        activity.getClass();
        rewardsConnectRegistrationListener.getClass();
        ((JoExecutorScope) g9.a.getValue()).cpu(new v9(aaVar, activity, false, rewardsConnectRegistrationListener));
        return Unit.a;
    }
}
