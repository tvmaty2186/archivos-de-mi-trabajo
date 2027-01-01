package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.hall.bean.RefreshScene;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFilterRankingViewModel$getNetData$2", f = "DiscoverFilterRankingViewModel.kt", i = {0, 1, 1, 1}, l = {266, 350}, m = "invokeSuspend", n = {"page", "ret", "page", "$i$f$runOnMain"}, nl = {275, 353}, s = {"I$0", "L$0", "I$0", "I$1"}, v = 2)
final class DiscoverFilterRankingViewModel$getNetData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ RefreshScene $scene;
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverFilterRankingViewModel$getNetData$2(boolean z, d dVar, RefreshScene refreshScene, Continuation<? super DiscoverFilterRankingViewModel$getNetData$2> continuation) {
        super(2, continuation);
        this.$isRefresh = z;
        this.this$0 = dVar;
        this.$scene = refreshScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverFilterRankingViewModel$getNetData$2(this.$isRefresh, this.this$0, this.$scene, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverFilterRankingViewModel$getNetData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0091, code lost:
    
        if (defpackage.ki1.S(r0, r2, r14) == r10) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r14 = this;
            java.lang.Object r10 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            r11 = 0
            r12 = 0
            r13 = 2
            r1 = 1
            if (r0 == 0) goto L27
            if (r0 == r1) goto L1f
            if (r0 != r13) goto L19
            java.lang.Object r0 = r14.L$0
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            kotlin.b.b(r15)
            goto L94
        L19:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            return r11
        L1f:
            int r0 = r14.I$0
            kotlin.b.b(r15)
            r1 = r0
            r0 = r15
            goto L68
        L27:
            kotlin.b.b(r15)
            boolean r0 = r14.$isRefresh
            if (r0 == 0) goto L30
            r0 = r1
            goto L35
        L30:
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d r0 = r14.this$0
            int r0 = r0.p
            int r0 = r0 + r1
        L35:
            n3b r2 = defpackage.qp.c()
            r2.getClass()
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d r3 = r14.this$0
            r4 = r2
            int r2 = r3.u
            int r5 = r3.v
            int r6 = r3.x
            r7 = -1
            if (r6 != r7) goto L49
            r6 = r12
        L49:
            r7 = r5
            int r5 = r3.z
            boolean r8 = r14.$isRefresh
            if (r8 == 0) goto L53
            java.lang.String r3 = ""
            goto L55
        L53:
            java.lang.String r3 = r3.A
        L55:
            r14.I$0 = r0
            r14.label = r1
            r1 = r0
            r0 = r4
            r4 = r6
            r6 = r3
            r3 = r7
            r7 = 0
            r8 = 0
            r9 = r14
            java.lang.Object r0 = r0.l(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            if (r0 != r10) goto L68
            goto L93
        L68:
            r4 = r0
            com.newleaf.app.android.victor.base.BaseResp r4 = (com.newleaf.app.android.victor.base.BaseResp) r4
            boolean r0 = r4.isResponceOk()
            if (r0 == 0) goto L97
            boolean r5 = r14.$isRefresh
            com.newleaf.app.android.victor.hall.bean.RefreshScene r6 = r14.$scene
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d r7 = r14.this$0
            pa2 r0 = defpackage.ow2.a
            yg4 r0 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFilterRankingViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 r2 = new com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFilterRankingViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1
            r3 = 0
            r2.<init>(r3, r4, r5, r6, r7)
            java.lang.Object r3 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r14.L$0 = r3
            r14.I$0 = r1
            r14.I$1 = r12
            r14.label = r13
            java.lang.Object r0 = defpackage.ki1.S(r0, r2, r14)
            if (r0 != r10) goto L94
        L93:
            return r10
        L94:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        L97:
            java.lang.String r0 = "data is empty"
            r1 = 4
            java.lang.String r2 = "-5"
            defpackage.gx8.f(r1, r2, r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFilterRankingViewModel$getNetData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
