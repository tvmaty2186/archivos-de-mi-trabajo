package defpackage;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTime;
import org.joda.time.Duration;
import org.joda.time.Interval;
import org.joda.time.MutableInterval;
import org.joda.time.Period;
import org.joda.time.PeriodType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class z0 implements sm8 {
    public void checkInterval(long j, long j2) {
        if (j2 >= j) {
            return;
        }
        zg0.p("The end instant must be greater than the start instant");
    }

    public boolean contains(sm8 sm8Var) {
        if (sm8Var == null) {
            return containsNow();
        }
        long startMillis = sm8Var.getStartMillis();
        long endMillis = sm8Var.getEndMillis();
        long startMillis2 = getStartMillis();
        long endMillis2 = getEndMillis();
        return startMillis2 <= startMillis && startMillis < endMillis2 && endMillis <= endMillis2;
    }

    public boolean containsNow() {
        AtomicReference atomicReference = j32.a;
        return contains(System.currentTimeMillis());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sm8)) {
            return false;
        }
        sm8 sm8Var = (sm8) obj;
        return getStartMillis() == sm8Var.getStartMillis() && getEndMillis() == sm8Var.getEndMillis() && yk7.r(getChronology(), sm8Var.getChronology());
    }

    @Override // defpackage.sm8
    public DateTime getEnd() {
        return new DateTime(getEndMillis(), getChronology());
    }

    @Override // defpackage.sm8
    public DateTime getStart() {
        return new DateTime(getStartMillis(), getChronology());
    }

    public int hashCode() {
        long startMillis = getStartMillis();
        long endMillis = getEndMillis();
        return getChronology().hashCode() + ((((3007 + ((int) (startMillis ^ (startMillis >>> 32)))) * 31) + ((int) (endMillis ^ (endMillis >>> 32)))) * 31);
    }

    public boolean isAfter(sm8 sm8Var) {
        long endMillis;
        if (sm8Var == null) {
            AtomicReference atomicReference = j32.a;
            endMillis = System.currentTimeMillis();
        } else {
            endMillis = sm8Var.getEndMillis();
        }
        return getStartMillis() >= endMillis;
    }

    public boolean isAfterNow() {
        AtomicReference atomicReference = j32.a;
        return isAfter(System.currentTimeMillis());
    }

    public boolean isBefore(rm8 rm8Var) {
        return rm8Var == null ? isBeforeNow() : isBefore(rm8Var.getMillis());
    }

    public boolean isBeforeNow() {
        AtomicReference atomicReference = j32.a;
        return isBefore(System.currentTimeMillis());
    }

    public boolean isEqual(sm8 sm8Var) {
        return getStartMillis() == sm8Var.getStartMillis() && getEndMillis() == sm8Var.getEndMillis();
    }

    public boolean overlaps(sm8 sm8Var) {
        long startMillis = getStartMillis();
        long endMillis = getEndMillis();
        if (sm8Var != null) {
            return startMillis < sm8Var.getEndMillis() && sm8Var.getStartMillis() < endMillis;
        }
        AtomicReference atomicReference = j32.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        return startMillis < jCurrentTimeMillis && jCurrentTimeMillis < endMillis;
    }

    public Duration toDuration() {
        long durationMillis = toDurationMillis();
        return durationMillis == 0 ? Duration.ZERO : new Duration(durationMillis);
    }

    @Override // defpackage.sm8
    public long toDurationMillis() {
        return yk7.Z(getEndMillis(), getStartMillis());
    }

    public Interval toInterval() {
        return new Interval(getStartMillis(), getEndMillis(), getChronology());
    }

    public MutableInterval toMutableInterval() {
        return new MutableInterval(getStartMillis(), getEndMillis(), getChronology());
    }

    @Override // defpackage.sm8
    public Period toPeriod(PeriodType periodType) {
        return new Period(getStartMillis(), getEndMillis(), periodType, getChronology());
    }

    public String toString() {
        r22 r22VarH = fq4.E.h(getChronology());
        StringBuffer stringBuffer = new StringBuffer(48);
        try {
            r22VarH.f(stringBuffer, getStartMillis(), null);
        } catch (IOException unused) {
        }
        stringBuffer.append('/');
        try {
            r22VarH.f(stringBuffer, getEndMillis(), null);
        } catch (IOException unused2) {
        }
        return stringBuffer.toString();
    }

    public boolean isBefore(long j) {
        return getEndMillis() <= j;
    }

    public boolean isBefore(sm8 sm8Var) {
        if (sm8Var == null) {
            return isBeforeNow();
        }
        return isBefore(sm8Var.getStartMillis());
    }

    public Period toPeriod() {
        return new Period(getStartMillis(), getEndMillis(), getChronology());
    }

    public boolean isAfter(rm8 rm8Var) {
        if (rm8Var == null) {
            return isAfterNow();
        }
        return isAfter(rm8Var.getMillis());
    }

    public boolean isAfter(long j) {
        return getStartMillis() > j;
    }

    public boolean contains(rm8 rm8Var) {
        if (rm8Var == null) {
            return containsNow();
        }
        return contains(rm8Var.getMillis());
    }

    public boolean contains(long j) {
        return j >= getStartMillis() && j < getEndMillis();
    }
}
