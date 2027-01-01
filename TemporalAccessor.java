package j$.time.temporal;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public interface TemporalAccessor {
    default Object d(j$.time.f fVar) {
        if (fVar == p.a || fVar == p.b || fVar == p.c) {
            return null;
        }
        return fVar.l(this);
    }

    default int h(o oVar) {
        s sVarL = l(oVar);
        if (!sVarL.d()) {
            throw new r("Invalid field " + oVar + " for get() method, use getLong() instead");
        }
        long j = j(oVar);
        if (sVarL.e(j)) {
            return (int) j;
        }
        throw new j$.time.c("Invalid value for " + oVar + " (valid values " + sVarL + "): " + j);
    }

    boolean i(o oVar);

    long j(o oVar);

    default s l(o oVar) {
        if (!(oVar instanceof a)) {
            Objects.requireNonNull(oVar, "field");
            return oVar.D(this);
        }
        if (i(oVar)) {
            return ((a) oVar).b;
        }
        throw new r(j$.time.d.a("Unsupported field: ", oVar));
    }
}
