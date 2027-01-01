package com.newleaf.app.android.victor.player.statistics;

import defpackage.j2b;
import defpackage.kt7;
import defpackage.l8c;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xxa;
import defpackage.zy5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$scheduleExpiryRefresh$1", f = "PlayStatisticsViewModel.kt", i = {}, l = {475}, m = "invokeSuspend", n = {}, nl = {476}, s = {}, v = 2)
final class PlayStatisticsViewModel$scheduleExpiryRefresh$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ kt7 $cycle;
    final /* synthetic */ long $delayMilliseconds;
    final /* synthetic */ long $generation;
    final /* synthetic */ String $requestBook;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayStatisticsViewModel$scheduleExpiryRefresh$1(long j, e eVar, long j2, String str, kt7 kt7Var, Continuation<? super PlayStatisticsViewModel$scheduleExpiryRefresh$1> continuation) {
        super(2, continuation);
        this.$delayMilliseconds = j;
        this.this$0 = eVar;
        this.$generation = j2;
        this.$requestBook = str;
        this.$cycle = kt7Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayStatisticsViewModel$scheduleExpiryRefresh$1(this.$delayMilliseconds, this.this$0, this.$generation, this.$requestBook, this.$cycle, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayStatisticsViewModel$scheduleExpiryRefresh$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            long j = this.$delayMilliseconds;
            this.label = 1;
            if (l8c.e(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        e eVar = this.this$0;
        eVar.C = null;
        eVar.D = null;
        if (!eVar.P && this.$generation == eVar.O && Intrinsics.b(this.$requestBook, eVar.q)) {
            kt7 kt7Var = this.this$0.o;
            kt7 kt7Var2 = this.$cycle;
            if (kt7Var == kt7Var2 && Intrinsics.b(kt7Var2.a, xxa.a.A())) {
                kt7 kt7Var3 = this.$cycle;
                if (kt7Var3.j) {
                    zy5.a.f("PlayStatistics", "[task] 到期刷新等待结束 cycle=" + kt7Var3.b);
                    this.this$0.z(this.$cycle);
                    return Unit.a;
                }
            }
        }
        return Unit.a;
    }
}
