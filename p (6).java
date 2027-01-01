package kotlinx.coroutines.flow;

import defpackage.ir3;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class p implements ir3 {
    public final /* synthetic */ Ref$IntRef a;
    public final /* synthetic */ ir3 b;
    public final /* synthetic */ Object c;

    public p(Ref$IntRef ref$IntRef, ir3 ir3Var, Object obj) {
        this.a = ref$IntRef;
        this.b = ir3Var;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r7.emit(r6, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        if (kotlinx.coroutines.flow.e.a(r7, r6, r5.c, r0) == r1) goto L25;
     */
    @Override // defpackage.ir3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$take$2$1$emit$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2c
            kotlin.b.b(r7)
            goto L5c
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            r5 = 0
            return r5
        L33:
            kotlin.b.b(r7)
            goto L4e
        L37:
            kotlin.b.b(r7)
            kotlin.jvm.internal.Ref$IntRef r7 = r5.a
            int r2 = r7.element
            int r2 = r2 + r4
            r7.element = r2
            ir3 r7 = r5.b
            if (r2 >= r4) goto L51
            r0.label = r4
            java.lang.Object r5 = r7.emit(r6, r0)
            if (r5 != r1) goto L4e
            goto L5b
        L4e:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        L51:
            r0.label = r3
            java.lang.Object r5 = r5.c
            java.lang.Object r5 = kotlinx.coroutines.flow.e.a(r7, r6, r5, r0)
            if (r5 != r1) goto L5c
        L5b:
            return r1
        L5c:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.p.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
