package com.newleaf.app.android.victor.paylib.resume;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.ResumeSubscriptionPauseResponse;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.j2b;
import defpackage.m55;
import defpackage.nc8;
import defpackage.qv7;
import defpackage.rea;
import defpackage.t31;
import defpackage.ws1;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.yx8;
import defpackage.zx8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$2", f = "ResumeSubscriptionPaymentHelper.kt", i = {1}, l = {107, 108}, m = "invokeSuspend", n = {"response"}, nl = {108, 143}, s = {"L$0"}, v = 2)
final class ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ xw5 $loadingDialog;
    final /* synthetic */ String $orderId;
    final /* synthetic */ Integer $withCoupon;
    Object L$0;
    int label;
    final /* synthetic */ zx8 this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$2$1", f = "ResumeSubscriptionPaymentHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ xw5 $loadingDialog;
        final /* synthetic */ String $orderId;
        final /* synthetic */ BaseResp<ResumeSubscriptionPauseResponse> $response;
        final /* synthetic */ Integer $withCoupon;
        int label;
        final /* synthetic */ zx8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(xw5 xw5Var, zx8 zx8Var, BaseResp<ResumeSubscriptionPauseResponse> baseResp, Integer num, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$loadingDialog = xw5Var;
            this.this$0 = zx8Var;
            this.$response = baseResp;
            this.$withCoupon = num;
            this.$orderId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$loadingDialog, this.this$0, this.$response, this.$withCoupon, this.$orderId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0069  */
        /* JADX WARN: Code duplicated, block: B:62:0x0122  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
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
            ResumeSubscriptionPauseResponse resumeSubscriptionPauseResponse = this.$response.data;
            resumeSubscriptionPauseResponse.setWithCoupon(this.$withCoupon);
            if (this.$response.isResponceOk() && resumeSubscriptionPauseResponse.getStatus() == 1 && resumeSubscriptionPauseResponse.getResult_code() == 3) {
                zx8 zx8Var = this.this$0;
                String err_msg = resumeSubscriptionPauseResponse.getErr_msg();
                BaseResp<ResumeSubscriptionPauseResponse> baseResp = this.$response;
                if (StringsKt.V(err_msg) && (err_msg = baseResp.msg) == null) {
                    err_msg = "";
                }
                zx8Var.d("early_restore_failed", err_msg);
                zx8 zx8Var2 = this.this$0;
                String order_id = resumeSubscriptionPauseResponse.getOrder_id();
                if (order_id == null) {
                    order_id = this.$orderId;
                } else {
                    if (StringsKt.V(order_id)) {
                        order_id = null;
                    }
                    if (order_id == null) {
                        order_id = this.$orderId;
                    }
                }
                zx8Var2.f4782i = order_id;
                zx8 zx8Var3 = this.this$0;
                resumeSubscriptionPauseResponse.getRenewal_url();
                zx8Var3.getClass();
                zx8 zx8Var4 = this.this$0;
                if (zx8Var4.c()) {
                    new t31(zx8Var4.a, ResumeSubscriptionPaymentDialog$State.RETRY_PAYMENT, new qv7(19, zx8Var4, resumeSubscriptionPauseResponse), new yx8(zx8Var4, 2)).show();
                    zx8Var4.d("early_restore_card_failed_show", null);
                }
            } else if (this.$response.isResponceOk() && resumeSubscriptionPauseResponse.getStatus() == 1 && (resumeSubscriptionPauseResponse.getResult_code() == 1 || resumeSubscriptionPauseResponse.getResult_code() == 2)) {
                this.this$0.d("early_restore_success", null);
                zx8 zx8Var5 = this.this$0;
                if (!zx8Var5.f4781h && zx8Var5.c()) {
                    zx8Var5.f4781h = true;
                    Account account = resumeSubscriptionPauseResponse.getAccount();
                    if (account != null) {
                        xxa.a.E0(account, true);
                    }
                    rea.h(zx8Var5.a, R.string.resume_subscription_success);
                    nc8 nc8Var = zx8Var5.c;
                    Account account2 = resumeSubscriptionPauseResponse.getAccount();
                    int coins = account2 != null ? account2.getCoins() : 0;
                    Account account3 = resumeSubscriptionPauseResponse.getAccount();
                    nc8Var.r(0, 0, coins, account3 != null ? account3.getBonus() : 0, false, resumeSubscriptionPauseResponse, true, true);
                    LiveEventBus.get(EventBusConfigKt.EVENT_VIP_SUBSCRIBE_SUCCESS).post(Boolean.TRUE);
                }
            } else {
                zx8 zx8Var6 = this.this$0;
                String err_msg2 = resumeSubscriptionPauseResponse.getErr_msg();
                if (err_msg2 == null) {
                    str = this.$response.msg;
                } else {
                    str = StringsKt.V(err_msg2) ? null : err_msg2;
                    if (str == null) {
                        str = this.$response.msg;
                    }
                }
                zx8Var6.d("early_restore_failed", str);
                zx8.b(this.this$0);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$2(String str, Integer num, xw5 xw5Var, zx8 zx8Var, Continuation<? super ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$2> continuation) {
        super(2, continuation);
        this.$orderId = str;
        this.$withCoupon = num;
        this.$loadingDialog = xw5Var;
        this.this$0 = zx8Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$2(this.$orderId, this.$withCoupon, this.$loadingDialog, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
    
        if (defpackage.ki1.S(r11, r3, r10) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L16
            java.lang.Object r10 = r10.L$0
            com.newleaf.app.android.victor.base.BaseResp r10 = (com.newleaf.app.android.victor.base.BaseResp) r10
            kotlin.b.b(r11)
            goto L59
        L16:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            r10 = 0
            return r10
        L1d:
            kotlin.b.b(r11)
            goto L35
        L21:
            kotlin.b.b(r11)
            n3b r11 = defpackage.qp.c()
            java.lang.String r1 = r10.$orderId
            java.lang.Integer r4 = r10.$withCoupon
            r10.label = r3
            java.lang.Object r11 = r11.n1(r1, r4, r10)
            if (r11 != r0) goto L35
            goto L58
        L35:
            r6 = r11
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            pa2 r11 = defpackage.ow2.a
            yg4 r11 = defpackage.b46.a
            com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$2$1 r3 = new com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$2$1
            xw5 r4 = r10.$loadingDialog
            zx8 r5 = r10.this$0
            java.lang.Integer r7 = r10.$withCoupon
            java.lang.String r8 = r10.$orderId
            r9 = 0
            r3.<init>(r4, r5, r6, r7, r8, r9)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r10.L$0 = r1
            r10.label = r2
            java.lang.Object r10 = defpackage.ki1.S(r11, r3, r10)
            if (r10 != r0) goto L59
        L58:
            return r0
        L59:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
