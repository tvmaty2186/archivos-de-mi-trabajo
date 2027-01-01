package com.newleaf.app.android.victor.util;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CommonNetWorkUtils$updateDevFingerprint$1$1", f = "CommonNetWorkUtils.kt", i = {}, l = {568, 563}, m = "invokeSuspend", n = {}, nl = {569, TTAdConstant.STYLE_SIZE_RADIO_9_16}, s = {}, v = 2)
final class CommonNetWorkUtils$updateDevFingerprint$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $fingerprint;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonNetWorkUtils$updateDevFingerprint$1$1(String str, Continuation<? super CommonNetWorkUtils$updateDevFingerprint$1$1> continuation) {
        super(2, continuation);
        this.$fingerprint = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonNetWorkUtils$updateDevFingerprint$1$1(this.$fingerprint, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CommonNetWorkUtils$updateDevFingerprint$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x008b, code lost:
    
        if (r15 == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r14.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L37
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L14
            kotlin.b.b(r15)
            goto L8e
        L14:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r14)
            return r4
        L1a:
            java.lang.Object r1 = r14.L$4
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r3 = r14.L$3
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r5 = r14.L$2
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r14.L$1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r7 = r14.L$0
            gi1 r7 = (defpackage.gi1) r7
            kotlin.b.b(r15)
            r8 = r7
            r7 = r5
            r5 = r8
            r8 = r3
        L35:
            r9 = r1
            goto L6d
        L37:
            kotlin.b.b(r15)
            java.lang.Class<gi1> r15 = defpackage.gi1.class
            java.lang.Object r15 = defpackage.ji1.n(r15)
            r7 = r15
            gi1 r7 = (defpackage.gi1) r7
            java.lang.String r6 = android.os.Build.BRAND
            r6.getClass()
            java.lang.String r5 = android.os.Build.MODEL
            r5.getClass()
            java.lang.String r1 = android.os.Build.VERSION.RELEASE
            r1.getClass()
            com.newleaf.app.android.victor.manager.l r15 = defpackage.xxa.a
            r14.L$0 = r7
            r14.L$1 = r6
            r14.L$2 = r5
            java.lang.String r8 = "Android"
            r14.L$3 = r8
            r14.L$4 = r1
            r14.label = r3
            java.lang.Object r15 = r15.f(r14)
            if (r15 != r0) goto L69
            goto L8d
        L69:
            r9 = r7
            r7 = r5
            r5 = r9
            goto L35
        L6d:
            java.lang.String r15 = (java.lang.String) r15
            if (r15 != 0) goto L73
            java.lang.String r15 = ""
        L73:
            r10 = r15
            java.lang.String r11 = defpackage.gx.g()
            java.lang.String r12 = r14.$fingerprint
            r14.L$0 = r4
            r14.L$1 = r4
            r14.L$2 = r4
            r14.L$3 = r4
            r14.L$4 = r4
            r14.label = r2
            r13 = r14
            java.lang.Object r15 = r5.h(r6, r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L8e
        L8d:
            return r0
        L8e:
            com.newleaf.app.android.victor.base.BaseResp r15 = (com.newleaf.app.android.victor.base.BaseResp) r15
            kotlin.Unit r14 = kotlin.Unit.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.util.CommonNetWorkUtils$updateDevFingerprint$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
