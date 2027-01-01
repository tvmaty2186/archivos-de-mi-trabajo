package com.newleaf.app.android.victor.hall.discover.viewmodel;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.viewmodel.DiscoverViewModel$requestFeedbackRecords$1", f = "DiscoverViewModel.kt", i = {1, 1}, l = {524, 583}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain"}, nl = {525, 586}, s = {"L$0", "I$0"}, v = 2)
final class DiscoverViewModel$requestFeedbackRecords$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ int $type;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverViewModel$requestFeedbackRecords$1(String str, int i2, c cVar, Continuation<? super DiscoverViewModel$requestFeedbackRecords$1> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$type = i2;
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverViewModel$requestFeedbackRecords$1(this.$bookId, this.$type, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverViewModel$requestFeedbackRecords$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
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
            goto L54
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L1d:
            kotlin.b.b(r7)
            goto L35
        L21:
            kotlin.b.b(r7)
            gi1 r7 = defpackage.qp.b()
            java.lang.String r1 = r6.$bookId
            int r5 = r6.$type
            r6.label = r4
            java.lang.Object r7 = r7.k(r1, r5, r6)
            if (r7 != r0) goto L35
            goto L53
        L35:
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            com.newleaf.app.android.victor.hall.discover.viewmodel.c r1 = r6.this$0
            pa2 r4 = defpackage.ow2.a
            yg4 r4 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.discover.viewmodel.DiscoverViewModel$requestFeedbackRecords$1$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.hall.discover.viewmodel.DiscoverViewModel$requestFeedbackRecords$1$invokeSuspend$$inlined$runOnMain$1
            r5.<init>(r2, r7, r1)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r7 = 0
            r6.I$0 = r7
            r6.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r4, r5, r6)
            if (r6 != r0) goto L54
        L53:
            return r0
        L54:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.viewmodel.DiscoverViewModel$requestFeedbackRecords$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
