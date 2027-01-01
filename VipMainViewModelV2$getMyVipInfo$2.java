package com.newleaf.app.android.victor.vip.v2;

import defpackage.ws1;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.vip.v2.VipMainViewModelV2$getMyVipInfo$2", f = "VipMainViewModelV2.kt", i = {1, 1, 1}, l = {156, EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE}, m = "invokeSuspend", n = {"resp", "data", "$i$f$runOnMain"}, nl = {159, EventTypeExtended.EVENT_TYPE_EXTENDED_IMPRESSION_OPPORTUNITY_VALUE}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class VipMainViewModelV2$getMyVipInfo$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $isDisable;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipMainViewModelV2$getMyVipInfo$2(int i2, a aVar, Continuation<? super VipMainViewModelV2$getMyVipInfo$2> continuation) {
        super(2, continuation);
        this.$isDisable = i2;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VipMainViewModelV2$getMyVipInfo$2(this.$isDisable, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VipMainViewModelV2$getMyVipInfo$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ac, code lost:
    
        if (defpackage.ki1.S(r5, r6, r8) == r0) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 1
            r3 = 0
            r4 = 2
            if (r1 == 0) goto L26
            if (r1 == r2) goto L22
            if (r1 != r4) goto L1c
            java.lang.Object r0 = r8.L$1
            com.newleaf.app.android.victor.vip.VipMainInfoResp r0 = (com.newleaf.app.android.victor.vip.VipMainInfoResp) r0
            java.lang.Object r8 = r8.L$0
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            kotlin.b.b(r9)
            goto Laf
        L1c:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r3
        L22:
            kotlin.b.b(r9)
            goto L41
        L26:
            kotlin.b.b(r9)
            n3b r9 = defpackage.qp.c()
            r9.getClass()
            int r1 = r8.$isDisable
            com.newleaf.app.android.victor.deeplink.b r5 = com.newleaf.app.android.victor.deeplink.b.I
            java.lang.String r5 = r5.H
            r8.label = r2
            java.lang.String r6 = "1"
            java.lang.Object r9 = r9.I(r1, r6, r5, r8)
            if (r9 != r0) goto L41
            goto Lae
        L41:
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            boolean r1 = r9.isResponceOk()
            if (r1 == 0) goto Lb2
            T r1 = r9.data
            com.newleaf.app.android.victor.vip.VipMainInfoResp r1 = (com.newleaf.app.android.victor.vip.VipMainInfoResp) r1
            if (r1 == 0) goto L54
            java.lang.Integer r5 = r1.getPopupBundleSwitch()
            goto L55
        L54:
            r5 = r3
        L55:
            java.lang.String r6 = "member"
            com.newleaf.app.android.victor.marketing.a r7 = com.newleaf.app.android.victor.marketing.a.a
            r7.d(r5, r6)
            com.newleaf.app.android.victor.vip.v2.a r5 = r8.this$0
            r5.t = r1
            if (r1 == 0) goto L6d
            com.newleaf.app.android.victor.bean.Account r5 = r1.getAccount()
            if (r5 == 0) goto L6d
            com.newleaf.app.android.victor.manager.l r6 = defpackage.xxa.a
            r6.E0(r5, r2)
        L6d:
            com.newleaf.app.android.victor.manager.k r2 = com.newleaf.app.android.victor.manager.k.k
            T r5 = r9.data
            com.newleaf.app.android.victor.vip.VipMainInfoResp r5 = (com.newleaf.app.android.victor.vip.VipMainInfoResp) r5
            com.newleaf.app.android.victor.bean.PayPromotionInfo r5 = r5.getThird_pay_promo()
            com.newleaf.app.android.victor.bean.UserSysConfigInfo r2 = r2.t()
            if (r2 == 0) goto L80
            r2.setThird_pay_promo(r5)
        L80:
            com.newleaf.app.android.victor.paylib.a r2 = com.newleaf.app.android.victor.paylib.a.l
            T r5 = r9.data
            com.newleaf.app.android.victor.vip.VipMainInfoResp r5 = (com.newleaf.app.android.victor.vip.VipMainInfoResp) r5
            boolean r5 = r5.is_third_pay_blocked()
            r2.f2156i = r5
            com.newleaf.app.android.victor.vip.v2.a r2 = r8.this$0
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.vip.v2.VipMainViewModelV2$getMyVipInfo$2$invokeSuspend$$inlined$runOnMain$1 r6 = new com.newleaf.app.android.victor.vip.v2.VipMainViewModelV2$getMyVipInfo$2$invokeSuspend$$inlined$runOnMain$1
            r6.<init>(r3, r2, r1)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r8.L$1 = r9
            r9 = 0
            r8.I$0 = r9
            r8.label = r4
            java.lang.Object r8 = defpackage.ki1.S(r5, r6, r8)
            if (r8 != r0) goto Laf
        Lae:
            return r0
        Laf:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        Lb2:
            java.lang.String r8 = r9.msg
            defpackage.my5.h(r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.vip.v2.VipMainViewModelV2$getMyVipInfo$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
