package org.joda.time;

import defpackage.dv9;
import defpackage.fq4;
import defpackage.i2;
import defpackage.iw6;
import defpackage.j2b;
import defpackage.j32;
import defpackage.l2c;
import defpackage.pz;
import defpackage.q22;
import defpackage.r22;
import defpackage.r61;
import defpackage.s45;
import defpackage.xm8;
import defpackage.yk7;
import defpackage.zg0;
import defpackage.zm8;
import java.io.Serializable;
import java.util.ArrayList;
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
public final class MonthDay extends BasePartial implements Serializable {
    public static final int DAY_OF_MONTH = 1;
    private static final DateTimeFieldType[] FIELD_TYPES = {DateTimeFieldType.monthOfYear(), DateTimeFieldType.dayOfMonth()};
    public static final int MONTH_OF_YEAR = 0;
    private static final r22 PARSER;
    private static final long serialVersionUID = 2954560699050434609L;

    static {
        pz pzVar = new pz(28);
        pzVar.G(s45.a(fq4.b0.b));
        pzVar.G(s45.a(org.joda.time.format.a.a("--MM-dd").b));
        PARSER = pzVar.q0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MonthDay(Object obj, r61 r61Var) {
        super(obj, r61Var == null ? ISOChronology.getInstance() : r61Var, fq4.b0);
        AtomicReference atomicReference = j32.a;
    }

    public static MonthDay fromCalendarFields(Calendar calendar) {
        if (calendar != null) {
            return new MonthDay(calendar.get(2) + 1, calendar.get(5));
        }
        zg0.p("The calendar must not be null");
        return null;
    }

    public static MonthDay fromDateFields(Date date) {
        if (date != null) {
            return new MonthDay(date.getMonth() + 1, date.getDate());
        }
        zg0.p("The date must not be null");
        return null;
    }

    public static MonthDay now(DateTimeZone dateTimeZone) {
        if (dateTimeZone != null) {
            return new MonthDay(dateTimeZone);
        }
        j2b.o("Zone must not be null");
        return null;
    }

    public static MonthDay parse(String str, r22 r22Var) {
        LocalDate localDate = r22Var.b(str).toLocalDate();
        return new MonthDay(localDate.getMonthOfYear(), localDate.getDayOfMonth());
    }

    private Object readResolve() {
        return !DateTimeZone.UTC.equals(getChronology().getZone()) ? new MonthDay(this, getChronology().withUTC()) : this;
    }

    public Property dayOfMonth() {
        return new Property(this, 1);
    }

    public int getDayOfMonth() {
        return getValue(1);
    }

    @Override // defpackage.h2
    public q22 getField(int i2, r61 r61Var) {
        if (i2 == 0) {
            return r61Var.monthOfYear();
        }
        if (i2 == 1) {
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
        return getValue(0);
    }

    public MonthDay minus(zm8 zm8Var) {
        return withPeriodAdded(zm8Var, -1);
    }

    public MonthDay minusDays(int i2) {
        return withFieldAdded(DurationFieldType.days(), yk7.Y(i2));
    }

    public MonthDay minusMonths(int i2) {
        return withFieldAdded(DurationFieldType.months(), yk7.Y(i2));
    }

    public Property monthOfYear() {
        return new Property(this, 0);
    }

    public MonthDay plus(zm8 zm8Var) {
        return withPeriodAdded(zm8Var, 1);
    }

    public MonthDay plusDays(int i2) {
        return withFieldAdded(DurationFieldType.days(), i2);
    }

    public MonthDay plusMonths(int i2) {
        return withFieldAdded(DurationFieldType.months(), i2);
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        return new Property(this, indexOfSupported(dateTimeFieldType));
    }

    @Override // org.joda.time.base.BasePartial, defpackage.xm8
    public int size() {
        return 2;
    }

    public LocalDate toLocalDate(int i2) {
        return new LocalDate(i2, getMonthOfYear(), getDayOfMonth(), getChronology());
    }

    @ToString
    public String toString() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DateTimeFieldType.monthOfYear());
        arrayList.add(DateTimeFieldType.dayOfMonth());
        return iw6.x(arrayList, true).e(this);
    }

    public MonthDay withChronologyRetainFields(r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        if (r61Var == null) {
            r61Var = ISOChronology.getInstance();
        }
        r61 r61VarWithUTC = r61Var.withUTC();
        if (r61VarWithUTC == getChronology()) {
            return this;
        }
        MonthDay monthDay = new MonthDay(this, r61VarWithUTC);
        r61VarWithUTC.validate(monthDay, getValues());
        return monthDay;
    }

    public MonthDay withDayOfMonth(int i2) {
        return new MonthDay(this, getChronology().dayOfMonth().set(this, 1, getValues(), i2));
    }

    public MonthDay withField(DateTimeFieldType dateTimeFieldType, int i2) {
        int iIndexOfSupported = indexOfSupported(dateTimeFieldType);
        if (i2 == getValue(iIndexOfSupported)) {
            return this;
        }
        return new MonthDay(this, getField(iIndexOfSupported).set(this, iIndexOfSupported, getValues(), i2));
    }

    public MonthDay withFieldAdded(DurationFieldType durationFieldType, int i2) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i2 == 0) {
            return this;
        }
        return new MonthDay(this, getField(iIndexOfSupported).add(this, iIndexOfSupported, getValues(), i2));
    }

    public MonthDay withMonthOfYear(int i2) {
        return new MonthDay(this, getChronology().monthOfYear().set(this, 0, getValues(), i2));
    }

    public MonthDay withPeriodAdded(zm8 zm8Var, int i2) {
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
        return new MonthDay(this, values);
    }

    public MonthDay(DateTimeZone dateTimeZone) {
        super(ISOChronology.getInstance(dateTimeZone));
    }

    public MonthDay(r61 r61Var) {
        super(r61Var);
    }

    public static MonthDay now() {
        return new MonthDay();
    }

    public MonthDay(long j) {
        super(j);
    }

    public static MonthDay now(r61 r61Var) {
        if (r61Var != null) {
            return new MonthDay(r61Var);
        }
        j2b.o("Chronology must not be null");
        return null;
    }

    public MonthDay(long j, r61 r61Var) {
        super(j, r61Var);
    }

    public MonthDay() {
    }

    public MonthDay(int i2, int i3) {
        this(i2, i3, null);
    }

    public MonthDay(int i2, int i3, r61 r61Var) {
        super(new int[]{i2, i3}, r61Var);
    }

    public MonthDay(MonthDay monthDay, int[] iArr) {
        super(monthDay, iArr);
    }

    public MonthDay(MonthDay monthDay, r61 r61Var) {
        super((BasePartial) monthDay, r61Var);
    }

    @FromString
    public static MonthDay parse(String str) {
        return parse(str, PARSER);
    }

    public MonthDay(Object obj) {
        super(obj, null, fq4.b0);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Property extends i2 implements Serializable {
        private static final long serialVersionUID = 5727734012190224363L;
        private final MonthDay iBase;
        private final int iFieldIndex;

        public Property(MonthDay monthDay, int i2) {
            this.iBase = monthDay;
            this.iFieldIndex = i2;
        }

        public MonthDay addToCopy(int i2) {
            return new MonthDay(this.iBase, getField().add(this.iBase, this.iFieldIndex, this.iBase.getValues(), i2));
        }

        public MonthDay addWrapFieldToCopy(int i2) {
            return new MonthDay(this.iBase, getField().addWrapField(this.iBase, this.iFieldIndex, this.iBase.getValues(), i2));
        }

        @Override // defpackage.i2
        public int get() {
            return this.iBase.getValue(this.iFieldIndex);
        }

        @Override // defpackage.i2
        public q22 getField() {
            return this.iBase.getField(this.iFieldIndex);
        }

        public MonthDay getMonthDay() {
            return this.iBase;
        }

        @Override // defpackage.i2
        public xm8 getReadablePartial() {
            return this.iBase;
        }

        public MonthDay setCopy(String str, Locale locale) {
            return new MonthDay(this.iBase, getField().set(this.iBase, this.iFieldIndex, this.iBase.getValues(), str, locale));
        }

        public MonthDay setCopy(int i2) {
            return new MonthDay(this.iBase, getField().set(this.iBase, this.iFieldIndex, this.iBase.getValues(), i2));
        }

        public MonthDay setCopy(String str) {
            return setCopy(str, null);
        }
    }

    @Override // org.joda.time.base.BasePartial
    public String toString(String str) {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.a(str).e(this);
    }

    @Override // org.joda.time.base.BasePartial
    public String toString(String str, Locale locale) throws IllegalArgumentException {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.a(str).i(locale).e(this);
    }
}
