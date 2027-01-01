package com.newleaf.app.android.victor.manager;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.ReportPlayDurationResp;
import com.newleaf.app.android.victor.bean.ReportWatchDuration;
import com.newleaf.app.android.victor.bean.WatchTaskConfig;
import com.newleaf.app.android.victor.bean.WatchVideoTask;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.WatchPlayTaskManager$recordToServer$2", f = "WatchPlayTaskManager.kt", i = {1}, l = {455, 457}, m = "invokeSuspend", n = {"resp"}, nl = {456, 478}, s = {"L$0"}, v = 2)
final class WatchPlayTaskManager$recordToServer$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ long $reportSeconds;
    final /* synthetic */ int $second;
    final /* synthetic */ String $tag;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.manager.WatchPlayTaskManager$recordToServer$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.manager.WatchPlayTaskManager$recordToServer$2$1", f = "WatchPlayTaskManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $reportSeconds;
        final /* synthetic */ BaseResp<ReportPlayDurationResp> $resp;
        final /* synthetic */ String $tag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BaseResp<ReportPlayDurationResp> baseResp, long j, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$resp = baseResp;
            this.$reportSeconds = j;
            this.$tag = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$resp, this.$reportSeconds, this.$tag, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<ReportWatchDuration> watchDurationList;
            WatchTaskConfig watchVideo;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            if (this.$resp.isResponceOk()) {
                ReportPlayDurationResp reportPlayDurationResp = this.$resp.data;
                if (reportPlayDurationResp != null && (watchDurationList = reportPlayDurationResp.getWatchDurationList()) != null) {
                    for (ReportWatchDuration reportWatchDuration : watchDurationList) {
                        Lazy lazy = q.a;
                        WatchVideoTask watchVideoTaskE = q.e();
                        if (watchVideoTaskE != null) {
                            reportWatchDuration.getCondition();
                            watchVideoTaskE.getCondition();
                        }
                        List<WatchVideoTask> list = q.d;
                        if (list != null) {
                            for (WatchVideoTask watchVideoTask : list) {
                                if (reportWatchDuration.getCondition() == watchVideoTask.getCondition() && reportWatchDuration.getSeconds() > 0 && (watchVideo = watchVideoTask.getWatchVideo()) != null) {
                                    watchVideo.setStatisticsMillisecond(((long) reportWatchDuration.getSeconds()) * 1000);
                                }
                            }
                        }
                    }
                }
            } else {
                Lazy lazy2 = q.a;
                q.a(this.$reportSeconds);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchPlayTaskManager$recordToServer$2(int i2, String str, String str2, String str3, long j, Continuation<? super WatchPlayTaskManager$recordToServer$2> continuation) {
        super(2, continuation);
        this.$second = i2;
        this.$bookId = str;
        this.$chapterId = str2;
        this.$tag = str3;
        this.$reportSeconds = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchPlayTaskManager$recordToServer$2(this.$second, this.$bookId, this.$chapterId, this.$tag, this.$reportSeconds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((WatchPlayTaskManager$recordToServer$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x007f, code lost:
    
        if (defpackage.ki1.S(r11, r4, r10) == r0) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r10 = r10.L$0
            com.newleaf.app.android.victor.base.BaseResp r10 = (com.newleaf.app.android.victor.base.BaseResp) r10
            kotlin.b.b(r11)
            goto L82
        L17:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            return r2
        L1d:
            kotlin.b.b(r11)
            goto L3b
        L21:
            kotlin.b.b(r11)
            kotlin.Lazy r11 = com.newleaf.app.android.victor.manager.q.a
            java.lang.Object r11 = r11.getValue()
            gi1 r11 = (defpackage.gi1) r11
            int r1 = r10.$second
            java.lang.String r5 = r10.$bookId
            java.lang.String r6 = r10.$chapterId
            r10.label = r4
            java.lang.Object r11 = r11.s(r1, r5, r6, r10)
            if (r11 != r0) goto L3b
            goto L81
        L3b:
            r5 = r11
            com.newleaf.app.android.victor.base.BaseResp r5 = (com.newleaf.app.android.victor.base.BaseResp) r5
            zy5 r11 = defpackage.zy5.a
            java.lang.String r1 = r10.$tag
            T r4 = r5.data
            com.newleaf.app.android.victor.bean.ReportPlayDurationResp r4 = (com.newleaf.app.android.victor.bean.ReportPlayDurationResp) r4
            if (r4 == 0) goto L4c
            java.util.List r2 = r4.getWatchDurationList()
        L4c:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r6 = "recordToServer resp==>"
            r4.<init>(r6)
            r4.append(r5)
            java.lang.String r6 = ", data==>"
            r4.append(r6)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r11.f(r1, r2)
            pa2 r11 = defpackage.ow2.a
            yg4 r11 = defpackage.b46.a
            com.newleaf.app.android.victor.manager.WatchPlayTaskManager$recordToServer$2$1 r4 = new com.newleaf.app.android.victor.manager.WatchPlayTaskManager$recordToServer$2$1
            long r6 = r10.$reportSeconds
            java.lang.String r8 = r10.$tag
            r9 = 0
            r4.<init>(r5, r6, r8, r9)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r10.L$0 = r1
            r10.label = r3
            java.lang.Object r10 = defpackage.ki1.S(r11, r4, r10)
            if (r10 != r0) goto L82
        L81:
            return r0
        L82:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.manager.WatchPlayTaskManager$recordToServer$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
