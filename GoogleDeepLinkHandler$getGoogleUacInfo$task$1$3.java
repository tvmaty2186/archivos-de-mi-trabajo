package com.newleaf.app.android.victor.deeplink;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3", f = "GoogleDeepLinkHandler.kt", i = {1, 1, 1, 1, 1}, l = {104, 147}, m = "invokeSuspend", n = {"googleUacResp", "$this$invokeSuspend_u24lambda_u240", "$completion$iv", "$i$a$-apply-GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3$1", "$i$f$runOnMain"}, nl = {103, 150}, s = {"L$0", "L$2", "L$3", "I$0", "I$1"}, v = 2)
final class GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $info;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3(String str, d dVar, Continuation<? super GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3> continuation) {
        super(2, continuation);
        this.$info = str;
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3(this.$info, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0075, code lost:
    
        if (defpackage.ki1.S(r4, r5, r6) == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2d
            if (r1 == r4) goto L29
            if (r1 != r3) goto L23
            java.lang.Object r0 = r6.L$3
            com.newleaf.app.android.victor.deeplink.GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3 r0 = (com.newleaf.app.android.victor.deeplink.GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3) r0
            java.lang.Object r0 = r6.L$2
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            java.lang.Object r0 = r6.L$1
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            java.lang.Object r6 = r6.L$0
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            kotlin.b.b(r7)
            goto L78
        L23:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L29:
            kotlin.b.b(r7)
            goto L47
        L2d:
            kotlin.b.b(r7)
            java.lang.Class<gi1> r7 = defpackage.gi1.class
            java.lang.Object r7 = defpackage.ji1.n(r7)
            gi1 r7 = (defpackage.gi1) r7
            java.lang.String r1 = r6.$info
            if (r1 != 0) goto L3e
            java.lang.String r1 = ""
        L3e:
            r6.label = r4
            java.lang.Object r7 = r7.c(r1, r6)
            if (r7 != r0) goto L47
            goto L77
        L47:
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            if (r7 == 0) goto L78
            com.newleaf.app.android.victor.deeplink.d r1 = r6.this$0
            pa2 r4 = defpackage.ow2.a
            yg4 r4 = defpackage.b46.a
            com.newleaf.app.android.victor.deeplink.GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3$invokeSuspend$lambda$0$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.deeplink.GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3$invokeSuspend$lambda$0$$inlined$runOnMain$1
            r5.<init>(r2, r7, r1)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r1
            r6.L$1 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$2 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r6.L$3 = r7
            r7 = 0
            r6.I$0 = r7
            r6.I$1 = r7
            r6.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r4, r5, r6)
            if (r6 != r0) goto L78
        L77:
            return r0
        L78:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.deeplink.GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
