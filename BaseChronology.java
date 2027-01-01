package org.joda.time.chrono;

import defpackage.f33;
import defpackage.q22;
import defpackage.r61;
import defpackage.xm8;
import defpackage.yk7;
import defpackage.zm8;
import java.io.Serializable;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.DurationFieldType;
import org.joda.time.IllegalFieldValueException;
import org.joda.time.field.UnsupportedDateTimeField;
import org.joda.time.field.UnsupportedDurationField;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class BaseChronology extends r61 implements Serializable {
    private static final long serialVersionUID = -7310865996721419676L;

    @Override // defpackage.r61
    public long add(zm8 zm8Var, long j, int i2) {
        if (i2 != 0 && zm8Var != null) {
            int size = zm8Var.size();
            for (int i3 = 0; i3 < size; i3++) {
                long value = zm8Var.getValue(i3);
                if (value != 0) {
                    j = zm8Var.getFieldType(i3).getField(this).add(j, value * ((long) i2));
                }
            }
        }
        return j;
    }

    @Override // defpackage.r61
    public f33 centuries() {
        return UnsupportedDurationField.getInstance(DurationFieldType.centuries());
    }

    @Override // defpackage.r61
    public q22 centuryOfEra() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.centuryOfEra(), centuries());
    }

    @Override // defpackage.r61
    public q22 clockhourOfDay() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.clockhourOfDay(), hours());
    }

    @Override // defpackage.r61
    public q22 clockhourOfHalfday() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.clockhourOfHalfday(), hours());
    }

    @Override // defpackage.r61
    public q22 dayOfMonth() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.dayOfMonth(), days());
    }

    @Override // defpackage.r61
    public q22 dayOfWeek() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.dayOfWeek(), days());
    }

    @Override // defpackage.r61
    public q22 dayOfYear() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.dayOfYear(), days());
    }

    @Override // defpackage.r61
    public f33 days() {
        return UnsupportedDurationField.getInstance(DurationFieldType.days());
    }

    @Override // defpackage.r61
    public q22 era() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.era(), eras());
    }

    @Override // defpackage.r61
    public f33 eras() {
        return UnsupportedDurationField.getInstance(DurationFieldType.eras());
    }

    @Override // defpackage.r61
    public int[] get(zm8 zm8Var, long j) {
        int size = zm8Var.size();
        int[] iArr = new int[size];
        long jAdd = 0;
        if (j != 0) {
            for (int i2 = 0; i2 < size; i2++) {
                f33 field = zm8Var.getFieldType(i2).getField(this);
                if (field.isPrecise()) {
                    int difference = field.getDifference(j, jAdd);
                    jAdd = field.add(jAdd, difference);
                    iArr[i2] = difference;
                }
            }
        }
        return iArr;
    }

    @Override // defpackage.r61
    public long getDateTimeMillis(int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws IllegalArgumentException {
        return millisOfSecond().set(secondOfMinute().set(minuteOfHour().set(hourOfDay().set(dayOfMonth().set(monthOfYear().set(year().set(0L, i2), i3), i4), i5), i6), i7), i8);
    }

    @Override // defpackage.r61
    public abstract DateTimeZone getZone();

    @Override // defpackage.r61
    public q22 halfdayOfDay() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.halfdayOfDay(), halfdays());
    }

    @Override // defpackage.r61
    public f33 halfdays() {
        return UnsupportedDurationField.getInstance(DurationFieldType.halfdays());
    }

    @Override // defpackage.r61
    public q22 hourOfDay() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.hourOfDay(), hours());
    }

    @Override // defpackage.r61
    public q22 hourOfHalfday() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.hourOfHalfday(), hours());
    }

    @Override // defpackage.r61
    public f33 hours() {
        return UnsupportedDurationField.getInstance(DurationFieldType.hours());
    }

    @Override // defpackage.r61
    public f33 millis() {
        return UnsupportedDurationField.getInstance(DurationFieldType.millis());
    }

    @Override // defpackage.r61
    public q22 millisOfDay() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.millisOfDay(), millis());
    }

    @Override // defpackage.r61
    public q22 millisOfSecond() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.millisOfSecond(), millis());
    }

    @Override // defpackage.r61
    public q22 minuteOfDay() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.minuteOfDay(), minutes());
    }

    @Override // defpackage.r61
    public q22 minuteOfHour() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.minuteOfHour(), minutes());
    }

    @Override // defpackage.r61
    public f33 minutes() {
        return UnsupportedDurationField.getInstance(DurationFieldType.minutes());
    }

    @Override // defpackage.r61
    public q22 monthOfYear() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.monthOfYear(), months());
    }

    @Override // defpackage.r61
    public f33 months() {
        return UnsupportedDurationField.getInstance(DurationFieldType.months());
    }

    @Override // defpackage.r61
    public q22 secondOfDay() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.secondOfDay(), seconds());
    }

    @Override // defpackage.r61
    public q22 secondOfMinute() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.secondOfMinute(), seconds());
    }

    @Override // defpackage.r61
    public f33 seconds() {
        return UnsupportedDurationField.getInstance(DurationFieldType.seconds());
    }

    @Override // defpackage.r61
    public long set(xm8 xm8Var, long j) {
        int size = xm8Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            j = xm8Var.getFieldType(i2).getField(this).set(j, xm8Var.getValue(i2));
        }
        return j;
    }

    @Override // defpackage.r61
    public abstract String toString();

    @Override // defpackage.r61
    public void validate(xm8 xm8Var, int[] iArr) {
        int size = xm8Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            int i3 = iArr[i2];
            q22 field = xm8Var.getField(i2);
            if (i3 < field.getMinimumValue()) {
                throw new IllegalFieldValueException(field.getType(), Integer.valueOf(i3), Integer.valueOf(field.getMinimumValue()), (Number) null);
            }
            if (i3 > field.getMaximumValue()) {
                throw new IllegalFieldValueException(field.getType(), Integer.valueOf(i3), (Number) null, Integer.valueOf(field.getMaximumValue()));
            }
        }
        for (int i4 = 0; i4 < size; i4++) {
            int i5 = iArr[i4];
            q22 field2 = xm8Var.getField(i4);
            if (i5 < field2.getMinimumValue(xm8Var, iArr)) {
                throw new IllegalFieldValueException(field2.getType(), Integer.valueOf(i5), Integer.valueOf(field2.getMinimumValue(xm8Var, iArr)), (Number) null);
            }
            if (i5 > field2.getMaximumValue(xm8Var, iArr)) {
                throw new IllegalFieldValueException(field2.getType(), Integer.valueOf(i5), (Number) null, Integer.valueOf(field2.getMaximumValue(xm8Var, iArr)));
            }
        }
    }

    @Override // defpackage.r61
    public q22 weekOfWeekyear() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.weekOfWeekyear(), weeks());
    }

    @Override // defpackage.r61
    public f33 weeks() {
        return UnsupportedDurationField.getInstance(DurationFieldType.weeks());
    }

    @Override // defpackage.r61
    public q22 weekyear() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.weekyear(), weekyears());
    }

    @Override // defpackage.r61
    public q22 weekyearOfCentury() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.weekyearOfCentury(), weekyears());
    }

    @Override // defpackage.r61
    public f33 weekyears() {
        return UnsupportedDurationField.getInstance(DurationFieldType.weekyears());
    }

    @Override // defpackage.r61
    public abstract r61 withUTC();

    @Override // defpackage.r61
    public abstract r61 withZone(DateTimeZone dateTimeZone);

    @Override // defpackage.r61
    public q22 year() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.year(), years());
    }

    @Override // defpackage.r61
    public q22 yearOfCentury() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.yearOfCentury(), years());
    }

    @Override // defpackage.r61
    public q22 yearOfEra() {
        return UnsupportedDateTimeField.getInstance(DateTimeFieldType.yearOfEra(), years());
    }

    @Override // defpackage.r61
    public f33 years() {
        return UnsupportedDurationField.getInstance(DurationFieldType.years());
    }

    @Override // defpackage.r61
    public long add(long j, long j2, int i2) {
        return (j2 == 0 || i2 == 0) ? j : yk7.U(j, yk7.W(i2, j2));
    }

    @Override // defpackage.r61
    public int[] get(zm8 zm8Var, long j, long j2) {
        int size = zm8Var.size();
        int[] iArr = new int[size];
        if (j != j2) {
            for (int i2 = 0; i2 < size; i2++) {
                f33 field = zm8Var.getFieldType(i2).getField(this);
                int difference = field.getDifference(j2, j);
                if (difference != 0) {
                    j = field.add(j, difference);
                }
                iArr[i2] = difference;
            }
        }
        return iArr;
    }

    @Override // defpackage.r61
    public int[] get(xm8 xm8Var, long j) {
        int size = xm8Var.size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = xm8Var.getFieldType(i2).getField(this).get(j);
        }
        return iArr;
    }

    @Override // defpackage.r61
    public long getDateTimeMillis(int i2, int i3, int i4, int i5) throws IllegalArgumentException {
        return millisOfDay().set(dayOfMonth().set(monthOfYear().set(year().set(0L, i2), i3), i4), i5);
    }

    @Override // defpackage.r61
    public long getDateTimeMillis(long j, int i2, int i3, int i4, int i5) throws IllegalArgumentException {
        return millisOfSecond().set(secondOfMinute().set(minuteOfHour().set(hourOfDay().set(j, i2), i3), i4), i5);
    }
}
