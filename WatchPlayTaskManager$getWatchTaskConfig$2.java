package com.newleaf.app.android.victor.manager;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.WatchPlayTaskManager$getWatchTaskConfig$2", f = "WatchPlayTaskManager.kt", i = {1, 1, 1, 1}, l = {372, 377}, m = "invokeSuspend", n = {"resp", "it", "$i$a$-let-WatchPlayTaskManager$getWatchTaskConfig$2$1", "$i$a$-let-WatchPlayTaskManager$getWatchTaskConfig$2$1$1"}, nl = {373, 381}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 2)
final class WatchPlayTaskManager$getWatchTaskConfig$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;

    public WatchPlayTaskManager$getWatchTaskConfig$2(Continuation<? super WatchPlayTaskManager$getWatchTaskConfig$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchPlayTaskManager$getWatchTaskConfig$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((WatchPlayTaskManager$getWatchTaskConfig$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0073, code lost:
    
        if (defpackage.ki1.S(r5, r6, r7) == r0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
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
            com.newleaf.app.android.victor.bean.UserSysConfigInfo r0 = (com.newleaf.app.android.victor.bean.UserSysConfigInfo) r0
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L76
        L1b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L21:
            kotlin.b.b(r8)
            goto L3c
        L25:
            kotlin.b.b(r8)
            java.lang.Class<gi1> r8 = defpackage.gi1.class
            java.lang.Object r8 = defpackage.ji1.n(r8)
            r8.getClass()
            gi1 r8 = (defpackage.gi1) r8
            r7.label = r4
            java.lang.Object r8 = r8.D(r4, r4, r7)
            if (r8 != r0) goto L3c
            goto L75
        L3c:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            zy5 r1 = defpackage.zy5.a
            java.util.Objects.toString(r8)
            kotlin.Lazy r1 = com.newleaf.app.android.victor.manager.q.a
            r1 = 0
            com.newleaf.app.android.victor.manager.q.b = r1
            boolean r4 = r8.isResponceOk()
            if (r4 == 0) goto L76
            T r4 = r8.data
            com.newleaf.app.android.victor.bean.UserSysConfigInfo r4 = (com.newleaf.app.android.victor.bean.UserSysConfigInfo) r4
            if (r4 == 0) goto L76
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.manager.WatchPlayTaskManager$getWatchTaskConfig$2$1$1$1 r6 = new com.newleaf.app.android.victor.manager.WatchPlayTaskManager$getWatchTaskConfig$2$1$1$1
            r6.<init>(r4, r2)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r7.L$1 = r8
            r7.I$0 = r1
            r7.I$1 = r1
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r5, r6, r7)
            if (r7 != r0) goto L76
        L75:
            return r0
        L76:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.manager.WatchPlayTaskManager$getWatchTaskConfig$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
