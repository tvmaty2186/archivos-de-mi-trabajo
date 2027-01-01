package com.newleaf.app.android.victor.player.statistics;

import defpackage.dv9;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.jt7;
import defpackage.ki1;
import defpackage.kt7;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import defpackage.ws1;
import defpackage.zy5;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$onProgress$1", f = "PlayStatisticsViewModel.kt", i = {}, l = {303}, m = "invokeSuspend", n = {}, nl = {306}, s = {}, v = 2)
final class PlayStatisticsViewModel$onProgress$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ kt7 $cycle;
    final /* synthetic */ long $durationSeconds;
    final /* synthetic */ long $generation;
    final /* synthetic */ jt7 $key;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayStatisticsViewModel$onProgress$1(long j, e eVar, jt7 jt7Var, kt7 kt7Var, long j2, Continuation<? super PlayStatisticsViewModel$onProgress$1> continuation) {
        super(2, continuation);
        this.$generation = j;
        this.this$0 = eVar;
        this.$key = jt7Var;
        this.$cycle = kt7Var;
        this.$durationSeconds = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayStatisticsViewModel$onProgress$1(this.$generation, this.this$0, this.$key, this.$cycle, this.$durationSeconds, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayStatisticsViewModel$onProgress$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z = true;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                PlayStatisticsViewModel$onProgress$1$value$1 playStatisticsViewModel$onProgress$1$value$1 = new PlayStatisticsViewModel$onProgress$1$value$1(this.this$0, this.$key, null);
                this.label = 1;
                obj = ki1.S(u82Var, playStatisticsViewModel$onProgress$1$value$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            long jLongValue = ((Number) obj).longValue();
            long j = this.$generation;
            e eVar = this.this$0;
            if (j == eVar.O && Intrinsics.b(eVar.s, this.$key) && this.this$0.s(this.$cycle)) {
                LinkedHashMap linkedHashMap = this.this$0.m;
                jt7 jt7Var = this.$key;
                long j2 = 0;
                if (jLongValue >= 0) {
                    j2 = jLongValue;
                }
                linkedHashMap.put(jt7Var, Boxing.boxLong(j2));
                zy5 zy5Var = zy5.a;
                jt7 jt7Var2 = this.$key;
                String str = jt7Var2.b;
                String str2 = jt7Var2.c;
                long j3 = this.$durationSeconds;
                if (jLongValue < 1000 * j3) {
                    z = false;
                }
                zy5Var.f("PlayStatistics", "[record] 读取成功 book=" + str + ", chapter=" + str2 + ", watchedMs=" + jLongValue + ", durationSeconds=" + j3 + ", exhausted=" + z);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            long j4 = this.$generation;
            e eVar2 = this.this$0;
            if (j4 == eVar2.O && eVar2.s(this.$cycle)) {
                this.this$0.n.add(this.$key);
            }
            zy5 zy5Var2 = zy5.a;
            jt7 jt7Var3 = this.$key;
            zy5Var2.f("PlayStatistics", ij6.q(dv9.o("[record] 读取失败 book=", jt7Var3.b, ", chapter=", jt7Var3.c, ", error="), e2.getClass().getSimpleName(), ", message=", e2.getMessage()));
        }
        return Unit.a;
    }
}
