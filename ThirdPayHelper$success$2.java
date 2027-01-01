package com.newleaf.app.android.victor.paylib.webpay;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.bean.CheckResponse;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.util.g;
import defpackage.j2b;
import defpackage.m55;
import defpackage.nc8;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.webpay.ThirdPayHelper$success$2", f = "ThirdPayHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ThirdPayHelper$success$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ CheckResponse $checkResponse;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThirdPayHelper$success$2(a aVar, CheckResponse checkResponse, Continuation<? super ThirdPayHelper$success$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$checkResponse = checkResponse;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ThirdPayHelper$success$2(this.this$0, this.$checkResponse, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ThirdPayHelper$success$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        WebPayConfig.WebSkuDetail webSkuDetail = this.this$0.c;
        if (webSkuDetail != null && webSkuDetail.getIsSub()) {
            g gVar = g.a;
            g.s0(false);
        }
        nc8 nc8Var = this.this$0.d;
        if (nc8Var != null) {
            nc8Var.r(this.$checkResponse.getAdd_coins(), this.$checkResponse.getAdd_bonus(), this.$checkResponse.getCoins(), this.$checkResponse.getBonus(), false, this.$checkResponse, true, false);
        }
        WebPayConfig.WebSkuDetail webSkuDetail2 = this.this$0.c;
        if (webSkuDetail2 != null && webSkuDetail2.getIsSub() && this.$checkResponse.getOrder_type() != 9) {
            LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).post(Boxing.boxBoolean(true));
        }
        WebPayConfig.WebSkuDetail webSkuDetail3 = this.this$0.c;
        if (webSkuDetail3 != null && !webSkuDetail3.getIsSub()) {
            LiveEventBus.get(EventBusConfigKt.EVENT_BILLING_BUY_SUCCESS).post(Boxing.boxBoolean(true));
        }
        a aVar = this.this$0;
        aVar.d = null;
        aVar.a = null;
        aVar.b = null;
        aVar.c = null;
        return Unit.a;
    }
}
