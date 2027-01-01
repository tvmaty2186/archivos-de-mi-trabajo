package com.newleaf.app.android.victor.profile.redeemcode;

import defpackage.mq8;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeViewModel$exchangeCode$2", f = "RedeemCodeViewModel.kt", i = {0, 1, 1, 1}, l = {62, 147}, m = "invokeSuspend", n = {"scene", "resp", "scene", "$i$f$runOnMain"}, nl = {63, 150}, s = {"I$0", "L$0", "I$0", "I$1"}, v = 2)
final class RedeemCodeViewModel$exchangeCode$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ mq8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedeemCodeViewModel$exchangeCode$2(mq8 mq8Var, String str, Continuation<? super RedeemCodeViewModel$exchangeCode$2> continuation) {
        super(2, continuation);
        this.this$0 = mq8Var;
        this.$code = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RedeemCodeViewModel$exchangeCode$2(this.this$0, this.$code, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RedeemCodeViewModel$exchangeCode$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0068, code lost:
    
        if (defpackage.ki1.S(r7, r8, r9) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 0
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L24
            if (r1 == r5) goto L1e
            if (r1 != r4) goto L18
            java.lang.Object r9 = r9.L$0
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            kotlin.b.b(r10)
            goto L6b
        L18:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r9)
            return r2
        L1e:
            int r1 = r9.I$0
            kotlin.b.b(r10)
            goto L49
        L24:
            kotlin.b.b(r10)
            mq8 r10 = r9.this$0
            java.lang.String r10 = r10.f3667h
            int r10 = r10.length()
            if (r10 <= 0) goto L33
            r1 = r5
            goto L34
        L33:
            r1 = r3
        L34:
            java.lang.Class<n3b> r10 = defpackage.n3b.class
            java.lang.Object r10 = defpackage.ji1.n(r10)
            n3b r10 = (defpackage.n3b) r10
            java.lang.String r6 = r9.$code
            r9.I$0 = r1
            r9.label = r5
            java.lang.Object r10 = r10.z0(r6, r1, r9)
            if (r10 != r0) goto L49
            goto L6a
        L49:
            com.newleaf.app.android.victor.base.BaseResp r10 = (com.newleaf.app.android.victor.base.BaseResp) r10
            mq8 r5 = r9.this$0
            java.lang.String r6 = r9.$code
            pa2 r7 = defpackage.ow2.a
            yg4 r7 = defpackage.b46.a
            com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeViewModel$exchangeCode$2$invokeSuspend$$inlined$runOnMain$1 r8 = new com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeViewModel$exchangeCode$2$invokeSuspend$$inlined$runOnMain$1
            r8.<init>(r2, r5, r10, r6)
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r9.L$0 = r10
            r9.I$0 = r1
            r9.I$1 = r3
            r9.label = r4
            java.lang.Object r9 = defpackage.ki1.S(r7, r8, r9)
            if (r9 != r0) goto L6b
        L6a:
            return r0
        L6b:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeViewModel$exchangeCode$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
