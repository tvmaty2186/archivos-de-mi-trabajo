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
public final class Years extends BaseSingleFieldPeriod {
    private static final long serialVersionUID = 87525275727380868L;
    public static final Years ZERO = new Years(0);
    public static final Years ONE = new Years(1);
    public static final Years TWO = new Years(2);
    public static final Years THREE = new Years(3);
    public static final Years MAX_VALUE = new Years(Integer.MAX_VALUE);
    public static final Years MIN_VALUE = new Years(Integer.MIN_VALUE);
    private static final do7 PARSER = w34.R().d(PeriodType.years());

    private Years(int i2) {
        super(i2);
    }

    @FromString
    public static Years parseYears(String str) {
        return str == null ? ZERO : years(PARSER.b(str).getYears());
    }

    private Object readResolve() {
        return years(getValue());
    }

    public static Years years(int i2) {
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
            return i2 != 3 ? new Years(i2) : THREE;
        }
        return TWO;
    }

    public static Years yearsBetween(xm8 xm8Var, xm8 xm8Var2) {
        if (!(xm8Var instanceof LocalDate) || !(xm8Var2 instanceof LocalDate)) {
            return years(BaseSingleFieldPeriod.between(xm8Var, xm8Var2, ZERO));
        }
        r61 chronology = xm8Var.getChronology();
        AtomicReference atomicReference = j32.a;
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        return years(chronology.years().getDifference(((LocalDate) xm8Var2).getLocalMillis(), ((LocalDate) xm8Var).getLocalMillis()));
    }

    public static Years yearsIn(sm8 sm8Var) {
        return sm8Var == null ? ZERO : years(BaseSingleFieldPeriod.between(sm8Var.getStart(), sm8Var.getEnd(), DurationFieldType.years()));
    }

    public Years dividedBy(int i2) {
        return i2 == 1 ? this : years(getValue() / i2);
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod
    public DurationFieldType getFieldType() {
        return DurationFieldType.years();
    }

    @Override // org.joda.time.base.BaseSingleFieldPeriod, defpackage.zm8
    public PeriodType getPeriodType() {
        return PeriodType.years();
    }

    public int getYears() {
        return getValue();
    }

    public boolean isGreaterThan(Years years) {
        if (years == null) {
            return getValue() > 0;
        }
        return getValue() > years.getValue();
    }

    public boolean isLessThan(Years years) {
        if (years == null) {
            return getValue() < 0;
        }
        return getValue() < years.getValue();
    }

    public Years minus(Years years) {
        return years == null ? this : minus(years.getValue());
    }

    public Years multipliedBy(int i2) {
        return years(yk7.V(getValue(), i2));
    }

    public Years negated() {
        return years(yk7.Y(getValue()));
    }

    public Years plus(int i2) {
        return i2 == 0 ? this : years(yk7.T(getValue(), i2));
    }

    @ToString
    public String toString() {
        return "P" + String.valueOf(getValue()) + "Y";
    }

    public Years minus(int i2) {
        return plus(yk7.Y(i2));
    }

    public Years plus(Years years) {
        return years == null ? this : plus(years.getValue());
    }

    public static Years yearsBetween(rm8 rm8Var, rm8 rm8Var2) {
        return years(BaseSingleFieldPeriod.between(rm8Var, rm8Var2, DurationFieldType.years()));
    }
}
