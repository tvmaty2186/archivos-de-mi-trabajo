package com.newleaf.app.android.victor.common;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.HeartBeatManager$startHeartBeat$5", f = "HeartBeatManager.kt", i = {0}, l = {106}, m = "invokeSuspend", n = {"$this$launch"}, nl = {108}, s = {"L$0"}, v = 2)
final class HeartBeatManager$startHeartBeat$5 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public HeartBeatManager$startHeartBeat$5(Continuation<? super HeartBeatManager$startHeartBeat$5> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HeartBeatManager$startHeartBeat$5 heartBeatManager$startHeartBeat$5 = new HeartBeatManager$startHeartBeat$5(continuation);
        heartBeatManager$startHeartBeat$5.L$0 = obj;
        return heartBeatManager$startHeartBeat$5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((HeartBeatManager$startHeartBeat$5) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    /* JADX WARN: Code duplicated, block: B:13:0x002f A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002d -> B:14:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            ws1 r0 = (defpackage.ws1) r0
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r3 = 1
            if (r2 == 0) goto L1a
            if (r2 != r3) goto L13
            kotlin.b.b(r7)
            goto L30
        L13:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            r6 = 0
            return r6
        L1a:
            kotlin.b.b(r7)
        L1d:
            boolean r7 = defpackage.abc.C(r0)
            if (r7 == 0) goto L48
            r6.L$0 = r0
            r6.label = r3
            r4 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r7 = defpackage.l8c.e(r4, r6)
            if (r7 != r1) goto L30
            return r1
        L30:
            com.newleaf.app.android.victor.paylib.iap.b r7 = defpackage.n39.p()
            r7.b()
            com.newleaf.app.android.victor.paylib.iap.b r7 = defpackage.n39.p()
            r7.e()
            kotlin.Lazy r7 = com.newleaf.app.android.victor.ad.g.u
            com.newleaf.app.android.victor.ad.g r7 = defpackage.n39.o()
            r7.m()
            goto L1d
        L48:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.common.HeartBeatManager$startHeartBeat$5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
