package com.newleaf.app.android.victor.webReward;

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
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$updateUserInfo$2", f = "WebJsFunctionHelper.kt", i = {1, 1, 1, 1}, l = {1807, 1888}, m = "invokeSuspend", n = {"resp", "$completion$iv", "$i$a$-let-WebJsFunctionHelper$updateUserInfo$2$1", "$i$f$runOnMain"}, nl = {1808, 1891}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 2)
final class WebJsFunctionHelper$updateUserInfo$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Throwable, Unit> $errorCallback;
    final /* synthetic */ Function0<Unit> $successCallback;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WebJsFunctionHelper$updateUserInfo$2(Function0<Unit> function0, Function1<? super Throwable, Unit> function1, Continuation<? super WebJsFunctionHelper$updateUserInfo$2> continuation) {
        super(2, continuation);
        this.$successCallback = function0;
        this.$errorCallback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebJsFunctionHelper$updateUserInfo$2(this.$successCallback, this.$errorCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((WebJsFunctionHelper$updateUserInfo$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0066, code lost:
    
        if (defpackage.ki1.S(r5, r6, r7) == r0) goto L15;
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
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 != r3) goto L1b
            java.lang.Object r0 = r7.L$1
            com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$updateUserInfo$2 r0 = (com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$updateUserInfo$2) r0
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L69
        L1b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L21:
            kotlin.b.b(r8)
            goto L40
        L25:
            kotlin.b.b(r8)
            n3b r8 = defpackage.qp.c()
            r8.getClass()
            com.newleaf.app.android.victor.manager.l r1 = defpackage.xxa.a
            long r5 = r1.z()
            r7.label = r4
            java.lang.String r1 = "1"
            java.lang.Object r8 = r8.k0(r5, r1, r7)
            if (r8 != r0) goto L40
            goto L68
        L40:
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r7.$successCallback
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r4 = r7.$errorCallback
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$updateUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 r6 = new com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$updateUserInfo$2$invokeSuspend$lambda$0$$inlined$runOnMain$1
            r6.<init>(r2, r8, r1, r4)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r7.L$1 = r8
            r8 = 0
            r7.I$0 = r8
            r7.I$1 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r5, r6, r7)
            if (r7 != r0) goto L69
        L68:
            return r0
        L69:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$updateUserInfo$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
