package j$.time.chrono;

import j$.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements k {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    static {
        new Locale("ja", "JP", "JP");
    }

    public static k D(k kVar, String str) {
        String strV;
        k kVar2 = (k) a.putIfAbsent(str, kVar);
        if (kVar2 == null && (strV = kVar.v()) != null) {
            b.putIfAbsent(strV, kVar);
        }
        return kVar2;
    }

    public static b I(b bVar, long j, long j2, long j3) {
        long j4;
        b bVarB = bVar.b(j, (j$.time.temporal.q) ChronoUnit.MONTHS);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        b bVarB2 = bVarB.b(j2, (j$.time.temporal.q) chronoUnit);
        if (j3 <= 7) {
            if (j3 < 1) {
                bVarB2 = bVarB2.b(Math.subtractExact(j3, 7L) / 7, (j$.time.temporal.q) chronoUnit);
                j4 = (j3 + 6) % 7;
            }
            return bVarB2.m(new j$.time.temporal.m(j$.time.e.t((int) j3).getValue(), 0));
        }
        long j5 = j3 - 1;
        bVarB2 = bVarB2.b(j5 / 7, (j$.time.temporal.q) chronoUnit);
        j4 = j5 % 7;
        j3 = j4 + 1;
        return bVarB2.m(new j$.time.temporal.m(j$.time.e.t((int) j3).getValue(), 0));
    }

    public static void t(Map map, j$.time.temporal.a aVar, long j) {
        Long l = (Long) map.get(aVar);
        if (l == null || l.longValue() == j) {
            map.put(aVar, Long.valueOf(j));
            return;
        }
        throw new j$.time.c("Conflict found: " + aVar + " " + l + " differs from " + aVar + " " + j);
    }

    public void K(Map map, j$.time.format.e0 e0Var) {
        j$.time.temporal.a aVar = j$.time.temporal.a.PROLEPTIC_MONTH;
        Long l = (Long) map.remove(aVar);
        if (l != null) {
            if (e0Var != j$.time.format.e0.LENIENT) {
                aVar.c0(l.longValue());
            }
            b bVarA = O().a(1L, (j$.time.temporal.o) j$.time.temporal.a.DAY_OF_MONTH).a(l.longValue(), (j$.time.temporal.o) aVar);
            j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
            t(map, aVar2, bVarA.h(aVar2));
            j$.time.temporal.a aVar3 = j$.time.temporal.a.YEAR;
            t(map, aVar3, bVarA.h(aVar3));
        }
    }

    public b S(Map map, j$.time.format.e0 e0Var) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        int iA = B(aVar).a(((Long) map.remove(aVar)).longValue(), aVar);
        if (e0Var == j$.time.format.e0.LENIENT) {
            long jSubtractExact = Math.subtractExact(((Long) map.remove(j$.time.temporal.a.MONTH_OF_YEAR)).longValue(), 1L);
            return T(iA, 1, 1).b(jSubtractExact, (j$.time.temporal.q) ChronoUnit.MONTHS).b(Math.subtractExact(((Long) map.remove(j$.time.temporal.a.DAY_OF_MONTH)).longValue(), 1L), (j$.time.temporal.q) ChronoUnit.DAYS);
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        int iA2 = B(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        int iA3 = B(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
        if (e0Var != j$.time.format.e0.SMART) {
            return T(iA, iA2, iA3);
        }
        try {
            return T(iA, iA2, iA3);
        } catch (j$.time.c unused) {
            return T(iA, iA2, 1).m(new j$.time.f(5));
        }
    }

    @Override // j$.time.chrono.k
    public b V(Map map, j$.time.format.e0 e0Var) {
        j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
        if (map.containsKey(aVar)) {
            return r(((Long) map.remove(aVar)).longValue());
        }
        K(map, e0Var);
        b bVarZ = Z(map, e0Var);
        if (bVarZ != null) {
            return bVarZ;
        }
        j$.time.temporal.a aVar2 = j$.time.temporal.a.YEAR;
        if (map.containsKey(aVar2)) {
            j$.time.temporal.a aVar3 = j$.time.temporal.a.MONTH_OF_YEAR;
            if (map.containsKey(aVar3)) {
                if (map.containsKey(j$.time.temporal.a.DAY_OF_MONTH)) {
                    return S(map, e0Var);
                }
                j$.time.temporal.a aVar4 = j$.time.temporal.a.ALIGNED_WEEK_OF_MONTH;
                if (map.containsKey(aVar4)) {
                    j$.time.temporal.a aVar5 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                    if (map.containsKey(aVar5)) {
                        int iA = B(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                        if (e0Var == j$.time.format.e0.LENIENT) {
                            long jSubtractExact = Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L);
                            return T(iA, 1, 1).b(jSubtractExact, (j$.time.temporal.q) ChronoUnit.MONTHS).b(Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), (j$.time.temporal.q) ChronoUnit.WEEKS).b(Math.subtractExact(((Long) map.remove(aVar5)).longValue(), 1L), (j$.time.temporal.q) ChronoUnit.DAYS);
                        }
                        int iA2 = B(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                        b bVarB = T(iA, iA2, 1).b((B(aVar5).a(((Long) map.remove(aVar5)).longValue(), aVar5) - 1) + ((B(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4) - 1) * 7), (j$.time.temporal.q) ChronoUnit.DAYS);
                        if (e0Var != j$.time.format.e0.STRICT || bVarB.h(aVar3) == iA2) {
                            return bVarB;
                        }
                        j$.time.i.a("Strict mode rejected resolved date as it is in a different month");
                        return null;
                    }
                    j$.time.temporal.a aVar6 = j$.time.temporal.a.DAY_OF_WEEK;
                    if (map.containsKey(aVar6)) {
                        int iA3 = B(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                        if (e0Var == j$.time.format.e0.LENIENT) {
                            return I(T(iA3, 1, 1), Math.subtractExact(((Long) map.remove(aVar3)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar4)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar6)).longValue(), 1L));
                        }
                        int iA4 = B(aVar3).a(((Long) map.remove(aVar3)).longValue(), aVar3);
                        b bVarM = T(iA3, iA4, 1).b((B(aVar4).a(((Long) map.remove(aVar4)).longValue(), aVar4) - 1) * 7, (j$.time.temporal.q) ChronoUnit.DAYS).m(new j$.time.temporal.m(j$.time.e.t(B(aVar6).a(((Long) map.remove(aVar6)).longValue(), aVar6)).getValue(), 0));
                        if (e0Var != j$.time.format.e0.STRICT || bVarM.h(aVar3) == iA4) {
                            return bVarM;
                        }
                        j$.time.i.a("Strict mode rejected resolved date as it is in a different month");
                        return null;
                    }
                }
            }
            j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_YEAR;
            if (map.containsKey(aVar7)) {
                int iA5 = B(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                if (e0Var != j$.time.format.e0.LENIENT) {
                    return x(iA5, B(aVar7).a(((Long) map.remove(aVar7)).longValue(), aVar7));
                }
                return x(iA5, 1).b(Math.subtractExact(((Long) map.remove(aVar7)).longValue(), 1L), (j$.time.temporal.q) ChronoUnit.DAYS);
            }
            j$.time.temporal.a aVar8 = j$.time.temporal.a.ALIGNED_WEEK_OF_YEAR;
            if (map.containsKey(aVar8)) {
                j$.time.temporal.a aVar9 = j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
                if (map.containsKey(aVar9)) {
                    int iA6 = B(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (e0Var == j$.time.format.e0.LENIENT) {
                        return x(iA6, 1).b(Math.subtractExact(((Long) map.remove(aVar8)).longValue(), 1L), (j$.time.temporal.q) ChronoUnit.WEEKS).b(Math.subtractExact(((Long) map.remove(aVar9)).longValue(), 1L), (j$.time.temporal.q) ChronoUnit.DAYS);
                    }
                    b bVarB2 = x(iA6, 1).b((B(aVar9).a(((Long) map.remove(aVar9)).longValue(), aVar9) - 1) + ((B(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8) - 1) * 7), (j$.time.temporal.q) ChronoUnit.DAYS);
                    if (e0Var != j$.time.format.e0.STRICT || bVarB2.h(aVar2) == iA6) {
                        return bVarB2;
                    }
                    j$.time.i.a("Strict mode rejected resolved date as it is in a different year");
                    return null;
                }
                j$.time.temporal.a aVar10 = j$.time.temporal.a.DAY_OF_WEEK;
                if (map.containsKey(aVar10)) {
                    int iA7 = B(aVar2).a(((Long) map.remove(aVar2)).longValue(), aVar2);
                    if (e0Var == j$.time.format.e0.LENIENT) {
                        return I(x(iA7, 1), 0L, Math.subtractExact(((Long) map.remove(aVar8)).longValue(), 1L), Math.subtractExact(((Long) map.remove(aVar10)).longValue(), 1L));
                    }
                    b bVarM2 = x(iA7, 1).b((B(aVar8).a(((Long) map.remove(aVar8)).longValue(), aVar8) - 1) * 7, (j$.time.temporal.q) ChronoUnit.DAYS).m(new j$.time.temporal.m(j$.time.e.t(B(aVar10).a(((Long) map.remove(aVar10)).longValue(), aVar10)).getValue(), 0));
                    if (e0Var != j$.time.format.e0.STRICT || bVarM2.h(aVar2) == iA7) {
                        return bVarM2;
                    }
                    j$.time.i.a("Strict mode rejected resolved date as it is in a different year");
                    return null;
                }
            }
        }
        return null;
    }

    public b Z(Map map, j$.time.format.e0 e0Var) {
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR_OF_ERA;
        Long l = (Long) map.remove(aVar);
        if (l == null) {
            j$.time.temporal.a aVar2 = j$.time.temporal.a.ERA;
            if (!map.containsKey(aVar2)) {
                return null;
            }
            B(aVar2).b(((Long) map.get(aVar2)).longValue(), aVar2);
            return null;
        }
        j$.time.temporal.a aVar3 = j$.time.temporal.a.ERA;
        Long l2 = (Long) map.remove(aVar3);
        int iA = e0Var != j$.time.format.e0.LENIENT ? B(aVar).a(l.longValue(), aVar) : Math.toIntExact(l.longValue());
        if (l2 != null) {
            t(map, j$.time.temporal.a.YEAR, F(E(B(aVar3).a(l2.longValue(), aVar3)), iA));
            return null;
        }
        j$.time.temporal.a aVar4 = j$.time.temporal.a.YEAR;
        if (map.containsKey(aVar4)) {
            t(map, aVar4, F(x(B(aVar4).a(((Long) map.get(aVar4)).longValue(), aVar4), 1).Q(), iA));
            return null;
        }
        if (e0Var == j$.time.format.e0.STRICT) {
            map.put(aVar, l);
            return null;
        }
        List listC = C();
        if (listC.isEmpty()) {
            t(map, aVar4, iA);
            return null;
        }
        t(map, aVar4, F((l) listC.get(listC.size() - 1), iA));
        return null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return getId().compareTo(((k) obj).getId());
    }

    @Override // j$.time.chrono.k
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && getId().compareTo(((a) obj).getId()) == 0;
    }

    @Override // j$.time.chrono.k
    public final int hashCode() {
        return getId().hashCode() ^ getClass().hashCode();
    }

    @Override // j$.time.chrono.k
    public final String toString() {
        return getId();
    }
}
