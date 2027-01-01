package j$.time.chrono;

import j$.time.Instant;
import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public interface k extends Comparable {
    static k of(String str) {
        ConcurrentHashMap concurrentHashMap = a.a;
        Objects.requireNonNull(str, "id");
        while (true) {
            ConcurrentHashMap concurrentHashMap2 = a.a;
            k kVar = (k) concurrentHashMap2.get(str);
            if (kVar == null) {
                kVar = (k) a.b.get(str);
            }
            if (kVar != null) {
                return kVar;
            }
            if (concurrentHashMap2.get("ISO") == null) {
                n nVar = n.l;
                nVar.getClass();
                a.D(nVar, "Hijrah-umalqura");
                u uVar = u.c;
                uVar.getClass();
                a.D(uVar, "Japanese");
                z zVar = z.c;
                zVar.getClass();
                a.D(zVar, "Minguo");
                f0 f0Var = f0.c;
                f0Var.getClass();
                a.D(f0Var, "ThaiBuddhist");
                try {
                    for (a aVar : Arrays.asList(new a[0])) {
                        if (!aVar.getId().equals("ISO")) {
                            a.D(aVar, aVar.getId());
                        }
                    }
                    r rVar = r.c;
                    rVar.getClass();
                    a.D(rVar, "ISO");
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(th.getMessage(), th);
                }
            } else {
                Iterator it = ServiceLoader.load(k.class).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        j$.time.i.a("Unknown chronology: ".concat(str));
                        return null;
                    }
                    k kVar2 = (k) it.next();
                    if (str.equals(kVar2.getId()) || str.equals(kVar2.v())) {
                        return kVar2;
                    }
                }
            }
        }
    }

    static k s(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        k kVar = (k) temporalAccessor.d(j$.time.temporal.p.b);
        r rVar = r.c;
        if (kVar != null) {
            return kVar;
        }
        Objects.requireNonNull(rVar, "defaultObj");
        return rVar;
    }

    j$.time.temporal.s B(j$.time.temporal.a aVar);

    List C();

    l E(int i2);

    int F(l lVar, int i2);

    b J(TemporalAccessor temporalAccessor);

    b O();

    default ChronoLocalDateTime P(TemporalAccessor temporalAccessor) {
        try {
            return J(temporalAccessor).N(j$.time.l.I(temporalAccessor));
        } catch (j$.time.c e) {
            throw new j$.time.c("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + temporalAccessor.getClass(), e);
        }
    }

    b T(int i2, int i3, int i4);

    b V(Map map, j$.time.format.e0 e0Var);

    ChronoZonedDateTime W(Instant instant, ZoneId zoneId);

    boolean a0(long j);

    boolean equals(Object obj);

    String getId();

    int hashCode();

    b r(long j);

    String toString();

    String v();

    default ChronoZonedDateTime w(TemporalAccessor temporalAccessor) {
        try {
            ZoneId zoneIdT = ZoneId.t(temporalAccessor);
            try {
                return W(Instant.from(temporalAccessor), zoneIdT);
            } catch (j$.time.c unused) {
                return j.D(zoneIdT, null, f.t(this, P(temporalAccessor)));
            }
        } catch (j$.time.c e) {
            throw new j$.time.c("Unable to obtain ChronoZonedDateTime from TemporalAccessor: " + temporalAccessor.getClass(), e);
        }
    }

    b x(int i2, int i3);
}
