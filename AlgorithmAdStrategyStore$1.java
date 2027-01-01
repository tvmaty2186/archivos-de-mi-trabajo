package com.newleaf.app.android.victor.player.ad;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.ad.AlgorithmAdStrategyStore$1", f = "AlgorithmAdStrategyStore.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, nl = {38}, s = {}, v = 2)
final class AlgorithmAdStrategyStore$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;

    public AlgorithmAdStrategyStore$1(Continuation<? super AlgorithmAdStrategyStore$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AlgorithmAdStrategyStore$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AlgorithmAdStrategyStore$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002f -> B:12:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L13
            java.lang.Object r1 = r3.L$0
            et0 r1 = (defpackage.et0) r1
            kotlin.b.b(r4)
            goto L32
        L13:
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r3)
            r3 = 0
            return r3
        L1a:
            kotlin.b.b(r4)
            kotlinx.coroutines.channels.a r4 = com.newleaf.app.android.victor.player.ad.a.c
            r4.getClass()
            et0 r1 = new et0
            r1.<init>(r4)
        L27:
            r3.L$0 = r1
            r3.label = r2
            java.lang.Object r4 = r1.b(r3)
            if (r4 != r0) goto L32
            return r0
        L32:
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            if (r4 == 0) goto L44
            java.lang.Object r4 = r1.d()
            kotlin.jvm.functions.Function0 r4 = (kotlin.jvm.functions.Function0) r4
            r4.invoke()
            goto L27
        L44:
            kotlin.Unit r3 = kotlin.Unit.a
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.ad.AlgorithmAdStrategyStore$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
