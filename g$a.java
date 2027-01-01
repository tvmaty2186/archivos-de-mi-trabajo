package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import defpackage.ir3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.CountdownFlowKt$countdownSecondsFlow$1", f = "CountdownFlow.kt", i = {0, 0, 1, 1, 2, 2}, l = {30, 33, 34}, m = "invokeSuspend", n = {"$this$flow", "secondsLeft", "$this$flow", "secondsLeft", "$this$flow", "secondsLeft"}, s = {"L$0", "I$0", "L$0", "I$0", "L$0", "I$0"})
public final class g$a extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
    public int a;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g$a(int i2, Continuation<? super g$a> continuation) {
        super(2, continuation);
        this.d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
        return ((g$a) create(ir3Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        g$a g_a = new g$a(this.d, continuation);
        g_a.c = obj;
        return g_a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049 A[PHI: r1 r4
      0x0049: PHI (r1v2 int) = (r1v1 int), (r1v4 int), (r1v5 int) binds: [B:15:0x0048, B:22:0x0073, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0049: PHI (r4v3 ir3) = (r4v2 ir3), (r4v4 ir3), (r4v6 ir3) binds: [B:15:0x0048, B:22:0x0073, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062 A[PHI: r1 r4
      0x0062: PHI (r1v3 int) = (r1v2 int), (r1v6 int) binds: [B:19:0x005f, B:10:0x0019] A[DONT_GENERATE, DONT_INLINE]
      0x0062: PHI (r4v4 ir3) = (r4v3 ir3), (r4v8 ir3) binds: [B:19:0x005f, B:10:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0073 -> B:16:0x0049). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.b
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2d
            if (r1 == r4) goto L23
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            goto L23
        L12:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            r7 = 0
            return r7
        L19:
            int r1 = r7.a
            java.lang.Object r4 = r7.c
            ir3 r4 = (defpackage.ir3) r4
            kotlin.b.b(r8)
            goto L62
        L23:
            int r1 = r7.a
            java.lang.Object r4 = r7.c
            ir3 r4 = (defpackage.ir3) r4
            kotlin.b.b(r8)
            goto L49
        L2d:
            kotlin.b.b(r8)
            java.lang.Object r8 = r7.c
            ir3 r8 = (defpackage.ir3) r8
            int r1 = r7.d
            dpa r5 = new dpa
            r5.<init>(r1)
            r7.c = r8
            r7.a = r1
            r7.b = r4
            java.lang.Object r4 = r8.emit(r5, r7)
            if (r4 != r0) goto L48
            goto L75
        L48:
            r4 = r8
        L49:
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r1 ^ r8
            int r8 = java.lang.Integer.compare(r5, r8)
            if (r8 <= 0) goto L76
            r7.c = r4
            r7.a = r1
            r7.b = r3
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = defpackage.l8c.e(r5, r7)
            if (r8 != r0) goto L62
            goto L75
        L62:
            int r1 = r1 + (-1)
            dpa r8 = new dpa
            r8.<init>(r1)
            r7.c = r4
            r7.a = r1
            r7.b = r2
            java.lang.Object r8 = r4.emit(r8, r7)
            if (r8 != r0) goto L49
        L75:
            return r0
        L76:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g$a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
