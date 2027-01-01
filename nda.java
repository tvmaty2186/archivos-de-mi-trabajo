package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class nda extends pda {
    @Override // defpackage.pda
    public final pda timeout(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this;
    }

    @Override // defpackage.pda
    public final void throwIfReached() {
    }

    @Override // defpackage.pda
    public final pda deadlineNanoTime(long j) {
        return this;
    }
}
