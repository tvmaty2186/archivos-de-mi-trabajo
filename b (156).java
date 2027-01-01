package h;

import defpackage.dx;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b extends ContinuationImpl {
    public /* synthetic */ Object a;
    public final /* synthetic */ dx b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(dx dxVar, Continuation continuation) {
        super(continuation);
        this.b = dxVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0061, code lost:
    
        if (((defpackage.cx) r0).a(r5) == r1) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            r5.a = r6
            int r6 = r5.c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r6 | r0
            r5.c = r6
            dx r6 = r5.b
            r6.getClass()
            int r1 = r5.c
            r2 = r1 & r0
            if (r2 == 0) goto L18
            int r1 = r1 - r0
            r5.c = r1
            goto L1e
        L18:
            h.b r0 = new h.b
            r0.<init>(r6, r5)
            r5 = r0
        L1e:
            java.lang.Object r0 = r5.a
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r5.c
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L39
            if (r2 != r3) goto L32
            kotlin.b.b(r0)
            goto L64
        L32:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            r5 = 0
            return r5
        L39:
            kotlin.b.b(r0)
            goto L59
        L3d:
            kotlin.b.b(r0)
            boolean r0 = r6.e
            if (r0 != 0) goto L4e
            tu9 r5 = r6.g
            com.newleaf.app.android.victor.launch.StartupState r6 = com.newleaf.app.android.victor.launch.StartupState.COMPLETED
            r5.a(r6)
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        L4e:
            wt8 r6 = r6.b
            r5.c = r4
            java.lang.Object r0 = r6.d(r5)
            if (r0 != r1) goto L59
            goto L63
        L59:
            cx r0 = (defpackage.cx) r0
            r5.c = r3
            java.lang.Object r5 = r0.a(r5)
            if (r5 != r1) goto L64
        L63:
            return r1
        L64:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: h.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
