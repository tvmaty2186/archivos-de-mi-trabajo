package com.newleaf.app.android.victor.view.floatview;

import com.applovin.sdk.AppLovinEventTypes;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import defpackage.b46;
import defpackage.heb;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.r32;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.view.floatview.SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2", f = "SubscribeLimitTimeDiscountFloatView.kt", i = {0, 0}, l = {231}, m = "invokeSuspend", n = {AppLovinEventTypes.USER_COMPLETED_LEVEL, "$i$f$runOnMain"}, nl = {234}, s = {"I$0", "I$1"}, v = 2)
final class SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ VipLimitTimeDiscountInfo $item;
    final /* synthetic */ heb $this_run;
    int I$0;
    int I$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2(VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo, heb hebVar, Continuation<? super SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2> continuation) {
        super(2, continuation);
        this.$item = vipLimitTimeDiscountInfo;
        this.$this_run = hebVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2(this.$item, this.$this_run, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            int iF = r32.f();
            VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo = this.$item;
            heb hebVar = this.$this_run;
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2$invokeSuspend$$inlined$runOnMain$1 subscribeLimitTimeDiscountFloatView$updateUi$1$1$2$invokeSuspend$$inlined$runOnMain$1 = new SubscribeLimitTimeDiscountFloatView$updateUi$1$1$2$invokeSuspend$$inlined$runOnMain$1(null, vipLimitTimeDiscountInfo, iF, hebVar);
            this.I$0 = iF;
            this.I$1 = 0;
            this.label = 1;
            if (ki1.S(yg4Var, subscribeLimitTimeDiscountFloatView$updateUi$1$1$2$invokeSuspend$$inlined$runOnMain$1, this) == coroutine_suspended) {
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
