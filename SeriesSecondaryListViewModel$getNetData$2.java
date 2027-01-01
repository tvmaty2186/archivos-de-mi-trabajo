package com.newleaf.app.android.victor.hall.serieslist;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListViewModel$getNetData$2", f = "SeriesSecondaryListViewModel.kt", i = {0, 1, 1, 1}, l = {78, 209}, m = "invokeSuspend", n = {"page", "resp", "page", "$i$f$runOnMain"}, nl = {87, 212}, s = {"I$0", "L$0", "I$0", "I$1"}, v = 2)
final class SeriesSecondaryListViewModel$getNetData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesSecondaryListViewModel$getNetData$2(boolean z, b bVar, Continuation<? super SeriesSecondaryListViewModel$getNetData$2> continuation) {
        super(2, continuation);
        this.$isRefresh = z;
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SeriesSecondaryListViewModel$getNetData$2(this.$isRefresh, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SeriesSecondaryListViewModel$getNetData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0084, code lost:
    
        if (defpackage.ki1.S(r0, r1, r13) == r11) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r13 = this;
            java.lang.Object r11 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r12 = 2
            r1 = 1
            if (r0 == 0) goto L26
            if (r0 == r1) goto L1e
            if (r0 != r12) goto L17
            java.lang.Object r0 = r13.L$0
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            kotlin.b.b(r14)
            goto L87
        L17:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            r0 = 0
            return r0
        L1e:
            int r0 = r13.I$0
            kotlin.b.b(r14)
            r5 = r0
            r0 = r14
            goto L5c
        L26:
            kotlin.b.b(r14)
            boolean r0 = r13.$isRefresh
            if (r0 == 0) goto L2f
            r2 = r1
            goto L35
        L2f:
            com.newleaf.app.android.victor.hall.serieslist.b r0 = r13.this$0
            int r0 = r0.m
            int r0 = r0 + r1
            r2 = r0
        L35:
            n3b r0 = defpackage.qp.c()
            r0.getClass()
            com.newleaf.app.android.victor.hall.serieslist.b r3 = r13.this$0
            int r4 = r3.k
            r5 = r4
            java.lang.String r4 = r3.o
            r6 = r5
            java.lang.String r5 = r3.n
            java.lang.String r8 = r3.l
            r13.I$0 = r2
            r13.label = r1
            r7 = 0
            r1 = r6
            r6 = 0
            r3 = 24
            r9 = 100
            r10 = r13
            java.lang.Object r0 = r0.W0(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 != r11) goto L5b
            goto L86
        L5b:
            r5 = r2
        L5c:
            r6 = r0
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            boolean r0 = r6.isResponceOk()
            if (r0 == 0) goto L8a
            com.newleaf.app.android.victor.hall.serieslist.b r3 = r13.this$0
            boolean r4 = r13.$isRefresh
            pa2 r0 = defpackage.ow2.a
            yg4 r0 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 r1 = new com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1
            r2 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r13.L$0 = r2
            r13.I$0 = r5
            r2 = 0
            r13.I$1 = r2
            r13.label = r12
            java.lang.Object r0 = defpackage.ki1.S(r0, r1, r13)
            if (r0 != r11) goto L87
        L86:
            return r11
        L87:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        L8a:
            com.newleaf.app.android.victor.net.exception.ErrException r1 = new com.newleaf.app.android.victor.net.exception.ErrException
            java.lang.String r3 = r6.msg
            r5 = 4
            r6 = 0
            java.lang.String r2 = "-5"
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListViewModel$getNetData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
