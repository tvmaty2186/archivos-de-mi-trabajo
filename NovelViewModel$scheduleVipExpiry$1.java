package com.crazymaple.reelshort.novel.read.activity;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$scheduleVipExpiry$1", f = "NovelViewModel.kt", i = {1}, l = {291, 1782}, m = "invokeSuspend", n = {"$i$f$runOnMain"}, nl = {292, 1785}, s = {"I$0"}, v = 2)
final class NovelViewModel$scheduleVipExpiry$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $remaining;
    int I$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelViewModel$scheduleVipExpiry$1(long j, c cVar, Continuation<? super NovelViewModel$scheduleVipExpiry$1> continuation) {
        super(2, continuation);
        this.$remaining = j;
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NovelViewModel$scheduleVipExpiry$1(this.$remaining, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelViewModel$scheduleVipExpiry$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        if (defpackage.ki1.S(r1, r4, r9) == r0) goto L15;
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
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.b.b(r10)
            goto L45
        L13:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r9)
            return r2
        L19:
            kotlin.b.b(r10)
            goto L2e
        L1d:
            kotlin.b.b(r10)
            long r5 = r9.$remaining
            r7 = 500(0x1f4, double:2.47E-321)
            long r5 = r5 + r7
            r9.label = r4
            java.lang.Object r10 = defpackage.l8c.e(r5, r9)
            if (r10 != r0) goto L2e
            goto L44
        L2e:
            com.crazymaple.reelshort.novel.read.activity.c r10 = r9.this$0
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.crazymaple.reelshort.novel.read.activity.NovelViewModel$scheduleVipExpiry$1$invokeSuspend$$inlined$runOnMain$1 r4 = new com.crazymaple.reelshort.novel.read.activity.NovelViewModel$scheduleVipExpiry$1$invokeSuspend$$inlined$runOnMain$1
            r4.<init>(r2, r10)
            r10 = 0
            r9.I$0 = r10
            r9.label = r3
            java.lang.Object r9 = defpackage.ki1.S(r1, r4, r9)
            if (r9 != r0) goto L45
        L44:
            return r0
        L45:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.novel.read.activity.NovelViewModel$scheduleVipExpiry$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
