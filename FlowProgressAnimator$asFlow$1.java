package com.newleaf.app.android.victor.view.floatview;

import defpackage.bt3;
import defpackage.ir3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.view.floatview.FlowProgressAnimator$asFlow$1", f = "FlowProgressAnimator.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {104, 86, 95}, m = "invokeSuspend", n = {"$this$flow", "$this$withLock_u24default$iv", "startTime", "$i$f$withLock", "$this$flow", "startTime", "now", "elapsed", "fraction", "progress", "$this$flow", "startTime", "now", "elapsed", "fraction", "progress"}, nl = {105, 87, 97}, s = {"L$0", "L$1", "J$0", "I$0", "L$0", "J$0", "J$1", "J$2", "F$0", "F$1", "L$0", "J$0", "J$1", "J$2", "F$0", "F$1"}, v = 2)
final class FlowProgressAnimator$asFlow$1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
    float F$0;
    float F$1;
    int I$0;
    long J$0;
    long J$1;
    long J$2;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ bt3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowProgressAnimator$asFlow$1(bt3 bt3Var, Continuation<? super FlowProgressAnimator$asFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = bt3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FlowProgressAnimator$asFlow$1 flowProgressAnimator$asFlow$1 = new FlowProgressAnimator$asFlow$1(this.this$0, continuation);
        flowProgressAnimator$asFlow$1.L$0 = obj;
        return flowProgressAnimator$asFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
        return ((FlowProgressAnimator$asFlow$1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0056  */
    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0088 A[PHI: r9
      0x0088: PHI (r9v3 long) = (r9v6 long), (r9v7 long) binds: [B:22:0x0076, B:14:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0070, code lost:
    
        if (r3.a(r20) == r2) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ed, code lost:
    
        if (defpackage.l8c.e(100, r20) == r2) goto L41;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00ed -> B:42:0x00f0). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.view.floatview.FlowProgressAnimator$asFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
