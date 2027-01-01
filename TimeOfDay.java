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
public final class TimeOfDay extends BasePartial implements Serializable {
    public static final int HOUR_OF_DAY = 0;
    public static final int MILLIS_OF_SECOND = 3;
    public static final int MINUTE_OF_HOUR = 1;
    public static final int SECOND_OF_MINUTE = 2;
    private static final long serialVersionUID = 3633353405803318660L;
    private static final DateTimeFieldType[] FIELD_TYPES = {DateTimeFieldType.hourOfDay(), DateTimeFieldType.minuteOfHour(), DateTimeFieldType.secondOfMinute(), DateTimeFieldType.millisOfSecond()};
    public static final TimeOfDay MIDNIGHT = new TimeOfDay(0, 0, 0, 0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimeOfDay(Object obj, r61 r61Var) {
        super(obj, r61Var == null ? ISOChronology.getInstance() : r61Var, fq4.c0);
        AtomicReference atomicReference = j32.a;
    }

    public static TimeOfDay fromCalendarFields(Calendar calendar) {
        if (calendar != null) {
            return new TimeOfDay(calendar.get(11), calendar.get(12), calendar.get(13), calendar.get(14));
        }
        zg0.p("The calendar must not be null");
        return null;
    }

    public static TimeOfDay fromDateFields(Date date) {
        if (date != null) {
            return new TimeOfDay(date.getHours(), date.getMinutes(), date.getSeconds(), (((int) (date.getTime() % 1000)) + 1000) % 1000);
        }
        zg0.p("The date must not be null");
        return null;
    }

    public static TimeOfDay fromMillisOfDay(long j, r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        if (r61Var == null) {
            r61Var = ISOChronology.getInstance();
        }
        return new TimeOfDay(j, r61Var.withUTC());
    }

    @Override // defpackage.h2
    public q22 getField(int i2, r61 r61Var) {
        if (i2 == 0) {
            return r61Var.hourOfDay();
        }
        if (i2 == 1) {
            return r61Var.minuteOfHour();
        }
        if (i2 == 2) {
            return r61Var.secondOfMinute();
        }
        if (i2 == 3) {
            return r61Var.millisOfSecond();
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

    public int getHourOfDay() {
        return getValue(0);
    }

    public int getMillisOfSecond() {
        return getValue(3);
    }

    public int getMinuteOfHour() {
        return getValue(1);
    }

    public int getSecondOfMinute() {
        return getValue(2);
    }

    public Property hourOfDay() {
        return new Property(this, 0);
    }

    public Property millisOfSecond() {
        return new Property(this, 3);
    }

    public TimeOfDay minus(zm8 zm8Var) {
        return withPeriodAdded(zm8Var, -1);
    }

    public TimeOfDay minusHours(int i2) {
        return withFieldAdded(DurationFieldType.hours(), yk7.Y(i2));
    }

    public TimeOfDay minusMillis(int i2) {
        return withFieldAdded(DurationFieldType.millis(), yk7.Y(i2));
    }

    public TimeOfDay minusMinutes(int i2) {
        return withFieldAdded(DurationFieldType.minutes(), yk7.Y(i2));
    }

    public TimeOfDay minusSeconds(int i2) {
        return withFieldAdded(DurationFieldType.seconds(), yk7.Y(i2));
    }

    public Property minuteOfHour() {
        return new Property(this, 1);
    }

    public TimeOfDay plus(zm8 zm8Var) {
        return withPeriodAdded(zm8Var, 1);
    }

    public TimeOfDay plusHours(int i2) {
        return withFieldAdded(DurationFieldType.hours(), i2);
    }

    public TimeOfDay plusMillis(int i2) {
        return withFieldAdded(DurationFieldType.millis(), i2);
    }

    public TimeOfDay plusMinutes(int i2) {
        return withFieldAdded(DurationFieldType.minutes(), i2);
    }

    public TimeOfDay plusSeconds(int i2) {
        return withFieldAdded(DurationFieldType.seconds(), i2);
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        return new Property(this, indexOfSupported(dateTimeFieldType));
    }

    public Property secondOfMinute() {
        return new Property(this, 2);
    }

    @Override // org.joda.time.base.BasePartial, defpackage.xm8
    public int size() {
        return 4;
    }

    public DateTime toDateTimeToday(DateTimeZone dateTimeZone) {
        r61 r61VarWithZone = getChronology().withZone(dateTimeZone);
        AtomicReference atomicReference = j32.a;
        return new DateTime(r61VarWithZone.set(this, System.currentTimeMillis()), r61VarWithZone);
    }

    public LocalTime toLocalTime() {
        return new LocalTime(getHourOfDay(), getMinuteOfHour(), getSecondOfMinute(), getMillisOfSecond(), getChronology());
    }

    public String toString() {
        return fq4.C.e(this);
    }

    public TimeOfDay withChronologyRetainFields(r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        if (r61Var == null) {
            r61Var = ISOChronology.getInstance();
        }
        r61 r61VarWithUTC = r61Var.withUTC();
        if (r61VarWithUTC == getChronology()) {
            return this;
        }
        TimeOfDay timeOfDay = new TimeOfDay(this, r61VarWithUTC);
        r61VarWithUTC.validate(timeOfDay, getValues());
        return timeOfDay;
    }

    public TimeOfDay withField(DateTimeFieldType dateTimeFieldType, int i2) {
        int iIndexOfSupported = indexOfSupported(dateTimeFieldType);
        if (i2 == getValue(iIndexOfSupported)) {
            return this;
        }
        return new TimeOfDay(this, getField(iIndexOfSupported).set(this, iIndexOfSupported, getValues(), i2));
    }

    public TimeOfDay withFieldAdded(DurationFieldType durationFieldType, int i2) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i2 == 0) {
            return this;
        }
        return new TimeOfDay(this, getField(iIndexOfSupported).addWrapPartial(this, iIndexOfSupported, getValues(), i2));
    }

    public TimeOfDay withHourOfDay(int i2) {
        return new TimeOfDay(this, getChronology().hourOfDay().set(this, 0, getValues(), i2));
    }

    public TimeOfDay withMillisOfSecond(int i2) {
        return new TimeOfDay(this, getChronology().millisOfSecond().set(this, 3, getValues(), i2));
    }

    public TimeOfDay withMinuteOfHour(int i2) {
        return new TimeOfDay(this, getChronology().minuteOfHour().set(this, 1, getValues(), i2));
    }

    public TimeOfDay withPeriodAdded(zm8 zm8Var, int i2) {
        if (zm8Var == null || i2 == 0) {
            return this;
        }
        int[] values = getValues();
        for (int i3 = 0; i3 < zm8Var.size(); i3++) {
            int iIndexOf = indexOf(zm8Var.getFieldType(i3));
            if (iIndexOf >= 0) {
                values = getField(iIndexOf).addWrapPartial(this, iIndexOf, values, yk7.V(zm8Var.getValue(i3), i2));
            }
        }
        return new TimeOfDay(this, values);
    }

    public TimeOfDay withSecondOfMinute(int i2) {
        return new TimeOfDay(this, getChronology().secondOfMinute().set(this, 2, getValues(), i2));
    }

    public TimeOfDay(DateTimeZone dateTimeZone) {
        super(ISOChronology.getInstance(dateTimeZone));
    }

    public TimeOfDay(r61 r61Var) {
        super(r61Var);
    }

    public TimeOfDay(long j) {
        super(j);
    }

    public TimeOfDay(long j, r61 r61Var) {
        super(j, r61Var);
    }

    public TimeOfDay() {
    }

    public static TimeOfDay fromMillisOfDay(long j) {
        return fromMillisOfDay(j, null);
    }

    public TimeOfDay(int i2, int i3) {
        this(i2, i3, 0, 0, null);
    }

    public TimeOfDay(int i2, int i3, r61 r61Var) {
        this(i2, i3, 0, 0, r61Var);
    }

    public TimeOfDay(int i2, int i3, int i4) {
        this(i2, i3, i4, 0, null);
    }

    public TimeOfDay(int i2, int i3, int i4, r61 r61Var) {
        this(i2, i3, i4, 0, r61Var);
    }

    public TimeOfDay(int i2, int i3, int i4, int i5) {
        this(i2, i3, i4, i5, null);
    }

    public TimeOfDay(int i2, int i3, int i4, int i5, r61 r61Var) {
        super(new int[]{i2, i3, i4, i5}, r61Var);
    }

    public DateTime toDateTimeToday() {
        return toDateTimeToday(null);
    }

    public TimeOfDay(TimeOfDay timeOfDay, int[] iArr) {
        super(timeOfDay, iArr);
    }

    public TimeOfDay(TimeOfDay timeOfDay, r61 r61Var) {
        super((BasePartial) timeOfDay, r61Var);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Deprecated
    public static class Property extends i2 implements Serializable {
        private static final long serialVersionUID = 5598459141741063833L;
        private final int iFieldIndex;
        private final TimeOfDay iTimeOfDay;

        public Property(TimeOfDay timeOfDay, int i2) {
            this.iTimeOfDay = timeOfDay;
            this.iFieldIndex = i2;
        }

        public TimeOfDay addNoWrapToCopy(int i2) {
            return new TimeOfDay(this.iTimeOfDay, getField().add(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), i2));
        }

        public TimeOfDay addToCopy(int i2) {
            return new TimeOfDay(this.iTimeOfDay, getField().addWrapPartial(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), i2));
        }

        public TimeOfDay addWrapFieldToCopy(int i2) {
            return new TimeOfDay(this.iTimeOfDay, getField().addWrapField(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), i2));
        }

        @Override // defpackage.i2
        public int get() {
            return this.iTimeOfDay.getValue(this.iFieldIndex);
        }

        @Override // defpackage.i2
        public q22 getField() {
            return this.iTimeOfDay.getField(this.iFieldIndex);
        }

        @Override // defpackage.i2
        public xm8 getReadablePartial() {
            return this.iTimeOfDay;
        }

        public TimeOfDay getTimeOfDay() {
            return this.iTimeOfDay;
        }

        public TimeOfDay setCopy(String str, Locale locale) {
            return new TimeOfDay(this.iTimeOfDay, getField().set(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), str, locale));
        }

        public TimeOfDay withMaximumValue() {
            return setCopy(getMaximumValue());
        }

        public TimeOfDay withMinimumValue() {
            return setCopy(getMinimumValue());
        }

        public TimeOfDay setCopy(int i2) {
            return new TimeOfDay(this.iTimeOfDay, getField().set(this.iTimeOfDay, this.iFieldIndex, this.iTimeOfDay.getValues(), i2));
        }

        public TimeOfDay setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public TimeOfDay(Object obj) {
        super(obj, null, fq4.c0);
    }
}
