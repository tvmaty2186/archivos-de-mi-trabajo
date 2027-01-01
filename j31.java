package defpackage;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class j31 implements o1a {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final PriorityQueue c;
    public f31 d;
    public long e;
    public long f;

    public j31() {
        for (int i2 = 0; i2 < 10; i2++) {
            this.a.add(new f31(1));
        }
        this.b = new ArrayDeque();
        for (int i3 = 0; i3 < 2; i3++) {
            ArrayDeque arrayDeque = this.b;
            zc zcVar = new zc(this, 21);
            h31 h31Var = new h31();
            h31Var.g = zcVar;
            arrayDeque.add(h31Var);
        }
        this.c = new PriorityQueue();
    }

    @Override // defpackage.f42
    public final void a(t1a t1aVar) {
        jna.d(t1aVar == this.d);
        f31 f31Var = (f31) t1aVar;
        if (f31Var.e(Integer.MIN_VALUE)) {
            f31Var.g();
            this.a.add(f31Var);
        } else {
            long j = this.f;
            this.f = 1 + j;
            f31Var.j = j;
            this.c.add(f31Var);
        }
        this.d = null;
    }

    public abstract l31 b();

    public abstract void c(f31 f31Var);

    @Override // defpackage.f42
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public h31 dequeueOutputBuffer() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            PriorityQueue priorityQueue = this.c;
            if (priorityQueue.isEmpty()) {
                return null;
            }
            f31 f31Var = (f31) priorityQueue.peek();
            int i2 = iya.a;
            if (f31Var.f > this.e) {
                return null;
            }
            f31 f31Var2 = (f31) priorityQueue.poll();
            boolean zE = f31Var2.e(4);
            ArrayDeque arrayDeque2 = this.a;
            if (zE) {
                h31 h31Var = (h31) arrayDeque.pollFirst();
                h31Var.a(4);
                f31Var2.g();
                arrayDeque2.add(f31Var2);
                return h31Var;
            }
            c(f31Var2);
            if (e()) {
                l31 l31VarB = b();
                h31 h31Var2 = (h31) arrayDeque.pollFirst();
                h31Var2.h(f31Var2.f, l31VarB, Long.MAX_VALUE);
                f31Var2.g();
                arrayDeque2.add(f31Var2);
                return h31Var2;
            }
            f31Var2.g();
            arrayDeque2.add(f31Var2);
        }
    }

    @Override // defpackage.f42
    public final Object dequeueInputBuffer() {
        jna.h(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        f31 f31Var = (f31) arrayDeque.pollFirst();
        this.d = f31Var;
        return f31Var;
    }

    public abstract boolean e();

    @Override // defpackage.f42
    public void flush() {
        ArrayDeque arrayDeque;
        this.f = 0L;
        this.e = 0L;
        while (true) {
            PriorityQueue priorityQueue = this.c;
            boolean zIsEmpty = priorityQueue.isEmpty();
            arrayDeque = this.a;
            if (zIsEmpty) {
                break;
            }
            f31 f31Var = (f31) priorityQueue.poll();
            int i2 = iya.a;
            f31Var.g();
            arrayDeque.add(f31Var);
        }
        f31 f31Var2 = this.d;
        if (f31Var2 != null) {
            f31Var2.g();
            arrayDeque.add(f31Var2);
            this.d = null;
        }
    }

    @Override // defpackage.o1a
    public final void setPositionUs(long j) {
        this.e = j;
    }

    @Override // defpackage.f42
    public void release() {
    }
}
