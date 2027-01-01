package j$.time.format;

import j$.time.LocalDate;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class o extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final LocalDate f3340h = LocalDate.i0(2000, 1, 1);
    public final j$.time.chrono.b g;

    public o(j$.time.temporal.o oVar, int i2, int i3, j$.time.chrono.b bVar, int i4) {
        super(oVar, i2, i3, f0.NOT_NEGATIVE, i4);
        this.g = bVar;
    }

    @Override // j$.time.format.i
    public final long a(y yVar, long j) {
        long jAbs = Math.abs(j);
        j$.time.chrono.b bVar = this.g;
        long jH = bVar != null ? j$.time.chrono.k.s(yVar.a).J(bVar).h(this.a) : 0;
        long[] jArr = i.f;
        if (j >= jH) {
            long j2 = jArr[this.b];
            if (j < jH + j2) {
                return jAbs % j2;
            }
        }
        return jAbs % jArr[this.c];
    }

    @Override // j$.time.format.i
    public final boolean b(v vVar) {
        if (vVar.c) {
            return super.b(vVar);
        }
        return false;
    }

    @Override // j$.time.format.i
    public final int c(final v vVar, long j, final int i2, final int i3) {
        final o oVar;
        v vVar2;
        final long j2;
        int iH;
        long j3;
        j$.time.chrono.b bVar = this.g;
        if (bVar != null) {
            j$.time.chrono.k kVar = vVar.c().c;
            if (kVar == null && (kVar = vVar.a.e) == null) {
                kVar = j$.time.chrono.r.c;
            }
            iH = kVar.J(bVar).h(this.a);
            oVar = this;
            j2 = j;
            Consumer consumer = new Consumer() { // from class: j$.time.format.n
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.c(vVar, j2, i2, i3);
                }
            };
            vVar2 = vVar;
            if (vVar2.e == null) {
                vVar2.e = new ArrayList();
            }
            vVar2.e.add(consumer);
        } else {
            oVar = this;
            vVar2 = vVar;
            j2 = j;
            iH = 0;
        }
        int i4 = i3 - i2;
        int i5 = oVar.b;
        if (i4 != i5 || j2 < 0) {
            j3 = j2;
        } else {
            long j4 = i.f[i5];
            long j5 = iH;
            long j6 = j5 - (j5 % j4);
            long j7 = iH > 0 ? j6 + j2 : j6 - j2;
            j3 = j7 < j5 ? j4 + j7 : j7;
        }
        return vVar2.f(oVar.a, j3, i2, i3);
    }

    @Override // j$.time.format.i
    public final i d() {
        if (this.e == -1) {
            return this;
        }
        return new o(this.a, this.b, this.c, this.g, -1);
    }

    @Override // j$.time.format.i
    public final i e(int i2) {
        return new o(this.a, this.b, this.c, this.g, this.e + i2);
    }

    @Override // j$.time.format.i
    public final String toString() {
        j$.time.chrono.b bVar = this.g;
        return "ReducedValue(" + this.a + "," + this.b + "," + this.c + "," + (bVar != null ? bVar : 0) + ")";
    }
}
