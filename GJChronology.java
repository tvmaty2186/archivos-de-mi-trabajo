package org.joda.time.chrono;

import defpackage.f33;
import defpackage.f64;
import defpackage.fq4;
import defpackage.g64;
import defpackage.gx8;
import defpackage.j32;
import defpackage.r61;
import defpackage.rm8;
import defpackage.wz;
import defpackage.zg0;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTimeZone;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.Instant;
import org.joda.time.LocalDate;
import org.joda.time.field.DecoratedDurationField;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class GJChronology extends AssembledChronology {
    static final Instant DEFAULT_CUTOVER = new Instant(-12219292800000L);
    private static final ConcurrentHashMap<f64, GJChronology> cCache = new ConcurrentHashMap<>();
    private static final long serialVersionUID = -2545574827706931671L;
    private Instant iCutoverInstant;
    private long iCutoverMillis;
    private long iGapDuration;
    private GregorianChronology iGregorianChronology;
    private JulianChronology iJulianChronology;

    private GJChronology(JulianChronology julianChronology, GregorianChronology gregorianChronology, Instant instant) {
        super(null, new Object[]{julianChronology, gregorianChronology, instant});
    }

    private static long convertByWeekyear(long j, r61 r61Var, r61 r61Var2) {
        return r61Var2.millisOfDay().set(r61Var2.dayOfWeek().set(r61Var2.weekOfWeekyear().set(r61Var2.weekyear().set(0L, r61Var.weekyear().get(j)), r61Var.weekOfWeekyear().get(j)), r61Var.dayOfWeek().get(j)), r61Var.millisOfDay().get(j));
    }

    private static long convertByYear(long j, r61 r61Var, r61 r61Var2) {
        return r61Var2.getDateTimeMillis(r61Var.year().get(j), r61Var.monthOfYear().get(j), r61Var.dayOfMonth().get(j), r61Var.millisOfDay().get(j));
    }

    public static GJChronology getInstance(DateTimeZone dateTimeZone, rm8 rm8Var, int i2) {
        Instant instant;
        AtomicReference atomicReference = j32.a;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        if (rm8Var == null) {
            instant = DEFAULT_CUTOVER;
        } else {
            instant = rm8Var.toInstant();
            if (new LocalDate(instant.getMillis(), GregorianChronology.getInstance(dateTimeZone)).getYear() <= 0) {
                zg0.p("Cutover too early. Must be on or after 0001-01-01.");
                return null;
            }
        }
        f64 f64Var = new f64(dateTimeZone, instant, i2);
        ConcurrentHashMap<f64, GJChronology> concurrentHashMap = cCache;
        GJChronology gJChronology = concurrentHashMap.get(f64Var);
        if (gJChronology == null) {
            DateTimeZone dateTimeZone2 = DateTimeZone.UTC;
            if (dateTimeZone == dateTimeZone2) {
                gJChronology = new GJChronology(JulianChronology.getInstance(dateTimeZone, i2), GregorianChronology.getInstance(dateTimeZone, i2), instant);
            } else {
                GJChronology gJChronology2 = getInstance(dateTimeZone2, instant, i2);
                gJChronology = new GJChronology(ZonedChronology.getInstance(gJChronology2, dateTimeZone), gJChronology2.iJulianChronology, gJChronology2.iGregorianChronology, gJChronology2.iCutoverInstant);
            }
            GJChronology gJChronologyPutIfAbsent = concurrentHashMap.putIfAbsent(f64Var, gJChronology);
            if (gJChronologyPutIfAbsent != null) {
                return gJChronologyPutIfAbsent;
            }
        }
        return gJChronology;
    }

    public static GJChronology getInstanceUTC() {
        return getInstance(DateTimeZone.UTC, DEFAULT_CUTOVER, 4);
    }

    private Object readResolve() {
        return getInstance(getZone(), this.iCutoverInstant, getMinimumDaysInFirstWeek());
    }

    @Override // org.joda.time.chrono.AssembledChronology
    public void assemble(wz wzVar) {
        Object[] objArr = (Object[]) getParam();
        JulianChronology julianChronology = (JulianChronology) objArr[0];
        GregorianChronology gregorianChronology = (GregorianChronology) objArr[1];
        Instant instant = (Instant) objArr[2];
        this.iCutoverMillis = instant.getMillis();
        this.iJulianChronology = julianChronology;
        this.iGregorianChronology = gregorianChronology;
        this.iCutoverInstant = instant;
        if (getBase() != null) {
            return;
        }
        if (julianChronology.getMinimumDaysInFirstWeek() != gregorianChronology.getMinimumDaysInFirstWeek()) {
            gx8.c();
            return;
        }
        long j = this.iCutoverMillis;
        this.iGapDuration = j - julianToGregorianByYear(j);
        wzVar.a(gregorianChronology);
        if (gregorianChronology.millisOfDay().get(this.iCutoverMillis) == 0) {
            wzVar.m = new g64(this, julianChronology.millisOfSecond(), wzVar.m, this.iCutoverMillis);
            wzVar.n = new g64(this, julianChronology.millisOfDay(), wzVar.n, this.iCutoverMillis);
            wzVar.o = new g64(this, julianChronology.secondOfMinute(), wzVar.o, this.iCutoverMillis);
            wzVar.p = new g64(this, julianChronology.secondOfDay(), wzVar.p, this.iCutoverMillis);
            wzVar.q = new g64(this, julianChronology.minuteOfHour(), wzVar.q, this.iCutoverMillis);
            wzVar.r = new g64(this, julianChronology.minuteOfDay(), wzVar.r, this.iCutoverMillis);
            wzVar.s = new g64(this, julianChronology.hourOfDay(), wzVar.s, this.iCutoverMillis);
            wzVar.u = new g64(this, julianChronology.hourOfHalfday(), wzVar.u, this.iCutoverMillis);
            wzVar.t = new g64(this, julianChronology.clockhourOfDay(), wzVar.t, this.iCutoverMillis);
            wzVar.v = new g64(this, julianChronology.clockhourOfHalfday(), wzVar.v, this.iCutoverMillis);
            wzVar.w = new g64(this, julianChronology.halfdayOfDay(), wzVar.w, this.iCutoverMillis);
        }
        wzVar.I = new g64(this, julianChronology.era(), wzVar.I, this.iCutoverMillis);
        e eVar = new e(this, julianChronology.year(), wzVar.E, this.iCutoverMillis);
        wzVar.E = eVar;
        wzVar.j = eVar.f;
        wzVar.F = new e(this, julianChronology.yearOfEra(), wzVar.F, wzVar.j, this.iCutoverMillis, false);
        e eVar2 = new e(this, julianChronology.centuryOfEra(), wzVar.H, this.iCutoverMillis);
        wzVar.H = eVar2;
        wzVar.k = eVar2.f;
        wzVar.G = new e(this, julianChronology.yearOfCentury(), wzVar.G, wzVar.j, wzVar.k, this.iCutoverMillis);
        e eVar3 = new e(this, julianChronology.monthOfYear(), wzVar.D, (f33) null, wzVar.j, this.iCutoverMillis);
        wzVar.D = eVar3;
        wzVar.f4528i = eVar3.f;
        e eVar4 = new e(this, julianChronology.weekyear(), wzVar.B, (f33) null, this.iCutoverMillis, true);
        wzVar.B = eVar4;
        wzVar.f4527h = eVar4.f;
        wzVar.C = new e(this, julianChronology.weekyearOfCentury(), wzVar.C, wzVar.f4527h, wzVar.k, this.iCutoverMillis);
        wzVar.z = new g64(this, julianChronology.dayOfYear(), wzVar.z, wzVar.j, gregorianChronology.year().roundCeiling(this.iCutoverMillis), false);
        wzVar.A = new g64(this, julianChronology.weekOfWeekyear(), wzVar.A, wzVar.f4527h, gregorianChronology.weekyear().roundCeiling(this.iCutoverMillis), true);
        g64 g64Var = new g64(this, julianChronology.dayOfMonth(), wzVar.y, this.iCutoverMillis);
        g64Var.g = wzVar.f4528i;
        wzVar.y = g64Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GJChronology) {
            GJChronology gJChronology = (GJChronology) obj;
            if (this.iCutoverMillis == gJChronology.iCutoverMillis && getMinimumDaysInFirstWeek() == gJChronology.getMinimumDaysInFirstWeek() && getZone().equals(gJChronology.getZone())) {
                return true;
            }
        }
        return false;
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, defpackage.r61
    public long getDateTimeMillis(int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws IllegalArgumentException {
        int i9;
        long dateTimeMillis;
        r61 base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i2, i3, i4, i5, i6, i7, i8);
        }
        try {
            dateTimeMillis = this.iGregorianChronology.getDateTimeMillis(i2, i3, i4, i5, i6, i7, i8);
            i9 = i4;
        } catch (IllegalFieldValueException e) {
            i9 = i4;
            if (i3 != 2 || i9 != 29) {
                throw e;
            }
            long dateTimeMillis2 = this.iGregorianChronology.getDateTimeMillis(i2, i3, 28, i5, i6, i7, i8);
            if (dateTimeMillis2 >= this.iCutoverMillis) {
                throw e;
            }
            dateTimeMillis = dateTimeMillis2;
        }
        if (dateTimeMillis < this.iCutoverMillis) {
            dateTimeMillis = this.iJulianChronology.getDateTimeMillis(i2, i3, i9, i5, i6, i7, i8);
            if (dateTimeMillis >= this.iCutoverMillis) {
                zg0.p("Specified date does not exist");
                return 0L;
            }
        }
        return dateTimeMillis;
    }

    public Instant getGregorianCutover() {
        return this.iCutoverInstant;
    }

    public int getMinimumDaysInFirstWeek() {
        return this.iGregorianChronology.getMinimumDaysInFirstWeek();
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, defpackage.r61
    public DateTimeZone getZone() {
        r61 base = getBase();
        return base != null ? base.getZone() : DateTimeZone.UTC;
    }

    public long gregorianToJulianByWeekyear(long j) {
        return convertByWeekyear(j, this.iGregorianChronology, this.iJulianChronology);
    }

    public long gregorianToJulianByYear(long j) {
        return convertByYear(j, this.iGregorianChronology, this.iJulianChronology);
    }

    public int hashCode() {
        return this.iCutoverInstant.hashCode() + getMinimumDaysInFirstWeek() + getZone().hashCode() + 25025;
    }

    public long julianToGregorianByWeekyear(long j) {
        return convertByWeekyear(j, this.iJulianChronology, this.iGregorianChronology);
    }

    public long julianToGregorianByYear(long j) {
        return convertByYear(j, this.iJulianChronology, this.iGregorianChronology);
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(60);
        stringBuffer.append("GJChronology[");
        stringBuffer.append(getZone().getID());
        if (this.iCutoverMillis != DEFAULT_CUTOVER.getMillis()) {
            stringBuffer.append(",cutover=");
            try {
                (withUTC().dayOfYear().remainder(this.iCutoverMillis) == 0 ? fq4.o : fq4.E).h(withUTC()).f(stringBuffer, this.iCutoverMillis, null);
            } catch (IOException unused) {
            }
        }
        if (getMinimumDaysInFirstWeek() != 4) {
            stringBuffer.append(",mdfw=");
            stringBuffer.append(getMinimumDaysInFirstWeek());
        }
        stringBuffer.append(']');
        return stringBuffer.toString();
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public r61 withUTC() {
        return withZone(DateTimeZone.UTC);
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public r61 withZone(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        return dateTimeZone == getZone() ? this : getInstance(dateTimeZone, this.iCutoverInstant, getMinimumDaysInFirstWeek());
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class LinkedDurationField extends DecoratedDurationField {
        private static final long serialVersionUID = 4097975388007713084L;
        private final e iField;

        public LinkedDurationField(f33 f33Var, e eVar) {
            super(f33Var, f33Var.getType());
            this.iField = eVar;
        }

        @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
        public long add(long j, int i2) {
            return this.iField.add(j, i2);
        }

        @Override // org.joda.time.field.BaseDurationField, defpackage.f33
        public int getDifference(long j, long j2) {
            return this.iField.getDifference(j, j2);
        }

        @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
        public long getDifferenceAsLong(long j, long j2) {
            return this.iField.getDifferenceAsLong(j, j2);
        }

        @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
        public long add(long j, long j2) {
            return this.iField.add(j, j2);
        }
    }

    private GJChronology(r61 r61Var, JulianChronology julianChronology, GregorianChronology gregorianChronology, Instant instant) {
        super(r61Var, new Object[]{julianChronology, gregorianChronology, instant});
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, defpackage.r61
    public long getDateTimeMillis(int i2, int i3, int i4, int i5) throws IllegalArgumentException {
        r61 base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i2, i3, i4, i5);
        }
        long dateTimeMillis = this.iGregorianChronology.getDateTimeMillis(i2, i3, i4, i5);
        if (dateTimeMillis >= this.iCutoverMillis) {
            return dateTimeMillis;
        }
        long dateTimeMillis2 = this.iJulianChronology.getDateTimeMillis(i2, i3, i4, i5);
        if (dateTimeMillis2 < this.iCutoverMillis) {
            return dateTimeMillis2;
        }
        zg0.p("Specified date does not exist");
        return 0L;
    }

    public static GJChronology getInstance(DateTimeZone dateTimeZone) {
        return getInstance(dateTimeZone, DEFAULT_CUTOVER, 4);
    }

    public static GJChronology getInstance(DateTimeZone dateTimeZone, rm8 rm8Var) {
        return getInstance(dateTimeZone, rm8Var, 4);
    }

    public static GJChronology getInstance() {
        return getInstance(DateTimeZone.getDefault(), DEFAULT_CUTOVER, 4);
    }

    public static GJChronology getInstance(DateTimeZone dateTimeZone, long j, int i2) {
        return getInstance(dateTimeZone, j == DEFAULT_CUTOVER.getMillis() ? null : new Instant(j), i2);
    }
}
