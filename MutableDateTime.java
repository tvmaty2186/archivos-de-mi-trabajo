package org.joda.time;

import defpackage.dv9;
import defpackage.fq4;
import defpackage.j2b;
import defpackage.j32;
import defpackage.my5;
import defpackage.om8;
import defpackage.pm8;
import defpackage.q22;
import defpackage.r22;
import defpackage.r61;
import defpackage.rm8;
import defpackage.yk7;
import defpackage.zg0;
import defpackage.zm8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.convert.FromString;
import org.joda.time.base.BaseDateTime;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.field.AbstractReadableInstantFieldProperty;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class MutableDateTime extends BaseDateTime implements Cloneable, Serializable {
    public static final int ROUND_CEILING = 2;
    public static final int ROUND_FLOOR = 1;
    public static final int ROUND_HALF_CEILING = 4;
    public static final int ROUND_HALF_EVEN = 5;
    public static final int ROUND_HALF_FLOOR = 3;
    public static final int ROUND_NONE = 0;
    private static final long serialVersionUID = 2852608688135209575L;
    private q22 iRoundingField;
    private int iRoundingMode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableDateTime(Object obj, r61 r61Var) {
        super(obj, r61Var == null ? ISOChronology.getInstance() : r61Var);
        AtomicReference atomicReference = j32.a;
    }

    public static MutableDateTime now(DateTimeZone dateTimeZone) {
        if (dateTimeZone != null) {
            return new MutableDateTime(dateTimeZone);
        }
        j2b.o("Zone must not be null");
        return null;
    }

    @FromString
    public static MutableDateTime parse(String str) {
        return parse(str, fq4.e0.j());
    }

    public void add(DurationFieldType durationFieldType, int i2) {
        if (durationFieldType == null) {
            zg0.p("Field must not be null");
        } else if (i2 != 0) {
            setMillis(durationFieldType.getField(getChronology()).add(getMillis(), i2));
        }
    }

    public void addDays(int i2) {
        if (i2 != 0) {
            setMillis(getChronology().days().add(getMillis(), i2));
        }
    }

    public void addHours(int i2) {
        if (i2 != 0) {
            setMillis(getChronology().hours().add(getMillis(), i2));
        }
    }

    public void addMillis(int i2) {
        if (i2 != 0) {
            setMillis(getChronology().millis().add(getMillis(), i2));
        }
    }

    public void addMinutes(int i2) {
        if (i2 != 0) {
            setMillis(getChronology().minutes().add(getMillis(), i2));
        }
    }

    public void addMonths(int i2) {
        if (i2 != 0) {
            setMillis(getChronology().months().add(getMillis(), i2));
        }
    }

    public void addSeconds(int i2) {
        if (i2 != 0) {
            setMillis(getChronology().seconds().add(getMillis(), i2));
        }
    }

    public void addWeeks(int i2) {
        if (i2 != 0) {
            setMillis(getChronology().weeks().add(getMillis(), i2));
        }
    }

    public void addWeekyears(int i2) {
        if (i2 != 0) {
            setMillis(getChronology().weekyears().add(getMillis(), i2));
        }
    }

    public void addYears(int i2) {
        if (i2 != 0) {
            setMillis(getChronology().years().add(getMillis(), i2));
        }
    }

    public Property centuryOfEra() {
        return new Property(this, getChronology().centuryOfEra());
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError("Clone error");
        }
    }

    public MutableDateTime copy() {
        return (MutableDateTime) clone();
    }

    public Property dayOfMonth() {
        return new Property(this, getChronology().dayOfMonth());
    }

    public Property dayOfWeek() {
        return new Property(this, getChronology().dayOfWeek());
    }

    public Property dayOfYear() {
        return new Property(this, getChronology().dayOfYear());
    }

    public Property era() {
        return new Property(this, getChronology().era());
    }

    public q22 getRoundingField() {
        return this.iRoundingField;
    }

    public int getRoundingMode() {
        return this.iRoundingMode;
    }

    public Property hourOfDay() {
        return new Property(this, getChronology().hourOfDay());
    }

    public Property millisOfDay() {
        return new Property(this, getChronology().millisOfDay());
    }

    public Property millisOfSecond() {
        return new Property(this, getChronology().millisOfSecond());
    }

    public Property minuteOfDay() {
        return new Property(this, getChronology().minuteOfDay());
    }

    public Property minuteOfHour() {
        return new Property(this, getChronology().minuteOfHour());
    }

    public Property monthOfYear() {
        return new Property(this, getChronology().monthOfYear());
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        if (dateTimeFieldType == null) {
            zg0.p("The DateTimeFieldType must not be null");
            return null;
        }
        q22 field = dateTimeFieldType.getField(getChronology());
        if (field.isSupported()) {
            return new Property(this, field);
        }
        my5.i("Field '", dateTimeFieldType, "' is not supported");
        return null;
    }

    public Property secondOfDay() {
        return new Property(this, getChronology().secondOfDay());
    }

    public Property secondOfMinute() {
        return new Property(this, getChronology().secondOfMinute());
    }

    public void set(DateTimeFieldType dateTimeFieldType, int i2) {
        if (dateTimeFieldType != null) {
            setMillis(dateTimeFieldType.getField(getChronology()).set(getMillis(), i2));
        } else {
            zg0.p("Field must not be null");
        }
    }

    @Override // org.joda.time.base.BaseDateTime
    public void setChronology(r61 r61Var) {
        super.setChronology(r61Var);
    }

    public void setDate(rm8 rm8Var) {
        long jD = j32.d(rm8Var);
        if (rm8Var instanceof om8) {
            r61 chronology = ((om8) rm8Var).getChronology();
            if (chronology == null) {
                chronology = ISOChronology.getInstance();
            }
            DateTimeZone zone = chronology.getZone();
            if (zone != null) {
                jD = zone.getMillisKeepLocal(getZone(), jD);
            }
        }
        setDate(jD);
    }

    public void setDateTime(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        setMillis(getChronology().getDateTimeMillis(i2, i3, i4, i5, i6, i7, i8));
    }

    public void setDayOfMonth(int i2) {
        setMillis(getChronology().dayOfMonth().set(getMillis(), i2));
    }

    public void setDayOfWeek(int i2) {
        setMillis(getChronology().dayOfWeek().set(getMillis(), i2));
    }

    public void setDayOfYear(int i2) {
        setMillis(getChronology().dayOfYear().set(getMillis(), i2));
    }

    public void setHourOfDay(int i2) {
        setMillis(getChronology().hourOfDay().set(getMillis(), i2));
    }

    @Override // org.joda.time.base.BaseDateTime
    public void setMillis(long j) {
        int i2 = this.iRoundingMode;
        if (i2 == 1) {
            j = this.iRoundingField.roundFloor(j);
        } else if (i2 == 2) {
            j = this.iRoundingField.roundCeiling(j);
        } else if (i2 == 3) {
            j = this.iRoundingField.roundHalfFloor(j);
        } else if (i2 == 4) {
            j = this.iRoundingField.roundHalfCeiling(j);
        } else if (i2 == 5) {
            j = this.iRoundingField.roundHalfEven(j);
        }
        super.setMillis(j);
    }

    public void setMillisOfDay(int i2) {
        setMillis(getChronology().millisOfDay().set(getMillis(), i2));
    }

    public void setMillisOfSecond(int i2) {
        setMillis(getChronology().millisOfSecond().set(getMillis(), i2));
    }

    public void setMinuteOfDay(int i2) {
        setMillis(getChronology().minuteOfDay().set(getMillis(), i2));
    }

    public void setMinuteOfHour(int i2) {
        setMillis(getChronology().minuteOfHour().set(getMillis(), i2));
    }

    public void setMonthOfYear(int i2) {
        setMillis(getChronology().monthOfYear().set(getMillis(), i2));
    }

    public void setRounding(q22 q22Var, int i2) {
        if (q22Var != null && (i2 < 0 || i2 > 5)) {
            zg0.p(dv9.h("Illegal rounding mode: ", i2));
            return;
        }
        this.iRoundingField = i2 == 0 ? null : q22Var;
        if (q22Var == null) {
            i2 = 0;
        }
        this.iRoundingMode = i2;
        setMillis(getMillis());
    }

    public void setSecondOfDay(int i2) {
        setMillis(getChronology().secondOfDay().set(getMillis(), i2));
    }

    public void setSecondOfMinute(int i2) {
        setMillis(getChronology().secondOfMinute().set(getMillis(), i2));
    }

    public void setTime(long j) {
        setMillis(getChronology().millisOfDay().set(getMillis(), ISOChronology.getInstanceUTC().millisOfDay().get(j)));
    }

    public void setWeekOfWeekyear(int i2) {
        setMillis(getChronology().weekOfWeekyear().set(getMillis(), i2));
    }

    public void setWeekyear(int i2) {
        setMillis(getChronology().weekyear().set(getMillis(), i2));
    }

    public void setYear(int i2) {
        setMillis(getChronology().year().set(getMillis(), i2));
    }

    public void setZone(DateTimeZone dateTimeZone) {
        AtomicReference atomicReference = j32.a;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        r61 chronology = getChronology();
        if (chronology.getZone() != dateTimeZone) {
            setChronology(chronology.withZone(dateTimeZone));
        }
    }

    public void setZoneRetainFields(DateTimeZone dateTimeZone) {
        AtomicReference atomicReference = j32.a;
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        DateTimeZone zone = getZone();
        if (zone == null) {
            zone = DateTimeZone.getDefault();
        }
        if (dateTimeZone == zone) {
            return;
        }
        long millisKeepLocal = zone.getMillisKeepLocal(dateTimeZone, getMillis());
        setChronology(getChronology().withZone(dateTimeZone));
        setMillis(millisKeepLocal);
    }

    public Property weekOfWeekyear() {
        return new Property(this, getChronology().weekOfWeekyear());
    }

    public Property weekyear() {
        return new Property(this, getChronology().weekyear());
    }

    public Property year() {
        return new Property(this, getChronology().year());
    }

    public Property yearOfCentury() {
        return new Property(this, getChronology().yearOfCentury());
    }

    public Property yearOfEra() {
        return new Property(this, getChronology().yearOfEra());
    }

    public static MutableDateTime parse(String str, r22 r22Var) {
        return r22Var.a(str).toMutableDateTime();
    }

    public MutableDateTime(DateTimeZone dateTimeZone) {
        super(dateTimeZone);
    }

    public MutableDateTime(r61 r61Var) {
        super(r61Var);
    }

    public MutableDateTime(long j) {
        super(j);
    }

    public MutableDateTime(long j, DateTimeZone dateTimeZone) {
        super(j, dateTimeZone);
    }

    public static MutableDateTime now() {
        return new MutableDateTime();
    }

    public MutableDateTime(long j, r61 r61Var) {
        super(j, r61Var);
    }

    public static MutableDateTime now(r61 r61Var) {
        if (r61Var != null) {
            return new MutableDateTime(r61Var);
        }
        j2b.o("Chronology must not be null");
        return null;
    }

    public MutableDateTime(Object obj) {
        super(obj, (r61) null);
    }

    public MutableDateTime(Object obj, DateTimeZone dateTimeZone) {
        super(obj, dateTimeZone);
    }

    public MutableDateTime() {
    }

    public MutableDateTime(int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        super(i2, i3, i4, i5, i6, i7, i8);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Property extends AbstractReadableInstantFieldProperty {
        private static final long serialVersionUID = -4481126543819298617L;
        private q22 iField;
        private MutableDateTime iInstant;

        public Property(MutableDateTime mutableDateTime, q22 q22Var) {
            this.iInstant = mutableDateTime;
            this.iField = q22Var;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            this.iInstant = (MutableDateTime) objectInputStream.readObject();
            this.iField = ((DateTimeFieldType) objectInputStream.readObject()).getField(this.iInstant.getChronology());
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeObject(this.iInstant);
            objectOutputStream.writeObject(this.iField.getType());
        }

        public MutableDateTime add(int i2) {
            this.iInstant.setMillis(getField().add(this.iInstant.getMillis(), i2));
            return this.iInstant;
        }

        public MutableDateTime addWrapField(int i2) {
            this.iInstant.setMillis(getField().addWrapField(this.iInstant.getMillis(), i2));
            return this.iInstant;
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public r61 getChronology() {
            return this.iInstant.getChronology();
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public q22 getField() {
            return this.iField;
        }

        @Override // org.joda.time.field.AbstractReadableInstantFieldProperty
        public long getMillis() {
            return this.iInstant.getMillis();
        }

        public MutableDateTime getMutableDateTime() {
            return this.iInstant;
        }

        public MutableDateTime roundCeiling() {
            this.iInstant.setMillis(getField().roundCeiling(this.iInstant.getMillis()));
            return this.iInstant;
        }

        public MutableDateTime roundFloor() {
            this.iInstant.setMillis(getField().roundFloor(this.iInstant.getMillis()));
            return this.iInstant;
        }

        public MutableDateTime roundHalfCeiling() {
            this.iInstant.setMillis(getField().roundHalfCeiling(this.iInstant.getMillis()));
            return this.iInstant;
        }

        public MutableDateTime roundHalfEven() {
            this.iInstant.setMillis(getField().roundHalfEven(this.iInstant.getMillis()));
            return this.iInstant;
        }

        public MutableDateTime roundHalfFloor() {
            this.iInstant.setMillis(getField().roundHalfFloor(this.iInstant.getMillis()));
            return this.iInstant;
        }

        public MutableDateTime set(int i2) {
            this.iInstant.setMillis(getField().set(this.iInstant.getMillis(), i2));
            return this.iInstant;
        }

        public MutableDateTime add(long j) {
            this.iInstant.setMillis(getField().add(this.iInstant.getMillis(), j));
            return this.iInstant;
        }

        public MutableDateTime set(String str, Locale locale) {
            this.iInstant.setMillis(getField().set(this.iInstant.getMillis(), str, locale));
            return this.iInstant;
        }

        public MutableDateTime set(String str) {
            set(str, null);
            return this.iInstant;
        }
    }

    public MutableDateTime(int i2, int i3, int i4, int i5, int i6, int i7, int i8, DateTimeZone dateTimeZone) {
        super(i2, i3, i4, i5, i6, i7, i8, dateTimeZone);
    }

    public MutableDateTime(int i2, int i3, int i4, int i5, int i6, int i7, int i8, r61 r61Var) {
        super(i2, i3, i4, i5, i6, i7, i8, r61Var);
    }

    public void add(pm8 pm8Var) {
        add(pm8Var, 1);
    }

    public void add(pm8 pm8Var, int i2) {
        if (pm8Var != null) {
            add(yk7.W(i2, pm8Var.getMillis()));
        }
    }

    public void add(zm8 zm8Var) {
        add(zm8Var, 1);
    }

    public void setTime(rm8 rm8Var) {
        long jD = j32.d(rm8Var);
        DateTimeZone zone = j32.c(rm8Var).getZone();
        if (zone != null) {
            jD = zone.getMillisKeepLocal(DateTimeZone.UTC, jD);
        }
        setTime(jD);
    }

    public void add(zm8 zm8Var, int i2) {
        if (zm8Var != null) {
            setMillis(getChronology().add(zm8Var, getMillis(), i2));
        }
    }

    public void add(long j) {
        setMillis(yk7.U(getMillis(), j));
    }

    public void setTime(int i2, int i3, int i4, int i5) {
        setMillis(getChronology().getDateTimeMillis(getMillis(), i2, i3, i4, i5));
    }

    public void setDate(long j) {
        setMillis(getChronology().millisOfDay().set(j, getMillisOfDay()));
    }

    public void setRounding(q22 q22Var) {
        setRounding(q22Var, 1);
    }

    public void setDate(int i2, int i3, int i4) {
        setDate(getChronology().getDateTimeMillis(i2, i3, i4, 0));
    }

    public void setMillis(rm8 rm8Var) {
        setMillis(j32.d(rm8Var));
    }
}
