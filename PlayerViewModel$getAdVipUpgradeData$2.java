package com.newleaf.app.android.victor.player.view;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.PlayerViewModel$getAdVipUpgradeData$2", f = "PlayerViewModel.kt", i = {1, 1}, l = {3540, 3940}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain"}, nl = {3541, 3943}, s = {"L$0", "I$0"}, v = 2)
final class PlayerViewModel$getAdVipUpgradeData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Throwable, Unit> $errorAction;
    final /* synthetic */ Function0<Unit> $successAction;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PlayerViewModel$getAdVipUpgradeData$2(h hVar, Function0<Unit> function0, Function1<? super Throwable, Unit> function1, Continuation<? super PlayerViewModel$getAdVipUpgradeData$2> continuation) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$successAction = function0;
        this.$errorAction = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayerViewModel$getAdVipUpgradeData$2(this.this$0, this.$successAction, this.$errorAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayerViewModel$getAdVipUpgradeData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
    
        if (defpackage.ki1.S(r10, r3, r9) == r0) goto L15;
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L16
            java.lang.Object r9 = r9.L$0
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            kotlin.b.b(r10)
            goto L56
        L16:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r9)
            r9 = 0
            return r9
        L1d:
            kotlin.b.b(r10)
            goto L31
        L21:
            kotlin.b.b(r10)
            n3b r10 = defpackage.qp.c()
            r9.label = r3
            java.lang.Object r10 = r10.d(r9)
            if (r10 != r0) goto L31
            goto L55
        L31:
            r6 = r10
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            com.newleaf.app.android.victor.player.view.h r5 = r9.this$0
            kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r9.$successAction
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r8 = r9.$errorAction
            pa2 r10 = defpackage.ow2.a
            yg4 r10 = defpackage.b46.a
            com.newleaf.app.android.victor.player.view.PlayerViewModel$getAdVipUpgradeData$2$invokeSuspend$$inlined$runOnMain$1 r3 = new com.newleaf.app.android.victor.player.view.PlayerViewModel$getAdVipUpgradeData$2$invokeSuspend$$inlined$runOnMain$1
            r4 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r9.L$0 = r1
            r1 = 0
            r9.I$0 = r1
            r9.label = r2
            java.lang.Object r9 = defpackage.ki1.S(r10, r3, r9)
            if (r9 != r0) goto L56
        L55:
            return r0
        L56:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.PlayerViewModel$getAdVipUpgradeData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
