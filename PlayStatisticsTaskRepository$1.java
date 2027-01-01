package com.newleaf.app.android.victor.player.statistics;

import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n3b;
import defpackage.qp;
import defpackage.u44;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\n"}, d2 = {"<anonymous>", "Lcom/newleaf/app/android/victor/base/BaseResp;", "Lcom/newleaf/app/android/victor/player/statistics/DoubleRewardReportResp;", "book", "", "seconds", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.newleaf.app.android.victor.player.statistics.PlayStatisticsTaskRepository$1", f = "PlayStatisticsTaskRepository.kt", i = {0, 0}, l = {52}, m = "invokeSuspend", n = {"book", "seconds"}, nl = {-1}, s = {"L$0", "I$0"}, v = 2)
final class PlayStatisticsTaskRepository$1 extends SuspendLambda implements u44 {
    /* synthetic */ int I$0;
    /* synthetic */ Object L$0;
    int label;

    public PlayStatisticsTaskRepository$1(Continuation<? super PlayStatisticsTaskRepository$1> continuation) {
        super(3, continuation);
    }

    public final Object invoke(String str, int i2, Continuation<? super BaseResp<DoubleRewardReportResp>> continuation) {
        PlayStatisticsTaskRepository$1 playStatisticsTaskRepository$1 = new PlayStatisticsTaskRepository$1(continuation);
        playStatisticsTaskRepository$1.L$0 = str;
        playStatisticsTaskRepository$1.I$0 = i2;
        return playStatisticsTaskRepository$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str = (String) this.L$0;
        int i2 = this.I$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 != 0) {
            if (i3 == 1) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        n3b n3bVarC = qp.c();
        this.L$0 = SpillingKt.nullOutSpilledVariable(str);
        this.I$0 = i2;
        this.label = 1;
        Object objO1 = n3bVarC.O1(str, i2, this);
        return objO1 == coroutine_suspended ? coroutine_suspended : objO1;
    }

    @Override // defpackage.u44
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((String) obj, ((Number) obj2).intValue(), (Continuation<? super BaseResp<DoubleRewardReportResp>>) obj3);
    }
}
