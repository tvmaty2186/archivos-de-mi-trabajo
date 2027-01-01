package io.adjoe.core.net;

import android.app.Activity;
import io.adjoe.executor.JoExecutorScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d4 extends Lambda implements Function0 {
    public final /* synthetic */ j4 a;
    public final /* synthetic */ Activity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(j4 j4Var, Activity activity) {
        super(0);
        this.a = j4Var;
        this.b = activity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((JoExecutorScope) g9.a.getValue()).cpu(new h4(this.a, this.b, false));
        return Unit.a;
    }
}
