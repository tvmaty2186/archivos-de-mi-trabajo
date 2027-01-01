package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class i31 implements n1a {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final ArrayDeque c;
    public e31 d;
    public long e;
    public long f;
    public long g;

    public i31() {
        for (int i2 = 0; i2 < 10; i2++) {
            this.a.add(new e31(1));
        }
        this.b = new ArrayDeque();
        for (int i3 = 0; i3 < 2; i3++) {
            ArrayDeque arrayDeque = this.b;
            zc zcVar = new zc(this, 20);
            g31 g31Var = new g31();
            g31Var.f2824h = zcVar;
            arrayDeque.add(g31Var);
        }
        this.c = new ArrayDeque();
        this.g = C.TIME_UNSET;
    }

    @Override // defpackage.g42
    public final void a(long j) {
        this.g = j;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    @Override // defpackage.g42
    public final void b(s1a s1aVar) {
        bxb.h(s1aVar == this.d);
        e31 e31Var = (e31) s1aVar;
        if (e31Var.e(4)) {
            long j = this.f;
            this.f = 1 + j;
            e31Var.k = j;
            this.c.add(e31Var);
        } else {
            long j2 = e31Var.g;
            if (j2 != Long.MIN_VALUE) {
                long j3 = this.g;
                if (j3 == C.TIME_UNSET || j2 >= j3) {
                    long j4 = this.f;
                    this.f = 1 + j4;
                    e31Var.k = j4;
                    this.c.add(e31Var);
                } else {
                    e31Var.g();
                    this.a.add(e31Var);
                }
            } else {
                long j5 = this.f;
                this.f = 1 + j5;
                e31Var.k = j5;
                this.c.add(e31Var);
            }
        }
        this.d = null;
    }

    public abstract k31 c();

    public abstract void d(e31 e31Var);

    @Override // defpackage.g42
    public final Object dequeueInputBuffer() {
        bxb.m(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        e31 e31Var = (e31) arrayDeque.pollFirst();
        this.d = e31Var;
        return e31Var;
    }

    @Override // defpackage.g42
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public g31 dequeueOutputBuffer() {
        ArrayDeque arrayDeque = this.b;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            if (arrayDeque2.isEmpty()) {
                return null;
            }
            e31 e31Var = (e31) arrayDeque2.peek();
            int i2 = jya.a;
            if (e31Var.g > this.e) {
                return null;
            }
            e31 e31Var2 = (e31) arrayDeque2.poll();
            boolean zE = e31Var2.e(4);
            ArrayDeque arrayDeque3 = this.a;
            if (zE) {
                g31 g31Var = (g31) arrayDeque.pollFirst();
                g31Var.a(4);
                e31Var2.g();
                arrayDeque3.add(e31Var2);
                return g31Var;
            }
            d(e31Var2);
            if (f()) {
                k31 k31VarC = c();
                g31 g31Var2 = (g31) arrayDeque.pollFirst();
                long j = e31Var2.g;
                g31Var2.c = j;
                g31Var2.e = k31VarC;
                g31Var2.f = j;
                e31Var2.g();
                arrayDeque3.add(e31Var2);
                return g31Var2;
            }
            e31Var2.g();
            arrayDeque3.add(e31Var2);
        }
    }

    public abstract boolean f();

    @Override // defpackage.g42
    public void flush() {
        ArrayDeque arrayDeque;
        this.f = 0L;
        this.e = 0L;
        while (true) {
            ArrayDeque arrayDeque2 = this.c;
            boolean zIsEmpty = arrayDeque2.isEmpty();
            arrayDeque = this.a;
            if (zIsEmpty) {
                break;
            }
            e31 e31Var = (e31) arrayDeque2.poll();
            int i2 = jya.a;
            e31Var.g();
            arrayDeque.add(e31Var);
        }
        e31 e31Var2 = this.d;
        if (e31Var2 != null) {
            e31Var2.g();
            arrayDeque.add(e31Var2);
            this.d = null;
        }
    }

    @Override // defpackage.n1a
    public final void setPositionUs(long j) {
        this.e = j;
    }

    @Override // defpackage.g42
    public void release() {
    }
}
