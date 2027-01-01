package com.newleaf.app.android.victor.paylib.resume;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.CheckResponse;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rea;
import defpackage.ws1;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.zx8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentHelper$PaymentSession$queryOrderStatus$2", f = "ResumeSubscriptionPaymentHelper.kt", i = {1}, l = {234, 235}, m = "invokeSuspend", n = {"response"}, nl = {235, 247}, s = {"L$0"}, v = 2)
final class ResumeSubscriptionPaymentHelper$PaymentSession$queryOrderStatus$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ xw5 $loadingDialog;
    Object L$0;
    int label;
    final /* synthetic */ zx8 this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentHelper$PaymentSession$queryOrderStatus$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentHelper$PaymentSession$queryOrderStatus$2$1", f = "ResumeSubscriptionPaymentHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ xw5 $loadingDialog;
        final /* synthetic */ BaseResp<CheckResponse> $response;
        int label;
        final /* synthetic */ zx8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(xw5 xw5Var, zx8 zx8Var, BaseResp<CheckResponse> baseResp, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadingDialog = xw5Var;
            this.this$0 = zx8Var;
            this.$response = baseResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$loadingDialog, this.this$0, this.$response, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CheckResponse checkResponse;
            BaseResp<CheckResponse> baseResp;
            CheckResponse checkResponse2;
            Account account;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.$loadingDialog.dismiss();
            if (!this.this$0.c()) {
                return Unit.a;
            }
            if (!this.$response.isResponceOk() || (((checkResponse = this.$response.data) == null || checkResponse.getStatus() != 3) && ((baseResp = this.$response) == null || (checkResponse2 = baseResp.data) == null || checkResponse2.getStatus() != 4))) {
                this.this$0.d("switch_card_failed", null);
                zx8 zx8Var = this.this$0;
                String str = this.$response.msg;
                zx8.a(zx8Var);
            } else {
                this.this$0.d("switch_card_success", null);
                zx8 zx8Var2 = this.this$0;
                CheckResponse checkResponse3 = this.$response.data;
                if (!zx8Var2.f4781h && zx8Var2.c()) {
                    zx8Var2.f4781h = true;
                    if (checkResponse3 != null && (account = checkResponse3.getAccount()) != null) {
                        xxa.a.E0(account, true);
                    }
                    rea.h(zx8Var2.a, R.string.resume_subscription_success);
                    zx8Var2.c.r(checkResponse3 != null ? checkResponse3.getAdd_coins() : 0, checkResponse3 != null ? checkResponse3.getAdd_bonus() : 0, checkResponse3 != null ? checkResponse3.getCoins() : 0, checkResponse3 != null ? checkResponse3.getBonus() : 0, false, checkResponse3, true, true);
                    LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).post(Boolean.TRUE);
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResumeSubscriptionPaymentHelper$PaymentSession$queryOrderStatus$2(zx8 zx8Var, xw5 xw5Var, Continuation<? super ResumeSubscriptionPaymentHelper$PaymentSession$queryOrderStatus$2> continuation) {
        super(2, continuation);
        this.this$0 = zx8Var;
        this.$loadingDialog = xw5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResumeSubscriptionPaymentHelper$PaymentSession$queryOrderStatus$2(this.this$0, this.$loadingDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ResumeSubscriptionPaymentHelper$PaymentSession$queryOrderStatus$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        if (defpackage.ki1.S(r1, r4, r7) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L53
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L1d:
            kotlin.b.b(r8)
            goto L35
        L21:
            kotlin.b.b(r8)
            n3b r8 = defpackage.qp.c()
            zx8 r1 = r7.this$0
            java.lang.String r1 = r1.f4782i
            r7.label = r4
            java.lang.Object r8 = r8.J0(r1, r7)
            if (r8 != r0) goto L35
            goto L52
        L35:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentHelper$PaymentSession$queryOrderStatus$2$1 r4 = new com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentHelper$PaymentSession$queryOrderStatus$2$1
            xw5 r5 = r7.$loadingDialog
            zx8 r6 = r7.this$0
            r4.<init>(r5, r6, r8, r2)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r1, r4, r7)
            if (r7 != r0) goto L53
        L52:
            return r0
        L53:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentHelper$PaymentSession$queryOrderStatus$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
