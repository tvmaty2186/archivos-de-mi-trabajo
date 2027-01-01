package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class nj4 extends ze0 {
    public final List d;
    public final long e;

    public nj4(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override // defpackage.lb6
    public final long a() {
        b();
        yj4 yj4Var = (yj4) this.d.get((int) this.c);
        return this.e + yj4Var.e + yj4Var.c;
    }

    @Override // defpackage.lb6
    public final long e() {
        b();
        return this.e + ((yj4) this.d.get((int) this.c)).e;
    }
}
