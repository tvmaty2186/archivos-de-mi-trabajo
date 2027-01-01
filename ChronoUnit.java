package j$.time.temporal;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import j$.time.Duration;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public enum ChronoUnit implements q {
    NANOS("Nanos"),
    MICROS("Micros"),
    MILLIS("Millis"),
    SECONDS("Seconds"),
    MINUTES("Minutes"),
    HOURS("Hours"),
    HALF_DAYS("HalfDays"),
    DAYS("Days"),
    WEEKS("Weeks"),
    MONTHS("Months"),
    YEARS("Years"),
    DECADES("Decades"),
    CENTURIES("Centuries"),
    MILLENNIA("Millennia"),
    ERAS("Eras"),
    FOREVER("Forever");

    public final String a;

    static {
        Duration.I(1L);
        Duration.I(1000L);
        Duration.I(1000000L);
        Duration.D(1L, 0);
        Duration.D(60L, 0);
        Duration.D(3600L, 0);
        Duration.D(43200L, 0);
        Duration.D(86400L, 0);
        Duration.D(604800L, 0);
        Duration.D(2629746L, 0);
        Duration.D(31556952L, 0);
        Duration.D(315569520L, 0);
        Duration.D(3155695200L, 0);
        Duration.D(31556952000L, 0);
        Duration.D(31556952000000000L, 0);
        Duration.D(Math.addExact(Long.MAX_VALUE, Math.floorDiv(999999999L, C.NANOS_PER_SECOND)), (int) Math.floorMod(999999999L, C.NANOS_PER_SECOND));
    }

    ChronoUnit(String str) {
        this.a = str;
    }

    @Override // j$.time.temporal.q
    public long between(Temporal temporal, Temporal temporal2) {
        return temporal.o(temporal2, this);
    }

    @Override // j$.time.temporal.q
    public final Temporal t(Temporal temporal, long j) {
        return temporal.b(j, this);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.a;
    }
}
