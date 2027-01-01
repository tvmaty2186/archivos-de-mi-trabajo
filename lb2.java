package defpackage;

import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class lb2 implements Comparable {
    public final boolean a;
    public final boolean b;

    public lb2(b bVar, int i2) {
        this.a = (bVar.e & 1) != 0;
        this.b = tg0.j(i2, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        lb2 lb2Var = (lb2) obj;
        return ri1.a.e(this.b, lb2Var.b).e(this.a, lb2Var.a).g();
    }
}
