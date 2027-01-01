package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2$1$1", f = "DiscoverSeriesCombineViewModel.kt", i = {}, l = {244, 246}, m = "invokeSuspend", n = {}, nl = {246, 247}, s = {}, v = 2)
public final class DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ g this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2$1$1(g gVar, Continuation<? super DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        if (r7.invoke(r6) == r0) goto L21;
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
            if (r1 == 0) goto L1d
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.b.b(r7)
            goto L4c
        L13:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L19:
            kotlin.b.b(r7)
            goto L3d
        L1d:
            kotlin.b.b(r7)
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g r7 = r6.this$0
            kq2 r7 = r7.j
            if (r7 == 0) goto L3d
            java.lang.Object r7 = r7.invoke()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != r4) goto L3d
            r6.label = r4
            r4 = 200(0xc8, double:9.9E-322)
            java.lang.Object r7 = defpackage.l8c.e(r4, r6)
            if (r7 != r0) goto L3d
            goto L4b
        L3d:
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g r7 = r6.this$0
            kotlin.jvm.functions.Function1 r7 = r7.B
            if (r7 == 0) goto L4c
            r6.label = r3
            java.lang.Object r7 = r7.invoke(r6)
            if (r7 != r0) goto L4c
        L4b:
            return r0
        L4c:
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.g r6 = r6.this$0
            r6.B = r2
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
