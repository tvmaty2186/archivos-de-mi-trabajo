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
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.VictorNoticeManager$startPolling$1", f = "VictorNoticeManager.kt", i = {0, 1}, l = {85, 93}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, nl = {86, 95}, s = {"L$0", "L$0"}, v = 2)
final class VictorNoticeManager$startPolling$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public VictorNoticeManager$startPolling$1(Continuation<? super VictorNoticeManager$startPolling$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VictorNoticeManager$startPolling$1 victorNoticeManager$startPolling$1 = new VictorNoticeManager$startPolling$1(continuation);
        victorNoticeManager$startPolling$1.L$0 = obj;
        return victorNoticeManager$startPolling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VictorNoticeManager$startPolling$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0027  */
    /* JADX WARN: Code duplicated, block: B:18:0x002d A[Catch: Exception -> 0x0020, CancellationException -> 0x0022, TRY_ENTER, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0022, Exception -> 0x0020, blocks: (B:9:0x001c, B:18:0x002d), top: B:29:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x004a -> B:16:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            ws1 r0 = (defpackage.ws1) r0
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            java.lang.String r3 = "VictorNoticeManager"
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L24
            if (r2 == r5) goto L1c
            if (r2 != r4) goto L15
            goto L24
        L15:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            r8 = 0
            return r8
        L1c:
            kotlin.b.b(r9)     // Catch: java.lang.Exception -> L20 java.util.concurrent.CancellationException -> L22
            goto L3f
        L20:
            r9 = move-exception
            goto L3a
        L22:
            r8 = move-exception
            goto L4d
        L24:
            kotlin.b.b(r9)
        L27:
            boolean r9 = defpackage.abc.C(r0)
            if (r9 == 0) goto L5f
            com.newleaf.app.android.victor.manager.m r9 = com.newleaf.app.android.victor.manager.m.a     // Catch: java.lang.Exception -> L20 java.util.concurrent.CancellationException -> L22
            r8.L$0 = r0     // Catch: java.lang.Exception -> L20 java.util.concurrent.CancellationException -> L22
            r8.label = r5     // Catch: java.lang.Exception -> L20 java.util.concurrent.CancellationException -> L22
            java.lang.Object r9 = com.newleaf.app.android.victor.manager.m.a(r9, r8)     // Catch: java.lang.Exception -> L20 java.util.concurrent.CancellationException -> L22
            if (r9 != r1) goto L3f
            goto L4c
        L3a:
            java.lang.String r2 = "requestNotice Exception: "
            defpackage.yz0.n(r9, r2, r3)
        L3f:
            r8.L$0 = r0
            r8.label = r4
            r6 = 300000(0x493e0, double:1.482197E-318)
            java.lang.Object r9 = defpackage.l8c.e(r6, r8)
            if (r9 != r1) goto L27
        L4c:
            return r1
        L4d:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r0 = "requestNotice CancellationException: "
            r9.<init>(r0)
            r9.append(r8)
            java.lang.String r9 = r9.toString()
            defpackage.rv.C(r3, r9)
            throw r8
        L5f:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.manager.VictorNoticeManager$startPolling$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
