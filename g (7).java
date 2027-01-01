package j$.time.temporal;

import com.facebook.imageutils.TiffUtil;
import j$.time.LocalDate;
import j$.time.format.d0;
import j$.time.format.e0;
import java.util.Map;

/* JADX WARN: Enum visitor error
java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.nodes.MethodNode.getBasicBlocks()" is null
	at jadx.core.dex.visitors.EnumVisitor.searchEnumSuperCtrInsn(EnumVisitor.java:495)
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:473)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g implements o {
    public static final g DAY_OF_QUARTER;
    public static final g QUARTER_OF_YEAR;
    public static final g WEEK_BASED_YEAR;
    public static final g WEEK_OF_WEEK_BASED_YEAR;
    public static final int[] a;
    public static final /* synthetic */ g[] b;

    static {
        g gVar = new g() { // from class: j$.time.temporal.c
            @Override // j$.time.temporal.o
            public final s D(TemporalAccessor temporalAccessor) {
                if (!t(temporalAccessor)) {
                    throw new r("Unsupported field: DayOfQuarter");
                }
                long j = temporalAccessor.j(g.QUARTER_OF_YEAR);
                if (j == 1) {
                    return j$.time.chrono.r.c.a0(temporalAccessor.j(a.YEAR)) ? s.f(1L, 91L) : s.f(1L, 90L);
                }
                if (j == 2) {
                    return s.f(1L, 91L);
                }
                return (j == 3 || j == 4) ? s.f(1L, 92L) : K();
            }

            @Override // j$.time.temporal.o
            public final TemporalAccessor I(Map map, d0 d0Var, e0 e0Var) {
                LocalDate localDateI0;
                long jSubtractExact;
                a aVar = a.YEAR;
                Long l = (Long) map.get(aVar);
                o oVar = g.QUARTER_OF_YEAR;
                Long l2 = (Long) map.get(oVar);
                if (l != null && l2 != null) {
                    int iA = aVar.b.a(l.longValue(), aVar);
                    long jLongValue = ((Long) map.get(g.DAY_OF_QUARTER)).longValue();
                    g gVar2 = i.a;
                    if (j$.time.chrono.k.s(d0Var).equals(j$.time.chrono.r.c)) {
                        if (e0Var == e0.LENIENT) {
                            localDateI0 = LocalDate.i0(iA, 1, 1).n0(Math.multiplyExact(Math.subtractExact(l2.longValue(), 1L), 3L));
                            jSubtractExact = Math.subtractExact(jLongValue, 1L);
                        } else {
                            localDateI0 = LocalDate.i0(iA, ((oVar.K().a(l2.longValue(), oVar) - 1) * 3) + 1, 1);
                            if (jLongValue < 1 || jLongValue > 90) {
                                if (e0Var == e0.STRICT) {
                                    D(localDateI0).b(jLongValue, this);
                                } else {
                                    K().b(jLongValue, this);
                                }
                            }
                            jSubtractExact = jLongValue - 1;
                        }
                        map.remove(this);
                        map.remove(aVar);
                        map.remove(oVar);
                        return localDateI0.m0(jSubtractExact);
                    }
                    j$.time.i.a("Resolve requires IsoChronology");
                }
                return null;
            }

            @Override // j$.time.temporal.o
            public final s K() {
                return s.g(1L, 90L, 92L);
            }

            @Override // j$.time.temporal.o
            public final long S(TemporalAccessor temporalAccessor) {
                if (!t(temporalAccessor)) {
                    throw new r("Unsupported field: DayOfQuarter");
                }
                return temporalAccessor.h(a.DAY_OF_YEAR) - g.a[((temporalAccessor.h(a.MONTH_OF_YEAR) - 1) / 3) + (j$.time.chrono.r.c.a0(temporalAccessor.j(a.YEAR)) ? 4 : 0)];
            }

            @Override // j$.time.temporal.o
            public final Temporal Z(Temporal temporal, long j) {
                long jS = S(temporal);
                K().b(j, this);
                a aVar = a.DAY_OF_YEAR;
                return temporal.a((j - jS) + temporal.j(aVar), aVar);
            }

            @Override // j$.time.temporal.o
            public final boolean t(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(a.DAY_OF_YEAR) || !temporalAccessor.i(a.MONTH_OF_YEAR) || !temporalAccessor.i(a.YEAR)) {
                    return false;
                }
                g gVar2 = i.a;
                return j$.time.chrono.k.s(temporalAccessor).equals(j$.time.chrono.r.c);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        DAY_OF_QUARTER = gVar;
        g gVar2 = new g() { // from class: j$.time.temporal.d
            @Override // j$.time.temporal.o
            public final s D(TemporalAccessor temporalAccessor) {
                if (t(temporalAccessor)) {
                    return K();
                }
                throw new r("Unsupported field: QuarterOfYear");
            }

            @Override // j$.time.temporal.o
            public final s K() {
                return s.f(1L, 4L);
            }

            @Override // j$.time.temporal.o
            public final long S(TemporalAccessor temporalAccessor) {
                if (t(temporalAccessor)) {
                    return (temporalAccessor.j(a.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new r("Unsupported field: QuarterOfYear");
            }

            @Override // j$.time.temporal.o
            public final Temporal Z(Temporal temporal, long j) {
                long jS = S(temporal);
                K().b(j, this);
                a aVar = a.MONTH_OF_YEAR;
                return temporal.a(((j - jS) * 3) + temporal.j(aVar), aVar);
            }

            @Override // j$.time.temporal.o
            public final boolean t(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(a.MONTH_OF_YEAR)) {
                    return false;
                }
                g gVar3 = i.a;
                return j$.time.chrono.k.s(temporalAccessor).equals(j$.time.chrono.r.c);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "QuarterOfYear";
            }
        };
        QUARTER_OF_YEAR = gVar2;
        g gVar3 = new g() { // from class: j$.time.temporal.e
            @Override // j$.time.temporal.o
            public final s D(TemporalAccessor temporalAccessor) {
                if (t(temporalAccessor)) {
                    return g.f0(LocalDate.I(temporalAccessor));
                }
                throw new r("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.o
            public final TemporalAccessor I(Map map, d0 d0Var, e0 e0Var) {
                LocalDate localDateA;
                long j;
                o oVar = g.WEEK_BASED_YEAR;
                Long l = (Long) map.get(oVar);
                a aVar = a.DAY_OF_WEEK;
                Long l2 = (Long) map.get(aVar);
                if (l != null && l2 != null) {
                    int iA = oVar.K().a(l.longValue(), oVar);
                    long jLongValue = ((Long) map.get(g.WEEK_OF_WEEK_BASED_YEAR)).longValue();
                    g gVar4 = i.a;
                    if (j$.time.chrono.k.s(d0Var).equals(j$.time.chrono.r.c)) {
                        LocalDate localDateI0 = LocalDate.i0(iA, 1, 4);
                        if (e0Var == e0.LENIENT) {
                            long jLongValue2 = l2.longValue();
                            if (jLongValue2 > 7) {
                                long j2 = jLongValue2 - 1;
                                localDateI0 = localDateI0.o0(j2 / 7);
                                j = j2 % 7;
                            } else {
                                if (jLongValue2 < 1) {
                                    localDateI0 = localDateI0.o0(Math.subtractExact(jLongValue2, 7L) / 7);
                                    j = (jLongValue2 + 6) % 7;
                                }
                                localDateA = localDateI0.o0(Math.subtractExact(jLongValue, 1L)).a(jLongValue2, aVar);
                            }
                            jLongValue2 = j + 1;
                            localDateA = localDateI0.o0(Math.subtractExact(jLongValue, 1L)).a(jLongValue2, aVar);
                        } else {
                            int iA2 = aVar.b.a(l2.longValue(), aVar);
                            if (jLongValue < 1 || jLongValue > 52) {
                                if (e0Var == e0.STRICT) {
                                    g.f0(localDateI0).b(jLongValue, this);
                                } else {
                                    K().b(jLongValue, this);
                                }
                            }
                            localDateA = localDateI0.o0(jLongValue - 1).a(iA2, aVar);
                        }
                        map.remove(this);
                        map.remove(oVar);
                        map.remove(aVar);
                        return localDateA;
                    }
                    j$.time.i.a("Resolve requires IsoChronology");
                }
                return null;
            }

            @Override // j$.time.temporal.o
            public final s K() {
                return s.g(1L, 52L, 53L);
            }

            @Override // j$.time.temporal.o
            public final long S(TemporalAccessor temporalAccessor) {
                if (t(temporalAccessor)) {
                    return g.c0(LocalDate.I(temporalAccessor));
                }
                throw new r("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // j$.time.temporal.o
            public final Temporal Z(Temporal temporal, long j) {
                K().b(j, this);
                return temporal.b(Math.subtractExact(j, S(temporal)), ChronoUnit.WEEKS);
            }

            @Override // j$.time.temporal.o
            public final boolean t(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(a.EPOCH_DAY)) {
                    return false;
                }
                g gVar4 = i.a;
                return j$.time.chrono.k.s(temporalAccessor).equals(j$.time.chrono.r.c);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }
        };
        WEEK_OF_WEEK_BASED_YEAR = gVar3;
        g gVar4 = new g() { // from class: j$.time.temporal.f
            @Override // j$.time.temporal.o
            public final s D(TemporalAccessor temporalAccessor) {
                if (t(temporalAccessor)) {
                    return a.YEAR.b;
                }
                throw new r("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.o
            public final s K() {
                return a.YEAR.b;
            }

            @Override // j$.time.temporal.o
            public final long S(TemporalAccessor temporalAccessor) {
                if (t(temporalAccessor)) {
                    return g.d0(LocalDate.I(temporalAccessor));
                }
                throw new r("Unsupported field: WeekBasedYear");
            }

            @Override // j$.time.temporal.o
            public final Temporal Z(Temporal temporal, long j) {
                if (!t(temporal)) {
                    throw new r("Unsupported field: WeekBasedYear");
                }
                int iA = a.YEAR.b.a(j, g.WEEK_BASED_YEAR);
                LocalDate localDateI = LocalDate.I(temporal);
                a aVar = a.DAY_OF_WEEK;
                int iH = localDateI.h(aVar);
                int iC0 = g.c0(localDateI);
                if (iC0 == 53 && g.e0(iA) == 52) {
                    iC0 = 52;
                }
                LocalDate localDateI0 = LocalDate.i0(iA, 1, 4);
                return temporal.m(localDateI0.m0(((iC0 - 1) * 7) + (iH - localDateI0.h(aVar))));
            }

            @Override // j$.time.temporal.o
            public final boolean t(TemporalAccessor temporalAccessor) {
                if (!temporalAccessor.i(a.EPOCH_DAY)) {
                    return false;
                }
                g gVar5 = i.a;
                return j$.time.chrono.k.s(temporalAccessor).equals(j$.time.chrono.r.c);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "WeekBasedYear";
            }
        };
        WEEK_BASED_YEAR = gVar4;
        b = new g[]{gVar, gVar2, gVar3, gVar4};
        a = new int[]{0, 90, 181, 273, 0, 91, 182, TiffUtil.TIFF_TAG_ORIENTATION};
    }

    public static int c0(LocalDate localDate) {
        int iOrdinal = localDate.S().ordinal();
        int iZ = localDate.Z() - 1;
        int i2 = (3 - iOrdinal) + iZ;
        int i3 = i2 - ((i2 / 7) * 7);
        int i4 = i3 - 3;
        if (i4 < -3) {
            i4 = i3 + 4;
        }
        if (iZ < i4) {
            if (localDate.Z() != 180) {
                localDate = LocalDate.k0(localDate.a, 180);
            }
            return (int) f0(localDate.p0(-1L)).d;
        }
        int i5 = ((iZ - i4) / 7) + 1;
        if (i5 != 53 || i4 == -3 || (i4 == -2 && localDate.A())) {
            return i5;
        }
        return 1;
    }

    public static int d0(LocalDate localDate) {
        int i2 = localDate.a;
        int iZ = localDate.Z();
        if (iZ <= 3) {
            return iZ - localDate.S().ordinal() < -2 ? i2 - 1 : i2;
        }
        if (iZ >= 363) {
            return ((iZ - 363) - (localDate.A() ? 1 : 0)) - localDate.S().ordinal() >= 0 ? i2 + 1 : i2;
        }
        return i2;
    }

    public static int e0(int i2) {
        LocalDate localDateI0 = LocalDate.i0(i2, 1, 1);
        if (localDateI0.S() != j$.time.e.THURSDAY) {
            return (localDateI0.S() == j$.time.e.WEDNESDAY && localDateI0.A()) ? 53 : 52;
        }
        return 53;
    }

    public static s f0(LocalDate localDate) {
        return s.f(1L, e0(d0(localDate)));
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) b.clone();
    }

    @Override // j$.time.temporal.o
    public final boolean isDateBased() {
        return true;
    }
}
