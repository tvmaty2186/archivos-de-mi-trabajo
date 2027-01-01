package com.newleaf.app.android.victor.paylib.webpay;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.OrderResponse;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.webpay.ThirdPayHelper$createOrderForDirectThirdPay$2$1$1", f = "ThirdPayHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class ThirdPayHelper$createOrderForDirectThirdPay$2$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<String, Unit> $createdOrderIdInvoke;
    final /* synthetic */ Ref$ObjectRef<BaseResp<OrderResponse>> $resp;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ThirdPayHelper$createOrderForDirectThirdPay$2$1$1(Function1<? super String, Unit> function1, Ref$ObjectRef<BaseResp<OrderResponse>> ref$ObjectRef, a aVar, Continuation<? super ThirdPayHelper$createOrderForDirectThirdPay$2$1$1> continuation) {
        super(2, continuation);
        this.$createdOrderIdInvoke = function1;
        this.$resp = ref$ObjectRef;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThirdPayHelper$createOrderForDirectThirdPay$2$1$1(this.$createdOrderIdInvoke, this.$resp, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ThirdPayHelper$createOrderForDirectThirdPay$2$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        Function1<String, Unit> function1 = this.$createdOrderIdInvoke;
        if (function1 != null) {
            BaseResp<OrderResponse> baseResp = this.$resp.element;
            baseResp.getClass();
            OrderResponse orderResponse = baseResp.data;
            orderResponse.getClass();
            function1.invoke(orderResponse.getOrder_id());
        } else {
            a aVar = this.this$0;
            BaseResp<OrderResponse> baseResp2 = this.$resp.element;
            baseResp2.getClass();
            OrderResponse orderResponse2 = baseResp2.data;
            orderResponse2.getClass();
            String order_id = orderResponse2.getOrder_id();
            order_id.getClass();
            BaseResp<OrderResponse> baseResp3 = this.$resp.element;
            baseResp3.getClass();
            OrderResponse orderResponse3 = baseResp3.data;
            orderResponse3.getClass();
            String merchant_order_id = orderResponse3.getMerchant_order_id();
            BaseResp<OrderResponse> baseResp4 = this.$resp.element;
            baseResp4.getClass();
            OrderResponse orderResponse4 = baseResp4.data;
            orderResponse4.getClass();
            String paymentLink = orderResponse4.getPaymentLink();
            a aVar2 = a.f;
            aVar.e(order_id, merchant_order_id, paymentLink);
        }
        return Unit.a;
    }
}
