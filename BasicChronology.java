package org.joda.time.chrono;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import defpackage.dv9;
import defpackage.f33;
import defpackage.g48;
import defpackage.i64;
import defpackage.jl5;
import defpackage.kx2;
import defpackage.q22;
import defpackage.r61;
import defpackage.rr8;
import defpackage.swb;
import defpackage.wc7;
import defpackage.wz;
import defpackage.xh0;
import defpackage.yk7;
import defpackage.zg0;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.field.MillisDurationField;
import org.joda.time.field.PreciseDurationField;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
abstract class BasicChronology extends AssembledChronology {
    private static final int CACHE_MASK = 1023;
    private static final int CACHE_SIZE = 1024;
    private static final q22 cClockhourOfDayField;
    private static final q22 cClockhourOfHalfdayField;
    private static final f33 cDaysField;
    private static final q22 cHalfdayOfDayField;
    private static final f33 cHalfdaysField;
    private static final q22 cHourOfDayField;
    private static final q22 cHourOfHalfdayField;
    private static final f33 cHoursField;
    private static final f33 cMillisField;
    private static final q22 cMillisOfDayField;
    private static final q22 cMillisOfSecondField;
    private static final q22 cMinuteOfDayField;
    private static final q22 cMinuteOfHourField;
    private static final f33 cMinutesField;
    private static final q22 cSecondOfDayField;
    private static final q22 cSecondOfMinuteField;
    private static final f33 cSecondsField;
    private static final f33 cWeeksField;
    private static final long serialVersionUID = 8283225332206808863L;
    private final int iMinDaysInFirstWeek;
    private final transient xh0[] iYearInfoCache;

    static {
        f33 f33Var = MillisDurationField.INSTANCE;
        cMillisField = f33Var;
        PreciseDurationField preciseDurationField = new PreciseDurationField(DurationFieldType.seconds(), 1000L);
        cSecondsField = preciseDurationField;
        PreciseDurationField preciseDurationField2 = new PreciseDurationField(DurationFieldType.minutes(), ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        cMinutesField = preciseDurationField2;
        PreciseDurationField preciseDurationField3 = new PreciseDurationField(DurationFieldType.hours(), 3600000L);
        cHoursField = preciseDurationField3;
        PreciseDurationField preciseDurationField4 = new PreciseDurationField(DurationFieldType.halfdays(), 43200000L);
        cHalfdaysField = preciseDurationField4;
        PreciseDurationField preciseDurationField5 = new PreciseDurationField(DurationFieldType.days(), 86400000L);
        cDaysField = preciseDurationField5;
        cWeeksField = new PreciseDurationField(DurationFieldType.weeks(), 604800000L);
        cMillisOfSecondField = new g48(DateTimeFieldType.millisOfSecond(), f33Var, preciseDurationField);
        cMillisOfDayField = new g48(DateTimeFieldType.millisOfDay(), f33Var, preciseDurationField5);
        cSecondOfMinuteField = new g48(DateTimeFieldType.secondOfMinute(), preciseDurationField, preciseDurationField2);
        cSecondOfDayField = new g48(DateTimeFieldType.secondOfDay(), preciseDurationField, preciseDurationField5);
        cMinuteOfHourField = new g48(DateTimeFieldType.minuteOfHour(), preciseDurationField2, preciseDurationField3);
        cMinuteOfDayField = new g48(DateTimeFieldType.minuteOfDay(), preciseDurationField2, preciseDurationField5);
        g48 g48Var = new g48(DateTimeFieldType.hourOfDay(), preciseDurationField3, preciseDurationField5);
        cHourOfDayField = g48Var;
        g48 g48Var2 = new g48(DateTimeFieldType.hourOfHalfday(), preciseDurationField3, preciseDurationField4);
        cHourOfHalfdayField = g48Var2;
        cClockhourOfDayField = new swb(g48Var, DateTimeFieldType.clockhourOfDay());
        cClockhourOfHalfdayField = new swb(g48Var2, DateTimeFieldType.clockhourOfHalfday());
        cHalfdayOfDayField = new a(DateTimeFieldType.halfdayOfDay(), cHalfdaysField, cDaysField);
    }

    public BasicChronology(r61 r61Var, Object obj, int i2) {
        super(r61Var, obj);
        this.iYearInfoCache = new xh0[1024];
        if (i2 < 1 || i2 > 7) {
            zg0.p(dv9.h("Invalid min days in first week: ", i2));
            throw null;
        }
        this.iMinDaysInFirstWeek = i2;
    }

    public final long a(int i2, int i3, int i4, int i5) {
        long dateMidnightMillis = getDateMidnightMillis(i2, i3, i4);
        if (dateMidnightMillis == Long.MIN_VALUE) {
            dateMidnightMillis = getDateMidnightMillis(i2, i3, i4 + 1);
            i5 -= 86400000;
        }
        long j = ((long) i5) + dateMidnightMillis;
        if (j < 0 && dateMidnightMillis > 0) {
            return Long.MAX_VALUE;
        }
        if (j <= 0 || dateMidnightMillis >= 0) {
            return j;
        }
        return Long.MIN_VALUE;
    }

    @Override // org.joda.time.chrono.AssembledChronology
    public void assemble(wz wzVar) {
        wzVar.a = cMillisField;
        wzVar.b = cSecondsField;
        wzVar.c = cMinutesField;
        wzVar.d = cHoursField;
        wzVar.e = cHalfdaysField;
        wzVar.f = cDaysField;
        wzVar.g = cWeeksField;
        wzVar.m = cMillisOfSecondField;
        wzVar.n = cMillisOfDayField;
        wzVar.o = cSecondOfMinuteField;
        wzVar.p = cSecondOfDayField;
        wzVar.q = cMinuteOfHourField;
        wzVar.r = cMinuteOfDayField;
        wzVar.s = cHourOfDayField;
        wzVar.u = cHourOfHalfdayField;
        wzVar.t = cClockhourOfDayField;
        wzVar.v = cClockhourOfHalfdayField;
        wzVar.w = cHalfdayOfDayField;
        d dVar = new d(this, 1);
        wzVar.E = dVar;
        g gVar = new g(dVar, this);
        wzVar.F = gVar;
        wc7 wc7Var = new wc7(gVar, 99);
        kx2 kx2Var = new kx2(wc7Var, wc7Var.b.getRangeDurationField(), DateTimeFieldType.centuryOfEra());
        wzVar.H = kx2Var;
        wzVar.k = kx2Var.d;
        wzVar.G = new wc7(new rr8(kx2Var), DateTimeFieldType.yearOfCentury(), 1);
        wzVar.I = new f(this);
        wzVar.x = new b(this, wzVar.f, 3);
        wzVar.y = new b(this, wzVar.f, 0);
        wzVar.z = new b(this, wzVar.f, 1);
        wzVar.D = new i64(this, 2);
        wzVar.B = new d(this, 0);
        wzVar.A = new b(this, wzVar.g, 2);
        wzVar.C = new wc7(new rr8(wzVar.B, wzVar.k, DateTimeFieldType.weekyearOfCentury()), DateTimeFieldType.weekyearOfCentury(), 1);
        wzVar.j = wzVar.E.getDurationField();
        wzVar.f4528i = wzVar.D.getDurationField();
        wzVar.f4527h = wzVar.B.getDurationField();
    }

    public abstract long calculateFirstDayOfYearMillis(int i2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            BasicChronology basicChronology = (BasicChronology) obj;
            if (getMinimumDaysInFirstWeek() == basicChronology.getMinimumDaysInFirstWeek() && getZone().equals(basicChronology.getZone())) {
                return true;
            }
        }
        return false;
    }

    public abstract long getApproxMillisAtEpochDividedByTwo();

    public abstract long getAverageMillisPerMonth();

    public abstract long getAverageMillisPerYear();

    public abstract long getAverageMillisPerYearDividedByTwo();

    public long getDateMidnightMillis(int i2, int i3, int i4) {
        yk7.j0(DateTimeFieldType.year(), i2, getMinYear() - 1, getMaxYear() + 1);
        yk7.j0(DateTimeFieldType.monthOfYear(), i3, 1, getMaxMonth(i2));
        int daysInYearMonth = getDaysInYearMonth(i2, i3);
        if (i4 < 1 || i4 > daysInYearMonth) {
            throw new IllegalFieldValueException(DateTimeFieldType.dayOfMonth(), Integer.valueOf(i4), 1, Integer.valueOf(daysInYearMonth), jl5.e(i2, i3, "year: ", " month: "));
        }
        long yearMonthDayMillis = getYearMonthDayMillis(i2, i3, i4);
        if (yearMonthDayMillis < 0 && i2 == getMaxYear() + 1) {
            return Long.MAX_VALUE;
        }
        if (yearMonthDayMillis <= 0 || i2 != getMinYear() - 1) {
            return yearMonthDayMillis;
        }
        return Long.MIN_VALUE;
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, defpackage.r61
    public long getDateTimeMillis(int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws IllegalArgumentException {
        r61 base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i2, i3, i4, i5, i6, i7, i8);
        }
        yk7.j0(DateTimeFieldType.hourOfDay(), i5, 0, 23);
        yk7.j0(DateTimeFieldType.minuteOfHour(), i6, 0, 59);
        yk7.j0(DateTimeFieldType.secondOfMinute(), i7, 0, 59);
        yk7.j0(DateTimeFieldType.millisOfSecond(), i8, 0, 999);
        return a(i2, i3, i4, (int) ((((long) i7) * 1000) + (((long) i6) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + (((long) i5) * 3600000) + ((long) i8)));
    }

    public int getDayOfMonth(long j, int i2, int i3) {
        return ((int) ((j - (getYearMillis(i2) + getTotalMillisByYearMonth(i2, i3))) / 86400000)) + 1;
    }

    public int getDayOfWeek(long j) {
        long j2;
        if (j >= 0) {
            j2 = j / 86400000;
        } else {
            j2 = (j - 86399999) / 86400000;
            if (j2 < -3) {
                return ((int) ((j2 + 4) % 7)) + 7;
            }
        }
        return ((int) ((j2 + 3) % 7)) + 1;
    }

    public int getDayOfYear(long j, int i2) {
        return ((int) ((j - getYearMillis(i2)) / 86400000)) + 1;
    }

    public abstract int getDaysInMonthMax(int i2);

    public int getDaysInMonthMax(long j) {
        int year = getYear(j);
        return getDaysInYearMonth(year, getMonthOfYear(j, year));
    }

    public int getDaysInMonthMaxForSet(long j, int i2) {
        return getDaysInMonthMax(j);
    }

    public int getDaysInYear(int i2) {
        return isLeapYear(i2) ? 366 : 365;
    }

    public int getDaysInYearMax() {
        return 366;
    }

    public abstract int getDaysInYearMonth(int i2, int i3);

    public long getFirstWeekOfYearMillis(int i2) {
        long yearMillis = getYearMillis(i2);
        int dayOfWeek = getDayOfWeek(yearMillis);
        return dayOfWeek > 8 - this.iMinDaysInFirstWeek ? (((long) (8 - dayOfWeek)) * 86400000) + yearMillis : yearMillis - (((long) (dayOfWeek - 1)) * 86400000);
    }

    public int getMaxMonth(int i2) {
        return getMaxMonth();
    }

    public abstract int getMaxYear();

    public int getMillisOfDay(long j) {
        return j >= 0 ? (int) (j % 86400000) : ((int) ((j + 1) % 86400000)) + 86399999;
    }

    public abstract int getMinYear();

    public int getMinimumDaysInFirstWeek() {
        return this.iMinDaysInFirstWeek;
    }

    public int getMonthOfYear(long j) {
        return getMonthOfYear(j, getYear(j));
    }

    public abstract int getMonthOfYear(long j, int i2);

    public abstract long getTotalMillisByYearMonth(int i2, int i3);

    public int getWeekOfWeekyear(long j, int i2) {
        long firstWeekOfYearMillis = getFirstWeekOfYearMillis(i2);
        if (j < firstWeekOfYearMillis) {
            return getWeeksInYear(i2 - 1);
        }
        if (j >= getFirstWeekOfYearMillis(i2 + 1)) {
            return 1;
        }
        return ((int) ((j - firstWeekOfYearMillis) / 604800000)) + 1;
    }

    public int getWeeksInYear(int i2) {
        return (int) ((getFirstWeekOfYearMillis(i2 + 1) - getFirstWeekOfYearMillis(i2)) / 604800000);
    }

    public int getWeekyear(long j) {
        int year = getYear(j);
        int weekOfWeekyear = getWeekOfWeekyear(j, year);
        if (weekOfWeekyear == 1) {
            return getYear(j + 604800000);
        }
        return weekOfWeekyear > 51 ? getYear(j - 1209600000) : year;
    }

    public int getYear(long j) {
        long averageMillisPerYearDividedByTwo = getAverageMillisPerYearDividedByTwo();
        long approxMillisAtEpochDividedByTwo = (j >> 1) + getApproxMillisAtEpochDividedByTwo();
        if (approxMillisAtEpochDividedByTwo < 0) {
            approxMillisAtEpochDividedByTwo = (approxMillisAtEpochDividedByTwo - averageMillisPerYearDividedByTwo) + 1;
        }
        int i2 = (int) (approxMillisAtEpochDividedByTwo / averageMillisPerYearDividedByTwo);
        long yearMillis = getYearMillis(i2);
        long j2 = j - yearMillis;
        if (j2 < 0) {
            return i2 - 1;
        }
        if (j2 >= 31536000000L) {
            return yearMillis + (isLeapYear(i2) ? 31622400000L : 31536000000L) <= j ? i2 + 1 : i2;
        }
        return i2;
    }

    public abstract long getYearDifference(long j, long j2);

    public long getYearMillis(int i2) {
        xh0[] xh0VarArr = this.iYearInfoCache;
        int i3 = i2 & CACHE_MASK;
        xh0 xh0Var = xh0VarArr[i3];
        if (xh0Var == null || xh0Var.a != i2) {
            xh0Var = new xh0(i2, calculateFirstDayOfYearMillis(i2));
            this.iYearInfoCache[i3] = xh0Var;
        }
        return xh0Var.b;
    }

    public long getYearMonthDayMillis(int i2, int i3, int i4) {
        return (((long) (i4 - 1)) * 86400000) + getYearMillis(i2) + getTotalMillisByYearMonth(i2, i3);
    }

    public long getYearMonthMillis(int i2, int i3) {
        return getYearMillis(i2) + getTotalMillisByYearMonth(i2, i3);
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, defpackage.r61
    public DateTimeZone getZone() {
        r61 base = getBase();
        return base != null ? base.getZone() : DateTimeZone.UTC;
    }

    public int hashCode() {
        return getZone().hashCode() + (getClass().getName().hashCode() * 11) + getMinimumDaysInFirstWeek();
    }

    public boolean isLeapDay(long j) {
        return false;
    }

    public abstract boolean isLeapYear(int i2);

    public abstract long setYear(long j, int i2);

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public String toString() {
        StringBuilder sb = new StringBuilder(60);
        String name = getClass().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            name = name.substring(iLastIndexOf + 1);
        }
        sb.append(name);
        sb.append('[');
        DateTimeZone zone = getZone();
        if (zone != null) {
            sb.append(zone.getID());
        }
        if (getMinimumDaysInFirstWeek() != 4) {
            sb.append(",mdfw=");
            sb.append(getMinimumDaysInFirstWeek());
        }
        sb.append(']');
        return sb.toString();
    }

    public int getMaxMonth() {
        return 12;
    }

    public int getDayOfYear(long j) {
        return getDayOfYear(j, getYear(j));
    }

    public int getDaysInMonthMax() {
        return 31;
    }

    public int getDayOfMonth(long j, int i2) {
        return getDayOfMonth(j, i2, getMonthOfYear(j, i2));
    }

    public int getDayOfMonth(long j) {
        int year = getYear(j);
        return getDayOfMonth(j, year, getMonthOfYear(j, year));
    }

    public int getWeekOfWeekyear(long j) {
        return getWeekOfWeekyear(j, getYear(j));
    }

    @Override // org.joda.time.chrono.AssembledChronology, org.joda.time.chrono.BaseChronology, defpackage.r61
    public long getDateTimeMillis(int i2, int i3, int i4, int i5) throws IllegalArgumentException {
        r61 base = getBase();
        if (base != null) {
            return base.getDateTimeMillis(i2, i3, i4, i5);
        }
        yk7.j0(DateTimeFieldType.millisOfDay(), i5, 0, 86399999);
        return a(i2, i3, i4, i5);
    }
}
