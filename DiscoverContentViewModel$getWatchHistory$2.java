package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import defpackage.tg4;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getWatchHistory$2", f = "DiscoverContentViewModel.kt", i = {1, 1}, l = {859, 1052}, m = "invokeSuspend", n = {"ret", "$i$f$runOnMain"}, nl = {863, 1055}, s = {"L$0", "I$0"}, v = 2)
final class DiscoverContentViewModel$getWatchHistory$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ tg4 $watchHistoryShelf;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$getWatchHistory$2(tg4 tg4Var, c cVar, Continuation<? super DiscoverContentViewModel$getWatchHistory$2> continuation) {
        super(2, continuation);
        this.$watchHistoryShelf = tg4Var;
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverContentViewModel$getWatchHistory$2(this.$watchHistoryShelf, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$getWatchHistory$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
    
        if (defpackage.ki1.S(r4, r5, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r6 = r6.L$0
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            kotlin.b.b(r7)
            goto L60
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L1d:
            kotlin.b.b(r7)
            goto L41
        L21:
            kotlin.b.b(r7)
            n3b r7 = defpackage.qp.c()
            tg4 r1 = r6.$watchHistoryShelf
            com.newleaf.app.android.victor.hall.bean.HallBookShelf r1 = r1.b
            int r1 = r1.getBs_id()
            tg4 r5 = r6.$watchHistoryShelf
            com.newleaf.app.android.victor.hall.bean.HallBookShelf r5 = r5.b
            int r5 = r5.getTabId()
            r6.label = r4
            java.lang.Object r7 = r7.A(r1, r5, r6)
            if (r7 != r0) goto L41
            goto L5f
        L41:
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c r1 = r6.this$0
            pa2 r4 = defpackage.ow2.a
            yg4 r4 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getWatchHistory$2$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getWatchHistory$2$invokeSuspend$$inlined$runOnMain$1
            r5.<init>(r2, r1, r7)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r7 = 0
            r6.I$0 = r7
            r6.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r4, r5, r6)
            if (r6 != r0) goto L60
        L5f:
            return r0
        L60:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getWatchHistory$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
