package com.newleaf.app.android.victor.rewards.bindemail;

import defpackage.cm0;
import defpackage.ir3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lir3;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/rewards/bean/EmailVerifyCodeResp;", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeViewModel$checkEmailCode$1", f = "BindEmailCodeViewModel.kt", i = {0, 1, 1}, l = {57, 60}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "resp"}, nl = {58, 62}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class BindEmailCodeViewModel$checkEmailCode$1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ cm0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindEmailCodeViewModel$checkEmailCode$1(String str, cm0 cm0Var, Continuation<? super BindEmailCodeViewModel$checkEmailCode$1> continuation) {
        super(2, continuation);
        this.$code = str;
        this.this$0 = cm0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BindEmailCodeViewModel$checkEmailCode$1 bindEmailCodeViewModel$checkEmailCode$1 = new BindEmailCodeViewModel$checkEmailCode$1(this.$code, this.this$0, continuation);
        bindEmailCodeViewModel$checkEmailCode$1.L$0 = obj;
        return bindEmailCodeViewModel$checkEmailCode$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
        return ((BindEmailCodeViewModel$checkEmailCode$1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
    
        if (r0.emit(r8, r7) == r1) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            ir3 r0 = (defpackage.ir3) r0
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L25
            if (r2 == r4) goto L21
            if (r2 != r3) goto L1a
            java.lang.Object r7 = r7.L$1
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L61
        L1a:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            r7 = 0
            return r7
        L21:
            kotlin.b.b(r8)
            goto L39
        L25:
            kotlin.b.b(r8)
            n3b r8 = defpackage.qp.c()
            java.lang.String r2 = r7.$code
            r7.L$0 = r0
            r7.label = r4
            java.lang.Object r8 = r8.X0(r2, r7)
            if (r8 != r1) goto L39
            goto L60
        L39:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            boolean r2 = r8.isResponceOk()
            if (r2 == 0) goto L64
            cm0 r2 = r7.this$0
            java.lang.String r4 = r2.f458h
            r5 = 8
            java.lang.String r6 = "verify_page_verify_complete"
            defpackage.cm0.k(r2, r6, r4, r5)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r7.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$1 = r2
            r7.label = r3
            java.lang.Object r7 = r0.emit(r8, r7)
            if (r7 != r1) goto L61
        L60:
            return r1
        L61:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L64:
            com.newleaf.app.android.victor.net.exception.ErrException r0 = new com.newleaf.app.android.victor.net.exception.ErrException
            int r7 = r8.code
            java.lang.String r1 = java.lang.String.valueOf(r7)
            java.lang.String r2 = r8.msg
            r4 = 4
            r5 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeViewModel$checkEmailCode$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
