package com.newleaf.app.android.victor.common;

import defpackage.abc;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.lt8;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.HeartBeatManager$startHeartBeat$4", f = "HeartBeatManager.kt", i = {0}, l = {98}, m = "invokeSuspend", n = {"$this$launch"}, nl = {101}, s = {"L$0"}, v = 2)
final class HeartBeatManager$startHeartBeat$4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public HeartBeatManager$startHeartBeat$4(Continuation<? super HeartBeatManager$startHeartBeat$4> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HeartBeatManager$startHeartBeat$4 heartBeatManager$startHeartBeat$4 = new HeartBeatManager$startHeartBeat$4(continuation);
        heartBeatManager$startHeartBeat$4.L$0 = obj;
        return heartBeatManager$startHeartBeat$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((HeartBeatManager$startHeartBeat$4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0 && i2 != 1) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        while (abc.C(ws1Var)) {
            ((com.newleaf.app.android.victor.report.kissreport.b) lt8.a.j.getValue()).getClass();
            com.newleaf.app.android.victor.report.kissreport.b.g(0);
            this.L$0 = ws1Var;
            this.label = 1;
            if (l8c.e(15000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }
}
