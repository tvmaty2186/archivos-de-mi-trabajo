package com.newleaf.app.android.victor.report.kissreport;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportHelperImpl$reportLaunch$1", f = "ReportHelperImpl.kt", i = {0}, l = {184}, m = "invokeSuspend", n = {"$this$launch"}, nl = {185}, s = {"L$0"}, v = 2)
final class ReportHelperImpl$reportLaunch$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<ws1, Continuation<? super Unit>, Object> $block;
    final /* synthetic */ Function1<Exception, Unit> $err;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReportHelperImpl$reportLaunch$1(Function2<? super ws1, ? super Continuation<? super Unit>, ? extends Object> function2, Function1<? super Exception, Unit> function1, Continuation<? super ReportHelperImpl$reportLaunch$1> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.$err = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ReportHelperImpl$reportLaunch$1 reportHelperImpl$reportLaunch$1 = new ReportHelperImpl$reportLaunch$1(this.$block, this.$err, continuation);
        reportHelperImpl$reportLaunch$1.L$0 = obj;
        return reportHelperImpl$reportLaunch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportHelperImpl$reportLaunch$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                Function2<ws1, Continuation<? super Unit>, Object> function2 = this.$block;
                this.L$0 = SpillingKt.nullOutSpilledVariable(ws1Var);
                this.label = 1;
                Object objInvoke = function2.invoke(ws1Var, this);
                this = objInvoke;
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                this = this;
            }
        } catch (Exception e) {
            this.$err.invoke(e);
        }
        return Unit.a;
    }
}
