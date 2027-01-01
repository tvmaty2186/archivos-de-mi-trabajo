package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class w00 {
    public static a10 a() throws InterruptedException {
        a10 a10Var = a10.head;
        a10Var.getClass();
        a10 a10Var2 = a10Var.next;
        if (a10Var2 == null) {
            long jNanoTime = System.nanoTime();
            a10.condition.await(a10.IDLE_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS);
            a10 a10Var3 = a10.head;
            a10Var3.getClass();
            if (a10Var3.next != null || System.nanoTime() - jNanoTime < a10.IDLE_TIMEOUT_NANOS) {
                return null;
            }
            return a10.head;
        }
        long jAccess$remainingNanos = a10.access$remainingNanos(a10Var2, System.nanoTime());
        if (jAccess$remainingNanos > 0) {
            a10.condition.await(jAccess$remainingNanos, TimeUnit.NANOSECONDS);
            return null;
        }
        a10 a10Var4 = a10.head;
        a10Var4.getClass();
        a10Var4.next = a10Var2.next;
        a10Var2.next = null;
        return a10Var2;
    }
}
