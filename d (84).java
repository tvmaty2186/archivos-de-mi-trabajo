package h;

import defpackage.dx;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d extends SuspendLambda implements Function2 {
    public int a;
    public final /* synthetic */ dx b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(dx dxVar, Continuation continuation) {
        super(2, continuation);
        this.b = dxVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new d(this.b, (Continuation) obj2).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (((defpackage.cx) r5).a(r4) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r4.a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.b.b(r5)
            goto L48
        L12:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r4)
            r4 = 0
            return r4
        L19:
            kotlin.b.b(r5)
            goto L3d
        L1d:
            kotlin.b.b(r5)
            dx r5 = r4.b
            boolean r5 = r5.e
            dx r1 = r4.b
            if (r5 != 0) goto L32
            tu9 r4 = r1.g
            com.newleaf.app.android.victor.launch.StartupState r5 = com.newleaf.app.android.victor.launch.StartupState.COMPLETED
            r4.a(r5)
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        L32:
            wt8 r5 = r1.b
            r4.a = r3
            java.lang.Object r5 = r5.d(r4)
            if (r5 != r0) goto L3d
            goto L47
        L3d:
            cx r5 = (defpackage.cx) r5
            r4.a = r2
            java.lang.Object r4 = r5.a(r4)
            if (r4 != r0) goto L48
        L47:
            return r0
        L48:
            kotlin.Unit r4 = kotlin.Unit.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: h.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
