package org.joda.time;

import defpackage.dv9;
import defpackage.f33;
import defpackage.fq4;
import defpackage.j2b;
import defpackage.j32;
import defpackage.l2c;
import defpackage.my5;
import defpackage.nl7;
import defpackage.q22;
import defpackage.r22;
import defpackage.r61;
import defpackage.ve0;
import defpackage.x72;
import defpackage.xm8;
import defpackage.zg0;
import defpackage.zm8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.field.AbstractReadableInstantFieldProperty;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class LocalTime extends ve0 implements Serializable {
    private static final int HOUR_OF_DAY = 0;
    public static final LocalTime MIDNIGHT = new LocalTime(0, 0, 0, 0);
    private static final int MILLIS_OF_SECOND = 3;
    private static final int MINUTE_OF_HOUR = 1;
    private static final int SECOND_OF_MINUTE = 2;
    private static final Set<DurationFieldType> TIME_DURATION_TYPES;
    private static final long serialVersionUID = -12873158713873L;
    private final r61 iChronology;
    private final long iLocalMillis;

    static {
        HashSet hashSet = new HashSet();
        TIME_DURATION_TYPES = hashSet;
        hashSet.add(DurationFieldType.millis());
        hashSet.add(DurationFieldType.seconds());
        hashSet.add(DurationFieldType.minutes());
        hashSet.add(DurationFieldType.hours());
    }

    public LocalTime(Object obj, r61 r61Var) {
        nl7 nl7VarF = x72.d().f(obj);
        r61 r61VarB = nl7VarF.b(obj, r61Var);
        AtomicReference atomicReference = j32.a;
        r61VarB = r61VarB == null ? ISOChronology.getInstance() : r61VarB;
        r61 r61VarWithUTC = r61VarB.withUTC();
        this.iChronology = r61VarWithUTC;
        int[] iArrG = nl7VarF.g(this, obj, r61VarB, fq4.d0);
        this.iLocalMillis = r61VarWithUTC.getDateTimeMillis(0L, iArrG[0], iArrG[1], iArrG[2], iArrG[3]);
    }

    public static LocalTime fromCalendarFields(Calendar calendar) {
        if (calendar != null) {
            return new LocalTime(calendar.get(11), calendar.get(12), calendar.get(13), calendar.get(14));
        }
        zg0.p("The calendar must not be null");
        return null;
    }

    public static LocalTime fromDateFields(Date date) {
        if (date != null) {
            return new LocalTime(date.getHours(), date.getMinutes(), date.getSeconds(), (((int) (date.getTime() % 1000)) + 1000) % 1000);
        }
        zg0.p("The date must not be null");
        return null;
    }

    public static LocalTime fromMillisOfDay(long j, r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        if (r61Var == null) {
            r61Var = ISOChronology.getInstance();
        }
        return new LocalTime(j, r61Var.withUTC());
    }

    public static LocalTime now(DateTimeZone dateTimeZone) {
        if (dateTimeZone != null) {
            return new LocalTime(dateTimeZone);
        }
        j2b.o("Zone must not be null");
        return null;
    }

    public static LocalTime parse(String str, r22 r22Var) {
        return r22Var.b(str).toLocalTime();
    }

    private Object readResolve() {
        r61 r61Var = this.iChronology;
        if (r61Var == null) {
            return new LocalTime(this.iLocalMillis, ISOChronology.getInstanceUTC());
        }
        return !DateTimeZone.UTC.equals(r61Var.getZone()) ? new LocalTime(this.iLocalMillis, this.iChronology.withUTC()) : this;
    }

    @Override // defpackage.h2, java.lang.Comparable
    public int compareTo(xm8 xm8Var) {
        if (this == xm8Var) {
            return 0;
        }
        if (xm8Var instanceof LocalTime) {
            LocalTime localTime = (LocalTime) xm8Var;
            if (this.iChronology.equals(localTime.iChronology)) {
                long j = this.iLocalMillis;
                long j2 = localTime.iLocalMillis;
                if (j < j2) {
                    return -1;
                }
                return j == j2 ? 0 : 1;
            }
        }
        return super.compareTo(xm8Var);
    }

    @Override // defpackage.h2
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalTime) {
            LocalTime localTime = (LocalTime) obj;
            if (this.iChronology.equals(localTime.iChronology)) {
                return this.iLocalMillis == localTime.iLocalMillis;
            }
        }
        return super.equals(obj);
    }

    @Override // defpackage.h2, defpackage.xm8
    public int get(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            zg0.p("The DateTimeFieldType must not be null");
            return 0;
        }
        if (isSupported(dateTimeFieldType)) {
            return dateTimeFieldType.getField(getChronology()).get(getLocalMillis());
        }
        my5.i("Field '", dateTimeFieldType, "' is not supported");
        return 0;
    }

    @Override // defpackage.xm8
    public r61 getChronology() {
        return this.iChronology;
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

    public int getHourOfDay() {
        return getChronology().hourOfDay().get(getLocalMillis());
    }

    @Override // defpackage.ve0
    public long getLocalMillis() {
        return this.iLocalMillis;
    }

    public int getMillisOfDay() {
        return getChronology().millisOfDay().get(getLocalMillis());
    }

    public int getMillisOfSecond() {
        return getChronology().millisOfSecond().get(getLocalMillis());
    }

    public int getMinuteOfHour() {
        return getChronology().minuteOfHour().get(getLocalMillis());
    }

    public int getSecondOfMinute() {
        return getChronology().secondOfMinute().get(getLocalMillis());
    }

    @Override // defpackage.xm8
    public int getValue(int i2) {
        if (i2 == 0) {
            return getChronology().hourOfDay().get(getLocalMillis());
        }
        if (i2 == 1) {
            return getChronology().minuteOfHour().get(getLocalMillis());
        }
        if (i2 == 2) {
            return getChronology().secondOfMinute().get(getLocalMillis());
        }
        if (i2 == 3) {
            return getChronology().millisOfSecond().get(getLocalMillis());
        }
        l2c.i(dv9.h("Invalid index: ", i2));
        return 0;
    }

    @Override // defpackage.h2
    public int hashCode() {
        return getChronology().hashCode() + this.iChronology.millisOfSecond().getType().hashCode() + ((this.iChronology.millisOfSecond().get(this.iLocalMillis) + ((this.iChronology.secondOfMinute().getType().hashCode() + ((this.iChronology.secondOfMinute().get(this.iLocalMillis) + ((this.iChronology.minuteOfHour().getType().hashCode() + ((this.iChronology.minuteOfHour().get(this.iLocalMillis) + ((this.iChronology.hourOfDay().getType().hashCode() + ((this.iChronology.hourOfDay().get(this.iLocalMillis) + 3611) * 23)) * 23)) * 23)) * 23)) * 23)) * 23)) * 23);
    }

    public Property hourOfDay() {
        return new Property(this, getChronology().hourOfDay());
    }

    public boolean isSupported(DurationFieldType durationFieldType) {
        if (durationFieldType == null) {
            return false;
        }
        f33 field = durationFieldType.getField(getChronology());
        if (TIME_DURATION_TYPES.contains(durationFieldType) || field.getUnitMillis() < getChronology().days().getUnitMillis()) {
            return field.isSupported();
        }
        return false;
    }

    public Property millisOfDay() {
        return new Property(this, getChronology().millisOfDay());
    }

    public Property millisOfSecond() {
        return new Property(this, getChronology().millisOfSecond());
    }

    public LocalTime minus(zm8 zm8Var) {
        return withPeriodAdded(zm8Var, -1);
    }

    public LocalTime minusHours(int i2) {
        return i2 == 0 ? this : withLocalMillis(getChronology().hours().subtract(getLocalMillis(), i2));
    }

    public LocalTime minusMillis(int i2) {
        return i2 == 0 ? this : withLocalMillis(getChronology().millis().subtract(getLocalMillis(), i2));
    }

    public LocalTime minusMinutes(int i2) {
        return i2 == 0 ? this : withLocalMillis(getChronology().minutes().subtract(getLocalMillis(), i2));
    }

    public LocalTime minusSeconds(int i2) {
        return i2 == 0 ? this : withLocalMillis(getChronology().seconds().subtract(getLocalMillis(), i2));
    }

    public Property minuteOfHour() {
        return new Property(this, getChronology().minuteOfHour());
    }

    public LocalTime plus(zm8 zm8Var) {
        return withPeriodAdded(zm8Var, 1);
    }

    public LocalTime plusHours(int i2) {
        return i2 == 0 ? this : withLocalMillis(getChronology().hours().add(getLocalMillis(), i2));
    }

    public LocalTime plusMillis(int i2) {
        return i2 == 0 ? this : withLocalMillis(getChronology().millis().add(getLocalMillis(), i2));
    }

    public LocalTime plusMinutes(int i2) {
        return i2 == 0 ? this : withLocalMillis(getChronology().minutes().add(getLocalMillis(), i2));
    }

    public LocalTime plusSeconds(int i2) {
        return i2 == 0 ? this : withLocalMillis(getChronology().seconds().add(getLocalMillis(), i2));
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            zg0.p("The DateTimeFieldType must not be null");
            return null;
        }
        if (isSupported(dateTimeFieldType)) {
            return new Property(this, dateTimeFieldType.getField(getChronology()));
        }
        my5.i("Field '", dateTimeFieldType, "' is not supported");
        return null;
    }

    public Property secondOfMinute() {
        return new Property(this, getChronology().secondOfMinute());
    }

    @Override // defpackage.xm8
    public int size() {
        return 4;
    }

    public DateTime toDateTimeToday(DateTimeZone dateTimeZone) {
        r61 r61VarWithZone = getChronology().withZone(dateTimeZone);
        AtomicReference atomicReference = j32.a;
        return new DateTime(r61VarWithZone.set(this, System.currentTimeMillis()), r61VarWithZone);
    }

    public String toString(String str, Locale locale) throws IllegalArgumentException {
        return str == null ? toString() : org.joda.time.format.a.a(str).i(locale).e(this);
    }

    public LocalTime withField(DateTimeFieldType dateTimeFieldType, int i2) {
        if (dateTimeFieldType == null) {
            zg0.p("Field must not be null");
            return null;
        }
        if (isSupported(dateTimeFieldType)) {
            return withLocalMillis(dateTimeFieldType.getField(getChronology()).set(getLocalMillis(), i2));
        }
        my5.i("Field '", dateTimeFieldType, "' is not supported");
        return null;
    }

    public LocalTime withFieldAdded(DurationFieldType durationFieldType, int i2) {
        if (durationFieldType == null) {
            zg0.p("Field must not be null");
            return null;
        }
        if (isSupported(durationFieldType)) {
            return i2 == 0 ? this : withLocalMillis(durationFieldType.getField(getChronology()).add(getLocalMillis(), i2));
        }
        my5.i("Field '", durationFieldType, "' is not supported");
        return null;
    }

    public LocalTime withFields(xm8 xm8Var) {
        return xm8Var == null ? this : withLocalMillis(getChronology().set(xm8Var, getLocalMillis()));
    }

    public LocalTime withHourOfDay(int i2) {
        return withLocalMillis(getChronology().hourOfDay().set(getLocalMillis(), i2));
    }

    public LocalTime withLocalMillis(long j) {
        return j == getLocalMillis() ? this : new LocalTime(j, getChronology());
    }

    public LocalTime withMillisOfDay(int i2) {
        return withLocalMillis(getChronology().millisOfDay().set(getLocalMillis(), i2));
    }

    public LocalTime withMillisOfSecond(int i2) {
        return withLocalMillis(getChronology().millisOfSecond().set(getLocalMillis(), i2));
    }

    public LocalTime withMinuteOfHour(int i2) {
        return withLocalMillis(getChronology().minuteOfHour().set(getLocalMillis(), i2));
    }

    public LocalTime withPeriodAdded(zm8 zm8Var, int i2) {
        return (zm8Var == null || i2 == 0) ? this : withLocalMillis(getChronology().add(zm8Var, getLocalMillis(), i2));
    }

    public LocalTime withSecondOfMinute(int i2) {
        return withLocalMillis(getChronology().secondOfMinute().set(getLocalMillis(), i2));
    }

    @FromString
    public static LocalTime parse(String str) {
        return parse(str, fq4.d0);
    }

    public static LocalTime now() {
        return new LocalTime();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Property extends AbstractReadableInstantFieldProperty {
        private static final long serialVersionUID = -325842547277223L;
        private transient q22 iField;
        private transient LocalTime iInstant;

        public Property(LocalTime localTime, q22 q22Var) {
            this.iInstant = localTime;
            this.iField = q22Var;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            this.iInstant = (LocalTime) objectInputStream.readObject();
            this.iField = ((DateTimeFieldType) objectInputStream.readObject()).getField(this.iInstant.getChronology());
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeObject(this.iInstant);
            objectOutputStream.writeObject(this.iField.getType());
        }

        public LocalTime addCopy(int i2) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.add(localTime.getLocalMillis(), i2));
        }

        public LocalTime addNoWrapToCopy(int i2) {
            long jAdd = this.iField.add(this.iInstant.getLocalMillis(), i2);
            if (this.iInstant.getChronology().millisOfDay().get(jAdd) == jAdd) {
                return this.iInstant.withLocalMillis(jAdd);
            }
            zg0.p("The addition exceeded the boundaries of LocalTime");
            return null;
        }

        public LocalTime addWrapFieldToCopy(int i2) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.addWrapField(localTime.getLocalMillis(), i2));
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public r61 getChronology() {
            return this.iInstant.getChronology();
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public q22 getField() {
            return this.iField;
        }

        public LocalTime getLocalTime() {
            return this.iInstant;
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public long getMillis() {
            return this.iInstant.getLocalMillis();
        }

        public LocalTime roundCeilingCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundCeiling(localTime.getLocalMillis()));
        }

        public LocalTime roundFloorCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundFloor(localTime.getLocalMillis()));
        }

        public LocalTime roundHalfCeilingCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundHalfCeiling(localTime.getLocalMillis()));
        }

        public LocalTime roundHalfEvenCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundHalfEven(localTime.getLocalMillis()));
        }

        public LocalTime roundHalfFloorCopy() {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.roundHalfFloor(localTime.getLocalMillis()));
        }

        public LocalTime setCopy(int i2) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.set(localTime.getLocalMillis(), i2));
        }

        public LocalTime withMaximumValue() {
            return setCopy(getMaximumValue());
        }

        public LocalTime withMinimumValue() {
            return setCopy(getMinimumValue());
        }

        public LocalTime addCopy(long j) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.add(localTime.getLocalMillis(), j));
        }

        public LocalTime setCopy(String str, Locale locale) {
            LocalTime localTime = this.iInstant;
            return localTime.withLocalMillis(this.iField.set(localTime.getLocalMillis(), str, locale));
        }

        public LocalTime setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public static LocalTime now(r61 r61Var) {
        if (r61Var != null) {
            return new LocalTime(r61Var);
        }
        j2b.o("Chronology must not be null");
        return null;
    }

    public static LocalTime fromMillisOfDay(long j) {
        return fromMillisOfDay(j, null);
    }

    public String toString(String str) {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.a(str).e(this);
    }

    @ToString
    public String toString() {
        return fq4.A.e(this);
    }

    public DateTime toDateTimeToday() {
        return toDateTimeToday(null);
    }

    @Override // defpackage.h2, defpackage.xm8
    public boolean isSupported(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null || !isSupported(dateTimeFieldType.getDurationType())) {
            return false;
        }
        DurationFieldType rangeDurationType = dateTimeFieldType.getRangeDurationType();
        return isSupported(rangeDurationType) || rangeDurationType == DurationFieldType.days();
    }

    public LocalTime(long j, r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        r61Var = r61Var == null ? ISOChronology.getInstance() : r61Var;
        long millisKeepLocal = r61Var.getZone().getMillisKeepLocal(DateTimeZone.UTC, j);
        r61 r61VarWithUTC = r61Var.withUTC();
        this.iLocalMillis = r61VarWithUTC.millisOfDay().get(millisKeepLocal);
        this.iChronology = r61VarWithUTC;
    }

    public LocalTime(int i2, int i3, int i4, int i5, r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        r61 r61VarWithUTC = (r61Var == null ? ISOChronology.getInstance() : r61Var).withUTC();
        long dateTimeMillis = r61VarWithUTC.getDateTimeMillis(0L, i2, i3, i4, i5);
        this.iChronology = r61VarWithUTC;
        this.iLocalMillis = dateTimeMillis;
    }

    public LocalTime(Object obj, DateTimeZone dateTimeZone) {
        nl7 nl7VarF = x72.d().f(obj);
        r61 r61VarA = nl7VarF.a(obj, dateTimeZone);
        AtomicReference atomicReference = j32.a;
        r61VarA = r61VarA == null ? ISOChronology.getInstance() : r61VarA;
        r61 r61VarWithUTC = r61VarA.withUTC();
        this.iChronology = r61VarWithUTC;
        int[] iArrG = nl7VarF.g(this, obj, r61VarA, fq4.d0);
        this.iLocalMillis = r61VarWithUTC.getDateTimeMillis(0L, iArrG[0], iArrG[1], iArrG[2], iArrG[3]);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocalTime() {
        this(System.currentTimeMillis(), ISOChronology.getInstance());
        AtomicReference atomicReference = j32.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocalTime(DateTimeZone dateTimeZone) {
        this(System.currentTimeMillis(), ISOChronology.getInstance(dateTimeZone));
        AtomicReference atomicReference = j32.a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LocalTime(r61 r61Var) {
        this(System.currentTimeMillis(), r61Var);
        AtomicReference atomicReference = j32.a;
    }

    public LocalTime(long j) {
        this(j, ISOChronology.getInstance());
    }

    public LocalTime(long j, DateTimeZone dateTimeZone) {
        this(j, ISOChronology.getInstance(dateTimeZone));
    }

    public LocalTime(Object obj) {
        this(obj, (r61) null);
    }

    public LocalTime(int i2, int i3) {
        this(i2, i3, 0, 0, ISOChronology.getInstanceUTC());
    }

    public LocalTime(int i2, int i3, int i4) {
        this(i2, i3, i4, 0, ISOChronology.getInstanceUTC());
    }

    public LocalTime(int i2, int i3, int i4, int i5) {
        this(i2, i3, i4, i5, ISOChronology.getInstanceUTC());
    }
}
