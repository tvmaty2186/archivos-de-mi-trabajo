package com.newleaf.app.android.victor.player.statistics;

import com.newleaf.app.android.victor.database.PlayStatisticsWatchRecordEntity;
import com.newleaf.app.android.victor.database.PlayStatisticsWatchRecordRepository;
import defpackage.j2b;
import defpackage.jt7;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)J"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$onProgress$1$value$1", f = "PlayStatisticsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class PlayStatisticsViewModel$onProgress$1$value$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Long>, Object> {
    final /* synthetic */ jt7 $key;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayStatisticsViewModel$onProgress$1$value$1(e eVar, jt7 jt7Var, Continuation<? super PlayStatisticsViewModel$onProgress$1$value$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$key = jt7Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayStatisticsViewModel$onProgress$1$value$1(this.this$0, this.$key, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Long> continuation) {
        return ((PlayStatisticsViewModel$onProgress$1$value$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        jt7 jt7Var = this.$key;
        String str = jt7Var.a;
        ss7 ss7Var = jt7Var.d;
        PlayStatisticsWatchRecordEntity item = playStatisticsWatchRecordRepository.getItem(str, ss7Var.a, ss7Var.b, jt7Var.b, jt7Var.c);
        return Boxing.boxLong(item != null ? item.getValidWatchTime() : 0L);
    }
}
