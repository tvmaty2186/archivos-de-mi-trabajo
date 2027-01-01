package com.newleaf.app.android.victor.report.kissreport;

import com.newleaf.app.android.victor.report.entity.ReportRespon;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.rv;
import defpackage.ws1;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportHelperImpl$reportTask$2", f = "ReportHelperImpl.kt", i = {1, 2, 2}, l = {291, 298, Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE}, m = "invokeSuspend", n = {TJAdUnitConstants.String.BEACON_PARAMS, TJAdUnitConstants.String.BEACON_PARAMS, "ret"}, nl = {294, Sdk.SDKError.Reason.MRAID_ERROR_VALUE, 303}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class ReportHelperImpl$reportTask$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $recursiveCount;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportHelperImpl$reportTask$2(int i2, Continuation<? super ReportHelperImpl$reportTask$2> continuation) {
        super(2, continuation);
        this.$recursiveCount = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportHelperImpl$reportTask$2(this.$recursiveCount, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportHelperImpl$reportTask$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bd  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        List list;
        ReportRespon reportRespon;
        int i2;
        String str;
        List list2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            if (b.e) {
                return Unit.a;
            }
            b.e = true;
            b bVar = b.a;
            ReportHelperImpl$reportTask$2$params$1 reportHelperImpl$reportTask$2$params$1 = new ReportHelperImpl$reportTask$2$params$1(null);
            this.label = 1;
            obj = b.i(reportHelperImpl$reportTask$2$params$1, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            kotlin.b.b(obj);
        } else {
            if (i3 == 2) {
                list = (List) this.L$0;
                kotlin.b.b(obj);
                reportRespon = (ReportRespon) obj;
                b bVar2 = b.a;
                if (reportRespon == null && reportRespon.code == 10000) {
                    this.L$0 = list;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(reportRespon);
                    this.label = 3;
                    obj = b.d(bVar2, list, this);
                    if (obj != coroutine_suspended) {
                        list2 = list;
                    }
                    return coroutine_suspended;
                }
                if (reportRespon != null) {
                    i2 = reportRespon.code;
                } else {
                    i2 = -1;
                }
                if (reportRespon != null || (str = reportRespon.message) == null) {
                    str = "";
                }
                ji1.C("report fail: code=" + i2 + ",msg=" + str);
                b.e = false;
                return Unit.a;
            }
            if (i3 != 3) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list2 = (List) this.L$0;
            kotlin.b.b(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        if (!zBooleanValue) {
            rv.C("Report", "reportSuccessDeal delete fail");
        }
        if (this.$recursiveCount < 3 && list2.size() >= 30 && zBooleanValue) {
            b bVar3 = b.a;
            b.g(this.$recursiveCount + 1);
        }
        b.e = false;
        return Unit.a;
        List list3 = (List) obj;
        List list4 = list3;
        if (list4 == null || list4.isEmpty()) {
            b.e = false;
            return Unit.a;
        }
        b bVar4 = b.a;
        this.L$0 = list3;
        this.label = 2;
        Object objB = b.b(bVar4, list3, false, this);
        if (objB != coroutine_suspended) {
            list = list3;
            obj = objB;
            reportRespon = (ReportRespon) obj;
            b bVar5 = b.a;
            if (reportRespon == null) {
            }
            if (reportRespon != null) {
                i2 = reportRespon.code;
            } else {
                i2 = -1;
            }
            if (reportRespon != null) {
                str = "";
            } else {
                str = "";
            }
            ji1.C("report fail: code=" + i2 + ",msg=" + str);
            b.e = false;
            return Unit.a;
        }
        return coroutine_suspended;
    }
}
