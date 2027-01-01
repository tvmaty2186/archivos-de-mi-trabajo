package kotlinx.coroutines.flow;

import defpackage.ir3;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class t implements ir3 {
    public final /* synthetic */ ir3 a;
    public final /* synthetic */ Function2 b;

    public t(ir3 ir3Var, Function2 function2) {
        this.a = ir3Var;
        this.b = function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0058, code lost:
    
        if (r7.emit(r9, r0) == r1) goto L22;
     */
    @Override // defpackage.ir3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1
            if (r0 == 0) goto L13
            r0 = r9
            kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1 r0 = (kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1 r0 = new kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapConcat$$inlined$map$1$2$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.b.b(r9)
            goto L5b
        L2d:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r3
        L33:
            java.lang.Object r7 = r0.L$0
            ir3 r7 = (defpackage.ir3) r7
            kotlin.b.b(r9)
            goto L50
        L3b:
            kotlin.b.b(r9)
            ir3 r9 = r7.a
            r0.L$0 = r9
            r0.label = r5
            kotlin.jvm.functions.Function2 r7 = r7.b
            java.lang.Object r7 = r7.invoke(r8, r0)
            if (r7 != r1) goto L4d
            goto L5a
        L4d:
            r6 = r9
            r9 = r7
            r7 = r6
        L50:
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r7 = r7.emit(r9, r0)
            if (r7 != r1) goto L5b
        L5a:
            return r1
        L5b:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.t.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
