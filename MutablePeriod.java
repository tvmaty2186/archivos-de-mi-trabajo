package org.joda.time;

import defpackage.do7;
import defpackage.j32;
import defpackage.pm8;
import defpackage.r61;
import defpackage.rm8;
import defpackage.sm8;
import defpackage.w34;
import defpackage.yk7;
import defpackage.zm8;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.convert.FromString;
import org.joda.time.base.BasePeriod;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class MutablePeriod extends BasePeriod implements Cloneable, Serializable {
    private static final long serialVersionUID = 3436451121567212165L;

    public MutablePeriod(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        super(i2, i3, i4, i5, i6, i7, i8, i9, PeriodType.standard());
    }

    @FromString
    public static MutablePeriod parse(String str) {
        return parse(str, w34.R());
    }

    public void add(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        setPeriod(yk7.T(getYears(), i2), yk7.T(getMonths(), i3), yk7.T(getWeeks(), i4), yk7.T(getDays(), i5), yk7.T(getHours(), i6), yk7.T(getMinutes(), i7), yk7.T(getSeconds(), i8), yk7.T(getMillis(), i9));
    }

    public void addDays(int i2) {
        super.addField(DurationFieldType.days(), i2);
    }

    public void addHours(int i2) {
        super.addField(DurationFieldType.hours(), i2);
    }

    public void addMillis(int i2) {
        super.addField(DurationFieldType.millis(), i2);
    }

    public void addMinutes(int i2) {
        super.addField(DurationFieldType.minutes(), i2);
    }

    public void addMonths(int i2) {
        super.addField(DurationFieldType.months(), i2);
    }

    public void addSeconds(int i2) {
        super.addField(DurationFieldType.seconds(), i2);
    }

    public void addWeeks(int i2) {
        super.addField(DurationFieldType.weeks(), i2);
    }

    public void addYears(int i2) {
        super.addField(DurationFieldType.years(), i2);
    }

    public void clear() {
        super.setValues(new int[size()]);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError("Clone error");
        }
    }

    public MutablePeriod copy() {
        return (MutablePeriod) clone();
    }

    public int getDays() {
        return getPeriodType().getIndexedField(this, PeriodType.DAY_INDEX);
    }

    public int getHours() {
        return getPeriodType().getIndexedField(this, PeriodType.HOUR_INDEX);
    }

    public int getMillis() {
        return getPeriodType().getIndexedField(this, PeriodType.MILLI_INDEX);
    }

    public int getMinutes() {
        return getPeriodType().getIndexedField(this, PeriodType.MINUTE_INDEX);
    }

    public int getMonths() {
        return getPeriodType().getIndexedField(this, PeriodType.MONTH_INDEX);
    }

    public int getSeconds() {
        return getPeriodType().getIndexedField(this, PeriodType.SECOND_INDEX);
    }

    public int getWeeks() {
        return getPeriodType().getIndexedField(this, PeriodType.WEEK_INDEX);
    }

    public int getYears() {
        return getPeriodType().getIndexedField(this, PeriodType.YEAR_INDEX);
    }

    @Override // org.joda.time.base.BasePeriod
    public void mergePeriod(zm8 zm8Var) {
        super.mergePeriod(zm8Var);
    }

    public void set(DurationFieldType durationFieldType, int i2) {
        super.setField(durationFieldType, i2);
    }

    public void setDays(int i2) {
        super.setField(DurationFieldType.days(), i2);
    }

    public void setHours(int i2) {
        super.setField(DurationFieldType.hours(), i2);
    }

    public void setMillis(int i2) {
        super.setField(DurationFieldType.millis(), i2);
    }

    public void setMinutes(int i2) {
        super.setField(DurationFieldType.minutes(), i2);
    }

    public void setMonths(int i2) {
        super.setField(DurationFieldType.months(), i2);
    }

    public void setPeriod(rm8 rm8Var, rm8 rm8Var2) {
        r61 chronology;
        if (rm8Var == rm8Var2) {
            setPeriod(0L);
            return;
        }
        long jD = j32.d(rm8Var);
        long jD2 = j32.d(rm8Var2);
        if (rm8Var != null) {
            chronology = rm8Var.getChronology();
        } else {
            chronology = rm8Var2 != null ? rm8Var2.getChronology() : null;
        }
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        setPeriod(jD, jD2, chronology);
    }

    public void setSeconds(int i2) {
        super.setField(DurationFieldType.seconds(), i2);
    }

    @Override // org.joda.time.base.BasePeriod
    public void setValue(int i2, int i3) {
        super.setValue(i2, i3);
    }

    public void setWeeks(int i2) {
        super.setField(DurationFieldType.weeks(), i2);
    }

    public void setYears(int i2) {
        super.setField(DurationFieldType.years(), i2);
    }

    public static MutablePeriod parse(String str, do7 do7Var) {
        return do7Var.b(str).toMutablePeriod();
    }

    public MutablePeriod(PeriodType periodType) {
        super(0L, periodType, (r61) null);
    }

    public MutablePeriod(int i2, int i3, int i4, int i5) {
        super(0, 0, 0, 0, i2, i3, i4, i5, PeriodType.standard());
    }

    public MutablePeriod() {
        super(0L, (PeriodType) null, (r61) null);
    }

    public MutablePeriod(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, PeriodType periodType) {
        super(i2, i3, i4, i5, i6, i7, i8, i9, periodType);
    }

    public MutablePeriod(long j) {
        super(j);
    }

    public MutablePeriod(long j, PeriodType periodType) {
        super(j, periodType, (r61) null);
    }

    public MutablePeriod(long j, r61 r61Var) {
        super(j, (PeriodType) null, r61Var);
    }

    public MutablePeriod(long j, PeriodType periodType, r61 r61Var) {
        super(j, periodType, r61Var);
    }

    public MutablePeriod(long j, long j2) {
        super(j, j2, null, null);
    }

    public MutablePeriod(long j, long j2, PeriodType periodType) {
        super(j, j2, periodType, null);
    }

    public MutablePeriod(long j, long j2, r61 r61Var) {
        super(j, j2, null, r61Var);
    }

    public MutablePeriod(long j, long j2, PeriodType periodType, r61 r61Var) {
        super(j, j2, periodType, r61Var);
    }

    public MutablePeriod(rm8 rm8Var, rm8 rm8Var2) {
        super(rm8Var, rm8Var2, (PeriodType) null);
    }

    public MutablePeriod(rm8 rm8Var, rm8 rm8Var2, PeriodType periodType) {
        super(rm8Var, rm8Var2, periodType);
    }

    public MutablePeriod(rm8 rm8Var, pm8 pm8Var) {
        super(rm8Var, pm8Var, (PeriodType) null);
    }

    public MutablePeriod(rm8 rm8Var, pm8 pm8Var, PeriodType periodType) {
        super(rm8Var, pm8Var, periodType);
    }

    public MutablePeriod(pm8 pm8Var, rm8 rm8Var) {
        super(pm8Var, rm8Var, (PeriodType) null);
    }

    public MutablePeriod(pm8 pm8Var, rm8 rm8Var, PeriodType periodType) {
        super(pm8Var, rm8Var, periodType);
    }

    public MutablePeriod(Object obj) {
        super(obj, (PeriodType) null, (r61) null);
    }

    public MutablePeriod(Object obj, PeriodType periodType) {
        super(obj, periodType, (r61) null);
    }

    public MutablePeriod(Object obj, r61 r61Var) {
        super(obj, (PeriodType) null, r61Var);
    }

    public MutablePeriod(Object obj, PeriodType periodType, r61 r61Var) {
        super(obj, periodType, r61Var);
    }

    @Override // org.joda.time.base.BasePeriod
    public void setPeriod(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        super.setPeriod(i2, i3, i4, i5, i6, i7, i8, i9);
    }

    public void setPeriod(sm8 sm8Var) {
        if (sm8Var == null) {
            setPeriod(0L);
            return;
        }
        r61 chronology = sm8Var.getChronology();
        AtomicReference atomicReference = j32.a;
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        setPeriod(sm8Var.getStartMillis(), sm8Var.getEndMillis(), chronology);
    }

    @Override // org.joda.time.base.BasePeriod
    public void setPeriod(zm8 zm8Var) {
        super.setPeriod(zm8Var);
    }

    public void setPeriod(long j, long j2) {
        setPeriod(j, j2, null);
    }

    public void setPeriod(long j, long j2, r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        if (r61Var == null) {
            r61Var = ISOChronology.getInstance();
        }
        setValues(r61Var.get(this, j, j2));
    }

    public void setPeriod(pm8 pm8Var) {
        setPeriod(pm8Var, (r61) null);
    }

    public void setPeriod(pm8 pm8Var, r61 r61Var) {
        setPeriod(j32.b(pm8Var), r61Var);
    }

    public void setPeriod(long j) {
        setPeriod(j, (r61) null);
    }

    public void setPeriod(long j, r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        if (r61Var == null) {
            r61Var = ISOChronology.getInstance();
        }
        setValues(r61Var.get(this, j));
    }

    public void add(zm8 zm8Var) {
        super.addPeriod(zm8Var);
    }

    public void add(DurationFieldType durationFieldType, int i2) {
        super.addField(durationFieldType, i2);
    }

    public void add(sm8 sm8Var) {
        if (sm8Var != null) {
            add(sm8Var.toPeriod(getPeriodType()));
        }
    }

    public void add(pm8 pm8Var) {
        if (pm8Var != null) {
            add(new Period(pm8Var.getMillis(), getPeriodType()));
        }
    }

    public void add(long j) {
        add(new Period(j, getPeriodType()));
    }

    public void add(long j, r61 r61Var) {
        add(new Period(j, getPeriodType(), r61Var));
    }
}
