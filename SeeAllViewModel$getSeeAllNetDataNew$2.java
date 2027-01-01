package com.newleaf.app.android.victor.hall.seeall;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.seeall.SeeAllViewModel$getSeeAllNetDataNew$2", f = "SeeAllViewModel.kt", i = {0, 1, 1, 1}, l = {72, 127}, m = "invokeSuspend", n = {"page", "ret", "page", "$i$f$runOnMain"}, nl = {82, 130}, s = {"I$0", "L$0", "I$0", "I$1"}, v = 2)
final class SeeAllViewModel$getSeeAllNetDataNew$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeeAllViewModel$getSeeAllNetDataNew$2(a aVar, boolean z, Continuation<? super SeeAllViewModel$getSeeAllNetDataNew$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$isRefresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SeeAllViewModel$getSeeAllNetDataNew$2(this.this$0, this.$isRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SeeAllViewModel$getSeeAllNetDataNew$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x009b, code lost:
    
        if (defpackage.ki1.S(r4, r5, r16) == r11) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r16 = this;
            r9 = r16
            java.lang.Object r11 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            r12 = 4
            java.lang.String r13 = "-5"
            r14 = 0
            r15 = 2
            r1 = 1
            if (r0 == 0) goto L2c
            if (r0 == r1) goto L23
            if (r0 != r15) goto L1d
            java.lang.Object r0 = r9.L$0
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            kotlin.b.b(r17)
            goto L9e
        L1d:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            return r14
        L23:
            int r0 = r9.I$0
            kotlin.b.b(r17)
            r2 = r0
            r0 = r17
            goto L75
        L2c:
            kotlin.b.b(r17)
            com.newleaf.app.android.victor.hall.seeall.a r0 = r9.this$0
            int r2 = r0.k
            if (r2 == 0) goto La7
            boolean r2 = r9.$isRefresh
            if (r2 == 0) goto L3b
            r2 = r1
            goto L3f
        L3b:
            int r0 = r0.s
            int r0 = r0 + r1
            r2 = r0
        L3f:
            n3b r0 = defpackage.qp.c()
            r0.getClass()
            com.newleaf.app.android.victor.hall.seeall.a r3 = r9.this$0
            int r4 = r3.k
            int r5 = r3.j
            java.lang.String r6 = r3.q
            java.lang.String r7 = ""
            if (r6 != 0) goto L53
            r6 = r7
        L53:
            r8 = r5
            java.lang.String r5 = r3.n
            java.lang.String r10 = r3.p
            if (r10 != 0) goto L5b
            goto L5c
        L5b:
            r7 = r10
        L5c:
            int r3 = r3.r
            java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r9.I$0 = r2
            r9.label = r1
            r1 = r4
            r4 = r6
            r6 = r7
            r7 = r3
            r3 = r8
            r8 = 0
            r10 = 128(0x80, float:1.8E-43)
            java.lang.Object r0 = defpackage.n3b.u0(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 != r11) goto L75
            goto L9d
        L75:
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            boolean r1 = r0.isResponceOk()
            if (r1 == 0) goto La1
            com.newleaf.app.android.victor.hall.seeall.a r1 = r9.this$0
            boolean r3 = r9.$isRefresh
            pa2 r4 = defpackage.ow2.a
            yg4 r4 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.seeall.SeeAllViewModel$getSeeAllNetDataNew$2$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.hall.seeall.SeeAllViewModel$getSeeAllNetDataNew$2$invokeSuspend$$inlined$runOnMain$1
            r5.<init>(r14, r0, r1, r3)
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r9.L$0 = r0
            r9.I$0 = r2
            r0 = 0
            r9.I$1 = r0
            r9.label = r15
            java.lang.Object r0 = defpackage.ki1.S(r4, r5, r9)
            if (r0 != r11) goto L9e
        L9d:
            return r11
        L9e:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        La1:
            java.lang.String r0 = "data is empty"
            defpackage.gx8.f(r12, r13, r0)
            return r14
        La7:
            java.lang.String r0 = "shelfId is null"
            defpackage.gx8.f(r12, r13, r0)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.seeall.SeeAllViewModel$getSeeAllNetDataNew$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
