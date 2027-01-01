package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.bytedance.sdk.openadsdk.TTAdConstant;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverSeriesCombineViewModel$loadMoreData$2", f = "DiscoverSeriesCombineViewModel.kt", i = {0, 1, 1, 1, 1}, l = {359, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME}, m = "invokeSuspend", n = {"page", "resp", "data", "page", "$i$f$runOnMain"}, nl = {368, 420}, s = {"I$0", "L$0", "L$1", "I$0", "I$1"}, v = 2)
final class DiscoverSeriesCombineViewModel$loadMoreData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ g this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverSeriesCombineViewModel$loadMoreData$2(g gVar, Continuation<? super DiscoverSeriesCombineViewModel$loadMoreData$2> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverSeriesCombineViewModel$loadMoreData$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverSeriesCombineViewModel$loadMoreData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0093, code lost:
    
        if (defpackage.ki1.S(r4, r5, r14) == r11) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r14 = this;
            java.lang.Object r11 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r0 = r14.label
            r12 = 0
            r13 = 2
            r1 = 1
            if (r0 == 0) goto L2a
            if (r0 == r1) goto L22
            if (r0 != r13) goto L1c
            java.lang.Object r0 = r14.L$1
            com.newleaf.app.android.victor.hall.bean.StaggeredPageList r0 = (com.newleaf.app.android.victor.hall.bean.StaggeredPageList) r0
            java.lang.Object r0 = r14.L$0
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            kotlin.b.b(r15)
            goto L96
        L1c:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            return r12
        L22:
            int r0 = r14.I$0
            kotlin.b.b(r15)
            r2 = r0
            r0 = r15
            goto L65
        L2a:
            kotlin.b.b(r15)
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g r0 = r14.this$0
            int r2 = com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g.I
            int r0 = r0.y
            int r2 = r0 + 1
            n3b r0 = defpackage.qp.c()
            r0.getClass()
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g r3 = r14.this$0
            int r4 = r3.G
            java.lang.String r6 = r3.l
            int r3 = r3.F
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g r3 = r14.this$0
            java.lang.String r3 = r3.H
            if (r3 != 0) goto L50
            java.lang.String r3 = ""
        L50:
            r8 = r3
            r14.I$0 = r2
            r14.label = r1
            r3 = 24
            r1 = r4
            java.lang.String r4 = ""
            r5 = 0
            r10 = 16
            r9 = r14
            java.lang.Object r0 = defpackage.n3b.u0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 != r11) goto L65
            goto L95
        L65:
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            T r1 = r0.data
            com.newleaf.app.android.victor.hall.bean.StaggeredPageList r1 = (com.newleaf.app.android.victor.hall.bean.StaggeredPageList) r1
            boolean r3 = r0.isResponceOk()
            if (r3 == 0) goto L99
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g r3 = r14.this$0
            pa2 r4 = defpackage.ow2.a
            yg4 r4 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverSeriesCombineViewModel$loadMoreData$2$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverSeriesCombineViewModel$loadMoreData$2$invokeSuspend$$inlined$runOnMain$1
            r5.<init>(r12, r3, r1)
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r14.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r14.L$1 = r0
            r14.I$0 = r2
            r0 = 0
            r14.I$1 = r0
            r14.label = r13
            java.lang.Object r0 = defpackage.ki1.S(r4, r5, r14)
            if (r0 != r11) goto L96
        L95:
            return r11
        L96:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        L99:
            java.lang.String r0 = "data is empty"
            r1 = 4
            java.lang.String r2 = "-5"
            defpackage.gx8.f(r1, r2, r0)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverSeriesCombineViewModel$loadMoreData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
