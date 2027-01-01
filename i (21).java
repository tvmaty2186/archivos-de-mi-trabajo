package io.bidmachine;

import defpackage.uz0;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i implements ExpirationHandler.TaskScheduler {
    @Override // io.bidmachine.ExpirationHandler.TaskScheduler
    public final void cancelTask(uz0 uz0Var) {
        BidTokenTaskManager.cancel(uz0Var);
    }

    @Override // io.bidmachine.ExpirationHandler.TaskScheduler
    public final void scheduleTask(uz0 uz0Var, long j) {
        BidTokenTaskManager.schedule(uz0Var, j, TimeUnit.MILLISECONDS);
    }
}
