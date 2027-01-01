package androidx.compose.foundation.relocation;

import defpackage.es6;
import defpackage.gs0;
import defpackage.hs0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements gs0 {
    public final es6 a = new es6(new hs0[16]);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
    
        if (r13 >= r2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b3, code lost:
    
        if (r14 == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1
            if (r0 == 0) goto L13
            r0 = r14
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1 r0 = (androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1 r0 = new androidx.compose.foundation.relocation.BringIntoViewRequesterImpl$bringIntoView$1
            r0.<init>(r13, r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L3e
            if (r2 != r5) goto L38
            int r13 = r0.I$1
            int r2 = r0.I$0
            java.lang.Object r6 = r0.L$1
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            java.lang.Object r7 = r0.L$0
            bp8 r7 = (defpackage.bp8) r7
            kotlin.b.b(r14)
            goto Lb3
        L38:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r13)
            return r3
        L3e:
            kotlin.b.b(r14)
            es6 r13 = r13.a
            int r14 = r13.c
            if (r14 <= 0) goto Lb6
            java.lang.Object[] r13 = r13.a
            r6 = r13
            r2 = r14
            r7 = r3
            r13 = r4
        L4d:
            r14 = r6[r13]
            hs0 r14 = (defpackage.hs0) r14
            r0.L$0 = r7
            r0.L$1 = r6
            r0.I$0 = r2
            r0.I$1 = r13
            r0.label = r5
            no5 r8 = r14.c
            if (r8 == 0) goto L69
            r9 = r8
            androidx.compose.ui.node.f r9 = (androidx.compose.ui.node.f) r9
            boolean r9 = r9.Z()
            if (r9 == 0) goto L69
            goto L6a
        L69:
            r8 = r3
        L6a:
            if (r8 != 0) goto L6f
            kotlin.Unit r14 = kotlin.Unit.a
            goto Lb0
        L6f:
            if (r7 != 0) goto L81
            r9 = r8
            androidx.compose.ui.node.f r9 = (androidx.compose.ui.node.f) r9
            long r9 = r9.c
            long r9 = defpackage.w34.a0(r9)
            long r11 = defpackage.vc7.b
            bp8 r9 = defpackage.gf8.b(r11, r9)
            goto L82
        L81:
            r9 = r7
        L82:
            fs0 r10 = r14.b
            if (r10 != 0) goto L88
            fs0 r10 = r14.a
        L88:
            ok r10 = (defpackage.ok) r10
            r10.getClass()
            long r11 = defpackage.lu0.l0(r8)
            bp8 r14 = r9.f(r11)
            android.view.View r8 = r10.a
            android.graphics.Rect r9 = new android.graphics.Rect
            float r10 = r14.a
            int r10 = (int) r10
            float r11 = r14.b
            int r11 = (int) r11
            float r12 = r14.c
            int r12 = (int) r12
            float r14 = r14.d
            int r14 = (int) r14
            r9.<init>(r10, r11, r12, r14)
            r8.requestRectangleOnScreen(r9, r4)
            kotlin.Unit r14 = kotlin.Unit.a
            defpackage.m55.getCOROUTINE_SUSPENDED()
        Lb0:
            if (r14 != r1) goto Lb3
            return r1
        Lb3:
            int r13 = r13 + r5
            if (r13 < r2) goto L4d
        Lb6:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.relocation.b.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
