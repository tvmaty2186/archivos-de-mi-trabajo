package com.newleaf.app.android.victor.util.ext;

import com.google.android.gms.ads.RequestConfiguration;
import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.ir3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lir3;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.ext.FlowExtKt$requestFlowResponse$2", f = "FlowExt.kt", i = {0, 1, 1}, l = {45, 49}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "response"}, nl = {46, 50}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class FlowExtKt$requestFlowResponse$2 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super BaseResp<Object>>, Object> $requestCall;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowExtKt$requestFlowResponse$2(Function1<? super Continuation<? super BaseResp<Object>>, ? extends Object> function1, Continuation<? super FlowExtKt$requestFlowResponse$2> continuation) {
        super(2, continuation);
        this.$requestCall = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FlowExtKt$requestFlowResponse$2 flowExtKt$requestFlowResponse$2 = new FlowExtKt$requestFlowResponse$2(this.$requestCall, continuation);
        flowExtKt$requestFlowResponse$2.L$0 = obj;
        return flowExtKt$requestFlowResponse$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
        return ((FlowExtKt$requestFlowResponse$2) create(ir3Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (r0.emit(r7, r6) == r1) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) throws com.newleaf.app.android.victor.net.exception.ApiException {
        /*
            r6 = this;
            java.lang.Object r0 = r6.L$0
            ir3 r0 = (defpackage.ir3) r0
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r6.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L25
            if (r2 == r4) goto L21
            if (r2 != r3) goto L1a
            java.lang.Object r6 = r6.L$1
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            kotlin.b.b(r7)
            goto L54
        L1a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            r6 = 0
            return r6
        L21:
            kotlin.b.b(r7)
            goto L35
        L25:
            kotlin.b.b(r7)
            kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super com.newleaf.app.android.victor.base.BaseResp<java.lang.Object>>, java.lang.Object> r7 = r6.$requestCall
            r6.L$0 = r0
            r6.label = r4
            java.lang.Object r7 = r7.invoke(r6)
            if (r7 != r1) goto L35
            goto L53
        L35:
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            if (r7 == 0) goto L57
            boolean r2 = r7.isResponceOk()
            if (r2 != r4) goto L57
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r6.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$1 = r2
            r6.label = r3
            java.lang.Object r6 = r0.emit(r7, r6)
            if (r6 != r1) goto L54
        L53:
            return r1
        L54:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L57:
            com.newleaf.app.android.victor.net.exception.ApiException r0 = new com.newleaf.app.android.victor.net.exception.ApiException
            if (r7 == 0) goto L5f
            int r6 = r7.code
        L5d:
            r1 = r6
            goto L61
        L5f:
            r6 = -1
            goto L5d
        L61:
            if (r7 == 0) goto L6a
            java.lang.String r6 = r7.msg
            if (r6 != 0) goto L68
            goto L6a
        L68:
            r2 = r6
            goto L6d
        L6a:
            java.lang.String r6 = ""
            goto L68
        L6d:
            r4 = 4
            r5 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.util.ext.FlowExtKt$requestFlowResponse$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
