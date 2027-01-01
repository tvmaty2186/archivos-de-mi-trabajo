package com.newleaf.app.android.victor.manager;

import defpackage.b46;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.yg4;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1", f = "ComebackTimeDiscountManager.kt", i = {0}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_FULLSCREEN_VALUE}, m = "invokeSuspend", n = {"$i$f$runOnMain"}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_ACCEPT_INVITATION_VALUE}, s = {"I$0"}, v = 2)
final class ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    int label;

    public ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1(Continuation<? super ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1 comebackTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1 = new ComebackTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1(null);
            this.I$0 = 0;
            this.label = 1;
            if (ki1.S(yg4Var, comebackTimeDiscountManager$checkAndStartCountDownTask$1$1$invokeSuspend$$inlined$runOnMain$1, this) == coroutine_suspended) {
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
