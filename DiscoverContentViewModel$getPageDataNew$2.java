package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import defpackage.ke0;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getPageDataNew$2", f = "DiscoverContentViewModel.kt", i = {0, 1, 1, 1, 1}, l = {636, 1052}, m = "invokeSuspend", n = {"page", "resp", "data", "page", "$i$f$runOnMain"}, nl = {637, 1055}, s = {"I$0", "L$0", "L$1", "I$0", "I$1"}, v = 2)
final class DiscoverContentViewModel$getPageDataNew$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ke0 $lsatShelfModel;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$getPageDataNew$2(c cVar, ke0 ke0Var, Continuation<? super DiscoverContentViewModel$getPageDataNew$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$lsatShelfModel = ke0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverContentViewModel$getPageDataNew$2(this.this$0, this.$lsatShelfModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$getPageDataNew$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b8, code lost:
    
        if (defpackage.ki1.S(r3, r13, r8) == r11) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r8 = r19
            java.lang.Object r11 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r12 = 2
            r1 = 1
            if (r0 == 0) goto L2d
            if (r0 == r1) goto L24
            if (r0 != r12) goto L1d
            java.lang.Object r0 = r8.L$1
            com.newleaf.app.android.victor.hall.bean.StaggeredPageList r0 = (com.newleaf.app.android.victor.hall.bean.StaggeredPageList) r0
            java.lang.Object r0 = r8.L$0
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            kotlin.b.b(r20)
            goto Lbb
        L1d:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            r0 = 0
            return r0
        L24:
            int r0 = r8.I$0
            kotlin.b.b(r20)
            r2 = r0
            r0 = r20
            goto L87
        L2d:
            kotlin.b.b(r20)
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c r0 = r8.this$0
            int r2 = com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c.Z
            int r2 = r0.y
            int r2 = r2 + r1
            ke0 r3 = r8.$lsatShelfModel
            int r7 = r0.J
            java.lang.String r4 = r0.K
            r8.I$0 = r2
            r8.label = r1
            int r1 = r3.c
            int r3 = r3.g
            r5 = 10
            java.lang.String r6 = ""
            if (r3 == r5) goto L70
            r5 = 9
            if (r3 != r5) goto L50
            goto L70
        L50:
            n3b r3 = defpackage.qp.c()
            r3.getClass()
            if (r4 != 0) goto L5a
            r4 = r6
        L5a:
            java.lang.String r6 = r0.l
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
            r8 = 0
            r10 = 144(0x90, float:2.02E-43)
            r0 = r3
            r3 = 24
            r5 = 0
            r9 = r19
            java.lang.Object r0 = defpackage.n3b.u0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r8 = r19
            goto L84
        L70:
            n3b r3 = defpackage.qp.c()
            if (r4 != 0) goto L77
            r4 = r6
        L77:
            boolean r5 = defpackage.z69.c
            java.lang.String r6 = r0.l
            r0 = r3
            r3 = 24
            r8 = r19
            java.lang.Object r0 = r0.g1(r1, r2, r3, r4, r5, r6, r7, r8)
        L84:
            if (r0 != r11) goto L87
            goto Lba
        L87:
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            T r1 = r0.data
            r17 = r1
            com.newleaf.app.android.victor.hall.bean.StaggeredPageList r17 = (com.newleaf.app.android.victor.hall.bean.StaggeredPageList) r17
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c r15 = r8.this$0
            ke0 r1 = r8.$lsatShelfModel
            pa2 r3 = defpackage.ow2.a
            yg4 r3 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getPageDataNew$2$invokeSuspend$$inlined$runOnMain$1 r13 = new com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getPageDataNew$2$invokeSuspend$$inlined$runOnMain$1
            r14 = 0
            r16 = r0
            r18 = r1
            r13.<init>(r14, r15, r16, r17, r18)
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r16)
            r8.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r17)
            r8.L$1 = r0
            r8.I$0 = r2
            r0 = 0
            r8.I$1 = r0
            r8.label = r12
            java.lang.Object r0 = defpackage.ki1.S(r3, r13, r8)
            if (r0 != r11) goto Lbb
        Lba:
            return r11
        Lbb:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getPageDataNew$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
