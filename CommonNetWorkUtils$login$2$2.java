package com.newleaf.app.android.victor.util;

import defpackage.ws1;
import defpackage.zi1;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CommonNetWorkUtils$login$2$2", f = "CommonNetWorkUtils.kt", i = {1, 1, 1, 1}, l = {180, 578}, m = "invokeSuspend", n = {"resp", "$completion$iv", "$i$a$-let-CommonNetWorkUtils$login$2$2$1", "$i$f$runOnMain"}, nl = {181, 581}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 2)
final class CommonNetWorkUtils$login$2$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref$ObjectRef<zi1> $deferred;
    final /* synthetic */ boolean $isReport;
    final /* synthetic */ HashMap<String, String> $params;
    final /* synthetic */ b $this_runCatching;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonNetWorkUtils$login$2$2(HashMap<String, String> map, b bVar, Ref$ObjectRef<zi1> ref$ObjectRef, boolean z, Continuation<? super CommonNetWorkUtils$login$2$2> continuation) {
        super(2, continuation);
        this.$params = map;
        this.$this_runCatching = bVar;
        this.$deferred = ref$ObjectRef;
        this.$isReport = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonNetWorkUtils$login$2$2(this.$params, this.$this_runCatching, this.$deferred, this.$isReport, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CommonNetWorkUtils$login$2$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0077, code lost:
    
        if (defpackage.ki1.S(r10, r3, r9) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L25
            if (r1 == r3) goto L21
            if (r1 != r2) goto L1a
            java.lang.Object r0 = r9.L$1
            com.newleaf.app.android.victor.util.CommonNetWorkUtils$login$2$2 r0 = (com.newleaf.app.android.victor.util.CommonNetWorkUtils$login$2$2) r0
            java.lang.Object r9 = r9.L$0
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            kotlin.b.b(r10)
            goto L7a
        L1a:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r9)
            r9 = 0
            return r9
        L21:
            kotlin.b.b(r10)
            goto L4d
        L25:
            kotlin.b.b(r10)
            java.util.HashMap<java.lang.String, java.lang.String> r10 = r9.$params
            com.newleaf.app.android.victor.manager.l r1 = defpackage.xxa.a
            java.lang.String r1 = r1.C()
            java.lang.String r4 = "reinstall"
            r10.put(r4, r1)
            java.util.HashMap<java.lang.String, java.lang.String> r10 = r9.$params
            defpackage.r32.b(r10)
            java.lang.Class<gi1> r10 = defpackage.gi1.class
            java.lang.Object r10 = defpackage.ji1.n(r10)
            gi1 r10 = (defpackage.gi1) r10
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r9.$params
            r9.label = r3
            java.lang.Object r10 = r10.a(r1, r9)
            if (r10 != r0) goto L4d
            goto L79
        L4d:
            com.newleaf.app.android.victor.util.b r6 = r9.$this_runCatching
            kotlin.jvm.internal.Ref$ObjectRef<zi1> r7 = r9.$deferred
            boolean r8 = r9.$isReport
            r5 = r10
            com.newleaf.app.android.victor.base.BaseResp r5 = (com.newleaf.app.android.victor.base.BaseResp) r5
            pa2 r10 = defpackage.ow2.a
            yg4 r10 = defpackage.b46.a
            com.newleaf.app.android.victor.util.CommonNetWorkUtils$login$2$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 r3 = new com.newleaf.app.android.victor.util.CommonNetWorkUtils$login$2$2$invokeSuspend$lambda$0$$inlined$runOnMain$1
            r4 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r9.L$0 = r1
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r9.L$1 = r1
            r1 = 0
            r9.I$0 = r1
            r9.I$1 = r1
            r9.label = r2
            java.lang.Object r9 = defpackage.ki1.S(r10, r3, r9)
            if (r9 != r0) goto L7a
        L79:
            return r0
        L7a:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.util.CommonNetWorkUtils$login$2$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
