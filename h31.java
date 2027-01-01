package defpackage;

import java.util.ArrayDeque;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h31 extends m42 implements l1a {
    public l1a d;
    public long e;
    public final /* synthetic */ int f;
    public Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h31(o1a o1aVar, int i2) {
        super(2);
        this.f = i2;
        this.g = o1aVar;
    }

    @Override // defpackage.m42
    public final void g() {
        switch (this.f) {
            case 0:
                j31 j31Var = (j31) ((zc) this.g).b;
                this.b = 0;
                this.d = null;
                j31Var.b.add(this);
                return;
            case 1:
                ArrayDeque arrayDeque = (ArrayDeque) ((fr0) this.g).e;
                jna.h(arrayDeque.size() < 2);
                jna.d(!arrayDeque.contains(this));
                this.b = 0;
                this.d = null;
                arrayDeque.addFirst(this);
                return;
            default:
                vl9 vl9Var = (vl9) this.g;
                synchronized (vl9Var.b) {
                    this.b = 0;
                    this.d = null;
                    m42[] m42VarArr = vl9Var.f;
                    int i2 = vl9Var.f4390h;
                    vl9Var.f4390h = i2 + 1;
                    m42VarArr[i2] = this;
                    if (!vl9Var.c.isEmpty() && vl9Var.f4390h > 0) {
                        vl9Var.b.notify();
                    }
                    break;
                }
                return;
        }
    }

    @Override // defpackage.l1a
    public final List getCues(long j) {
        l1a l1aVar = this.d;
        l1aVar.getClass();
        return l1aVar.getCues(j - this.e);
    }

    @Override // defpackage.l1a
    public final long getEventTime(int i2) {
        l1a l1aVar = this.d;
        l1aVar.getClass();
        return l1aVar.getEventTime(i2) + this.e;
    }

    @Override // defpackage.l1a
    public final int getEventTimeCount() {
        l1a l1aVar = this.d;
        l1aVar.getClass();
        return l1aVar.getEventTimeCount();
    }

    @Override // defpackage.l1a
    public final int getNextEventTimeIndex(long j) {
        l1a l1aVar = this.d;
        l1aVar.getClass();
        return l1aVar.getNextEventTimeIndex(j - this.e);
    }

    public final void h(long j, l1a l1aVar, long j2) {
        this.c = j;
        this.d = l1aVar;
        if (j2 != Long.MAX_VALUE) {
            j = j2;
        }
        this.e = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h31() {
        super(2);
        this.f = 0;
    }
}
