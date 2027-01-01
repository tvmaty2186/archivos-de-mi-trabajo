package org.joda.time;

import defpackage.do7;
import defpackage.j32;
import defpackage.r61;
import defpackage.rm8;
import defpackage.sm8;
import defpackage.w34;
import defpackage.xm8;
import defpackage.yk7;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.convert.FromString;
import org.joda.convert.ToString;
import org.joda.time.base.BaseSingleFieldPeriod;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class Months extends BaseSingleFieldPeriod {
    private static final long serialVersionUID = 87525275727380867L;
    public static final Months ZERO = new Months(0);
    public static final Months ONE = new Months(1);
    public static final Months TWO = new Months(2);
    public static final Months THREE = new Months(3);
    public static final Months FOUR = new Months(4);
    public static final Months FIVE = new Months(5);
    public static final Months SIX = new Months(6);
    public static final Months SEVEN = new Months(7);
    public static final Months EIGHT = new Months(8);
    public static final Months NINE = new Months(9);
    public static final Months TEN = new Months(10);
    public static final Months ELEVEN = new Months(11);
    public static final Months TWELVE = new Months(12);
    public static final Months MAX_VALUE = new Months(Integer.MAX_VALUE);
    public static final Months MIN_VALUE = new Months(Integer.MIN_VALUE);
    private static final do7 PARSER = w34.R().d(PeriodType.months());

    private Months(int i2) {
        super(i2);
    }

    public static Months months(int i2) {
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
            case 8:
                return EIGHT;
            case 9:
                return NINE;
            case 10:
                return TEN;
            case 11:
                return ELEVEN;
            case 12:
                return TWELVE;
            default:
                return new Months(i2);
        }
    }

    public static Months monthsBetween(xm8 xm8Var, xm8 xm8Var2) {
        if (!(xm8Var instanceof LocalDate) || !(xm8Var2 instanceof LocalDate)) {
            return months(BaseSingleFieldPeriod.between(xm8Var, xm8Var2, ZERO));
        }
        r61 chronology = xm8Var.getChronology();
        AtomicReference atomicReference = j32.a;
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        return months(chronology.months().getDifference(((LocalDate) xm8Var2).getLocalMillis(), ((LocalDate) xm8Var).getLocalMillis()));
    }

    public static Months monthsIn(sm8 sm8Var) {
        return sm8Var == null ? ZERO : months(BaseSingleFieldPeriod.between(sm8Var.getStart(), sm8Var.getEnd(), DurationFieldType.months()));
    }

    @FromString
    public static Months parseMonths(String str) {
        return str == null ? ZERO : months(PARSER.b(str).getMonths());
    }

    private Object readResolve() {
        return months(getValue());
    }

    public Months dividedBy(int i2) {
        return i2 == 1 ? this : months(getValue() / i2);
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod
    public DurationFieldType getFieldType() {
        return DurationFieldType.months();
    }

    public int getMonths() {
        return getValue();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod, defpackage.zm8
    public PeriodType getPeriodType() {
        return PeriodType.months();
    }

    public boolean isGreaterThan(Months months) {
        if (months == null) {
            return getValue() > 0;
        }
        return getValue() > months.getValue();
    }

    public boolean isLessThan(Months months) {
        if (months == null) {
            return getValue() < 0;
        }
        return getValue() < months.getValue();
    }

    public Months minus(Months months) {
        return months == null ? this : minus(months.getValue());
    }

    public Months multipliedBy(int i2) {
        return months(yk7.V(getValue(), i2));
    }

    public Months negated() {
        return months(yk7.Y(getValue()));
    }

    public Months plus(int i2) {
        return i2 == 0 ? this : months(yk7.T(getValue(), i2));
    }

    @ToString
    public String toString() {
        return "P" + String.valueOf(getValue()) + "M";
    }

    public Months minus(int i2) {
        return plus(yk7.Y(i2));
    }

    public Months plus(Months months) {
        return months == null ? this : plus(months.getValue());
    }

    public static Months monthsBetween(rm8 rm8Var, rm8 rm8Var2) {
        return months(BaseSingleFieldPeriod.between(rm8Var, rm8Var2, DurationFieldType.months()));
    }
}
