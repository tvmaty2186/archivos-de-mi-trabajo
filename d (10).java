package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d implements b, Temporal, j$.time.temporal.l, Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    public static b t(k kVar, Temporal temporal) {
        b bVar = (b) temporal;
        if (kVar.equals(bVar.g())) {
            return bVar;
        }
        j$.time.i.e("Chronology mismatch, expected: ", kVar.getId(), bVar.g().getId());
        return null;
    }

    public final long D(b bVar) {
        if (g().B(j$.time.temporal.a.MONTH_OF_YEAR).d != 12) {
            throw new IllegalStateException("ChronoLocalDateImpl only supports Chronologies with 12 months per year");
        }
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        long j = j(aVar) * 32;
        j$.time.temporal.a aVar2 = j$.time.temporal.a.DAY_OF_MONTH;
        return (((bVar.j(aVar) * 32) + ((long) bVar.h(aVar2))) - (j + ((long) h(aVar2)))) / 32;
    }

    public abstract b I(long j);

    public abstract b K(long j);

    public abstract b S(long j);

    @Override // j$.time.chrono.b
    public b U(j$.time.temporal.n nVar) {
        return t(g(), nVar.t(this));
    }

    @Override // j$.time.temporal.Temporal
    public b a(long j, j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.r(j$.time.d.a("Unsupported field: ", oVar));
        }
        return t(g(), oVar.Z(this, j));
    }

    @Override // j$.time.temporal.Temporal
    public b b(long j, j$.time.temporal.q qVar) {
        boolean z = qVar instanceof ChronoUnit;
        if (!z) {
            if (!z) {
                return t(g(), qVar.t(this, j));
            }
            j$.time.i.d("Unsupported unit: ", qVar);
            return null;
        }
        switch (c.a[((ChronoUnit) qVar).ordinal()]) {
            case 1:
                return I(j);
            case 2:
                return I(Math.multiplyExact(j, 7L));
            case 3:
                return K(j);
            case 4:
                return S(j);
            case 5:
                return S(Math.multiplyExact(j, 10L));
            case 6:
                return S(Math.multiplyExact(j, 100L));
            case 7:
                return S(Math.multiplyExact(j, 1000L));
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return a(Math.addExact(j(aVar), j), (j$.time.temporal.o) aVar);
            default:
                j$.time.i.d("Unsupported unit: ", qVar);
                return null;
        }
    }

    @Override // j$.time.chrono.b, j$.time.temporal.Temporal
    public /* bridge */ /* synthetic */ Temporal c(long j, j$.time.temporal.q qVar) {
        return c(j, qVar);
    }

    @Override // j$.time.chrono.b
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && compareTo((b) obj) == 0;
    }

    @Override // j$.time.chrono.b
    public int hashCode() {
        long jM = M();
        return g().hashCode() ^ ((int) (jM ^ (jM >>> 32)));
    }

    @Override // j$.time.temporal.Temporal
    public b m(j$.time.temporal.l lVar) {
        return t(g(), lVar.f(this));
    }

    @Override // j$.time.chrono.b, j$.time.temporal.Temporal
    public final long o(Temporal temporal, j$.time.temporal.q qVar) {
        Objects.requireNonNull(temporal, "endExclusive");
        b bVarJ = g().J(temporal);
        if (!(qVar instanceof ChronoUnit)) {
            Objects.requireNonNull(qVar, "unit");
            return qVar.between(this, bVarJ);
        }
        switch (c.a[((ChronoUnit) qVar).ordinal()]) {
            case 1:
                return bVarJ.M() - M();
            case 2:
                return (bVarJ.M() - M()) / 7;
            case 3:
                return D(bVarJ);
            case 4:
                return D(bVarJ) / 12;
            case 5:
                return D(bVarJ) / 120;
            case 6:
                return D(bVarJ) / 1200;
            case 7:
                return D(bVarJ) / 12000;
            case 8:
                j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
                return bVarJ.j(aVar) - j(aVar);
            default:
                j$.time.i.d("Unsupported unit: ", qVar);
                return 0L;
        }
    }

    @Override // j$.time.chrono.b
    public final String toString() {
        long j = j(j$.time.temporal.a.YEAR_OF_ERA);
        long j2 = j(j$.time.temporal.a.MONTH_OF_YEAR);
        long j3 = j(j$.time.temporal.a.DAY_OF_MONTH);
        StringBuilder sb = new StringBuilder(30);
        sb.append(g().toString());
        sb.append(" ");
        sb.append(Q());
        sb.append(" ");
        sb.append(j);
        sb.append(j2 < 10 ? "-0" : "-");
        sb.append(j2);
        sb.append(j3 < 10 ? "-0" : "-");
        sb.append(j3);
        return sb.toString();
    }
}
