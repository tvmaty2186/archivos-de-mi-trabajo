package j$.time;

import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements j$.time.temporal.l {
    public final /* synthetic */ int a;

    public /* synthetic */ f(int i2) {
        this.a = i2;
    }

    @Override // j$.time.temporal.l
    public Temporal f(Temporal temporal) {
        j$.time.temporal.a aVar = j$.time.temporal.a.DAY_OF_MONTH;
        return temporal.a(temporal.l(aVar).d, aVar);
    }

    public Object l(TemporalAccessor temporalAccessor) {
        int i2 = this.a;
        f fVar = j$.time.temporal.p.a;
        switch (i2) {
            case 0:
                return Instant.from(temporalAccessor);
            case 1:
                return LocalDateTime.D(temporalAccessor);
            case 2:
                return OffsetDateTime.t(temporalAccessor);
            case 3:
                return ZonedDateTime.D(temporalAccessor);
            case 4:
                ZoneId zoneId = (ZoneId) temporalAccessor.d(fVar);
                if (zoneId == null || (zoneId instanceof ZoneOffset)) {
                    return null;
                }
                return zoneId;
            case 5:
            default:
                j$.time.temporal.a aVar = j$.time.temporal.a.NANO_OF_DAY;
                if (temporalAccessor.i(aVar)) {
                    return l.Z(temporalAccessor.j(aVar));
                }
                return null;
            case 6:
                return (ZoneId) temporalAccessor.d(fVar);
            case 7:
                return (j$.time.chrono.k) temporalAccessor.d(j$.time.temporal.p.b);
            case 8:
                return (j$.time.temporal.q) temporalAccessor.d(j$.time.temporal.p.c);
            case 9:
                j$.time.temporal.a aVar2 = j$.time.temporal.a.OFFSET_SECONDS;
                if (temporalAccessor.i(aVar2)) {
                    return ZoneOffset.f0(temporalAccessor.h(aVar2));
                }
                return null;
            case 10:
                ZoneId zoneId2 = (ZoneId) temporalAccessor.d(fVar);
                return zoneId2 != null ? zoneId2 : (ZoneId) temporalAccessor.d(j$.time.temporal.p.d);
            case 11:
                j$.time.temporal.a aVar3 = j$.time.temporal.a.EPOCH_DAY;
                if (temporalAccessor.i(aVar3)) {
                    return LocalDate.j0(temporalAccessor.j(aVar3));
                }
                return null;
        }
    }

    public String toString() {
        switch (this.a) {
            case 6:
                return "ZoneId";
            case 7:
                return "Chronology";
            case 8:
                return "Precision";
            case 9:
                return "ZoneOffset";
            case 10:
                return "Zone";
            case 11:
                return "LocalDate";
            case 12:
                return "LocalTime";
            default:
                return super.toString();
        }
    }
}
