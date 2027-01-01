package io.bidmachine;

import defpackage.rya;
import defpackage.uz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j implements ExpirationHandler.TaskScheduler {
    @Override // io.bidmachine.ExpirationHandler.TaskScheduler
    public final void cancelTask(uz0 uz0Var) {
        uz0Var.a.set(true);
        rya.b.removeCallbacks(uz0Var);
    }

    @Override // io.bidmachine.ExpirationHandler.TaskScheduler
    public final void scheduleTask(uz0 uz0Var, long j) {
        uz0Var.a.set(false);
        rya.b.postDelayed(uz0Var, j);
    }
}
