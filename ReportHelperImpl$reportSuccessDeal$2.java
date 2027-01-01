package com.newleaf.app.android.victor.report.kissreport;

import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.report.entity.ReportParams;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Z"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportHelperImpl$reportSuccessDeal$2", f = "ReportHelperImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class ReportHelperImpl$reportSuccessDeal$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Boolean>, Object> {
    final /* synthetic */ List<ReportParams> $params;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportHelperImpl$reportSuccessDeal$2(List<ReportParams> list, Continuation<? super ReportHelperImpl$reportSuccessDeal$2> continuation) {
        super(2, continuation);
        this.$params = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportHelperImpl$reportSuccessDeal$2(this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Boolean> continuation) {
        return ((ReportHelperImpl$reportSuccessDeal$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        b bVar = b.a;
        VictorRoomDao victorRoomDaoA = b.a();
        if (victorRoomDaoA == null) {
            return Boxing.boxBoolean(false);
        }
        victorRoomDaoA.deleteReports(this.$params);
        return Boxing.boxBoolean(true);
    }
}
