package com.newleaf.app.android.victor.hall.foryou.manage;

import com.newleaf.app.android.victor.hall.bean.AdvertPopBean;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.foryou.manage.PromotionHelper$showPromotion$1", f = "PromotionHelper.kt", i = {0, 1, 1}, l = {191, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "canShow"}, nl = {205, Sdk.SDKError.Reason.AD_LOAD_FAIL_RETRY_AFTER_VALUE}, s = {"L$0", "L$0", "I$0"}, v = 2)
final class PromotionHelper$showPromotion$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $chapterId;
    final /* synthetic */ AdvertPopBean $data;
    final /* synthetic */ Function1<Boolean, Unit> $showAction;
    int I$0;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PromotionHelper$showPromotion$1(c cVar, AdvertPopBean advertPopBean, String str, Function1<? super Boolean, Unit> function1, Continuation<? super PromotionHelper$showPromotion$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$data = advertPopBean;
        this.$chapterId = str;
        this.$showAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PromotionHelper$showPromotion$1 promotionHelper$showPromotion$1 = new PromotionHelper$showPromotion$1(this.this$0, this.$data, this.$chapterId, this.$showAction, continuation);
        promotionHelper$showPromotion$1.L$0 = obj;
        return promotionHelper$showPromotion$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PromotionHelper$showPromotion$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        if (defpackage.ki1.S(r2, r7, r10) == r1) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.foryou.manage.PromotionHelper$showPromotion$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
