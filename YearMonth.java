package org.joda.time;

import defpackage.dv9;
import defpackage.fq4;
import defpackage.i2;
import defpackage.j2b;
import defpackage.j32;
import defpackage.l2c;
import defpackage.q22;
import defpackage.r22;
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
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.base.BasePartial;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class YearMonth extends BasePartial implements Serializable {
    private static final DateTimeFieldType[] FIELD_TYPES = {DateTimeFieldType.year(), DateTimeFieldType.monthOfYear()};
    public static final int MONTH_OF_YEAR = 1;
    public static final int YEAR = 0;
    private static final long serialVersionUID = 797544782896179L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YearMonth(Object obj, r61 r61Var) {
        super(obj, r61Var == null ? ISOChronology.getInstance() : r61Var, fq4.b0);
        AtomicReference atomicReference = j32.a;
    }

    public static YearMonth fromCalendarFields(Calendar calendar) {
        if (calendar != null) {
            return new YearMonth(calendar.get(1), calendar.get(2) + 1);
        }
        zg0.p("The calendar must not be null");
        return null;
    }

    public static YearMonth fromDateFields(Date date) {
        if (date != null) {
            return new YearMonth(date.getYear() + 1900, date.getMonth() + 1);
        }
        zg0.p("The date must not be null");
        return null;
    }

    public static YearMonth now(DateTimeZone dateTimeZone) {
        if (dateTimeZone != null) {
            return new YearMonth(dateTimeZone);
        }
        j2b.o("Zone must not be null");
        return null;
    }

    public static YearMonth parse(String str, r22 r22Var) {
        LocalDate localDate = r22Var.b(str).toLocalDate();
        return new YearMonth(localDate.getYear(), localDate.getMonthOfYear());
    }

    private Object readResolve() {
        return !DateTimeZone.UTC.equals(getChronology().getZone()) ? new YearMonth(this, getChronology().withUTC()) : this;
    }

    @Override // defpackage.h2
    public q22 getField(int i2, r61 r61Var) {
        if (i2 == 0) {
            return r61Var.year();
        }
        if (i2 == 1) {
            return r61Var.monthOfYear();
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

    public YearMonth minus(zm8 zm8Var) {
        return withPeriodAdded(zm8Var, -1);
    }

    public YearMonth minusMonths(int i2) {
        return withFieldAdded(DurationFieldType.months(), yk7.Y(i2));
    }

    public YearMonth minusYears(int i2) {
        return withFieldAdded(DurationFieldType.years(), yk7.Y(i2));
    }

    public Property monthOfYear() {
        return new Property(this, 1);
    }

    public YearMonth plus(zm8 zm8Var) {
        return withPeriodAdded(zm8Var, 1);
    }

    public YearMonth plusMonths(int i2) {
        return withFieldAdded(DurationFieldType.months(), i2);
    }

    public YearMonth plusYears(int i2) {
        return withFieldAdded(DurationFieldType.years(), i2);
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        return new Property(this, indexOfSupported(dateTimeFieldType));
    }

    @Override // org.joda.time.base.BasePartial, defpackage.xm8
    public int size() {
        return 2;
    }

    public Interval toInterval(DateTimeZone dateTimeZone) {
        AtomicReference atomicReference = j32.a;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        return new Interval(toLocalDate(1).toDateTimeAtStartOfDay(dateTimeZone), plusMonths(1).toLocalDate(1).toDateTimeAtStartOfDay(dateTimeZone));
    }

    public LocalDate toLocalDate(int i2) {
        return new LocalDate(getYear(), getMonthOfYear(), i2, getChronology());
    }

    @Override // org.joda.time.base.BasePartial
    public String toString(String str, Locale locale) throws IllegalArgumentException {
        return str == null ? toString() : org.joda.time.format.a.a(str).i(locale).e(this);
    }

    public YearMonth withChronologyRetainFields(r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        if (r61Var == null) {
            r61Var = ISOChronology.getInstance();
        }
        r61 r61VarWithUTC = r61Var.withUTC();
        if (r61VarWithUTC == getChronology()) {
            return this;
        }
        YearMonth yearMonth = new YearMonth(this, r61VarWithUTC);
        r61VarWithUTC.validate(yearMonth, getValues());
        return yearMonth;
    }

    public YearMonth withField(DateTimeFieldType dateTimeFieldType, int i2) {
        int iIndexOfSupported = indexOfSupported(dateTimeFieldType);
        if (i2 == getValue(iIndexOfSupported)) {
            return this;
        }
        return new YearMonth(this, getField(iIndexOfSupported).set(this, iIndexOfSupported, getValues(), i2));
    }

    public YearMonth withFieldAdded(DurationFieldType durationFieldType, int i2) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i2 == 0) {
            return this;
        }
        return new YearMonth(this, getField(iIndexOfSupported).add(this, iIndexOfSupported, getValues(), i2));
    }

    public YearMonth withMonthOfYear(int i2) {
        return new YearMonth(this, getChronology().monthOfYear().set(this, 1, getValues(), i2));
    }

    public YearMonth withPeriodAdded(zm8 zm8Var, int i2) {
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
        return new YearMonth(this, values);
    }

    public YearMonth withYear(int i2) {
        return new YearMonth(this, getChronology().year().set(this, 0, getValues(), i2));
    }

    public Property year() {
        return new Property(this, 0);
    }

    public YearMonth(DateTimeZone dateTimeZone) {
        super(ISOChronology.getInstance(dateTimeZone));
    }

    public YearMonth(r61 r61Var) {
        super(r61Var);
    }

    public static YearMonth now() {
        return new YearMonth();
    }

    public YearMonth(long j) {
        super(j);
    }

    public static YearMonth now(r61 r61Var) {
        if (r61Var != null) {
            return new YearMonth(r61Var);
        }
        j2b.o("Chronology must not be null");
        return null;
    }

    public YearMonth(long j, r61 r61Var) {
        super(j, r61Var);
    }

    public YearMonth() {
    }

    public YearMonth(int i2, int i3) {
        this(i2, i3, null);
    }

    public YearMonth(int i2, int i3, r61 r61Var) {
        super(new int[]{i2, i3}, r61Var);
    }

    @Override // org.joda.time.base.BasePartial
    public String toString(String str) {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.a(str).e(this);
    }

    public YearMonth(YearMonth yearMonth, int[] iArr) {
        super(yearMonth, iArr);
    }

    public YearMonth(YearMonth yearMonth, r61 r61Var) {
        super((BasePartial) yearMonth, r61Var);
    }

    @FromString
    public static YearMonth parse(String str) {
        return parse(str, fq4.b0);
    }

    @ToString
    public String toString() {
        return fq4.n.e(this);
    }

    public YearMonth(Object obj) {
        super(obj, null, fq4.b0);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Property extends i2 implements Serializable {
        private static final long serialVersionUID = 5727734012190224363L;
        private final YearMonth iBase;
        private final int iFieldIndex;

        public Property(YearMonth yearMonth, int i2) {
            this.iBase = yearMonth;
            this.iFieldIndex = i2;
        }

        public YearMonth addToCopy(int i2) {
            return new YearMonth(this.iBase, getField().add(this.iBase, this.iFieldIndex, this.iBase.getValues(), i2));
        }

        public YearMonth addWrapFieldToCopy(int i2) {
            return new YearMonth(this.iBase, getField().addWrapField(this.iBase, this.iFieldIndex, this.iBase.getValues(), i2));
        }

        @Override // defpackage.i2
        public int get() {
            return this.iBase.getValue(this.iFieldIndex);
        }

        @Override // defpackage.i2
        public q22 getField() {
            return this.iBase.getField(this.iFieldIndex);
        }

        @Override // defpackage.i2
        public xm8 getReadablePartial() {
            return this.iBase;
        }

        public YearMonth getYearMonth() {
            return this.iBase;
        }

        public YearMonth setCopy(String str, Locale locale) {
            return new YearMonth(this.iBase, getField().set(this.iBase, this.iFieldIndex, this.iBase.getValues(), str, locale));
        }

        public YearMonth setCopy(int i2) {
            return new YearMonth(this.iBase, getField().set(this.iBase, this.iFieldIndex, this.iBase.getValues(), i2));
        }

        public YearMonth setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public Interval toInterval() {
        return toInterval(null);
    }
}
