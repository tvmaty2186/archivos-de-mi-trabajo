package org.joda.time;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import defpackage.do7;
import defpackage.j32;
import defpackage.pm8;
import defpackage.r61;
import defpackage.rm8;
import defpackage.w34;
import defpackage.xm8;
import defpackage.yk7;
import defpackage.yz0;
import defpackage.zg0;
import defpackage.zm8;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.convert.FromString;
import org.joda.time.base.BasePeriod;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class Period extends BasePeriod implements Serializable {
    public static final Period ZERO = new Period();
    private static final long serialVersionUID = 741052353876488155L;

    public Period(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        super(i2, i3, i4, i5, i6, i7, i8, i9, PeriodType.standard());
    }

    private void checkYearsAndMonths(String str) {
        if (getMonths() != 0) {
            zg0.v(yz0.h("Cannot convert to ", str, " as this period contains months and months vary in length"));
        } else {
            if (getYears() == 0) {
                return;
            }
            zg0.v(yz0.h("Cannot convert to ", str, " as this period contains years and years vary in length"));
        }
    }

    public static Period days(int i2) {
        return new Period(new int[]{0, 0, 0, i2, 0, 0, 0, 0}, PeriodType.standard());
    }

    public static Period fieldDifference(xm8 xm8Var, xm8 xm8Var2) {
        if (xm8Var == null || xm8Var2 == null) {
            zg0.p("ReadablePartial objects must not be null");
            return null;
        }
        if (xm8Var.size() != xm8Var2.size()) {
            zg0.p("ReadablePartial objects must have the same set of fields");
            return null;
        }
        DurationFieldType[] durationFieldTypeArr = new DurationFieldType[xm8Var.size()];
        int[] iArr = new int[xm8Var.size()];
        int size = xm8Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (xm8Var.getFieldType(i2) != xm8Var2.getFieldType(i2)) {
                zg0.p("ReadablePartial objects must have the same set of fields");
                return null;
            }
            DurationFieldType durationType = xm8Var.getFieldType(i2).getDurationType();
            durationFieldTypeArr[i2] = durationType;
            if (i2 > 0 && durationFieldTypeArr[i2 - 1].equals(durationType)) {
                zg0.p("ReadablePartial objects must not have overlapping fields");
                return null;
            }
            iArr[i2] = xm8Var2.getValue(i2) - xm8Var.getValue(i2);
        }
        return new Period(iArr, PeriodType.forFields(durationFieldTypeArr));
    }

    public static Period hours(int i2) {
        return new Period(new int[]{0, 0, 0, 0, i2, 0, 0, 0}, PeriodType.standard());
    }

    public static Period millis(int i2) {
        return new Period(new int[]{0, 0, 0, 0, 0, 0, 0, i2}, PeriodType.standard());
    }

    public static Period minutes(int i2) {
        return new Period(new int[]{0, 0, 0, 0, 0, i2, 0, 0}, PeriodType.standard());
    }

    public static Period months(int i2) {
        return new Period(new int[]{0, i2, 0, 0, 0, 0, 0, 0}, PeriodType.standard());
    }

    @FromString
    public static Period parse(String str) {
        return parse(str, w34.R());
    }

    public static Period seconds(int i2) {
        return new Period(new int[]{0, 0, 0, 0, 0, 0, i2, 0}, PeriodType.standard());
    }

    public static Period weeks(int i2) {
        return new Period(new int[]{0, 0, i2, 0, 0, 0, 0, 0}, PeriodType.standard());
    }

    public static Period years(int i2) {
        return new Period(new int[]{i2, 0, 0, 0, 0, 0, 0, 0}, PeriodType.standard());
    }

    public int getDays() {
        return getPeriodType().getIndexedField(this, PeriodType.DAY_INDEX);
    }

    public int getHours() {
        return getPeriodType().getIndexedField(this, PeriodType.HOUR_INDEX);
    }

    public int getMillis() {
        return getPeriodType().getIndexedField(this, PeriodType.MILLI_INDEX);
    }

    public int getMinutes() {
        return getPeriodType().getIndexedField(this, PeriodType.MINUTE_INDEX);
    }

    public int getMonths() {
        return getPeriodType().getIndexedField(this, PeriodType.MONTH_INDEX);
    }

    public int getSeconds() {
        return getPeriodType().getIndexedField(this, PeriodType.SECOND_INDEX);
    }

    public int getWeeks() {
        return getPeriodType().getIndexedField(this, PeriodType.WEEK_INDEX);
    }

    public int getYears() {
        return getPeriodType().getIndexedField(this, PeriodType.YEAR_INDEX);
    }

    public Period minus(zm8 zm8Var) {
        if (zm8Var == null) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.YEAR_INDEX, values, -zm8Var.get(DurationFieldType.YEARS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MONTH_INDEX, values, -zm8Var.get(DurationFieldType.MONTHS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.WEEK_INDEX, values, -zm8Var.get(DurationFieldType.WEEKS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.DAY_INDEX, values, -zm8Var.get(DurationFieldType.DAYS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.HOUR_INDEX, values, -zm8Var.get(DurationFieldType.HOURS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MINUTE_INDEX, values, -zm8Var.get(DurationFieldType.MINUTES_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.SECOND_INDEX, values, -zm8Var.get(DurationFieldType.SECONDS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MILLI_INDEX, values, -zm8Var.get(DurationFieldType.MILLIS_TYPE));
        return new Period(values, getPeriodType());
    }

    public Period minusDays(int i2) {
        return plusDays(-i2);
    }

    public Period minusHours(int i2) {
        return plusHours(-i2);
    }

    public Period minusMillis(int i2) {
        return plusMillis(-i2);
    }

    public Period minusMinutes(int i2) {
        return plusMinutes(-i2);
    }

    public Period minusMonths(int i2) {
        return plusMonths(-i2);
    }

    public Period minusSeconds(int i2) {
        return plusSeconds(-i2);
    }

    public Period minusWeeks(int i2) {
        return plusWeeks(-i2);
    }

    public Period minusYears(int i2) {
        return plusYears(-i2);
    }

    public Period multipliedBy(int i2) {
        if (this == ZERO || i2 == 1) {
            return this;
        }
        int[] values = getValues();
        for (int i3 = 0; i3 < values.length; i3++) {
            values[i3] = yk7.V(values[i3], i2);
        }
        return new Period(values, getPeriodType());
    }

    public Period negated() {
        return multipliedBy(-1);
    }

    public Period normalizedStandard(PeriodType periodType) {
        AtomicReference atomicReference = j32.a;
        if (periodType == null) {
            periodType = PeriodType.standard();
        }
        Period period = new Period((((long) getWeeks()) * 604800000) + (((long) getDays()) * 86400000) + (((long) getHours()) * 3600000) + (((long) getMinutes()) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + (((long) getSeconds()) * 1000) + ((long) getMillis()), periodType, ISOChronology.getInstanceUTC());
        int years = getYears();
        int months = getMonths();
        if (years == 0 && months == 0) {
            return period;
        }
        long j = (((long) years) * 12) + ((long) months);
        if (periodType.isSupported(DurationFieldType.YEARS_TYPE)) {
            int iA0 = yk7.a0(j / 12);
            period = period.withYears(iA0);
            j -= ((long) iA0) * 12;
        }
        if (periodType.isSupported(DurationFieldType.MONTHS_TYPE)) {
            int iA1 = yk7.a0(j);
            period = period.withMonths(iA1);
            j -= (long) iA1;
        }
        if (j == 0) {
            return period;
        }
        throw new UnsupportedOperationException("Unable to normalize as PeriodType is missing either years or months but period has a month/year amount: " + toString());
    }

    public Period plus(zm8 zm8Var) {
        if (zm8Var == null) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.YEAR_INDEX, values, zm8Var.get(DurationFieldType.YEARS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MONTH_INDEX, values, zm8Var.get(DurationFieldType.MONTHS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.WEEK_INDEX, values, zm8Var.get(DurationFieldType.WEEKS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.DAY_INDEX, values, zm8Var.get(DurationFieldType.DAYS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.HOUR_INDEX, values, zm8Var.get(DurationFieldType.HOURS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MINUTE_INDEX, values, zm8Var.get(DurationFieldType.MINUTES_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.SECOND_INDEX, values, zm8Var.get(DurationFieldType.SECONDS_TYPE));
        getPeriodType().addIndexedField(this, PeriodType.MILLI_INDEX, values, zm8Var.get(DurationFieldType.MILLIS_TYPE));
        return new Period(values, getPeriodType());
    }

    public Period plusDays(int i2) {
        if (i2 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.DAY_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Period plusHours(int i2) {
        if (i2 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.HOUR_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Period plusMillis(int i2) {
        if (i2 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.MILLI_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Period plusMinutes(int i2) {
        if (i2 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.MINUTE_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Period plusMonths(int i2) {
        if (i2 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.MONTH_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Period plusSeconds(int i2) {
        if (i2 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.SECOND_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Period plusWeeks(int i2) {
        if (i2 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.WEEK_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Period plusYears(int i2) {
        if (i2 == 0) {
            return this;
        }
        int[] values = getValues();
        getPeriodType().addIndexedField(this, PeriodType.YEAR_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Days toStandardDays() {
        checkYearsAndMonths("Days");
        return Days.days(yk7.a0(yk7.U(yk7.U(((((long) getHours()) * 3600000) + ((((long) getMinutes()) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + ((((long) getSeconds()) * 1000) + ((long) getMillis())))) / 86400000, getDays()), ((long) getWeeks()) * 7)));
    }

    public Duration toStandardDuration() {
        checkYearsAndMonths("Duration");
        return new Duration((((long) getWeeks()) * 604800000) + (((long) getDays()) * 86400000) + (((long) getHours()) * 3600000) + (((long) getMinutes()) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + (((long) getSeconds()) * 1000) + ((long) getMillis()));
    }

    public Hours toStandardHours() {
        checkYearsAndMonths("Hours");
        return Hours.hours(yk7.a0(yk7.U(yk7.U(yk7.U(((((long) getMinutes()) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + ((((long) getSeconds()) * 1000) + ((long) getMillis()))) / 3600000, getHours()), ((long) getDays()) * 24), ((long) getWeeks()) * 168)));
    }

    public Minutes toStandardMinutes() {
        checkYearsAndMonths("Minutes");
        return Minutes.minutes(yk7.a0(yk7.U(yk7.U(yk7.U(yk7.U(((((long) getSeconds()) * 1000) + ((long) getMillis())) / ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, getMinutes()), ((long) getHours()) * 60), ((long) getDays()) * 1440), ((long) getWeeks()) * 10080)));
    }

    public Seconds toStandardSeconds() {
        checkYearsAndMonths("Seconds");
        return Seconds.seconds(yk7.a0(yk7.U(yk7.U(yk7.U(yk7.U(yk7.U(getMillis() / 1000, getSeconds()), ((long) getMinutes()) * 60), ((long) getHours()) * 3600), ((long) getDays()) * 86400), ((long) getWeeks()) * 604800)));
    }

    public Weeks toStandardWeeks() {
        checkYearsAndMonths("Weeks");
        return Weeks.weeks(yk7.a0((((((long) getDays()) * 86400000) + ((((long) getHours()) * 3600000) + ((((long) getMinutes()) * ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS) + ((((long) getSeconds()) * 1000) + ((long) getMillis()))))) / 604800000) + ((long) getWeeks())));
    }

    public Period withDays(int i2) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.DAY_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Period withField(DurationFieldType durationFieldType, int i2) {
        if (durationFieldType == null) {
            zg0.p("Field must not be null");
            return null;
        }
        int[] values = getValues();
        super.setFieldInto(values, durationFieldType, i2);
        return new Period(values, getPeriodType());
    }

    public Period withFieldAdded(DurationFieldType durationFieldType, int i2) {
        if (durationFieldType == null) {
            zg0.p("Field must not be null");
            return null;
        }
        if (i2 == 0) {
            return this;
        }
        int[] values = getValues();
        super.addFieldInto(values, durationFieldType, i2);
        return new Period(values, getPeriodType());
    }

    public Period withFields(zm8 zm8Var) {
        return zm8Var == null ? this : new Period(super.mergePeriodInto(getValues(), zm8Var), getPeriodType());
    }

    public Period withHours(int i2) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.HOUR_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Period withMillis(int i2) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.MILLI_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Period withMinutes(int i2) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.MINUTE_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Period withMonths(int i2) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.MONTH_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Period withPeriodType(PeriodType periodType) {
        AtomicReference atomicReference = j32.a;
        if (periodType == null) {
            periodType = PeriodType.standard();
        }
        return periodType.equals(getPeriodType()) ? this : new Period(this, periodType);
    }

    public Period withSeconds(int i2) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.SECOND_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Period withWeeks(int i2) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.WEEK_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public Period withYears(int i2) {
        int[] values = getValues();
        getPeriodType().setIndexedField(this, PeriodType.YEAR_INDEX, values, i2);
        return new Period(values, getPeriodType());
    }

    public static Period parse(String str, do7 do7Var) {
        return do7Var.b(str);
    }

    @Override // defpackage.j2
    public Period toPeriod() {
        return this;
    }

    public Period(int i2, int i3, int i4, int i5) {
        super(0, 0, 0, 0, i2, i3, i4, i5, PeriodType.standard());
    }

    public Period() {
        super(0L, (PeriodType) null, (r61) null);
    }

    public Period(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, PeriodType periodType) {
        super(i2, i3, i4, i5, i6, i7, i8, i9, periodType);
    }

    public Period(long j) {
        super(j);
    }

    public Period(long j, PeriodType periodType) {
        super(j, periodType, (r61) null);
    }

    public Period(long j, r61 r61Var) {
        super(j, (PeriodType) null, r61Var);
    }

    public Period(long j, PeriodType periodType, r61 r61Var) {
        super(j, periodType, r61Var);
    }

    public Period(long j, long j2) {
        super(j, j2, null, null);
    }

    public Period(long j, long j2, PeriodType periodType) {
        super(j, j2, periodType, null);
    }

    public Period(long j, long j2, r61 r61Var) {
        super(j, j2, null, r61Var);
    }

    public Period(long j, long j2, PeriodType periodType, r61 r61Var) {
        super(j, j2, periodType, r61Var);
    }

    public Period(rm8 rm8Var, rm8 rm8Var2) {
        super(rm8Var, rm8Var2, (PeriodType) null);
    }

    public Period(rm8 rm8Var, rm8 rm8Var2, PeriodType periodType) {
        super(rm8Var, rm8Var2, periodType);
    }

    public Period(xm8 xm8Var, xm8 xm8Var2) {
        super(xm8Var, xm8Var2, (PeriodType) null);
    }

    public Period(xm8 xm8Var, xm8 xm8Var2, PeriodType periodType) {
        super(xm8Var, xm8Var2, periodType);
    }

    public Period(rm8 rm8Var, pm8 pm8Var) {
        super(rm8Var, pm8Var, (PeriodType) null);
    }

    public Period(rm8 rm8Var, pm8 pm8Var, PeriodType periodType) {
        super(rm8Var, pm8Var, periodType);
    }

    public Period(pm8 pm8Var, rm8 rm8Var) {
        super(pm8Var, rm8Var, (PeriodType) null);
    }

    public Period(pm8 pm8Var, rm8 rm8Var, PeriodType periodType) {
        super(pm8Var, rm8Var, periodType);
    }

    public Period(Object obj) {
        super(obj, (PeriodType) null, (r61) null);
    }

    public Period(Object obj, PeriodType periodType) {
        super(obj, periodType, (r61) null);
    }

    public Period(Object obj, r61 r61Var) {
        super(obj, (PeriodType) null, r61Var);
    }

    public Period(Object obj, PeriodType periodType, r61 r61Var) {
        super(obj, periodType, r61Var);
    }

    private Period(int[] iArr, PeriodType periodType) {
        super(iArr, periodType);
    }

    public Period normalizedStandard() {
        return normalizedStandard(PeriodType.standard());
    }
}
