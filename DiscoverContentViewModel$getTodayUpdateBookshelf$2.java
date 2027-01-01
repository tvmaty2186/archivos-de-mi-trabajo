package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import defpackage.kg4;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getTodayUpdateBookshelf$2", f = "DiscoverContentViewModel.kt", i = {1, 1}, l = {938, 1052}, m = "invokeSuspend", n = {"ret", "$i$f$runOnMain"}, nl = {942, 1055}, s = {"L$0", "I$0"}, v = 2)
final class DiscoverContentViewModel$getTodayUpdateBookshelf$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ kg4 $displayedModel;
    final /* synthetic */ kg4 $shelfModel;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$getTodayUpdateBookshelf$2(kg4 kg4Var, c cVar, kg4 kg4Var2, Continuation<? super DiscoverContentViewModel$getTodayUpdateBookshelf$2> continuation) {
        super(2, continuation);
        this.$shelfModel = kg4Var;
        this.this$0 = cVar;
        this.$displayedModel = kg4Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverContentViewModel$getTodayUpdateBookshelf$2(this.$shelfModel, this.this$0, this.$displayedModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$getTodayUpdateBookshelf$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0063, code lost:
    
        if (defpackage.ki1.S(r10, r3, r9) == r0) goto L15;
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L16
            java.lang.Object r9 = r9.L$0
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            kotlin.b.b(r10)
            goto L66
        L16:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r9)
            r9 = 0
            return r9
        L1d:
            kotlin.b.b(r10)
            goto L41
        L21:
            kotlin.b.b(r10)
            n3b r10 = defpackage.qp.c()
            kg4 r1 = r9.$shelfModel
            com.newleaf.app.android.victor.hall.bean.HallBookShelf r1 = r1.b
            int r1 = r1.getBs_id()
            kg4 r4 = r9.$shelfModel
            com.newleaf.app.android.victor.hall.bean.HallBookShelf r4 = r4.b
            int r4 = r4.getTabId()
            r9.label = r3
            java.lang.Object r10 = r10.m1(r1, r4, r9)
            if (r10 != r0) goto L41
            goto L65
        L41:
            r6 = r10
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c r5 = r9.this$0
            kg4 r7 = r9.$displayedModel
            kg4 r8 = r9.$shelfModel
            pa2 r10 = defpackage.ow2.a
            yg4 r10 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getTodayUpdateBookshelf$2$invokeSuspend$$inlined$runOnMain$1 r3 = new com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getTodayUpdateBookshelf$2$invokeSuspend$$inlined$runOnMain$1
            r4 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r9.L$0 = r1
            r1 = 0
            r9.I$0 = r1
            r9.label = r2
            java.lang.Object r9 = defpackage.ki1.S(r10, r3, r9)
            if (r9 != r0) goto L66
        L65:
            return r0
        L66:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getTodayUpdateBookshelf$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
