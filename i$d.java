package com.moloco.sdk.acm.eventprocessing;

import com.moloco.sdk.acm.i;
import defpackage.ws1;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.acm.eventprocessing.EventProcessorImpl$processTimerEvent$2", f = "EventProcessor.kt", i = {}, l = {58, 60}, m = "invokeSuspend", n = {}, s = {})
public final class i$d extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    public int a;
    public final /* synthetic */ i b;
    public final /* synthetic */ b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i$d(i iVar, b bVar, Continuation<? super i$d> continuation) {
        super(2, continuation);
        this.b = iVar;
        this.c = bVar;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((i$d) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i$d(this.b, this.c, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005c, code lost:
    
        if (com.moloco.sdk.acm.eventprocessing.b.a(r8, r1, r5, r3, r5, r13) == r7) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a3, code lost:
    
        if (com.moloco.sdk.acm.eventprocessing.b.a(r8, r2, r2, r11, r5, r13) == r7) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a5, code lost:
    
        return r7;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r7 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r0 = r13.a
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L16
            if (r0 != r1) goto Lf
            goto L16
        Lf:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            r0 = 0
            return r0
        L16:
            kotlin.b.b(r14)
            goto La6
        L1b:
            kotlin.b.b(r14)
            com.moloco.sdk.acm.i r0 = r13.b
            long r3 = r0.b
            r8 = 0
            int r5 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            com.moloco.sdk.acm.eventprocessing.b r8 = r13.c
            r9 = 0
            r10 = 10
            if (r5 <= 0) goto L5f
            java.lang.String r1 = r0.d
            com.moloco.sdk.acm.db.c r5 = com.moloco.sdk.acm.db.c.TIMER
            java.util.ArrayList r0 = r0.c
            r11 = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            int r10 = defpackage.dd1.o(r0, r10)
            r5.<init>(r10)
            int r10 = r0.size()
        L41:
            if (r9 >= r10) goto L53
            java.lang.Object r12 = r0.get(r9)
            int r9 = r9 + 1
            com.moloco.sdk.acm.e r12 = (com.moloco.sdk.acm.e) r12
            java.lang.String r12 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.j(r12)
            r5.add(r12)
            goto L41
        L53:
            r13.a = r2
            r6 = r13
            r0 = r8
            r2 = r11
            java.lang.Object r0 = com.moloco.sdk.acm.eventprocessing.b.a(r0, r1, r2, r3, r5, r6)
            if (r0 != r7) goto La6
            goto La5
        L5f:
            r0 = r8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "negative_time_"
            r2.<init>(r3)
            com.moloco.sdk.acm.i r3 = r13.b
            java.lang.String r3 = r3.d
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = r2
            com.moloco.sdk.acm.db.c r2 = com.moloco.sdk.acm.db.c.TIMER
            com.moloco.sdk.acm.i r4 = r13.b
            long r11 = r4.b
            java.util.ArrayList r4 = r4.c
            java.util.ArrayList r5 = new java.util.ArrayList
            int r8 = defpackage.dd1.o(r4, r10)
            r5.<init>(r8)
            int r8 = r4.size()
        L88:
            if (r9 >= r8) goto L9a
            java.lang.Object r10 = r4.get(r9)
            int r9 = r9 + 1
            com.moloco.sdk.acm.e r10 = (com.moloco.sdk.acm.e) r10
            java.lang.String r10 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.j(r10)
            r5.add(r10)
            goto L88
        L9a:
            r13.a = r1
            r6 = r13
            r1 = r3
            r3 = r11
            java.lang.Object r0 = com.moloco.sdk.acm.eventprocessing.b.a(r0, r1, r2, r3, r5, r6)
            if (r0 != r7) goto La6
        La5:
            return r7
        La6:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.eventprocessing.i$d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
