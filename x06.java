package defpackage;

import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class x06 {
    public final PriorityQueue a = new PriorityQueue(11);
    public final PriorityQueue b;
    public double c;
    public int d;
    public long e;

    public x06() {
        jy8 jy8Var = jy8.a;
        jy8Var.getClass();
        this.b = new PriorityQueue(11, jy8Var);
    }

    public final void a(long j) {
        double d;
        if (j != 0) {
            PriorityQueue priorityQueue = this.a;
            int size = priorityQueue.size();
            PriorityQueue priorityQueue2 = this.b;
            if (size == priorityQueue2.size()) {
                priorityQueue2.offer(Long.valueOf(j));
                priorityQueue.offer(priorityQueue2.poll());
            } else {
                priorityQueue.offer(Long.valueOf(j));
                priorityQueue2.offer(priorityQueue.poll());
            }
        }
        int i2 = this.d;
        int i3 = i2 + 1;
        this.d = i3;
        if (i3 == 1) {
            d = j;
        } else {
            d = (j / ((long) i3)) + (this.c / ((double) (i3 / i2)));
        }
        this.c = d;
        long j2 = this.e;
        if (j <= j2) {
            j = j2;
        }
        this.e = j;
    }

    public final double b() {
        long jLongValue;
        Long lValueOf;
        PriorityQueue priorityQueue = this.a;
        int size = priorityQueue.size();
        PriorityQueue priorityQueue2 = this.b;
        if (size == 0 && priorityQueue2.size() == 0) {
            return 0.0d;
        }
        if (priorityQueue.size() > priorityQueue2.size()) {
            lValueOf = (Long) priorityQueue.peek();
        } else {
            Long l = (Long) priorityQueue.peek();
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                Object objPeek = priorityQueue2.peek();
                objPeek.getClass();
                jLongValue = ((Number) objPeek).longValue();
            }
            lValueOf = Long.valueOf(jLongValue / 2);
        }
        return lValueOf.longValue();
    }
}
