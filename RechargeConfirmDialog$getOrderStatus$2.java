package com.newleaf.app.android.victor.paylib.dialog;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.CheckResponse;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.m55;
import defpackage.un8;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.paylib.dialog.RechargeConfirmDialog$getOrderStatus$2", f = "RechargeConfirmDialog.kt", i = {1}, l = {107, 108}, m = "invokeSuspend", n = {"resp"}, nl = {106, 127}, s = {"L$0"}, v = 2)
final class RechargeConfirmDialog$getOrderStatus$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $orderId;
    Object L$0;
    int label;
    final /* synthetic */ un8 this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.paylib.dialog.RechargeConfirmDialog$getOrderStatus$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.paylib.dialog.RechargeConfirmDialog$getOrderStatus$2$1", f = "RechargeConfirmDialog.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<CheckResponse> $resp;
        int label;
        final /* synthetic */ un8 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseResp<CheckResponse> baseResp, un8 un8Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$resp = baseResp;
            this.this$0 = un8Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$resp, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            if (this.$resp.isResponceOk() && (this.$resp.data.getStatus() == 1 || this.$resp.data.getStatus() == 3)) {
                com.newleaf.app.android.victor.paylib.webpay.a aVar = com.newleaf.app.android.victor.paylib.webpay.a.f;
                CheckResponse checkResponse = this.$resp.data;
                checkResponse.getClass();
                aVar.h(checkResponse);
            } else if (this.$resp.isResponceOk() && this.$resp.data.getErr_code() == 30005) {
                com.newleaf.app.android.victor.paylib.webpay.a.f.b(101, this.$resp.data.getErr_code(), dv9.h("err_code = ", this.$resp.data.getErr_code()));
            } else {
                com.newleaf.app.android.victor.paylib.webpay.a.c(com.newleaf.app.android.victor.paylib.webpay.a.f, 101, "status = " + this.$resp.data.getStatus(), 4);
            }
            this.this$0.p().dismiss();
            this.this$0.dismiss();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RechargeConfirmDialog$getOrderStatus$2(String str, un8 un8Var, Continuation<? super RechargeConfirmDialog$getOrderStatus$2> continuation) {
        super(2, continuation);
        this.$orderId = str;
        this.this$0 = un8Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RechargeConfirmDialog$getOrderStatus$2(this.$orderId, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RechargeConfirmDialog$getOrderStatus$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        if (defpackage.ki1.S(r1, r4, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r6 = r6.L$0
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            kotlin.b.b(r7)
            goto L53
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L1d:
            kotlin.b.b(r7)
            goto L37
        L21:
            kotlin.b.b(r7)
            java.lang.Class<gi1> r7 = defpackage.gi1.class
            java.lang.Object r7 = defpackage.ji1.n(r7)
            gi1 r7 = (defpackage.gi1) r7
            java.lang.String r1 = r6.$orderId
            r6.label = r4
            java.lang.Object r7 = r7.N(r1, r6)
            if (r7 != r0) goto L37
            goto L52
        L37:
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.paylib.dialog.RechargeConfirmDialog$getOrderStatus$2$1 r4 = new com.newleaf.app.android.victor.paylib.dialog.RechargeConfirmDialog$getOrderStatus$2$1
            un8 r5 = r6.this$0
            r4.<init>(r7, r5, r2)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r1, r4, r6)
            if (r6 != r0) goto L53
        L52:
            return r0
        L53:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.paylib.dialog.RechargeConfirmDialog$getOrderStatus$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
