package kotlinx.coroutines.flow;

import defpackage.ir3;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements ir3 {
    public final /* synthetic */ Ref$BooleanRef a;
    public final /* synthetic */ ir3 b;
    public final /* synthetic */ Function2 c;

    public n(Ref$BooleanRef ref$BooleanRef, ir3 ir3Var, Function2 function2) {
        this.a = ref$BooleanRef;
        this.b = ir3Var;
        this.c = function2;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x0088  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        if (r7.b.emit(r8, r0) == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        if (r7.emit(r8, r0) == r1) goto L32;
     */
    @Override // defpackage.ir3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1
            if (r0 == 0) goto L13
            r0 = r9
            kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1 r0 = (kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1 r0 = new kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1$emit$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L44
            if (r2 == r6) goto L40
            if (r2 == r5) goto L36
            if (r2 != r4) goto L30
            kotlin.b.b(r9)
            goto L85
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r3
        L36:
            java.lang.Object r8 = r0.L$1
            java.lang.Object r7 = r0.L$0
            kotlinx.coroutines.flow.n r7 = (kotlinx.coroutines.flow.n) r7
            kotlin.b.b(r9)
            goto L6a
        L40:
            kotlin.b.b(r9)
            goto L58
        L44:
            kotlin.b.b(r9)
            kotlin.jvm.internal.Ref$BooleanRef r9 = r7.a
            boolean r9 = r9.element
            if (r9 == 0) goto L5b
            r0.label = r6
            ir3 r7 = r7.b
            java.lang.Object r7 = r7.emit(r8, r0)
            if (r7 != r1) goto L58
            goto L84
        L58:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L5b:
            r0.L$0 = r7
            r0.L$1 = r8
            r0.label = r5
            kotlin.jvm.functions.Function2 r9 = r7.c
            java.lang.Object r9 = r9.invoke(r8, r0)
            if (r9 != r1) goto L6a
            goto L84
        L6a:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L88
            kotlin.jvm.internal.Ref$BooleanRef r9 = r7.a
            r9.element = r6
            ir3 r7 = r7.b
            r0.L$0 = r3
            r0.L$1 = r3
            r0.label = r4
            java.lang.Object r7 = r7.emit(r8, r0)
            if (r7 != r1) goto L85
        L84:
            return r1
        L85:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L88:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.n.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
