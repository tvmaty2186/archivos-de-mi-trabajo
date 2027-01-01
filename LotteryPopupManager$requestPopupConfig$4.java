package com.newleaf.app.android.victor.lottery;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.lottery.LotteryPopupManager$requestPopupConfig$4", f = "LotteryPopupManager.kt", i = {1, 1, 1}, l = {145, 638}, m = "invokeSuspend", n = {"response", "config", "$i$f$runOnMain"}, nl = {144, 641}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class LotteryPopupManager$requestPopupConfig$4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $requestGeneration;
    final /* synthetic */ String $requestUserId;
    final /* synthetic */ boolean $shouldEnqueueColdStartPopup;
    int I$0;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LotteryPopupManager$requestPopupConfig$4(long j, String str, boolean z, Continuation<? super LotteryPopupManager$requestPopupConfig$4> continuation) {
        super(2, continuation);
        this.$requestGeneration = j;
        this.$requestUserId = str;
        this.$shouldEnqueueColdStartPopup = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LotteryPopupManager$requestPopupConfig$4(this.$requestGeneration, this.$requestUserId, this.$shouldEnqueueColdStartPopup, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((LotteryPopupManager$requestPopupConfig$4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a1, code lost:
    
        if (defpackage.ki1.S(r3, r4, r10) == r0) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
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
            if (r1 == 0) goto L26
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1b
            java.lang.Object r0 = r10.L$1
            com.newleaf.app.android.victor.bean.LotteryPopupConfig r0 = (com.newleaf.app.android.victor.bean.LotteryPopupConfig) r0
            java.lang.Object r10 = r10.L$0
            com.newleaf.app.android.victor.base.BaseResp r10 = (com.newleaf.app.android.victor.base.BaseResp) r10
            kotlin.b.b(r11)
            goto La4
        L1b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            r10 = 0
            return r10
        L22:
            kotlin.b.b(r11)
            goto L3a
        L26:
            kotlin.b.b(r11)
            java.lang.Class<gi1> r11 = defpackage.gi1.class
            java.lang.Object r11 = defpackage.ji1.n(r11)
            gi1 r11 = (defpackage.gi1) r11
            r10.label = r3
            java.lang.Object r11 = r11.n(r10)
            if (r11 != r0) goto L3a
            goto La3
        L3a:
            com.newleaf.app.android.victor.base.BaseResp r11 = (com.newleaf.app.android.victor.base.BaseResp) r11
            long r4 = r10.$requestGeneration
            long r6 = com.newleaf.app.android.victor.lottery.a.f2138h
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 != 0) goto La7
            java.lang.String r1 = r10.$requestUserId
            com.newleaf.app.android.victor.manager.l r4 = defpackage.xxa.a
            java.lang.String r4 = r4.A()
            boolean r1 = kotlin.jvm.internal.Intrinsics.b(r1, r4)
            if (r1 != 0) goto L53
            goto La7
        L53:
            r1 = 0
            com.newleaf.app.android.victor.lottery.a.b = r1
            com.newleaf.app.android.victor.lottery.a.c = r3
            boolean r4 = r10.$shouldEnqueueColdStartPopup
            if (r4 == 0) goto L5e
            com.newleaf.app.android.victor.lottery.a.f2139i = r3
        L5e:
            com.newleaf.app.android.victor.lottery.a.d = r1
            com.newleaf.app.android.victor.lottery.a.e = r1
            boolean r3 = r11.isResponceOk()
            if (r3 != 0) goto L6b
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L6b:
            T r3 = r11.data
            r9 = r3
            com.newleaf.app.android.victor.bean.LotteryPopupConfig r9 = (com.newleaf.app.android.victor.bean.LotteryPopupConfig) r9
            if (r9 != 0) goto L75
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L75:
            com.newleaf.app.android.victor.lottery.a.f = r9
            java.lang.String r3 = r10.$requestUserId
            com.newleaf.app.android.victor.lottery.a.g = r3
            boolean r3 = r10.$shouldEnqueueColdStartPopup
            if (r3 == 0) goto La4
            long r6 = r10.$requestGeneration
            java.lang.String r8 = r10.$requestUserId
            pa2 r3 = defpackage.ow2.a
            yg4 r3 = defpackage.b46.a
            com.newleaf.app.android.victor.lottery.LotteryPopupManager$requestPopupConfig$4$invokeSuspend$$inlined$runOnMain$1 r4 = new com.newleaf.app.android.victor.lottery.LotteryPopupManager$requestPopupConfig$4$invokeSuspend$$inlined$runOnMain$1
            r5 = 0
            r4.<init>(r5, r6, r8, r9)
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$0 = r11
            java.lang.Object r11 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r10.L$1 = r11
            r10.I$0 = r1
            r10.label = r2
            java.lang.Object r10 = defpackage.ki1.S(r3, r4, r10)
            if (r10 != r0) goto La4
        La3:
            return r0
        La4:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        La7:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.lottery.LotteryPopupManager$requestPopupConfig$4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
