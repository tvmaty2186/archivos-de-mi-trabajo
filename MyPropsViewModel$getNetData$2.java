package com.newleaf.app.android.victor.profile.myprops.props;

import com.vungle.ads.internal.protos.Sdk;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.myprops.props.MyPropsViewModel$getNetData$2", f = "MyPropsViewModel.kt", i = {1, 1}, l = {56, Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain"}, nl = {57, 140}, s = {"L$0", "I$0"}, v = 2)
final class MyPropsViewModel$getNetData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyPropsViewModel$getNetData$2(a aVar, boolean z, Continuation<? super MyPropsViewModel$getNetData$2> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$isRefresh = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyPropsViewModel$getNetData$2(this.this$0, this.$isRefresh, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MyPropsViewModel$getNetData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        if (defpackage.ki1.S(r5, r6, r7) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L5e
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L1d:
            kotlin.b.b(r8)
            goto L37
        L21:
            kotlin.b.b(r8)
            n3b r8 = defpackage.qp.c()
            com.newleaf.app.android.victor.profile.myprops.props.a r1 = r7.this$0
            int r5 = r1.k
            int r1 = r1.l
            r7.label = r4
            java.lang.Object r8 = r8.f2(r5, r1, r7)
            if (r8 != r0) goto L37
            goto L5d
        L37:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            boolean r1 = r8.isResponceOk()
            if (r1 == 0) goto L61
            com.newleaf.app.android.victor.profile.myprops.props.a r1 = r7.this$0
            boolean r4 = r7.$isRefresh
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.newleaf.app.android.victor.profile.myprops.props.MyPropsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 r6 = new com.newleaf.app.android.victor.profile.myprops.props.MyPropsViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1
            r6.<init>(r2, r8, r1, r4)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r8 = 0
            r7.I$0 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r5, r6, r7)
            if (r7 != r0) goto L5e
        L5d:
            return r0
        L5e:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        L61:
            com.newleaf.app.android.victor.net.exception.ErrException r0 = new com.newleaf.app.android.victor.net.exception.ErrException
            int r7 = r8.code
            java.lang.String r8 = "error code: "
            java.lang.String r2 = defpackage.dv9.h(r8, r7)
            r4 = 4
            r5 = 0
            java.lang.String r1 = "-5"
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.myprops.props.MyPropsViewModel$getNetData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
