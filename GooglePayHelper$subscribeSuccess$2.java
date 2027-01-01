package com.newleaf.app.android.victor.paylib.iap;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.bean.CheckResponse;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.j2b;
import defpackage.m55;
import defpackage.nc8;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.iap.GooglePayHelper$subscribeSuccess$2", f = "GooglePayHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class GooglePayHelper$subscribeSuccess$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ CheckResponse $checkResponse;
    final /* synthetic */ boolean $isThird;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GooglePayHelper$subscribeSuccess$2(b bVar, CheckResponse checkResponse, boolean z, Continuation<? super GooglePayHelper$subscribeSuccess$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$checkResponse = checkResponse;
        this.$isThird = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GooglePayHelper$subscribeSuccess$2(this.this$0, this.$checkResponse, this.$isThird, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((GooglePayHelper$subscribeSuccess$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        b bVar = this.this$0;
        nc8 nc8Var = bVar.c;
        if (nc8Var != null) {
            nc8Var.r(0, 0, 0, 0, bVar.f, this.$checkResponse, this.$isThird, false);
        }
        if (this.$checkResponse.getOrder_type() != 9) {
            LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).post(Boxing.boxBoolean(true));
        }
        return Unit.a;
    }
}
