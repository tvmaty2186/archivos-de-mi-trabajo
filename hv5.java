package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hv5 {
    public final int a;
    public Boolean b;
    public Boolean c;
    public volatile Boolean d;
    public long e;
    public final AtomicLong f = new AtomicLong();

    public hv5(int i2) {
        this.a = i2;
    }

    public final void a(vr0 vr0Var) {
        vr0Var.g.size();
        this.e = vr0Var.d();
        this.f.set(vr0Var.e());
        if (this.b == null) {
            this.b = Boolean.FALSE;
        }
        if (this.c == null) {
            this.c = Boolean.valueOf(this.f.get() > 0);
        }
        if (this.d == null) {
            this.d = Boolean.TRUE;
        }
    }
}
