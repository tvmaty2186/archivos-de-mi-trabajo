package com.newleaf.app.android.victor.profile.wallet.bill.viewmodel;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.wallet.bill.viewmodel.BillRecordViewModel$getRecordList$2", f = "BillRecordViewModel.kt", i = {0, 1, 1, 1}, l = {105, 349}, m = "invokeSuspend", n = {"filterParam", "filterParam", "resp", "$i$f$runOnMain"}, nl = {110, 352}, s = {"L$0", "L$0", "L$1", "I$0"}, v = 2)
final class BillRecordViewModel$getRecordList$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isFilter;
    final /* synthetic */ boolean $isRefresh;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BillRecordViewModel$getRecordList$2(a aVar, boolean z, boolean z2, Continuation<? super BillRecordViewModel$getRecordList$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$isFilter = z;
        this.$isRefresh = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BillRecordViewModel$getRecordList$2(this.this$0, this.$isFilter, this.$isRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BillRecordViewModel$getRecordList$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x010c, code lost:
    
        if (defpackage.ki1.S(r7, r8, r13) == r0) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.wallet.bill.viewmodel.BillRecordViewModel$getRecordList$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
