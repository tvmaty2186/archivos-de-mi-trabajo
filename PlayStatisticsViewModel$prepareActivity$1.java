package com.newleaf.app.android.victor.player.statistics;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.ft6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ss7;
import defpackage.u82;
import defpackage.v10;
import defpackage.ws1;
import defpackage.zy5;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$prepareActivity$1", f = "PlayStatisticsViewModel.kt", i = {}, l = {Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE}, s = {}, v = 2)
final class PlayStatisticsViewModel$prepareActivity$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ss7 $activity;
    final /* synthetic */ long $generation;
    final /* synthetic */ Function0<Unit> $onReady;
    final /* synthetic */ long $sequence;
    int label;
    final /* synthetic */ e this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayStatisticsViewModel$prepareActivity$1(e eVar, long j, long j2, ss7 ss7Var, Function0<Unit> function0, Continuation<? super PlayStatisticsViewModel$prepareActivity$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$sequence = j;
        this.$generation = j2;
        this.$activity = ss7Var;
        this.$onReady = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayStatisticsViewModel$prepareActivity$1(this.this$0, this.$sequence, this.$generation, this.$activity, this.$onReady, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayStatisticsViewModel$prepareActivity$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                PlayStatisticsViewModel$prepareActivity$1$latest$1 playStatisticsViewModel$prepareActivity$1$latest$1 = new PlayStatisticsViewModel$prepareActivity$1$latest$1(this.this$0, this.$activity, null);
                this.label = 1;
                obj = ki1.S(u82Var, playStatisticsViewModel$prepareActivity$1$latest$1, this);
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
            int iIntValue = ((Number) obj).intValue();
            e eVar = this.this$0;
            if (!eVar.P && this.$sequence == eVar.w && this.$generation == eVar.O) {
                eVar.u = null;
                eVar.v = false;
                Integer numCurrentTaskIndex = eVar.j.currentTaskIndex(this.$activity.a);
                if (numCurrentTaskIndex != null) {
                    iIntValue = numCurrentTaskIndex.intValue();
                }
                this.this$0.n(iIntValue, this.$activity.a);
                zy5 zy5Var = zy5.a;
                ss7 ss7Var = this.$activity;
                zy5Var.f("PlayStatistics", "[version] 版本确认 task=" + ss7Var.a + ", incoming=" + ss7Var.b + ", latest=" + iIntValue);
                if (iIntValue == this.$activity.b) {
                    this.$onReady.invoke();
                } else {
                    this.this$0.w();
                }
                e eVar2 = this.this$0;
                if (!eVar2.E) {
                    eVar2.r(true);
                }
                return Unit.a;
            }
            return Unit.a;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            long j = this.$sequence;
            e eVar3 = this.this$0;
            if (j != eVar3.w || this.$generation != eVar3.O || eVar3.P) {
                return Unit.a;
            }
            eVar3.u = null;
            ss7 ss7Var2 = this.$activity;
            eVar3.x = new ft6(eVar3, 6, ss7Var2, this.$onReady);
            zy5 zy5Var2 = zy5.a;
            String str = ss7Var2.a;
            int i3 = ss7Var2.b;
            String message = e2.getMessage();
            StringBuilder sbL = v10.l(i3, "[version] 版本确认失败 task=", str, ", index=", ", message=");
            sbL.append(message);
            zy5Var2.f("PlayStatistics", sbL.toString());
        }
    }
}
