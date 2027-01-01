package com.newleaf.app.android.victor.util;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CommonNetWorkUtils$queryRussiaAttribute$2", f = "CommonNetWorkUtils.kt", i = {0, 0, 1, 1}, l = {254, 260}, m = "invokeSuspend", n = {"$this$simpleLaunch", "times", "$this$simpleLaunch", "times"}, nl = {255, 261}, s = {"L$0", "I$0", "L$0", "I$0"}, v = 2)
final class CommonNetWorkUtils$queryRussiaAttribute$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    private /* synthetic */ Object L$0;
    int label;

    public CommonNetWorkUtils$queryRussiaAttribute$2(Continuation<? super CommonNetWorkUtils$queryRussiaAttribute$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CommonNetWorkUtils$queryRussiaAttribute$2 commonNetWorkUtils$queryRussiaAttribute$2 = new CommonNetWorkUtils$queryRussiaAttribute$2(continuation);
        commonNetWorkUtils$queryRussiaAttribute$2.L$0 = obj;
        return commonNetWorkUtils$queryRussiaAttribute$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CommonNetWorkUtils$queryRussiaAttribute$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c A[Catch: Exception -> 0x0026, TRY_ENTER, TryCatch #0 {Exception -> 0x0026, blocks: (B:6:0x0013, B:30:0x006f, B:32:0x007b, B:16:0x002c, B:18:0x0036, B:20:0x003c, B:23:0x004c, B:25:0x0054, B:27:0x005a, B:11:0x001f), top: B:37:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0036 A[Catch: Exception -> 0x0026, TryCatch #0 {Exception -> 0x0026, blocks: (B:6:0x0013, B:30:0x006f, B:32:0x007b, B:16:0x002c, B:18:0x0036, B:20:0x003c, B:23:0x004c, B:25:0x0054, B:27:0x005a, B:11:0x001f), top: B:37:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:20:0x003c A[Catch: Exception -> 0x0026, TryCatch #0 {Exception -> 0x0026, blocks: (B:6:0x0013, B:30:0x006f, B:32:0x007b, B:16:0x002c, B:18:0x0036, B:20:0x003c, B:23:0x004c, B:25:0x0054, B:27:0x005a, B:11:0x001f), top: B:37:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX WARN: Code duplicated, block: B:23:0x004c A[Catch: Exception -> 0x0026, PHI: r2
      0x004c: PHI (r2v1 int) = (r2v2 int), (r2v7 int) binds: [B:21:0x0049, B:11:0x001f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0026, blocks: (B:6:0x0013, B:30:0x006f, B:32:0x007b, B:16:0x002c, B:18:0x0036, B:20:0x003c, B:23:0x004c, B:25:0x0054, B:27:0x005a, B:11:0x001f), top: B:37:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[Catch: Exception -> 0x0026, TryCatch #0 {Exception -> 0x0026, blocks: (B:6:0x0013, B:30:0x006f, B:32:0x007b, B:16:0x002c, B:18:0x0036, B:20:0x003c, B:23:0x004c, B:25:0x0054, B:27:0x005a, B:11:0x001f), top: B:37:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:27:0x005a A[Catch: Exception -> 0x0026, TryCatch #0 {Exception -> 0x0026, blocks: (B:6:0x0013, B:30:0x006f, B:32:0x007b, B:16:0x002c, B:18:0x0036, B:20:0x003c, B:23:0x004c, B:25:0x0054, B:27:0x005a, B:11:0x001f), top: B:37:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006c, code lost:
    
        if (r9 == r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x006c -> B:30:0x006f). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            ws1 r0 = (defpackage.ws1) r0
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L23
            if (r2 == r5) goto L1d
            if (r2 != r4) goto L17
            kotlin.b.b(r9)     // Catch: java.lang.Exception -> L26
            goto L6f
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r3
        L1d:
            int r2 = r8.I$0
            kotlin.b.b(r9)     // Catch: java.lang.Exception -> L26
            goto L4c
        L23:
            kotlin.b.b(r9)
        L26:
            boolean r9 = defpackage.abc.C(r0)
            if (r9 == 0) goto L9f
            kotlin.Lazy r9 = defpackage.s2b.a     // Catch: java.lang.Exception -> L26
            int r2 = defpackage.s2b.G()     // Catch: java.lang.Exception -> L26
            r9 = 8
            if (r2 <= r9) goto L3c
            defpackage.abc.m(r0, r3)     // Catch: java.lang.Exception -> L26
            kotlin.Unit r8 = kotlin.Unit.a     // Catch: java.lang.Exception -> L26
            return r8
        L3c:
            r8.L$0 = r0     // Catch: java.lang.Exception -> L26
            r8.I$0 = r2     // Catch: java.lang.Exception -> L26
            r8.label = r5     // Catch: java.lang.Exception -> L26
            r6 = 120000(0x1d4c0, double:5.9288E-319)
            java.lang.Object r9 = defpackage.l8c.e(r6, r8)     // Catch: java.lang.Exception -> L26
            if (r9 != r1) goto L4c
            goto L6e
        L4c:
            kotlin.Lazy r9 = defpackage.s2b.a     // Catch: java.lang.Exception -> L26
            boolean r9 = defpackage.s2b.q()     // Catch: java.lang.Exception -> L26
            if (r9 == 0) goto L5a
            defpackage.abc.m(r0, r3)     // Catch: java.lang.Exception -> L26
            kotlin.Unit r8 = kotlin.Unit.a     // Catch: java.lang.Exception -> L26
            return r8
        L5a:
            java.lang.Class<gi1> r9 = defpackage.gi1.class
            java.lang.Object r9 = defpackage.ji1.n(r9)     // Catch: java.lang.Exception -> L26
            gi1 r9 = (defpackage.gi1) r9     // Catch: java.lang.Exception -> L26
            r8.L$0 = r0     // Catch: java.lang.Exception -> L26
            r8.I$0 = r2     // Catch: java.lang.Exception -> L26
            r8.label = r4     // Catch: java.lang.Exception -> L26
            java.lang.Object r9 = r9.g(r8)     // Catch: java.lang.Exception -> L26
            if (r9 != r1) goto L6f
        L6e:
            return r1
        L6f:
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9     // Catch: java.lang.Exception -> L26
            T r9 = r9.data     // Catch: java.lang.Exception -> L26
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Exception -> L26
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Exception -> L26
            if (r9 == 0) goto L26
            kotlin.Lazy r9 = defpackage.s2b.a     // Catch: java.lang.Exception -> L26
            g58 r9 = defpackage.s2b.k()     // Catch: java.lang.Exception -> L26
            com.newleaf.app.android.victor.manager.l r2 = defpackage.xxa.a     // Catch: java.lang.Exception -> L26
            java.lang.String r2 = r2.A()     // Catch: java.lang.Exception -> L26
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L26
            r6.<init>()     // Catch: java.lang.Exception -> L26
            r6.append(r2)     // Catch: java.lang.Exception -> L26
            java.lang.String r2 = "#russia_has_attributed"
            r6.append(r2)     // Catch: java.lang.Exception -> L26
            java.lang.String r2 = r6.toString()     // Catch: java.lang.Exception -> L26
            r9.g(r2, r5)     // Catch: java.lang.Exception -> L26
            defpackage.abc.m(r0, r3)     // Catch: java.lang.Exception -> L26
            goto L26
        L9f:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.util.CommonNetWorkUtils$queryRussiaAttribute$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
