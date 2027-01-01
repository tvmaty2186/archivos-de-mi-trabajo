package com.newleaf.app.android.victor.player.statistics;

import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n3b;
import defpackage.qp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/player/statistics/DoubleRewardReportResp;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.player.statistics.PlayStatisticsTaskRepository$4", f = "PlayStatisticsTaskRepository.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
final class PlayStatisticsTaskRepository$4 extends SuspendLambda implements Function1<Continuation<? super BaseResp<DoubleRewardReportResp>>, Object> {
    int label;

    public PlayStatisticsTaskRepository$4(Continuation<? super PlayStatisticsTaskRepository$4> continuation) {
        super(1, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PlayStatisticsTaskRepository$4(continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super BaseResp<DoubleRewardReportResp>> continuation) {
        return ((PlayStatisticsTaskRepository$4) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        n3b n3bVarC = qp.c();
        this.label = 1;
        Object objO = n3bVarC.O(this);
        return objO == coroutine_suspended ? coroutine_suspended : objO;
    }
}
