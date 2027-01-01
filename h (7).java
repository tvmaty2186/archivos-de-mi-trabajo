package j$.time.temporal;

import j$.time.Duration;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public enum h implements q {
    WEEK_BASED_YEARS("WeekBasedYears"),
    QUARTER_YEARS("QuarterYears");

    public final String a;

    static {
        Duration.D(31556952L, 0);
        Duration.D(7889238L, 0);
    }

    h(String str) {
        this.a = str;
    }

    @Override // j$.time.temporal.q
    public final long between(Temporal temporal, Temporal temporal2) {
        if (temporal.getClass() != temporal2.getClass()) {
            return temporal.o(temporal2, this);
        }
        int i2 = b.a[ordinal()];
        if (i2 == 1) {
            g gVar = i.c;
            return Math.subtractExact(temporal2.j(gVar), temporal.j(gVar));
        }
        if (i2 == 2) {
            return temporal.o(temporal2, ChronoUnit.MONTHS) / 3;
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // j$.time.temporal.q
    public final Temporal t(Temporal temporal, long j) {
        int i2 = b.a[ordinal()];
        if (i2 == 1) {
            g gVar = i.c;
            return temporal.a(Math.addExact(temporal.h(gVar), j), gVar);
        }
        if (i2 == 2) {
            return temporal.b(j / 4, ChronoUnit.YEARS).b((j % 4) * 3, ChronoUnit.MONTHS);
        }
        throw new IllegalStateException("Unreachable");
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
