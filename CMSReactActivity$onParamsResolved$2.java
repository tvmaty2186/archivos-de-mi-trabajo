package com.newleaf.app.android.victor.cmsrn;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.yw0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.CMSReactActivity$onParamsResolved$2", f = "CMSReactActivity.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, nl = {199}, s = {}, v = 2)
final class CMSReactActivity$onParamsResolved$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ yw0 $params;
    int label;
    final /* synthetic */ CMSReactActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CMSReactActivity$onParamsResolved$2(yw0 yw0Var, CMSReactActivity cMSReactActivity, Continuation<? super CMSReactActivity$onParamsResolved$2> continuation) {
        super(2, continuation);
        this.$params = yw0Var;
        this.this$0 = cMSReactActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CMSReactActivity$onParamsResolved$2(this.$params, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CMSReactActivity$onParamsResolved$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            yw0 yw0Var = this.$params;
            CMSReactActivity cMSReactActivity = this.this$0;
            this.label = 1;
            if (com.newleaf.app.android.victor.cmsrn.orchestrator.a.a.c(yw0Var, cMSReactActivity, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
