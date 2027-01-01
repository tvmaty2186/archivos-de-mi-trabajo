package com.newleaf.app.android.victor.player.statistics;

import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.ct7;
import defpackage.dt7;
import defpackage.dv9;
import defpackage.et7;
import defpackage.ft7;
import defpackage.gd7;
import defpackage.gt7;
import defpackage.j2b;
import defpackage.m55;
import defpackage.r97;
import defpackage.u44;
import defpackage.ys7;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d {
    public final u44 a;
    public final Function0 b;
    public final Function0 c;
    public final Function1 d;
    public final Function1 e;

    public d() {
        PlayStatisticsTaskRepository$1 playStatisticsTaskRepository$1 = new PlayStatisticsTaskRepository$1(null);
        r97 r97Var = new r97(8);
        r97 r97Var2 = new r97(9);
        PlayStatisticsTaskRepository$4 playStatisticsTaskRepository$4 = new PlayStatisticsTaskRepository$4(null);
        gd7 gd7Var = new gd7(6);
        this.a = playStatisticsTaskRepository$1;
        this.b = r97Var;
        this.c = r97Var2;
        this.d = playStatisticsTaskRepository$4;
        this.e = gd7Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, ContinuationImpl continuationImpl) {
        PlayStatisticsTaskRepository$getTask$1 playStatisticsTaskRepository$getTask$1;
        if (continuationImpl instanceof PlayStatisticsTaskRepository$getTask$1) {
            playStatisticsTaskRepository$getTask$1 = (PlayStatisticsTaskRepository$getTask$1) continuationImpl;
            int i2 = playStatisticsTaskRepository$getTask$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                playStatisticsTaskRepository$getTask$1.label = i2 - Integer.MIN_VALUE;
            } else {
                playStatisticsTaskRepository$getTask$1 = new PlayStatisticsTaskRepository$getTask$1(this, continuationImpl);
            }
        } else {
            playStatisticsTaskRepository$getTask$1 = new PlayStatisticsTaskRepository$getTask$1(this, continuationImpl);
        }
        Object objInvoke = playStatisticsTaskRepository$getTask$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = playStatisticsTaskRepository$getTask$1.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(objInvoke);
                if (!Intrinsics.b(str, this.b.invoke())) {
                    throw new IllegalArgumentException("任务刷新账号已变化");
                }
                Function1 function1 = this.d;
                playStatisticsTaskRepository$getTask$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                playStatisticsTaskRepository$getTask$1.L$1 = this;
                playStatisticsTaskRepository$getTask$1.label = 1;
                objInvoke = function1.invoke(playStatisticsTaskRepository$getTask$1);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = (d) playStatisticsTaskRepository$getTask$1.L$1;
                kotlin.b.b(objInvoke);
            }
            return this.c((BaseResp) objInvoke);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new et7(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object b(ct7 ct7Var, ContinuationImpl continuationImpl) {
        PlayStatisticsTaskRepository$report$1 playStatisticsTaskRepository$report$1;
        ct7 ct7Var2 = ct7Var;
        dt7 dt7Var = dt7.b;
        if (continuationImpl instanceof PlayStatisticsTaskRepository$report$1) {
            playStatisticsTaskRepository$report$1 = (PlayStatisticsTaskRepository$report$1) continuationImpl;
            int i2 = playStatisticsTaskRepository$report$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                playStatisticsTaskRepository$report$1.label = i2 - Integer.MIN_VALUE;
            } else {
                playStatisticsTaskRepository$report$1 = new PlayStatisticsTaskRepository$report$1(this, continuationImpl);
            }
        } else {
            playStatisticsTaskRepository$report$1 = new PlayStatisticsTaskRepository$report$1(this, continuationImpl);
        }
        Object objInvoke = playStatisticsTaskRepository$report$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = playStatisticsTaskRepository$report$1.label;
        Function1 function1 = this.e;
        try {
            if (i3 == 0) {
                kotlin.b.b(objInvoke);
                String str = ct7Var2.a;
                List list = ct7Var2.d;
                String str2 = ct7Var2.b;
                if (!Intrinsics.b(str, this.b.invoke())) {
                    throw new IllegalArgumentException("统计上报账号已变化");
                }
                if (StringsKt.V(str2)) {
                    throw new IllegalArgumentException("统计上报缺少书籍 ID");
                }
                List<ys7> list2 = list;
                long j = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    for (ys7 ys7Var : list2) {
                        if (!ys7Var.a.equals(str2) || ys7Var.c <= 0) {
                            throw new IllegalArgumentException("统计上报必须为同书有效快照");
                        }
                    }
                }
                Iterator it = list.iterator();
                long j2 = 0;
                while (it.hasNext()) {
                    j2 += ((ys7) it.next()).c;
                    j = j;
                }
                long j3 = j;
                if (j3 > j2 || j2 >= 2147483647001L) {
                    throw new IllegalArgumentException("统计上报时长超出范围");
                }
                if (j2 % 1000 != j3) {
                    throw new IllegalArgumentException("统计上报合计必须为整秒");
                }
                if (j2 / 1000 <= j3) {
                    throw new IllegalArgumentException("上报 play_seconds 必须大于 0");
                }
                if (((Boolean) function1.invoke(ct7Var2.f)).booleanValue()) {
                    if (j2 > j3 && ((Number) this.c.invoke()).longValue() >= ct7Var2.e) {
                        return dt7.a;
                    }
                    u44 u44Var = this.a;
                    Integer numBoxInt = Boxing.boxInt((int) (j2 / 1000));
                    playStatisticsTaskRepository$report$1.L$0 = ct7Var2;
                    playStatisticsTaskRepository$report$1.J$0 = j2;
                    playStatisticsTaskRepository$report$1.label = 1;
                    objInvoke = u44Var.invoke(str2, numBoxInt, playStatisticsTaskRepository$report$1);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return dt7Var;
            }
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ct7Var2 = (ct7) playStatisticsTaskRepository$report$1.L$0;
            kotlin.b.b(objInvoke);
            BaseResp baseResp = (BaseResp) objInvoke;
            if (((Boolean) function1.invoke(ct7Var2.f)).booleanValue()) {
                return c(baseResp);
            }
            return dt7Var;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            return new et7(e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final gt7 c(BaseResp baseResp) {
        long jLongValue = ((Number) this.c.invoke()).longValue();
        DoubleRewardReportResp doubleRewardReportResp = (DoubleRewardReportResp) baseResp.data;
        return (!baseResp.isResponceOk() || doubleRewardReportResp == null) ? new et7(new IllegalStateException(dv9.h("观影奖励请求失败，code=", baseResp.code))) : new ft7(new StatisticsBean(doubleRewardReportResp.getCountDown(), doubleRewardReportResp.getPlaySeconds(), doubleRewardReportResp.getTotalSeconds(), doubleRewardReportResp.getFinished(), doubleRewardReportResp.getJumpUrl(), false, doubleRewardReportResp.getTaskId(), doubleRewardReportResp.getTaskIndex()), jLongValue);
    }
}
