package com.newleaf.app.android.victor.dialog.vip;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog$getNetData$2", f = "SubscribeVipDialog.kt", i = {1, 1, 1, 1, 1, 2, 2}, l = {522, 544, 548}, m = "invokeSuspend", n = {"ret", "it", "$completion$iv", "$i$a$-let-SubscribeVipDialog$getNetData$2$1", "$i$f$runOnMain", "ret", "$i$f$runOnMain"}, nl = {523, 547, 551}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "I$0"}, v = 2)
final class SubscribeVipDialog$getNetData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SubscribeVipDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SubscribeVipDialog$getNetData$2(SubscribeVipDialog subscribeVipDialog, Continuation<? super SubscribeVipDialog$getNetData$2> continuation) {
        super(2, continuation);
        this.this$0 = subscribeVipDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SubscribeVipDialog$getNetData$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SubscribeVipDialog$getNetData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        if (defpackage.ki1.S(r5, r7, r8) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0092, code lost:
    
        if (defpackage.ki1.S(r3, r5, r8) == r0) goto L25;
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
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L2e
            if (r1 == r5) goto L2a
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L14
            goto L22
        L14:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r4
        L1a:
            java.lang.Object r0 = r8.L$2
            com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog$getNetData$2 r0 = (com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog$getNetData$2) r0
            java.lang.Object r0 = r8.L$1
            com.newleaf.app.android.victor.player.bean.UnlockModelBean r0 = (com.newleaf.app.android.victor.player.bean.UnlockModelBean) r0
        L22:
            java.lang.Object r8 = r8.L$0
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            kotlin.b.b(r9)
            goto L95
        L2a:
            kotlin.b.b(r9)
            goto L41
        L2e:
            kotlin.b.b(r9)
            n3b r9 = defpackage.qp.c()
            r9.getClass()
            r8.label = r5
            java.lang.Object r9 = r9.o(r6, r8)
            if (r9 != r0) goto L41
            goto L94
        L41:
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            boolean r1 = r9.isSuccess()
            if (r1 == 0) goto L79
            T r1 = r9.data
            com.newleaf.app.android.victor.player.bean.UnlockModelBean r1 = (com.newleaf.app.android.victor.player.bean.UnlockModelBean) r1
            if (r1 == 0) goto L95
            com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog r2 = r8.this$0
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog$getNetData$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 r7 = new com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog$getNetData$2$invokeSuspend$lambda$0$$inlined$runOnMain$1
            r7.<init>(r4, r2, r1)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r8.L$1 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r8.L$2 = r9
            r8.I$0 = r6
            r8.I$1 = r6
            r8.label = r3
            java.lang.Object r8 = defpackage.ki1.S(r5, r7, r8)
            if (r8 != r0) goto L95
            goto L94
        L79:
            com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog r1 = r8.this$0
            pa2 r3 = defpackage.ow2.a
            yg4 r3 = defpackage.b46.a
            com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog$getNetData$2$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog$getNetData$2$invokeSuspend$$inlined$runOnMain$1
            r5.<init>(r4, r9, r1)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            r8.I$0 = r6
            r8.label = r2
            java.lang.Object r8 = defpackage.ki1.S(r3, r5, r8)
            if (r8 != r0) goto L95
        L94:
            return r0
        L95:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.dialog.vip.SubscribeVipDialog$getNetData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
