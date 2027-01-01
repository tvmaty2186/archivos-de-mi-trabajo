package defpackage;

import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class kb2 extends yb2 implements Comparable {
    public final int e;
    public final int f;

    public kb2(int i2, uga ugaVar, int i3, pb2 pb2Var, int i4) {
        int i5;
        super(i2, ugaVar, i3);
        this.e = tg0.j(i4, pb2Var.z) ? 1 : 0;
        b bVar = this.d;
        int i6 = bVar.u;
        int i7 = -1;
        if (i6 != -1 && (i5 = bVar.v) != -1) {
            i7 = i6 * i5;
        }
        this.f = i7;
    }

    @Override // defpackage.yb2
    public final int a() {
        return this.e;
    }

    @Override // defpackage.yb2
    public final /* bridge */ /* synthetic */ boolean b(yb2 yb2Var) {
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((kb2) obj).f);
    }
}
