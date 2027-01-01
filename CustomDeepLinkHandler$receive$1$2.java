package com.newleaf.app.android.victor.deeplink;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.CustomDeepLinkHandler$receive$1$2", f = "CustomDeepLinkHandler.kt", i = {1, 1, 1, 1}, l = {50, 155}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$completion$iv", "$i$a$-run-CustomDeepLinkHandler$receive$1$2$1", "$i$f$runOnMain"}, nl = {51, 158}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 2)
final class CustomDeepLinkHandler$receive$1$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $coldStart;
    final /* synthetic */ String $map;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomDeepLinkHandler$receive$1$2(String str, int i2, a aVar, Continuation<? super CustomDeepLinkHandler$receive$1$2> continuation) {
        super(2, continuation);
        this.$map = str;
        this.$coldStart = i2;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CustomDeepLinkHandler$receive$1$2(this.$map, this.$coldStart, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CustomDeepLinkHandler$receive$1$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006a, code lost:
    
        if (defpackage.ki1.S(r4, r5, r7) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 != r3) goto L1b
            java.lang.Object r0 = r7.L$1
            com.newleaf.app.android.victor.deeplink.CustomDeepLinkHandler$receive$1$2 r0 = (com.newleaf.app.android.victor.deeplink.CustomDeepLinkHandler$receive$1$2) r0
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L6d
        L1b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L21:
            kotlin.b.b(r8)
            goto L46
        L25:
            kotlin.b.b(r8)
            java.lang.Class<gi1> r8 = defpackage.gi1.class
            java.lang.Object r8 = defpackage.ji1.n(r8)
            gi1 r8 = (defpackage.gi1) r8
            java.lang.String r1 = "http.agent"
            java.lang.String r1 = java.lang.System.getProperty(r1)
            r1.getClass()
            java.lang.String r5 = r7.$map
            int r6 = r7.$coldStart
            r7.label = r4
            java.lang.Object r8 = r8.J(r1, r5, r6, r7)
            if (r8 != r0) goto L46
            goto L6c
        L46:
            com.newleaf.app.android.victor.deeplink.a r1 = r7.this$0
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            pa2 r4 = defpackage.ow2.a
            yg4 r4 = defpackage.b46.a
            com.newleaf.app.android.victor.deeplink.CustomDeepLinkHandler$receive$1$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.deeplink.CustomDeepLinkHandler$receive$1$2$invokeSuspend$lambda$0$$inlined$runOnMain$1
            r5.<init>(r2, r8, r1)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r7.L$1 = r8
            r8 = 0
            r7.I$0 = r8
            r7.I$1 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r4, r5, r7)
            if (r7 != r0) goto L6d
        L6c:
            return r0
        L6d:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.deeplink.CustomDeepLinkHandler$receive$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
