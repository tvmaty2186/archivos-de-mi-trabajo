package com.newleaf.app.android.victor.hall.tag;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.tag.FilterTagBookViewModel$getNetData$2", f = "FilterTagBookViewModel.kt", i = {0, 1, 1, 1}, l = {65, 106}, m = "invokeSuspend", n = {"page", "ret", "page", "$i$f$runOnMain"}, nl = {71, 109}, s = {"I$0", "L$0", "I$0", "I$1"}, v = 2)
final class FilterTagBookViewModel$getNetData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterTagBookViewModel$getNetData$2(boolean z, a aVar, Continuation<? super FilterTagBookViewModel$getNetData$2> continuation) {
        super(2, continuation);
        this.$isRefresh = z;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FilterTagBookViewModel$getNetData$2(this.$isRefresh, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((FilterTagBookViewModel$getNetData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b6, code lost:
    
        if (defpackage.ki1.S(r5, r6, r12) == r0) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r13 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L1e
            if (r1 != r2) goto L18
            java.lang.Object r13 = r13.L$0
            com.newleaf.app.android.victor.base.BaseResp r13 = (com.newleaf.app.android.victor.base.BaseResp) r13
            kotlin.b.b(r14)
            goto Lb9
        L18:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r13)
            return r3
        L1e:
            int r1 = r13.I$0
            kotlin.b.b(r14)
            r12 = r13
            goto L7a
        L25:
            kotlin.b.b(r14)
            boolean r14 = r13.$isRefresh
            if (r14 == 0) goto L2e
            r6 = r4
            goto L34
        L2e:
            com.newleaf.app.android.victor.hall.tag.a r14 = r13.this$0
            int r14 = r14.s
            int r14 = r14 + r4
            r6 = r14
        L34:
            n3b r5 = defpackage.qp.c()
            r5.getClass()
            com.newleaf.app.android.victor.hall.tag.a r14 = r13.this$0
            int r7 = r14.j
            java.lang.String r8 = r14.n
            boolean r1 = r13.$isRefresh
            if (r1 == 0) goto L49
            java.lang.String r1 = ""
        L47:
            r10 = r1
            goto L4c
        L49:
            java.lang.String r1 = r14.t
            goto L47
        L4c:
            java.lang.String r14 = r14.v
            if (r14 == 0) goto L5c
            int r14 = r14.length()
            if (r14 <= 0) goto L5c
            com.newleaf.app.android.victor.hall.tag.a r14 = r13.this$0
            java.lang.String r14 = r14.v
        L5a:
            r11 = r14
            goto L6c
        L5c:
            com.newleaf.app.android.victor.hall.tag.a r14 = r13.this$0
            java.lang.Integer r14 = r14.u
            if (r14 == 0) goto L6b
            int r14 = r14.intValue()
            java.lang.String r14 = java.lang.String.valueOf(r14)
            goto L5a
        L6b:
            r11 = r3
        L6c:
            r13.I$0 = r6
            r13.label = r4
            r9 = 1
            r12 = r13
            java.lang.Object r14 = r5.Q0(r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L79
            goto Lb8
        L79:
            r1 = r6
        L7a:
            com.newleaf.app.android.victor.base.BaseResp r14 = (com.newleaf.app.android.victor.base.BaseResp) r14
            boolean r13 = r14.isSuccess()
            if (r13 == 0) goto Lbc
            T r13 = r14.data
            com.newleaf.app.android.victor.hall.bean.ItemPageList r13 = (com.newleaf.app.android.victor.hall.bean.ItemPageList) r13
            if (r13 == 0) goto L8d
            java.util.List r13 = r13.getBooks()
            goto L8e
        L8d:
            r13 = r3
        L8e:
            java.util.Collection r13 = (java.util.Collection) r13
            if (r13 == 0) goto Lbc
            boolean r13 = r13.isEmpty()
            if (r13 != 0) goto Lbc
            boolean r13 = r12.$isRefresh
            com.newleaf.app.android.victor.hall.tag.a r4 = r12.this$0
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.tag.FilterTagBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 r6 = new com.newleaf.app.android.victor.hall.tag.FilterTagBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1
            r6.<init>(r3, r13, r4, r14)
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r12.L$0 = r13
            r12.I$0 = r1
            r13 = 0
            r12.I$1 = r13
            r12.label = r2
            java.lang.Object r13 = defpackage.ki1.S(r5, r6, r12)
            if (r13 != r0) goto Lb9
        Lb8:
            return r0
        Lb9:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        Lbc:
            java.lang.String r13 = "data is empty"
            r14 = 4
            java.lang.String r0 = "-3"
            defpackage.gx8.f(r14, r0, r13)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.tag.FilterTagBookViewModel$getNetData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
