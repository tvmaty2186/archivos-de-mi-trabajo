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
public final class Weeks extends BaseSingleFieldPeriod {
    private static final long serialVersionUID = 87525275727380866L;
    public static final Weeks ZERO = new Weeks(0);
    public static final Weeks ONE = new Weeks(1);
    public static final Weeks TWO = new Weeks(2);
    public static final Weeks THREE = new Weeks(3);
    public static final Weeks MAX_VALUE = new Weeks(Integer.MAX_VALUE);
    public static final Weeks MIN_VALUE = new Weeks(Integer.MIN_VALUE);
    private static final do7 PARSER = w34.R().d(PeriodType.weeks());

    private Weeks(int i2) {
        super(i2);
    }

    @FromString
    public static Weeks parseWeeks(String str) {
        return str == null ? ZERO : weeks(PARSER.b(str).getWeeks());
    }

    private Object readResolve() {
        return weeks(getValue());
    }

    public static Weeks standardWeeksIn(zm8 zm8Var) {
        return weeks(BaseSingleFieldPeriod.standardPeriodIn(zm8Var, 604800000L));
    }

    public static Weeks weeks(int i2) {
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
            return i2 != 3 ? new Weeks(i2) : THREE;
        }
        return TWO;
    }

    public static Weeks weeksBetween(xm8 xm8Var, xm8 xm8Var2) {
        if (!(xm8Var instanceof LocalDate) || !(xm8Var2 instanceof LocalDate)) {
            return weeks(BaseSingleFieldPeriod.between(xm8Var, xm8Var2, ZERO));
        }
        r61 chronology = xm8Var.getChronology();
        AtomicReference atomicReference = j32.a;
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        return weeks(chronology.weeks().getDifference(((LocalDate) xm8Var2).getLocalMillis(), ((LocalDate) xm8Var).getLocalMillis()));
    }

    public static Weeks weeksIn(sm8 sm8Var) {
        return sm8Var == null ? ZERO : weeks(BaseSingleFieldPeriod.between(sm8Var.getStart(), sm8Var.getEnd(), DurationFieldType.weeks()));
    }

    public Weeks dividedBy(int i2) {
        return i2 == 1 ? this : weeks(getValue() / i2);
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod
    public DurationFieldType getFieldType() {
        return DurationFieldType.weeks();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod, defpackage.zm8
    public PeriodType getPeriodType() {
        return PeriodType.weeks();
    }

    public int getWeeks() {
        return getValue();
    }

    public boolean isGreaterThan(Weeks weeks) {
        if (weeks == null) {
            return getValue() > 0;
        }
        return getValue() > weeks.getValue();
    }

    public boolean isLessThan(Weeks weeks) {
        if (weeks == null) {
            return getValue() < 0;
        }
        return getValue() < weeks.getValue();
    }

    public Weeks minus(Weeks weeks) {
        return weeks == null ? this : minus(weeks.getValue());
    }

    public Weeks multipliedBy(int i2) {
        return weeks(yk7.V(getValue(), i2));
    }

    public Weeks negated() {
        return weeks(yk7.Y(getValue()));
    }

    public Weeks plus(int i2) {
        return i2 == 0 ? this : weeks(yk7.T(getValue(), i2));
    }

    public Days toStandardDays() {
        return Days.days(yk7.V(getValue(), 7));
    }

    public Duration toStandardDuration() {
        return new Duration(((long) getValue()) * 604800000);
    }

    public Hours toStandardHours() {
        return Hours.hours(yk7.V(getValue(), 168));
    }

    public Minutes toStandardMinutes() {
        return Minutes.minutes(yk7.V(getValue(), 10080));
    }

    public Seconds toStandardSeconds() {
        return Seconds.seconds(yk7.V(getValue(), 604800));
    }

    @ToString
    public String toString() {
        return "P" + String.valueOf(getValue()) + "W";
    }

    public Weeks minus(int i2) {
        return plus(yk7.Y(i2));
    }

    public Weeks plus(Weeks weeks) {
        return weeks == null ? this : plus(weeks.getValue());
    }

    public static Weeks weeksBetween(rm8 rm8Var, rm8 rm8Var2) {
        return weeks(BaseSingleFieldPeriod.between(rm8Var, rm8Var2, DurationFieldType.weeks()));
    }
}
