package com.newleaf.app.android.victor.report.kissreport;

import com.newleaf.app.android.victor.database.room.VictorRoomDao;
import com.newleaf.app.android.victor.report.entity.ReportParams;
import com.tapjoy.TJAdUnitConstants;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportHelperImpl$historyHeightLevelConvertLowLevel$2", f = "ReportHelperImpl.kt", i = {1}, l = {149, 156}, m = "invokeSuspend", n = {TJAdUnitConstants.String.BEACON_PARAMS}, nl = {152, 160}, s = {"L$0"}, v = 2)
final class ReportHelperImpl$historyHeightLevelConvertLowLevel$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.report.kissreport.ReportHelperImpl$historyHeightLevelConvertLowLevel$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.ReportHelperImpl$historyHeightLevelConvertLowLevel$2$1", f = "ReportHelperImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<ReportParams> $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(List<? extends ReportParams> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$params = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$params, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
            if (victorRoomDaoA != null) {
                victorRoomDaoA.updateReports(this.$params);
            }
            return Unit.a;
        }
    }

    public ReportHelperImpl$historyHeightLevelConvertLowLevel$2(Continuation<? super ReportHelperImpl$historyHeightLevelConvertLowLevel$2> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ReportHelperImpl$historyHeightLevelConvertLowLevel$2(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ReportHelperImpl$historyHeightLevelConvertLowLevel$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0069, code lost:
    
        if (com.newleaf.app.android.victor.report.kissreport.b.i(r1, r6) == r0) goto L24;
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
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r6 = r6.L$0
            java.util.List r6 = (java.util.List) r6
            kotlin.b.b(r7)
            goto L6c
        L17:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r2
        L1d:
            kotlin.b.b(r7)
            goto L34
        L21:
            kotlin.b.b(r7)
            com.newleaf.app.android.victor.report.kissreport.b r7 = com.newleaf.app.android.victor.report.kissreport.b.a
            com.newleaf.app.android.victor.report.kissreport.ReportHelperImpl$historyHeightLevelConvertLowLevel$2$params$1 r7 = new com.newleaf.app.android.victor.report.kissreport.ReportHelperImpl$historyHeightLevelConvertLowLevel$2$params$1
            r7.<init>(r2)
            r6.label = r4
            java.lang.Object r7 = com.newleaf.app.android.victor.report.kissreport.b.i(r7, r6)
            if (r7 != r0) goto L34
            goto L6b
        L34:
            java.util.List r7 = (java.util.List) r7
            r1 = r7
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L6c
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L42
            goto L6c
        L42:
            java.util.Iterator r1 = r7.iterator()
        L46:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L56
            java.lang.Object r4 = r1.next()
            com.newleaf.app.android.victor.report.entity.ReportParams r4 = (com.newleaf.app.android.victor.report.entity.ReportParams) r4
            r5 = 0
            r4.level = r5
            goto L46
        L56:
            com.newleaf.app.android.victor.report.kissreport.b r1 = com.newleaf.app.android.victor.report.kissreport.b.a
            com.newleaf.app.android.victor.report.kissreport.ReportHelperImpl$historyHeightLevelConvertLowLevel$2$1 r1 = new com.newleaf.app.android.victor.report.kissreport.ReportHelperImpl$historyHeightLevelConvertLowLevel$2$1
            r1.<init>(r7, r2)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r6 = com.newleaf.app.android.victor.report.kissreport.b.i(r1, r6)
            if (r6 != r0) goto L6c
        L6b:
            return r0
        L6c:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.report.kissreport.ReportHelperImpl$historyHeightLevelConvertLowLevel$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
