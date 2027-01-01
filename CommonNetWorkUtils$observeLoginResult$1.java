package com.newleaf.app.android.victor.util;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.ws1;
import defpackage.zi1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.CommonNetWorkUtils$observeLoginResult$1", f = "CommonNetWorkUtils.kt", i = {1, 1}, l = {Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 578}, m = "invokeSuspend", n = {"success", "$i$f$runOnMain"}, nl = {Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 581}, s = {"Z$0", "I$0"}, v = 2)
final class CommonNetWorkUtils$observeLoginResult$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ zi1 $deferred;
    final /* synthetic */ Function1<Boolean, Unit> $loginResult;
    int I$0;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CommonNetWorkUtils$observeLoginResult$1(zi1 zi1Var, Function1<? super Boolean, Unit> function1, Continuation<? super CommonNetWorkUtils$observeLoginResult$1> continuation) {
        super(2, continuation);
        this.$deferred = zi1Var;
        this.$loginResult = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonNetWorkUtils$observeLoginResult$1(this.$deferred, this.$loginResult, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((CommonNetWorkUtils$observeLoginResult$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        if (defpackage.ki1.S(r4, r5, r6) == r0) goto L15;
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
            if (r1 == 0) goto L1d
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.b.b(r7)
            goto L4c
        L13:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L19:
            kotlin.b.b(r7)
            goto L2d
        L1d:
            kotlin.b.b(r7)
            zi1 r7 = r6.$deferred
            r6.label = r4
            aj1 r7 = (defpackage.aj1) r7
            java.lang.Object r7 = r7.m(r6)
            if (r7 != r0) goto L2d
            goto L4b
        L2d:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r6.$loginResult
            pa2 r4 = defpackage.ow2.a
            yg4 r4 = defpackage.b46.a
            com.newleaf.app.android.victor.util.CommonNetWorkUtils$observeLoginResult$1$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.util.CommonNetWorkUtils$observeLoginResult$1$invokeSuspend$$inlined$runOnMain$1
            r5.<init>(r2, r1, r7)
            r6.Z$0 = r7
            r7 = 0
            r6.I$0 = r7
            r6.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r4, r5, r6)
            if (r6 != r0) goto L4c
        L4b:
            return r0
        L4c:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.util.CommonNetWorkUtils$observeLoginResult$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
