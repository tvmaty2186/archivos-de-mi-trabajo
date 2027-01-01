package com.newleaf.app.android.victor.profile.report;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.eu8;
import defpackage.fu8;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.report.ReportViewModel$submitReport$2", f = "ReportViewModel.kt", i = {1, 1}, l = {169, Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE}, m = "invokeSuspend", n = {"response", "$i$f$runOnMain"}, nl = {178, Sdk.SDKError.Reason.EVALUATE_JAVASCRIPT_FAILED_VALUE}, s = {"L$0", "I$0"}, v = 2)
final class ReportViewModel$submitReport$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ eu8 $requestParam;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ fu8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportViewModel$submitReport$2(eu8 eu8Var, fu8 fu8Var, Continuation<? super ReportViewModel$submitReport$2> continuation) {
        super(2, continuation);
        this.$requestParam = eu8Var;
        this.this$0 = fu8Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportViewModel$submitReport$2(this.$requestParam, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportViewModel$submitReport$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0068, code lost:
    
        if (defpackage.ki1.S(r4, r5, r12) == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            r13 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r13 = r13.L$0
            com.newleaf.app.android.victor.base.BaseResp r13 = (com.newleaf.app.android.victor.base.BaseResp) r13
            kotlin.b.b(r14)
            goto L6b
        L17:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r13)
            return r2
        L1d:
            kotlin.b.b(r14)
            r12 = r13
            goto L44
        L22:
            kotlin.b.b(r14)
            r14 = r4
            n3b r4 = defpackage.qp.c()
            eu8 r1 = r13.$requestParam
            java.lang.String r5 = r1.a
            java.lang.String r6 = r1.b
            int r7 = r1.c
            java.lang.String r8 = r1.d
            java.lang.String r9 = r1.e
            int r10 = r1.f
            java.lang.String r11 = r1.g
            r13.label = r14
            r12 = r13
            java.lang.Object r14 = r4.F(r5, r6, r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L44
            goto L6a
        L44:
            com.newleaf.app.android.victor.base.BaseResp r14 = (com.newleaf.app.android.victor.base.BaseResp) r14
            boolean r13 = r14.isSuccess()
            if (r13 == 0) goto L6e
            fu8 r13 = r12.this$0
            eu8 r1 = r12.$requestParam
            pa2 r4 = defpackage.ow2.a
            yg4 r4 = defpackage.b46.a
            com.newleaf.app.android.victor.profile.report.ReportViewModel$submitReport$2$invokeSuspend$$inlined$runOnMain$1 r5 = new com.newleaf.app.android.victor.profile.report.ReportViewModel$submitReport$2$invokeSuspend$$inlined$runOnMain$1
            r5.<init>(r2, r13, r1)
            java.lang.Object r13 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r12.L$0 = r13
            r13 = 0
            r12.I$0 = r13
            r12.label = r3
            java.lang.Object r13 = defpackage.ki1.S(r4, r5, r12)
            if (r13 != r0) goto L6b
        L6a:
            return r0
        L6b:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        L6e:
            com.newleaf.app.android.victor.net.exception.ErrException r0 = new com.newleaf.app.android.victor.net.exception.ErrException
            java.lang.String r2 = r14.msg
            r4 = 4
            r5 = 0
            java.lang.String r1 = "-5"
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.report.ReportViewModel$submitReport$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
