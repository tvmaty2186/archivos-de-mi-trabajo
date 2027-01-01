package j$.time.temporal;

import j$.time.format.d0;
import j$.time.format.e0;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class t implements o {
    public static final s f = s.f(1, 7);
    public static final s g = s.g(0, 4, 6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final s f3347h = s.g(0, 52, 54);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final s f3348i = s.g(1, 52, 53);
    public final String a;
    public final u b;
    public final q c;
    public final q d;
    public final s e;

    public t(String str, u uVar, q qVar, q qVar2, s sVar) {
        this.a = str;
        this.b = uVar;
        this.c = qVar;
        this.d = qVar2;
        this.e = sVar;
    }

    public static int a(int i2, int i3) {
        return ((i3 - 1) + (i2 + 7)) / 7;
    }

    @Override // j$.time.temporal.o
    public final s D(TemporalAccessor temporalAccessor) {
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        q qVar = this.d;
        if (qVar == chronoUnit) {
            return this.e;
        }
        if (qVar == ChronoUnit.MONTHS) {
            return f(temporalAccessor, a.DAY_OF_MONTH);
        }
        if (qVar == ChronoUnit.YEARS) {
            return f(temporalAccessor, a.DAY_OF_YEAR);
        }
        if (qVar == u.f3349h) {
            return g(temporalAccessor);
        }
        if (qVar == ChronoUnit.FOREVER) {
            return a.YEAR.b;
        }
        throw new IllegalStateException("unreachable, rangeUnit: " + qVar + ", this: " + this);
    }

    @Override // j$.time.temporal.o
    public final TemporalAccessor I(Map map, d0 d0Var, e0 e0Var) {
        j$.time.chrono.b bVarB;
        j$.time.chrono.b bVarB2;
        j$.time.chrono.b bVarB3;
        long jLongValue = ((Long) map.get(this)).longValue();
        int intExact = Math.toIntExact(jLongValue);
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        s sVar = this.e;
        u uVar = this.b;
        q qVar = this.d;
        if (qVar == chronoUnit) {
            long jFloorMod = Math.floorMod((sVar.a(jLongValue, this) - 1) + (uVar.a.getValue() - 1), 7) + 1;
            map.remove(this);
            map.put(a.DAY_OF_WEEK, Long.valueOf(jFloorMod));
            return null;
        }
        a aVar = a.DAY_OF_WEEK;
        if (!map.containsKey(aVar)) {
            return null;
        }
        int iFloorMod = Math.floorMod(aVar.b.a(((Long) map.get(aVar)).longValue(), aVar) - uVar.a.getValue(), 7) + 1;
        j$.time.chrono.k kVarS = j$.time.chrono.k.s(d0Var);
        a aVar2 = a.YEAR;
        if (!map.containsKey(aVar2)) {
            if ((qVar != u.f3349h && qVar != ChronoUnit.FOREVER) || !map.containsKey(uVar.f) || !map.containsKey(uVar.e)) {
                return null;
            }
            t tVar = uVar.f;
            int iA = tVar.e.a(((Long) map.get(tVar)).longValue(), uVar.f);
            if (e0Var == e0.LENIENT) {
                bVarB = e(kVarS, iA, 1, iFloorMod).b(Math.subtractExact(((Long) map.get(uVar.e)).longValue(), 1L), (q) chronoUnit);
            } else {
                t tVar2 = uVar.e;
                j$.time.chrono.b bVarE = e(kVarS, iA, tVar2.e.a(((Long) map.get(tVar2)).longValue(), uVar.e), iFloorMod);
                if (e0Var == e0.STRICT && c(bVarE) != iA) {
                    j$.time.i.a("Strict mode rejected resolved date as it is in a different week-based-year");
                    return null;
                }
                bVarB = bVarE;
            }
            map.remove(this);
            map.remove(uVar.f);
            map.remove(uVar.e);
            map.remove(aVar);
            return bVarB;
        }
        int iA2 = aVar2.b.a(((Long) map.get(aVar2)).longValue(), aVar2);
        ChronoUnit chronoUnit2 = ChronoUnit.MONTHS;
        if (qVar == chronoUnit2) {
            a aVar3 = a.MONTH_OF_YEAR;
            if (map.containsKey(aVar3)) {
                long jLongValue2 = ((Long) map.get(aVar3)).longValue();
                long j = intExact;
                if (e0Var == e0.LENIENT) {
                    j$.time.chrono.b bVarB4 = kVarS.T(iA2, 1, 1).b(Math.subtractExact(jLongValue2, 1L), (q) chronoUnit2);
                    int iB = b(bVarB4);
                    int iH = bVarB4.h(a.DAY_OF_MONTH);
                    bVarB3 = bVarB4.b(Math.addExact(Math.multiplyExact(Math.subtractExact(j, a(h(iH, iB), iH)), 7L), iFloorMod - b(bVarB4)), (q) ChronoUnit.DAYS);
                } else {
                    j$.time.chrono.b bVarT = kVarS.T(iA2, aVar3.b.a(jLongValue2, aVar3), 1);
                    long jA = sVar.a(j, this);
                    int iB2 = b(bVarT);
                    int iH2 = bVarT.h(a.DAY_OF_MONTH);
                    j$.time.chrono.b bVarB5 = bVarT.b((((int) (jA - ((long) a(h(iH2, iB2), iH2)))) * 7) + (iFloorMod - b(bVarT)), (q) ChronoUnit.DAYS);
                    if (e0Var == e0.STRICT && bVarB5.j(aVar3) != jLongValue2) {
                        j$.time.i.a("Strict mode rejected resolved date as it is in a different month");
                        return null;
                    }
                    bVarB3 = bVarB5;
                }
                map.remove(this);
                map.remove(aVar2);
                map.remove(aVar3);
                map.remove(aVar);
                return bVarB3;
            }
        }
        if (qVar != ChronoUnit.YEARS) {
            return null;
        }
        long j2 = intExact;
        j$.time.chrono.b bVarT2 = kVarS.T(iA2, 1, 1);
        if (e0Var == e0.LENIENT) {
            int iB3 = b(bVarT2);
            int iH3 = bVarT2.h(a.DAY_OF_YEAR);
            bVarB2 = bVarT2.b(Math.addExact(Math.multiplyExact(Math.subtractExact(j2, a(h(iH3, iB3), iH3)), 7L), iFloorMod - b(bVarT2)), (q) ChronoUnit.DAYS);
        } else {
            long jA2 = sVar.a(j2, this);
            int iB4 = b(bVarT2);
            int iH4 = bVarT2.h(a.DAY_OF_YEAR);
            j$.time.chrono.b bVarB6 = bVarT2.b((((int) (jA2 - ((long) a(h(iH4, iB4), iH4)))) * 7) + (iFloorMod - b(bVarT2)), (q) ChronoUnit.DAYS);
            if (e0Var == e0.STRICT && bVarB6.j(aVar2) != iA2) {
                j$.time.i.a("Strict mode rejected resolved date as it is in a different year");
                return null;
            }
            bVarB2 = bVarB6;
        }
        map.remove(this);
        map.remove(aVar2);
        map.remove(aVar);
        return bVarB2;
    }

    @Override // j$.time.temporal.o
    public final s K() {
        return this.e;
    }

    @Override // j$.time.temporal.o
    public final long S(TemporalAccessor temporalAccessor) {
        int iC;
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        q qVar = this.d;
        if (qVar == chronoUnit) {
            iC = b(temporalAccessor);
        } else if (qVar == ChronoUnit.MONTHS) {
            int iB = b(temporalAccessor);
            int iH = temporalAccessor.h(a.DAY_OF_MONTH);
            iC = a(h(iH, iB), iH);
        } else if (qVar == ChronoUnit.YEARS) {
            int iB2 = b(temporalAccessor);
            int iH2 = temporalAccessor.h(a.DAY_OF_YEAR);
            iC = a(h(iH2, iB2), iH2);
        } else if (qVar == u.f3349h) {
            iC = d(temporalAccessor);
        } else {
            if (qVar != ChronoUnit.FOREVER) {
                throw new IllegalStateException("unreachable, rangeUnit: " + qVar + ", this: " + this);
            }
            iC = c(temporalAccessor);
        }
        return iC;
    }

    @Override // j$.time.temporal.o
    public final Temporal Z(Temporal temporal, long j) {
        int iA = this.e.a(j, this);
        int iH = temporal.h(this);
        if (iA == iH) {
            return temporal;
        }
        if (this.d != ChronoUnit.FOREVER) {
            return temporal.b(iA - iH, this.c);
        }
        u uVar = this.b;
        return e(j$.time.chrono.k.s(temporal), (int) j, temporal.h(uVar.e), temporal.h(uVar.c));
    }

    public final int b(TemporalAccessor temporalAccessor) {
        return Math.floorMod(temporalAccessor.h(a.DAY_OF_WEEK) - this.b.a.getValue(), 7) + 1;
    }

    public final int c(TemporalAccessor temporalAccessor) {
        int iB = b(temporalAccessor);
        int iH = temporalAccessor.h(a.YEAR);
        a aVar = a.DAY_OF_YEAR;
        int iH2 = temporalAccessor.h(aVar);
        int iH3 = h(iH2, iB);
        int iA = a(iH3, iH2);
        if (iA == 0) {
            return iH - 1;
        }
        return iA >= a(iH3, ((int) temporalAccessor.l(aVar).d) + this.b.b) ? iH + 1 : iH;
    }

    public final int d(TemporalAccessor temporalAccessor) {
        int iA;
        int iB = b(temporalAccessor);
        a aVar = a.DAY_OF_YEAR;
        int iH = temporalAccessor.h(aVar);
        int iH2 = h(iH, iB);
        int iA2 = a(iH2, iH);
        if (iA2 == 0) {
            return d(j$.time.chrono.k.s(temporalAccessor).J(temporalAccessor).c(iH, (q) ChronoUnit.DAYS));
        }
        return (iA2 <= 50 || iA2 < (iA = a(iH2, ((int) temporalAccessor.l(aVar).d) + this.b.b))) ? iA2 : (iA2 - iA) + 1;
    }

    public final j$.time.chrono.b e(j$.time.chrono.k kVar, int i2, int i3, int i4) {
        j$.time.chrono.b bVarT = kVar.T(i2, 1, 1);
        int iH = h(1, b(bVarT));
        return bVarT.b(((Math.min(i3, a(iH, bVarT.X() + this.b.b) - 1) - 1) * 7) + (i4 - 1) + (-iH), (q) ChronoUnit.DAYS);
    }

    public final s f(TemporalAccessor temporalAccessor, a aVar) {
        int iH = h(temporalAccessor.h(aVar), b(temporalAccessor));
        s sVarL = temporalAccessor.l(aVar);
        return s.f(a(iH, (int) sVarL.a), a(iH, (int) sVarL.d));
    }

    public final s g(TemporalAccessor temporalAccessor) {
        a aVar = a.DAY_OF_YEAR;
        if (!temporalAccessor.i(aVar)) {
            return f3347h;
        }
        int iB = b(temporalAccessor);
        int iH = temporalAccessor.h(aVar);
        int iH2 = h(iH, iB);
        int iA = a(iH2, iH);
        if (iA == 0) {
            return g(j$.time.chrono.k.s(temporalAccessor).J(temporalAccessor).c(iH + 7, (q) ChronoUnit.DAYS));
        }
        int i2 = (int) temporalAccessor.l(aVar).d;
        int iA2 = a(iH2, this.b.b + i2);
        return iA >= iA2 ? g(j$.time.chrono.k.s(temporalAccessor).J(temporalAccessor).b((i2 - iH) + 8, (q) ChronoUnit.DAYS)) : s.f(1L, iA2 - 1);
    }

    public final int h(int i2, int i3) {
        int iFloorMod = Math.floorMod(i2 - i3, 7);
        return iFloorMod + 1 > this.b.b ? 7 - iFloorMod : -iFloorMod;
    }

    @Override // j$.time.temporal.o
    public final boolean isDateBased() {
        return true;
    }

    @Override // j$.time.temporal.o
    public final boolean t(TemporalAccessor temporalAccessor) {
        if (!temporalAccessor.i(a.DAY_OF_WEEK)) {
            return false;
        }
        ChronoUnit chronoUnit = ChronoUnit.WEEKS;
        q qVar = this.d;
        if (qVar == chronoUnit) {
            return true;
        }
        if (qVar == ChronoUnit.MONTHS) {
            return temporalAccessor.i(a.DAY_OF_MONTH);
        }
        if (qVar == ChronoUnit.YEARS) {
            return temporalAccessor.i(a.DAY_OF_YEAR);
        }
        if (qVar == u.f3349h) {
            return temporalAccessor.i(a.DAY_OF_YEAR);
        }
        if (qVar == ChronoUnit.FOREVER) {
            return temporalAccessor.i(a.YEAR);
        }
        return false;
    }

    public final String toString() {
        return this.a + "[" + this.b.toString() + "]";
    }
}
