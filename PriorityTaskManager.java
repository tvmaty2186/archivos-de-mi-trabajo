package com.mbridge.msdk.playercommon.exoplayer2.util;

import defpackage.ij6;
import java.io.IOException;
import java.util.Collections;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class PriorityTaskManager {
    private final Object lock = new Object();
    private final PriorityQueue<Integer> queue = new PriorityQueue<>(10, Collections.reverseOrder());
    private int highestPriority = Integer.MIN_VALUE;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class PriorityTooLowException extends IOException {
        public PriorityTooLowException(int i2, int i3) {
            super(ij6.j(i2, i3, "Priority too low [priority=", ", highest=", "]"));
        }
    }

    public void add(int i2) {
        synchronized (this.lock) {
            this.queue.add(Integer.valueOf(i2));
            this.highestPriority = Math.max(this.highestPriority, i2);
        }
    }

    public void proceed(int i2) throws InterruptedException {
        synchronized (this.lock) {
            while (this.highestPriority != i2) {
                try {
                    this.lock.wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean proceedNonBlocking(int i2) {
        boolean z;
        synchronized (this.lock) {
            z = this.highestPriority == i2;
        }
        return z;
    }

    public void proceedOrThrow(int i2) throws PriorityTooLowException {
        synchronized (this.lock) {
            try {
                int i3 = this.highestPriority;
                if (i3 != i2) {
                    throw new PriorityTooLowException(i2, i3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void remove(int i2) {
        synchronized (this.lock) {
            this.queue.remove(Integer.valueOf(i2));
            this.highestPriority = this.queue.isEmpty() ? Integer.MIN_VALUE : this.queue.peek().intValue();
            this.lock.notifyAll();
        }
    }
}
