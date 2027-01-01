package io.bidmachine.rendering.internal.meanbackground;

import android.view.View;
import defpackage.f4c;
import defpackage.h3a;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c extends h3a {
    public final long b;
    public final f4c c;
    public final f d;
    public final Function0 e;
    public final Function1 f;
    public final WeakReference g;

    public c(View view, f4c f4cVar, f fVar, Function0 function0, Function1 function1) {
        view.getClass();
        fVar.getClass();
        this.b = 1000L;
        this.c = f4cVar;
        this.d = fVar;
        this.e = function0;
        this.f = function1;
        this.g = new WeakReference(view);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009b, code lost:
    
        if (r13 == r1) goto L30;
     */
    @Override // defpackage.h3a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(kotlin.coroutines.CoroutineContext r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) throws java.lang.Throwable {
        /*
            r12 = this;
            boolean r0 = r14 instanceof io.bidmachine.rendering.internal.meanbackground.h$b
            if (r0 == 0) goto L13
            r0 = r14
            io.bidmachine.rendering.internal.meanbackground.h$b r0 = (io.bidmachine.rendering.internal.meanbackground.h$b) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.e = r1
            goto L18
        L13:
            io.bidmachine.rendering.internal.meanbackground.h$b r0 = new io.bidmachine.rendering.internal.meanbackground.h$b
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.c
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.e
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L45
            if (r2 == r5) goto L38
            if (r2 != r4) goto L32
            java.lang.Object r12 = r0.a
            io.bidmachine.rendering.internal.meanbackground.c r12 = (io.bidmachine.rendering.internal.meanbackground.c) r12
            kotlin.b.b(r14)
            goto L9e
        L32:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r12)
            return r3
        L38:
            java.lang.Object r12 = r0.b
            r13 = r12
            kotlin.coroutines.CoroutineContext r13 = (kotlin.coroutines.CoroutineContext) r13
            java.lang.Object r12 = r0.a
            io.bidmachine.rendering.internal.meanbackground.c r12 = (io.bidmachine.rendering.internal.meanbackground.c) r12
            kotlin.b.b(r14)
            goto L65
        L45:
            kotlin.b.b(r14)
            r0.a = r12
            r0.b = r13
            r0.e = r5
            io.bidmachine.rendering.internal.meanbackground.h$c r6 = new io.bidmachine.rendering.internal.meanbackground.h$c
            r11 = 0
            long r7 = r12.b
            r9 = r12
            r10 = r13
            r6.<init>(r7, r9, r10, r11)
            java.lang.String r12 = "Mean background extraction"
            io.bidmachine.rendering.internal.meanbackground.f r13 = r9.d
            java.lang.Object r14 = r13.a(r12, r6, r0)
            if (r14 != r1) goto L63
            goto L9d
        L63:
            r12 = r9
            r13 = r10
        L65:
            o3c r14 = (defpackage.o3c) r14
            if (r14 == 0) goto L9e
            java.lang.Object r2 = r14.a
            android.graphics.Bitmap r14 = r14.b
            r0.a = r12
            r0.b = r3
            r0.e = r4
            r12.getClass()
            if (r14 == 0) goto L7b
            defpackage.yzb.E(r14)
        L7b:
            io.bidmachine.rendering.internal.d r14 = io.bidmachine.rendering.internal.d.f3246i
            kotlin.Lazy r14 = r14.f
            java.lang.Object r14 = r14.getValue()
            ns1 r14 = (defpackage.ns1) r14
            kotlin.coroutines.CoroutineContext r13 = r13.plus(r14)
            io.bidmachine.rendering.internal.meanbackground.h$a r14 = new io.bidmachine.rendering.internal.meanbackground.h$a
            r14.<init>(r2, r12, r3)
            java.lang.Object r13 = defpackage.ki1.S(r13, r14, r0)
            java.lang.Object r14 = defpackage.m55.getCOROUTINE_SUSPENDED()
            if (r13 != r14) goto L99
            goto L9b
        L99:
            kotlin.Unit r13 = kotlin.Unit.a
        L9b:
            if (r13 != r1) goto L9e
        L9d:
            return r1
        L9e:
            r12.a(r5)
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.bidmachine.rendering.internal.meanbackground.c.c(kotlin.coroutines.CoroutineContext, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
