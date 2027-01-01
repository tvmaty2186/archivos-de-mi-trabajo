package com.newleaf.app.android.victor.profile.report;

import com.vungle.ads.internal.protos.Sdk;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.profile.report.ReportViewModel$getReportDataByType$2", f = "ReportViewModel.kt", i = {1, 1, 1}, l = {70, Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE}, m = "invokeSuspend", n = {"response", "reasonItems", "$i$f$runOnMain"}, nl = {74, Sdk.SDKError.Reason.EVALUATE_JAVASCRIPT_FAILED_VALUE}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class ReportViewModel$getReportDataByType$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $bookType;
    final /* synthetic */ boolean $isActor;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ fu8 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportViewModel$getReportDataByType$2(int i2, boolean z, fu8 fu8Var, Continuation<? super ReportViewModel$getReportDataByType$2> continuation) {
        super(2, continuation);
        this.$bookType = i2;
        this.$isActor = z;
        this.this$0 = fu8Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportViewModel$getReportDataByType$2(this.$bookType, this.$isActor, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportViewModel$getReportDataByType$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c6, code lost:
    
        if (defpackage.ki1.S(r5, r6, r9) == r0) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.profile.report.ReportViewModel$getReportDataByType$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
