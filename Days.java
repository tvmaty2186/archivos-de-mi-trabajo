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
public final class Days extends BaseSingleFieldPeriod {
    private static final long serialVersionUID = 87525275727380865L;
    public static final Days ZERO = new Days(0);
    public static final Days ONE = new Days(1);
    public static final Days TWO = new Days(2);
    public static final Days THREE = new Days(3);
    public static final Days FOUR = new Days(4);
    public static final Days FIVE = new Days(5);
    public static final Days SIX = new Days(6);
    public static final Days SEVEN = new Days(7);
    public static final Days MAX_VALUE = new Days(Integer.MAX_VALUE);
    public static final Days MIN_VALUE = new Days(Integer.MIN_VALUE);
    private static final do7 PARSER = w34.R().d(PeriodType.days());

    private Days(int i2) {
        super(i2);
    }

    public static Days days(int i2) {
        if (i2 == Integer.MIN_VALUE) {
            return MIN_VALUE;
        }
        if (i2 == Integer.MAX_VALUE) {
            return MAX_VALUE;
        }
        switch (i2) {
            case 0:
                return ZERO;
            case 1:
                return ONE;
            case 2:
                return TWO;
            case 3:
                return THREE;
            case 4:
                return FOUR;
            case 5:
                return FIVE;
            case 6:
                return SIX;
            case 7:
                return SEVEN;
            default:
                return new Days(i2);
        }
    }

    public static Days daysBetween(xm8 xm8Var, xm8 xm8Var2) {
        if (!(xm8Var instanceof LocalDate) || !(xm8Var2 instanceof LocalDate)) {
            return days(BaseSingleFieldPeriod.between(xm8Var, xm8Var2, ZERO));
        }
        r61 chronology = xm8Var.getChronology();
        AtomicReference atomicReference = j32.a;
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        return days(chronology.days().getDifference(((LocalDate) xm8Var2).getLocalMillis(), ((LocalDate) xm8Var).getLocalMillis()));
    }

    public static Days daysIn(sm8 sm8Var) {
        return sm8Var == null ? ZERO : days(BaseSingleFieldPeriod.between(sm8Var.getStart(), sm8Var.getEnd(), DurationFieldType.days()));
    }

    @FromString
    public static Days parseDays(String str) {
        return str == null ? ZERO : days(PARSER.b(str).getDays());
    }

    private Object readResolve() {
        return days(getValue());
    }

    public static Days standardDaysIn(zm8 zm8Var) {
        return days(BaseSingleFieldPeriod.standardPeriodIn(zm8Var, 86400000L));
    }

    public Days dividedBy(int i2) {
        return i2 == 1 ? this : days(getValue() / i2);
    }

    public int getDays() {
        return getValue();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod
    public DurationFieldType getFieldType() {
        return DurationFieldType.days();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod, defpackage.zm8
    public PeriodType getPeriodType() {
        return PeriodType.days();
    }

    public boolean isGreaterThan(Days days) {
        if (days == null) {
            return getValue() > 0;
        }
        return getValue() > days.getValue();
    }

    public boolean isLessThan(Days days) {
        if (days == null) {
            return getValue() < 0;
        }
        return getValue() < days.getValue();
    }

    public Days minus(Days days) {
        return days == null ? this : minus(days.getValue());
    }

    public Days multipliedBy(int i2) {
        return days(yk7.V(getValue(), i2));
    }

    public Days negated() {
        return days(yk7.Y(getValue()));
    }

    public Days plus(int i2) {
        return i2 == 0 ? this : days(yk7.T(getValue(), i2));
    }

    public Duration toStandardDuration() {
        return new Duration(((long) getValue()) * 86400000);
    }

    public Hours toStandardHours() {
        return Hours.hours(yk7.V(getValue(), 24));
    }

    public Minutes toStandardMinutes() {
        return Minutes.minutes(yk7.V(getValue(), 1440));
    }

    public Seconds toStandardSeconds() {
        return Seconds.seconds(yk7.V(getValue(), 86400));
    }

    public Weeks toStandardWeeks() {
        return Weeks.weeks(getValue() / 7);
    }

    @ToString
    public String toString() {
        return "P" + String.valueOf(getValue()) + "D";
    }

    public Days minus(int i2) {
        return plus(yk7.Y(i2));
    }

    public Days plus(Days days) {
        return days == null ? this : plus(days.getValue());
    }

    public static Days daysBetween(rm8 rm8Var, rm8 rm8Var2) {
        return days(BaseSingleFieldPeriod.between(rm8Var, rm8Var2, DurationFieldType.days()));
    }
}
