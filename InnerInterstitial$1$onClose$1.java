package com.cms.ad.sdk.inner;

import com.cms.ad.sdk.request.AdUnitState;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.cms.ad.sdk.inner.InnerInterstitial$1$onClose$1", f = "InnerInterstitial.kt", i = {}, l = {86}, m = "invokeSuspend", n = {}, nl = {87}, s = {}, v = 2)
public final class InnerInterstitial$1$onClose$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ InnerInterstitial this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerInterstitial$1$onClose$1(InnerInterstitial innerInterstitial, Continuation<? super InnerInterstitial$1$onClose$1> continuation) {
        super(2, continuation);
        this.this$0 = innerInterstitial;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InnerInterstitial$1$onClose$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InnerInterstitial$1$onClose$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String adUnitId;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            InnerInterstitial innerInterstitial = this.this$0;
            String subSlotId = innerInterstitial.adLinkInfo.getSubSlotId();
            AdUnitState adUnitState = this.this$0.get_adUnitState();
            if (adUnitState == null || (adUnitId = adUnitState.getAdUnitId()) == null) {
                adUnitId = "";
            }
            this.label = 1;
            if (innerInterstitial.onAdUnitClose(subSlotId, adUnitId, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        return Unit.a;
    }
}
