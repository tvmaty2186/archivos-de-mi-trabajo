package com.newleaf.app.android.victor.cmsrn;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.CMSReactStartupPrefetch$launchPrefetch$1", f = "CMSReactStartupPrefetch.kt", i = {}, l = {52, 55}, m = "invokeSuspend", n = {}, nl = {55, 56}, s = {}, v = 2)
final class CMSReactStartupPrefetch$launchPrefetch$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;

    public CMSReactStartupPrefetch$launchPrefetch$1(Continuation<? super CMSReactStartupPrefetch$launchPrefetch$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CMSReactStartupPrefetch$launchPrefetch$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CMSReactStartupPrefetch$launchPrefetch$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (com.newleaf.app.android.victor.cmsrn.manifest.c.b(r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L19
            if (r1 != r2) goto L12
            kotlin.b.b(r6)
            goto L3f
        L12:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            r5 = 0
            return r5
        L19:
            kotlin.b.b(r6)
            goto L34
        L1d:
            kotlin.b.b(r6)
            java.lang.String r6 = "fetchAll start"
            zy5 r1 = defpackage.zy5.a
            java.lang.String r4 = "CMSRN-StartupPrefetch"
            r1.f(r4, r6)
            com.newleaf.app.android.victor.cmsrn.bundle.i r6 = com.newleaf.app.android.victor.cmsrn.bundle.i.a
            r5.label = r3
            java.lang.Object r6 = com.newleaf.app.android.victor.cmsrn.bundle.i.d(r5)
            if (r6 != r0) goto L34
            goto L3e
        L34:
            com.newleaf.app.android.victor.cmsrn.manifest.c r6 = com.newleaf.app.android.victor.cmsrn.manifest.c.a
            r5.label = r2
            java.lang.Object r5 = com.newleaf.app.android.victor.cmsrn.manifest.c.b(r5)
            if (r5 != r0) goto L3f
        L3e:
            return r0
        L3f:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.cmsrn.CMSReactStartupPrefetch$launchPrefetch$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
