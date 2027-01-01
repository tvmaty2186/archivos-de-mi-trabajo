package kotlinx.coroutines.flow;

import defpackage.ir3;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class g0 implements ir3 {
    public final ir3 a;
    public final Function2 b;

    public g0(ir3 ir3Var, Function2 function2) {
        this.a = ir3Var;
        this.b = function2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:32:0x007b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if (((kotlinx.coroutines.flow.g0) r8).a(r0) == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r9) throws java.lang.Throwable {
        /*
            r8 = this;
            boolean r0 = r9 instanceof kotlinx.coroutines.flow.SubscribedFlowCollector$onSubscription$1
            if (r0 == 0) goto L13
            r0 = r9
            kotlinx.coroutines.flow.SubscribedFlowCollector$onSubscription$1 r0 = (kotlinx.coroutines.flow.SubscribedFlowCollector$onSubscription$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.SubscribedFlowCollector$onSubscription$1 r0 = new kotlinx.coroutines.flow.SubscribedFlowCollector$onSubscription$1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L41
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.b.b(r9)
            goto L78
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r3
        L33:
            java.lang.Object r8 = r0.L$1
            kotlinx.coroutines.flow.internal.SafeCollector r8 = (kotlinx.coroutines.flow.internal.SafeCollector) r8
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.g0 r2 = (kotlinx.coroutines.flow.g0) r2
            kotlin.b.b(r9)     // Catch: java.lang.Throwable -> L3f
            goto L60
        L3f:
            r9 = move-exception
            goto L82
        L41:
            kotlin.b.b(r9)
            kotlinx.coroutines.flow.internal.SafeCollector r9 = new kotlinx.coroutines.flow.internal.SafeCollector
            ir3 r2 = r8.a
            kotlin.coroutines.CoroutineContext r6 = r0.getContext()
            r9.<init>(r2, r6)
            kotlin.jvm.functions.Function2 r2 = r8.b     // Catch: java.lang.Throwable -> L7e
            r0.L$0 = r8     // Catch: java.lang.Throwable -> L7e
            r0.L$1 = r9     // Catch: java.lang.Throwable -> L7e
            r0.label = r5     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r2 = r2.invoke(r9, r0)     // Catch: java.lang.Throwable -> L7e
            if (r2 != r1) goto L5e
            goto L77
        L5e:
            r2 = r8
            r8 = r9
        L60:
            r8.releaseIntercepted()
            ir3 r8 = r2.a
            boolean r9 = r8 instanceof kotlinx.coroutines.flow.g0
            if (r9 == 0) goto L7b
            kotlinx.coroutines.flow.g0 r8 = (kotlinx.coroutines.flow.g0) r8
            r0.L$0 = r3
            r0.L$1 = r3
            r0.label = r4
            java.lang.Object r8 = r8.a(r0)
            if (r8 != r1) goto L78
        L77:
            return r1
        L78:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L7b:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L7e:
            r8 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
        L82:
            r8.releaseIntercepted()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.g0.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        return this.a.emit(obj, continuation);
    }
}
