package io.bidmachine.rendering.internal.meanbackground;

import defpackage.byb;
import defpackage.f4c;
import defpackage.y5c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class d implements f4c {
    public final y5c a;
    public final g b;
    public final a c;
    public final byb d;
    public final f e;

    public d(y5c y5cVar, g gVar, a aVar, byb bybVar, f fVar) {
        y5cVar.getClass();
        gVar.getClass();
        fVar.getClass();
        this.a = y5cVar;
        this.b = gVar;
        this.c = aVar;
        this.d = bybVar;
        this.e = fVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
    
        if (r10 == r0) goto L35;
     */
    @Override // defpackage.f4c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.CoroutineContext r8, android.view.View r9, kotlin.coroutines.jvm.internal.ContinuationImpl r10) {
        /*
            r7 = this;
            boolean r8 = r10 instanceof io.bidmachine.rendering.internal.meanbackground.j$a
            if (r8 == 0) goto L13
            r8 = r10
            io.bidmachine.rendering.internal.meanbackground.j$a r8 = (io.bidmachine.rendering.internal.meanbackground.j$a) r8
            int r0 = r8.e
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r8.e = r0
            goto L18
        L13:
            io.bidmachine.rendering.internal.meanbackground.j$a r8 = new io.bidmachine.rendering.internal.meanbackground.j$a
            r8.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r8.c
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.e
            r2 = 2
            r3 = 3
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L4f
            if (r1 == r4) goto L47
            if (r1 == r2) goto L3b
            if (r1 != r3) goto L35
            java.lang.Object r7 = r8.a
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            kotlin.b.b(r10)
            goto Laa
        L35:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r5
        L3b:
            java.lang.Object r7 = r8.b
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            java.lang.Object r9 = r8.a
            io.bidmachine.rendering.internal.meanbackground.d r9 = (io.bidmachine.rendering.internal.meanbackground.d) r9
            kotlin.b.b(r10)
            goto L8a
        L47:
            java.lang.Object r7 = r8.a
            io.bidmachine.rendering.internal.meanbackground.d r7 = (io.bidmachine.rendering.internal.meanbackground.d) r7
            kotlin.b.b(r10)
            goto L66
        L4f:
            kotlin.b.b(r10)
            io.bidmachine.rendering.internal.meanbackground.j$d r10 = new io.bidmachine.rendering.internal.meanbackground.j$d
            r10.<init>(r7, r9, r5)
            r8.a = r7
            r8.e = r4
            java.lang.String r9 = "Screenshot"
            io.bidmachine.rendering.internal.meanbackground.f r1 = r7.e
            java.lang.Object r10 = r1.a(r9, r10, r8)
            if (r10 != r0) goto L66
            goto La9
        L66:
            android.graphics.Bitmap r10 = (android.graphics.Bitmap) r10
            if (r10 != 0) goto L70
            o3c r7 = new o3c
            r7.<init>(r5, r3)
            return r7
        L70:
            io.bidmachine.rendering.internal.meanbackground.f r9 = r7.e
            io.bidmachine.rendering.internal.meanbackground.j$c r1 = new io.bidmachine.rendering.internal.meanbackground.j$c
            r1.<init>(r7, r10, r5)
            r8.a = r7
            r8.b = r10
            r8.e = r2
            java.lang.String r2 = "Scan bounds"
            java.lang.Object r9 = r9.a(r2, r1, r8)
            if (r9 != r0) goto L86
            goto La9
        L86:
            r6 = r9
            r9 = r7
            r7 = r10
            r10 = r6
        L8a:
            android.graphics.Rect r10 = (android.graphics.Rect) r10
            if (r10 != 0) goto L94
            o3c r8 = new o3c
            r8.<init>(r7, r4)
            return r8
        L94:
            io.bidmachine.rendering.internal.meanbackground.f r1 = r9.e
            io.bidmachine.rendering.internal.meanbackground.j$b r2 = new io.bidmachine.rendering.internal.meanbackground.j$b
            r2.<init>(r9, r7, r10, r5)
            r8.a = r7
            r8.b = r5
            r8.e = r3
            java.lang.String r9 = "Mean color"
            java.lang.Object r10 = r1.a(r9, r2, r8)
            if (r10 != r0) goto Laa
        La9:
            return r0
        Laa:
            java.lang.Number r10 = (java.lang.Number) r10
            int r8 = r10.intValue()
            o3c r9 = new o3c
            java.lang.Integer r8 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r8)
            r9.<init>(r8, r7)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.meanbackground.d.a(kotlin.coroutines.CoroutineContext, android.view.View, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
