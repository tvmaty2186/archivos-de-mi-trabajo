package defpackage;

import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class r61 {
    public abstract long add(long j, long j2, int i2);

    public abstract long add(zm8 zm8Var, long j, int i2);

    public abstract f33 centuries();

    public abstract q22 centuryOfEra();

    public abstract q22 clockhourOfDay();

    public abstract q22 clockhourOfHalfday();

    public abstract q22 dayOfMonth();

    public abstract q22 dayOfWeek();

    public abstract q22 dayOfYear();

    public abstract f33 days();

    public abstract q22 era();

    public abstract f33 eras();

    public abstract int[] get(xm8 xm8Var, long j);

    public abstract int[] get(zm8 zm8Var, long j);

    public abstract int[] get(zm8 zm8Var, long j, long j2);

    public abstract long getDateTimeMillis(int i2, int i3, int i4, int i5);

    public abstract long getDateTimeMillis(int i2, int i3, int i4, int i5, int i6, int i7, int i8);

    public abstract long getDateTimeMillis(long j, int i2, int i3, int i4, int i5);

    public abstract DateTimeZone getZone();

    public abstract q22 halfdayOfDay();

    public abstract f33 halfdays();

    public abstract q22 hourOfDay();

    public abstract q22 hourOfHalfday();

    public abstract f33 hours();

    public abstract f33 millis();

    public abstract q22 millisOfDay();

    public abstract q22 millisOfSecond();

    public abstract q22 minuteOfDay();

    public abstract q22 minuteOfHour();

    public abstract f33 minutes();

    public abstract q22 monthOfYear();

    public abstract f33 months();

    public abstract q22 secondOfDay();

    public abstract q22 secondOfMinute();

    public abstract f33 seconds();

    public abstract long set(xm8 xm8Var, long j);

    public abstract String toString();

    public abstract void validate(xm8 xm8Var, int[] iArr);

    public abstract q22 weekOfWeekyear();

    public abstract f33 weeks();

    public abstract q22 weekyear();

    public abstract q22 weekyearOfCentury();

    public abstract f33 weekyears();

    public abstract r61 withUTC();

    public abstract r61 withZone(DateTimeZone dateTimeZone);

    public abstract q22 year();

    public abstract q22 yearOfCentury();

    public abstract q22 yearOfEra();

    public abstract f33 years();
}
