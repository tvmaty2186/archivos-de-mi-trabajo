package com.newleaf.app.android.victor.hall.foryou.viewmodel;

import defpackage.j2b;
import defpackage.m55;
import defpackage.qt7;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.viewmodel.ForYouNewBookViewModel$mVideoListener$1$onProgress$1", f = "ForYouNewBookViewModel.kt", i = {0, 0}, l = {495}, m = "invokeSuspend", n = {"cacheInstance", "instance"}, nl = {496}, s = {"L$0", "L$1"}, v = 2)
final class ForYouNewBookViewModel$mVideoListener$1$onProgress$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $curPlayBackTime;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForYouNewBookViewModel$mVideoListener$1$onProgress$1(d dVar, long j, Continuation<? super ForYouNewBookViewModel$mVideoListener$1$onProgress$1> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$curPlayBackTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForYouNewBookViewModel$mVideoListener$1$onProgress$1(this.this$0, this.$curPlayBackTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ForYouNewBookViewModel$mVideoListener$1$onProgress$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        qt7 qt7Var;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            qt7 qt7Var2 = (qt7) this.this$0.x.e();
            d dVar = this.this$0;
            if (qt7Var2 != null) {
                long j = this.$curPlayBackTime;
                qt7Var2.a = dVar.v;
                qt7Var2.b = (int) j;
                qt7Var = qt7Var2;
            } else {
                int i3 = dVar.v;
                int i4 = (int) this.$curPlayBackTime;
                qt7Var = new qt7();
                qt7Var.a = i3;
                qt7Var.b = i4;
            }
            b0 b0Var = dVar.y;
            this.L$0 = SpillingKt.nullOutSpilledVariable(qt7Var2);
            this.L$1 = SpillingKt.nullOutSpilledVariable(qt7Var);
            this.label = 1;
            if (b0Var.emit(qt7Var, this) == coroutine_suspended) {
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
