package com.newleaf.app.android.victor.hall.discover;

import defpackage.j2b;
import defpackage.ld8;
import defpackage.m55;
import defpackage.md8;
import defpackage.nd8;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.PvHelper$PvData$bindLifecycleOwner$1", f = "PvHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class PvHelper$PvData$bindLifecycleOwner$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ nd8 $source;
    int label;
    final /* synthetic */ md8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PvHelper$PvData$bindLifecycleOwner$1(nd8 nd8Var, md8 md8Var, Continuation<? super PvHelper$PvData$bindLifecycleOwner$1> continuation) {
        super(2, continuation);
        this.$source = nd8Var;
        this.this$0 = md8Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PvHelper$PvData$bindLifecycleOwner$1(this.$source, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PvHelper$PvData$bindLifecycleOwner$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.$source.a.getLifecycle().a((ld8) this.this$0.f.getValue());
        return Unit.a;
    }
}
