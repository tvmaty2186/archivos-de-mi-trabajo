package com.crazymaple.im.core;

import defpackage.oc;
import defpackage.zo;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/crazymaple/im/core/ExecutorCmImAutoRefreshScheduler;", "Lcom/crazymaple/im/core/CmImAutoRefreshScheduler;", "Ljava/util/concurrent/ScheduledExecutorService;", "executor", "<init>", "(Ljava/util/concurrent/ScheduledExecutorService;)V", "", "delaySeconds", "", "context", "Lkotlin/Function0;", "", "task", "Lcom/crazymaple/im/core/CmImAutoRefreshTask;", "schedule", "(JLjava/lang/Object;Lkotlin/jvm/functions/Function0;)Lcom/crazymaple/im/core/CmImAutoRefreshTask;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class ExecutorCmImAutoRefreshScheduler implements CmImAutoRefreshScheduler {
    public final ScheduledExecutorService a;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ExecutorCmImAutoRefreshScheduler(ScheduledExecutorService scheduledExecutorService, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 1) != 0) {
            scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new zo(5));
            scheduledExecutorService.getClass();
        }
        this(scheduledExecutorService);
    }

    @Override // com.crazymaple.im.core.CmImAutoRefreshScheduler
    @NotNull
    public CmImAutoRefreshTask schedule(long delaySeconds, @NotNull Object context, @NotNull Function0<Unit> task) {
        context.getClass();
        task.getClass();
        final ScheduledFuture<?> scheduledFutureSchedule = this.a.schedule(new oc(12, task), delaySeconds, TimeUnit.SECONDS);
        return new CmImAutoRefreshTask() { // from class: com.crazymaple.im.core.ExecutorCmImAutoRefreshScheduler.schedule.1
            @Override // com.crazymaple.im.core.CmImAutoRefreshTask
            public void cancel() {
                scheduledFutureSchedule.cancel(false);
            }
        };
    }

    public ExecutorCmImAutoRefreshScheduler(@NotNull ScheduledExecutorService scheduledExecutorService) {
        scheduledExecutorService.getClass();
        this.a = scheduledExecutorService;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ExecutorCmImAutoRefreshScheduler() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
