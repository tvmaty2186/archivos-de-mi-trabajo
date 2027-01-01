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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$queryCategoryBooks$2", f = "DiscoverContentViewModel.kt", i = {0, 0, 1, 1, 1, 1}, l = {683, 1052}, m = "invokeSuspend", n = {"conditions", "page", "conditions", "resp", "page", "$i$f$runOnMain"}, nl = {691, 1055}, s = {"L$0", "I$0", "L$0", "L$1", "I$0", "I$1"}, v = 2)
final class DiscoverContentViewModel$queryCategoryBooks$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$queryCategoryBooks$2(c cVar, Continuation<? super DiscoverContentViewModel$queryCategoryBooks$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverContentViewModel$queryCategoryBooks$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$queryCategoryBooks$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a5  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00fd, code lost:
    
        if (defpackage.ki1.S(r4, r5, r22) == r11) goto L42;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 259
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$queryCategoryBooks$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
