package com.newleaf.app.android.victor.profile.autounlock;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.r60;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.autounlock.AutoUnlockListViewModel$getAutoUnlock$2", f = "AutoUnlockListViewModel.kt", i = {1, 1, 1}, l = {40, 114}, m = "invokeSuspend", n = {"ret", "data", "$i$f$runOnMain"}, nl = {39, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class AutoUnlockListViewModel$getAutoUnlock$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ r60 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoUnlockListViewModel$getAutoUnlock$2(r60 r60Var, Continuation<? super AutoUnlockListViewModel$getAutoUnlock$2> continuation) {
        super(2, continuation);
        this.this$0 = r60Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AutoUnlockListViewModel$getAutoUnlock$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AutoUnlockListViewModel$getAutoUnlock$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0066, code lost:
    
        if (defpackage.ki1.S(r5, r6, r7) == r0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Exception {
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
            com.newleaf.app.android.victor.bean.AutoUnlockResp r0 = (com.newleaf.app.android.victor.bean.AutoUnlockResp) r0
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L69
        L1b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L21:
            kotlin.b.b(r8)
            goto L35
        L25:
            kotlin.b.b(r8)
            gi1 r8 = defpackage.qp.b()
            r7.label = r4
            java.lang.Object r8 = r8.E(r7)
            if (r8 != r0) goto L35
            goto L68
        L35:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            if (r8 == 0) goto L78
            boolean r1 = r8.isResponceOk()
            if (r1 == 0) goto L6c
            T r1 = r8.data
            r1.getClass()
            com.newleaf.app.android.victor.bean.AutoUnlockResp r1 = (com.newleaf.app.android.victor.bean.AutoUnlockResp) r1
            r60 r4 = r7.this$0
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.profile.autounlock.AutoUnlockListViewModel$getAutoUnlock$2$invokeSuspend$$inlined$runOnMain$1 r6 = new com.newleaf.app.android.victor.profile.autounlock.AutoUnlockListViewModel$getAutoUnlock$2$invokeSuspend$$inlined$runOnMain$1
            r6.<init>(r2, r4, r1)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r7.L$1 = r8
            r8 = 0
            r7.I$0 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r5, r6, r7)
            if (r7 != r0) goto L69
        L68:
            return r0
        L69:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L6c:
            java.lang.Exception r7 = new java.lang.Exception
            java.lang.String r8 = r8.msg
            if (r8 != 0) goto L74
            java.lang.String r8 = "getAutoUnlock error"
        L74:
            r7.<init>(r8)
            throw r7
        L78:
            java.lang.Exception r7 = new java.lang.Exception
            java.lang.String r8 = "getAutoUnlock is null"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.autounlock.AutoUnlockListViewModel$getAutoUnlock$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
