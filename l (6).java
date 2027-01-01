package kotlinx.coroutines.flow;

import defpackage.ct3;
import defpackage.gr3;
import defpackage.w44;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements gr3 {
    public final /* synthetic */ ct3 a;
    public final /* synthetic */ w44 b;

    public l(ct3 ct3Var, w44 w44Var) {
        this.a = ct3Var;
        this.b = w44Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0072  */
    /* JADX WARN: Code duplicated, block: B:23:0x007a  */
    /* JADX WARN: Code duplicated, block: B:26:0x0091  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a0 A[PHI: r2 r6 r7 r13
      0x00a0: PHI (r2v6 int) = (r2v1 int), (r2v8 int) binds: [B:22:0x0078, B:29:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r6v4 ir3) = (r6v1 ir3), (r6v6 ir3) binds: [B:22:0x0078, B:29:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r7v2 kotlinx.coroutines.flow.l) = (r7v0 kotlinx.coroutines.flow.l), (r7v3 kotlinx.coroutines.flow.l) binds: [B:22:0x0078, B:29:0x009c] A[DONT_GENERATE, DONT_INLINE]
      0x00a0: PHI (r13v4 long) = (r13v1 long), (r13v8 long) binds: [B:22:0x0078, B:29:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0078 -> B:30:0x00a0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0091 -> B:27:0x0094). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.gr3
    public final java.lang.Object collect(defpackage.ir3 r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$1
            if (r0 == 0) goto L13
            r0 = r15
            kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$1 r0 = (kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$1 r0 = new kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1$1
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L57
            if (r2 == r5) goto L41
            if (r2 != r4) goto L3b
            long r13 = r0.J$0
            java.lang.Object r2 = r0.L$2
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            java.lang.Object r6 = r0.L$1
            ir3 r6 = (defpackage.ir3) r6
            java.lang.Object r7 = r0.L$0
            kotlinx.coroutines.flow.l r7 = (kotlinx.coroutines.flow.l) r7
            kotlin.b.b(r15)
            goto L94
        L3b:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r13)
            return r3
        L41:
            int r13 = r0.I$0
            long r6 = r0.J$0
            java.lang.Object r14 = r0.L$1
            ir3 r14 = (defpackage.ir3) r14
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.l r2 = (kotlinx.coroutines.flow.l) r2
            kotlin.b.b(r15)
            r10 = r2
            r2 = r13
            r11 = r6
            r6 = r14
            r7 = r10
            r13 = r11
            goto L76
        L57:
            kotlin.b.b(r15)
            r6 = 0
        L5c:
            ct3 r15 = r13.a
            r0.L$0 = r13
            r0.L$1 = r14
            r0.L$2 = r3
            r0.J$0 = r6
            r2 = 0
            r0.I$0 = r2
            r0.label = r5
            java.lang.Object r15 = kotlinx.coroutines.flow.e.d(r15, r14, r0)
            if (r15 != r1) goto L72
            goto L90
        L72:
            r10 = r6
            r7 = r13
            r6 = r14
            r13 = r10
        L76:
            java.lang.Throwable r15 = (java.lang.Throwable) r15
            if (r15 == 0) goto La0
            w44 r2 = r7.b
            java.lang.Long r8 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r13)
            r0.L$0 = r7
            r0.L$1 = r6
            r0.L$2 = r15
            r0.J$0 = r13
            r0.label = r4
            java.lang.Object r2 = r2.invoke(r6, r15, r8, r0)
            if (r2 != r1) goto L91
        L90:
            return r1
        L91:
            r10 = r2
            r2 = r15
            r15 = r10
        L94:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto La5
            r8 = 1
            long r13 = r13 + r8
            r2 = r5
        La0:
            r10 = r13
            r14 = r6
            r13 = r7
            r6 = r10
            goto La6
        La5:
            throw r2
        La6:
            if (r2 != 0) goto L5c
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.l.collect(ir3, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
