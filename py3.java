package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class py3 extends pda {
    public pda a;

    public py3(pda pdaVar) {
        pdaVar.getClass();
        this.a = pdaVar;
    }

    @Override // defpackage.pda
    public final pda clearDeadline() {
        return this.a.clearDeadline();
    }

    @Override // defpackage.pda
    public final pda clearTimeout() {
        return this.a.clearTimeout();
    }

    @Override // defpackage.pda
    public final long deadlineNanoTime() {
        return this.a.deadlineNanoTime();
    }

    @Override // defpackage.pda
    public final boolean hasDeadline() {
        return this.a.hasDeadline();
    }

    @Override // defpackage.pda
    public final void throwIfReached() throws IOException {
        this.a.throwIfReached();
    }

    @Override // defpackage.pda
    public final pda timeout(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        return this.a.timeout(j, timeUnit);
    }

    @Override // defpackage.pda
    public final long timeoutNanos() {
        return this.a.timeoutNanos();
    }

    @Override // defpackage.pda
    public final pda deadlineNanoTime(long j) {
        return this.a.deadlineNanoTime(j);
    }
}
