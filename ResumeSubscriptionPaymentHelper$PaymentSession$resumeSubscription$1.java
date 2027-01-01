package com.newleaf.app.android.victor.paylib.resume;

import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.m55;
import defpackage.xw5;
import defpackage.zx8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "exception", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$1", f = "ResumeSubscriptionPaymentHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ xw5 $loadingDialog;
    final /* synthetic */ String $orderId;
    final /* synthetic */ Integer $withCoupon;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ zx8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$1(xw5 xw5Var, zx8 zx8Var, String str, Integer num, Continuation<? super ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$1> continuation) {
        super(2, continuation);
        this.$loadingDialog = xw5Var;
        this.this$0 = zx8Var;
        this.$orderId = str;
        this.$withCoupon = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$1 resumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$1 = new ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$1(this.$loadingDialog, this.this$0, this.$orderId, this.$withCoupon, continuation);
        resumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$1.L$0 = obj;
        return resumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((ResumeSubscriptionPaymentHelper$PaymentSession$resumeSubscription$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ErrException errException = (ErrException) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.$loadingDialog.dismiss();
        this.this$0.d("early_restore_failed", errException.getMessage());
        if (this.this$0.c()) {
            zx8.b(this.this$0);
        }
        return Unit.a;
    }
}
