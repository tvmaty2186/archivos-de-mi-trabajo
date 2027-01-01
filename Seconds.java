package org.joda.time;

import defpackage.do7;
import defpackage.j32;
import defpackage.r61;
import defpackage.rm8;
import defpackage.sm8;
import defpackage.w34;
import defpackage.xm8;
import defpackage.yk7;
import defpackage.zm8;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.base.BaseSingleFieldPeriod;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class Seconds extends BaseSingleFieldPeriod {
    private static final long serialVersionUID = 87525275727380862L;
    public static final Seconds ZERO = new Seconds(0);
    public static final Seconds ONE = new Seconds(1);
    public static final Seconds TWO = new Seconds(2);
    public static final Seconds THREE = new Seconds(3);
    public static final Seconds MAX_VALUE = new Seconds(Integer.MAX_VALUE);
    public static final Seconds MIN_VALUE = new Seconds(Integer.MIN_VALUE);
    private static final do7 PARSER = w34.R().d(PeriodType.seconds());

    private Seconds(int i2) {
        super(i2);
    }

    @FromString
    public static Seconds parseSeconds(String str) {
        return str == null ? ZERO : seconds(PARSER.b(str).getSeconds());
    }

    private Object readResolve() {
        return seconds(getValue());
    }

    public static Seconds seconds(int i2) {
        if (i2 == Integer.MIN_VALUE) {
            return MIN_VALUE;
        }
        if (i2 == Integer.MAX_VALUE) {
            return MAX_VALUE;
        }
        if (i2 == 0) {
            return ZERO;
        }
        if (i2 == 1) {
            return ONE;
        }
        if (i2 != 2) {
            return i2 != 3 ? new Seconds(i2) : THREE;
        }
        return TWO;
    }

    public static Seconds secondsBetween(xm8 xm8Var, xm8 xm8Var2) {
        if (!(xm8Var instanceof LocalTime) || !(xm8Var2 instanceof LocalTime)) {
            return seconds(BaseSingleFieldPeriod.between(xm8Var, xm8Var2, ZERO));
        }
        r61 chronology = xm8Var.getChronology();
        AtomicReference atomicReference = j32.a;
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        return seconds(chronology.seconds().getDifference(((LocalTime) xm8Var2).getLocalMillis(), ((LocalTime) xm8Var).getLocalMillis()));
    }

    public static Seconds secondsIn(sm8 sm8Var) {
        return sm8Var == null ? ZERO : seconds(BaseSingleFieldPeriod.between(sm8Var.getStart(), sm8Var.getEnd(), DurationFieldType.seconds()));
    }

    public static Seconds standardSecondsIn(zm8 zm8Var) {
        return seconds(BaseSingleFieldPeriod.standardPeriodIn(zm8Var, 1000L));
    }

    public Seconds dividedBy(int i2) {
        return i2 == 1 ? this : seconds(getValue() / i2);
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod
    public DurationFieldType getFieldType() {
        return DurationFieldType.seconds();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod, defpackage.zm8
    public PeriodType getPeriodType() {
        return PeriodType.seconds();
    }

    public int getSeconds() {
        return getValue();
    }

    public boolean isGreaterThan(Seconds seconds) {
        if (seconds == null) {
            return getValue() > 0;
        }
        return getValue() > seconds.getValue();
    }

    public boolean isLessThan(Seconds seconds) {
        if (seconds == null) {
            return getValue() < 0;
        }
        return getValue() < seconds.getValue();
    }

    public Seconds minus(Seconds seconds) {
        return seconds == null ? this : minus(seconds.getValue());
    }

    public Seconds multipliedBy(int i2) {
        return seconds(yk7.V(getValue(), i2));
    }

    public Seconds negated() {
        return seconds(yk7.Y(getValue()));
    }

    public Seconds plus(int i2) {
        return i2 == 0 ? this : seconds(yk7.T(getValue(), i2));
    }

    public Days toStandardDays() {
        return Days.days(getValue() / 86400);
    }

    public Duration toStandardDuration() {
        return new Duration(((long) getValue()) * 1000);
    }

    public Hours toStandardHours() {
        return Hours.hours(getValue() / 3600);
    }

    public Minutes toStandardMinutes() {
        return Minutes.minutes(getValue() / 60);
    }

    public Weeks toStandardWeeks() {
        return Weeks.weeks(getValue() / 604800);
    }

    @ToString
    public String toString() {
        return "PT" + String.valueOf(getValue()) + "S";
    }

    public Seconds minus(int i2) {
        return plus(yk7.Y(i2));
    }

    public Seconds plus(Seconds seconds) {
        return seconds == null ? this : plus(seconds.getValue());
    }

    public static Seconds secondsBetween(rm8 rm8Var, rm8 rm8Var2) {
        return seconds(BaseSingleFieldPeriod.between(rm8Var, rm8Var2, DurationFieldType.seconds()));
    }
}
