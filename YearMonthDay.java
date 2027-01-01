package org.joda.time;

import defpackage.dv9;
import defpackage.fq4;
import defpackage.i2;
import defpackage.j32;
import defpackage.l2c;
import defpackage.q22;
import defpackage.r61;
import defpackage.xm8;
import defpackage.yk7;
import defpackage.zg0;
import defpackage.zm8;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.base.BasePartial;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class YearMonthDay extends BasePartial implements Serializable {
    public static final int DAY_OF_MONTH = 2;
    private static final DateTimeFieldType[] FIELD_TYPES = {DateTimeFieldType.year(), DateTimeFieldType.monthOfYear(), DateTimeFieldType.dayOfMonth()};
    public static final int MONTH_OF_YEAR = 1;
    public static final int YEAR = 0;
    private static final long serialVersionUID = 797544782896179L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YearMonthDay(Object obj, r61 r61Var) {
        super(obj, r61Var == null ? ISOChronology.getInstance() : r61Var, fq4.f0);
        AtomicReference atomicReference = j32.a;
    }

    public static YearMonthDay fromCalendarFields(Calendar calendar) {
        if (calendar != null) {
            return new YearMonthDay(calendar.get(1), calendar.get(2) + 1, calendar.get(5));
        }
        zg0.p("The calendar must not be null");
        return null;
    }

    public static YearMonthDay fromDateFields(Date date) {
        if (date != null) {
            return new YearMonthDay(date.getYear() + 1900, date.getMonth() + 1, date.getDate());
        }
        zg0.p("The date must not be null");
        return null;
    }

    public Property dayOfMonth() {
        return new Property(this, 2);
    }

    public int getDayOfMonth() {
        return getValue(2);
    }

    @Override // defpackage.h2
    public q22 getField(int i2, r61 r61Var) {
        if (i2 == 0) {
            return r61Var.year();
        }
        if (i2 == 1) {
            return r61Var.monthOfYear();
        }
        if (i2 == 2) {
            return r61Var.dayOfMonth();
        }
        l2c.i(dv9.h("Invalid index: ", i2));
        return null;
    }

    @Override // defpackage.h2, defpackage.xm8
    public DateTimeFieldType getFieldType(int i2) {
        return FIELD_TYPES[i2];
    }

    @Override // defpackage.h2
    public DateTimeFieldType[] getFieldTypes() {
        return (DateTimeFieldType[]) FIELD_TYPES.clone();
    }

    public int getMonthOfYear() {
        return getValue(1);
    }

    public int getYear() {
        return getValue(0);
    }

    public YearMonthDay minus(zm8 zm8Var) {
        return withPeriodAdded(zm8Var, -1);
    }

    public YearMonthDay minusDays(int i2) {
        return withFieldAdded(DurationFieldType.days(), yk7.Y(i2));
    }

    public YearMonthDay minusMonths(int i2) {
        return withFieldAdded(DurationFieldType.months(), yk7.Y(i2));
    }

    public YearMonthDay minusYears(int i2) {
        return withFieldAdded(DurationFieldType.years(), yk7.Y(i2));
    }

    public Property monthOfYear() {
        return new Property(this, 1);
    }

    public YearMonthDay plus(zm8 zm8Var) {
        return withPeriodAdded(zm8Var, 1);
    }

    public YearMonthDay plusDays(int i2) {
        return withFieldAdded(DurationFieldType.days(), i2);
    }

    public YearMonthDay plusMonths(int i2) {
        return withFieldAdded(DurationFieldType.months(), i2);
    }

    public YearMonthDay plusYears(int i2) {
        return withFieldAdded(DurationFieldType.years(), i2);
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        return new Property(this, indexOfSupported(dateTimeFieldType));
    }

    @Override // org.joda.time.base.BasePartial, defpackage.xm8
    public int size() {
        return 3;
    }

    public DateMidnight toDateMidnight(DateTimeZone dateTimeZone) {
        return new DateMidnight(getYear(), getMonthOfYear(), getDayOfMonth(), getChronology().withZone(dateTimeZone));
    }

    public DateTime toDateTime(TimeOfDay timeOfDay, DateTimeZone dateTimeZone) {
        r61 r61VarWithZone = getChronology().withZone(dateTimeZone);
        AtomicReference atomicReference = j32.a;
        long j = r61VarWithZone.set(this, System.currentTimeMillis());
        if (timeOfDay != null) {
            j = r61VarWithZone.set(timeOfDay, j);
        }
        return new DateTime(j, r61VarWithZone);
    }

    public DateTime toDateTimeAtCurrentTime(DateTimeZone dateTimeZone) {
        r61 r61VarWithZone = getChronology().withZone(dateTimeZone);
        AtomicReference atomicReference = j32.a;
        return new DateTime(r61VarWithZone.set(this, System.currentTimeMillis()), r61VarWithZone);
    }

    public DateTime toDateTimeAtMidnight(DateTimeZone dateTimeZone) {
        return new DateTime(getYear(), getMonthOfYear(), getDayOfMonth(), 0, 0, 0, 0, getChronology().withZone(dateTimeZone));
    }

    public Interval toInterval(DateTimeZone dateTimeZone) {
        AtomicReference atomicReference = j32.a;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        return toDateMidnight(dateTimeZone).toInterval();
    }

    public LocalDate toLocalDate() {
        return new LocalDate(getYear(), getMonthOfYear(), getDayOfMonth(), getChronology());
    }

    public String toString() {
        return fq4.o.e(this);
    }

    public YearMonthDay withChronologyRetainFields(r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        if (r61Var == null) {
            r61Var = ISOChronology.getInstance();
        }
        r61 r61VarWithUTC = r61Var.withUTC();
        if (r61VarWithUTC == getChronology()) {
            return this;
        }
        YearMonthDay yearMonthDay = new YearMonthDay(this, r61VarWithUTC);
        r61VarWithUTC.validate(yearMonthDay, getValues());
        return yearMonthDay;
    }

    public YearMonthDay withDayOfMonth(int i2) {
        return new YearMonthDay(this, getChronology().dayOfMonth().set(this, 2, getValues(), i2));
    }

    public YearMonthDay withField(DateTimeFieldType dateTimeFieldType, int i2) {
        int iIndexOfSupported = indexOfSupported(dateTimeFieldType);
        if (i2 == getValue(iIndexOfSupported)) {
            return this;
        }
        return new YearMonthDay(this, getField(iIndexOfSupported).set(this, iIndexOfSupported, getValues(), i2));
    }

    public YearMonthDay withFieldAdded(DurationFieldType durationFieldType, int i2) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i2 == 0) {
            return this;
        }
        return new YearMonthDay(this, getField(iIndexOfSupported).add(this, iIndexOfSupported, getValues(), i2));
    }

    public YearMonthDay withMonthOfYear(int i2) {
        return new YearMonthDay(this, getChronology().monthOfYear().set(this, 1, getValues(), i2));
    }

    public YearMonthDay withPeriodAdded(zm8 zm8Var, int i2) {
        if (zm8Var == null || i2 == 0) {
            return this;
        }
        int[] values = getValues();
        for (int i3 = 0; i3 < zm8Var.size(); i3++) {
            int iIndexOf = indexOf(zm8Var.getFieldType(i3));
            if (iIndexOf >= 0) {
                values = getField(iIndexOf).add(this, iIndexOf, values, yk7.V(zm8Var.getValue(i3), i2));
            }
        }
        return new YearMonthDay(this, values);
    }

    public YearMonthDay withYear(int i2) {
        return new YearMonthDay(this, getChronology().year().set(this, 0, getValues(), i2));
    }

    public Property year() {
        return new Property(this, 0);
    }

    public YearMonthDay(DateTimeZone dateTimeZone) {
        super(ISOChronology.getInstance(dateTimeZone));
    }

    public YearMonthDay(r61 r61Var) {
        super(r61Var);
    }

    public YearMonthDay(long j) {
        super(j);
    }

    public YearMonthDay(long j, r61 r61Var) {
        super(j, r61Var);
    }

    public Interval toInterval() {
        return toInterval(null);
    }

    public YearMonthDay() {
    }

    public YearMonthDay(int i2, int i3, int i4) {
        this(i2, i3, i4, null);
    }

    public YearMonthDay(int i2, int i3, int i4, r61 r61Var) {
        super(new int[]{i2, i3, i4}, r61Var);
    }

    public YearMonthDay(YearMonthDay yearMonthDay, int[] iArr) {
        super(yearMonthDay, iArr);
    }

    public YearMonthDay(YearMonthDay yearMonthDay, r61 r61Var) {
        super((BasePartial) yearMonthDay, r61Var);
    }

    public YearMonthDay(Object obj) {
        super(obj, null, fq4.f0);
    }

    public DateTime toDateTimeAtCurrentTime() {
        return toDateTimeAtCurrentTime(null);
    }

    public DateMidnight toDateMidnight() {
        return toDateMidnight(null);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Deprecated
    public static class Property extends i2 implements Serializable {
        private static final long serialVersionUID = 5727734012190224363L;
        private final int iFieldIndex;
        private final YearMonthDay iYearMonthDay;

        public Property(YearMonthDay yearMonthDay, int i2) {
            this.iYearMonthDay = yearMonthDay;
            this.iFieldIndex = i2;
        }

        public YearMonthDay addToCopy(int i2) {
            return new YearMonthDay(this.iYearMonthDay, getField().add(this.iYearMonthDay, this.iFieldIndex, this.iYearMonthDay.getValues(), i2));
        }

        public YearMonthDay addWrapFieldToCopy(int i2) {
            return new YearMonthDay(this.iYearMonthDay, getField().addWrapField(this.iYearMonthDay, this.iFieldIndex, this.iYearMonthDay.getValues(), i2));
        }

        @Override // defpackage.i2
        public int get() {
            return this.iYearMonthDay.getValue(this.iFieldIndex);
        }

        @Override // defpackage.i2
        public q22 getField() {
            return this.iYearMonthDay.getField(this.iFieldIndex);
        }

        @Override // defpackage.i2
        public xm8 getReadablePartial() {
            return this.iYearMonthDay;
        }

        public YearMonthDay getYearMonthDay() {
            return this.iYearMonthDay;
        }

        public YearMonthDay setCopy(String str, Locale locale) {
            return new YearMonthDay(this.iYearMonthDay, getField().set(this.iYearMonthDay, this.iFieldIndex, this.iYearMonthDay.getValues(), str, locale));
        }

        public YearMonthDay withMaximumValue() {
            return setCopy(getMaximumValue());
        }

        public YearMonthDay withMinimumValue() {
            return setCopy(getMinimumValue());
        }

        public YearMonthDay setCopy(int i2) {
            return new YearMonthDay(this.iYearMonthDay, getField().set(this.iYearMonthDay, this.iFieldIndex, this.iYearMonthDay.getValues(), i2));
        }

        public YearMonthDay setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public DateTime toDateTime(TimeOfDay timeOfDay) {
        return toDateTime(timeOfDay, null);
    }

    public DateTime toDateTimeAtMidnight() {
        return toDateTimeAtMidnight(null);
    }
}
