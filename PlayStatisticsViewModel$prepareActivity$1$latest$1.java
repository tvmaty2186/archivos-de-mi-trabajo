package com.newleaf.app.android.victor.player.statistics;

import com.newleaf.app.android.victor.database.PlayStatisticsWatchRecordRepository;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ss7;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)I"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$prepareActivity$1$latest$1", f = "PlayStatisticsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PlayStatisticsViewModel$prepareActivity$1$latest$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Integer>, Object> {
    final /* synthetic */ ss7 $activity;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayStatisticsViewModel$prepareActivity$1$latest$1(e eVar, ss7 ss7Var, Continuation<? super PlayStatisticsViewModel$prepareActivity$1$latest$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$activity = ss7Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayStatisticsViewModel$prepareActivity$1$latest$1(this.this$0, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Integer> continuation) {
        return ((PlayStatisticsViewModel$prepareActivity$1$latest$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        PlayStatisticsWatchRecordRepository playStatisticsWatchRecordRepository = this.this$0.j;
        ss7 ss7Var = this.$activity;
        return Boxing.boxInt(playStatisticsWatchRecordRepository.activateTask(ss7Var.a, ss7Var.b));
    }
}
