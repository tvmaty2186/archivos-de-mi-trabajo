package com.newleaf.app.android.victor.util;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CommonNetWorkUtils$queryUserSysConfig$2", f = "CommonNetWorkUtils.kt", i = {1, 1}, l = {230, 232}, m = "invokeSuspend", n = {"resp", "$i$a$-let-CommonNetWorkUtils$queryUserSysConfig$2$1"}, nl = {231, 234}, s = {"L$0", "I$0"}, v = 2)
final class CommonNetWorkUtils$queryUserSysConfig$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    int label;

    public CommonNetWorkUtils$queryUserSysConfig$2(Continuation<? super CommonNetWorkUtils$queryUserSysConfig$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonNetWorkUtils$queryUserSysConfig$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CommonNetWorkUtils$queryUserSysConfig$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (r1.x(r2, r5) == r0) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r5 = r5.L$0
            com.newleaf.app.android.victor.base.BaseResp r5 = (com.newleaf.app.android.victor.base.BaseResp) r5
            kotlin.b.b(r6)
            goto L63
        L17:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            return r2
        L1d:
            kotlin.b.b(r6)
            goto L38
        L21:
            kotlin.b.b(r6)
            java.lang.Class<gi1> r6 = defpackage.gi1.class
            java.lang.Object r6 = defpackage.ji1.n(r6)
            r6.getClass()
            gi1 r6 = (defpackage.gi1) r6
            r5.label = r4
            java.lang.Object r6 = r6.D(r4, r4, r5)
            if (r6 != r0) goto L38
            goto L57
        L38:
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            boolean r1 = r6.isResponceOk()
            if (r1 == 0) goto L58
            com.newleaf.app.android.victor.manager.k r1 = com.newleaf.app.android.victor.manager.k.k
            T r2 = r6.data
            com.newleaf.app.android.victor.bean.UserSysConfigInfo r2 = (com.newleaf.app.android.victor.bean.UserSysConfigInfo) r2
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r5.L$0 = r6
            r6 = 0
            r5.I$0 = r6
            r5.label = r3
            java.lang.Object r5 = r1.x(r2, r5)
            if (r5 != r0) goto L63
        L57:
            return r0
        L58:
            com.newleaf.app.android.victor.manager.k r5 = com.newleaf.app.android.victor.manager.k.k
            com.newleaf.app.android.victor.bean.UserSysConfigInfo r5 = r5.t()
            if (r5 == 0) goto L63
            r5.setApp_pay_ways(r2)
        L63:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.util.CommonNetWorkUtils$queryUserSysConfig$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
