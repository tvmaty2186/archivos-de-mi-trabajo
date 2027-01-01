package org.joda.time.base;

import defpackage.f33;
import defpackage.j32;
import defpackage.l2c;
import defpackage.l57;
import defpackage.r61;
import defpackage.rm8;
import defpackage.xm8;
import defpackage.yk7;
import defpackage.zg0;
import defpackage.zm8;
import java.io.Serializable;
import org.joda.time.DurationFieldType;
import org.joda.time.MutablePeriod;
import org.joda.time.Period;
import org.joda.time.PeriodType;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class BaseSingleFieldPeriod implements zm8, Comparable<BaseSingleFieldPeriod>, Serializable {
    private static final long START_1972 = 63072000000L;
    private static final long serialVersionUID = 9386874258972L;
    private volatile int iPeriod;

    public BaseSingleFieldPeriod(int i2) {
        this.iPeriod = i2;
    }

    public static int between(xm8 xm8Var, xm8 xm8Var2, zm8 zm8Var) {
        if (xm8Var == null || xm8Var2 == null) {
            zg0.p("ReadablePartial objects must not be null");
            return 0;
        }
        if (xm8Var.size() != xm8Var2.size()) {
            zg0.p("ReadablePartial objects must have the same set of fields");
            return 0;
        }
        int size = xm8Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (xm8Var.getFieldType(i2) != xm8Var2.getFieldType(i2)) {
                zg0.p("ReadablePartial objects must have the same set of fields");
                return 0;
            }
        }
        if (!j32.e(xm8Var)) {
            zg0.p("ReadablePartial objects must be contiguous");
            return 0;
        }
        r61 chronology = xm8Var.getChronology();
        if (chronology == null) {
            chronology = ISOChronology.getInstance();
        }
        r61 r61VarWithUTC = chronology.withUTC();
        return r61VarWithUTC.get(zm8Var, r61VarWithUTC.set(xm8Var, START_1972), r61VarWithUTC.set(xm8Var2, START_1972))[0];
    }

    public static int standardPeriodIn(zm8 zm8Var, long j) {
        if (zm8Var == null) {
            return 0;
        }
        ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
        long jU = 0;
        for (int i2 = 0; i2 < zm8Var.size(); i2++) {
            int value = zm8Var.getValue(i2);
            if (value != 0) {
                f33 field = zm8Var.getFieldType(i2).getField(instanceUTC);
                if (!field.isPrecise()) {
                    l57.s("Cannot convert period to duration as ", field.getName(), " is not precise in the period ", zm8Var);
                    return 0;
                }
                jU = yk7.U(jU, yk7.W(value, field.getUnitMillis()));
            }
        }
        return yk7.a0(jU / j);
    }

    @Override // java.lang.Comparable
    public int compareTo(BaseSingleFieldPeriod baseSingleFieldPeriod) {
        if (baseSingleFieldPeriod.getClass() == getClass()) {
            int value = baseSingleFieldPeriod.getValue();
            int value2 = getValue();
            if (value2 > value) {
                return 1;
            }
            return value2 < value ? -1 : 0;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass());
        Class<?> cls = baseSingleFieldPeriod.getClass();
        sb.append(" cannot be compared to ");
        sb.append(cls);
        throw new ClassCastException(sb.toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zm8)) {
            return false;
        }
        zm8 zm8Var = (zm8) obj;
        return zm8Var.getPeriodType() == getPeriodType() && zm8Var.getValue(0) == getValue();
    }

    @Override // defpackage.zm8
    public int get(DurationFieldType durationFieldType) {
        if (durationFieldType == getFieldType()) {
            return getValue();
        }
        return 0;
    }

    public abstract DurationFieldType getFieldType();

    @Override // defpackage.zm8
    public DurationFieldType getFieldType(int i2) {
        if (i2 == 0) {
            return getFieldType();
        }
        l2c.i(String.valueOf(i2));
        return null;
    }

    @Override // defpackage.zm8
    public abstract PeriodType getPeriodType();

    @Override // defpackage.zm8
    public int getValue(int i2) {
        if (i2 == 0) {
            return getValue();
        }
        l2c.i(String.valueOf(i2));
        return 0;
    }

    public int hashCode() {
        return getFieldType().hashCode() + ((getValue() + 459) * 27);
    }

    public boolean isSupported(DurationFieldType durationFieldType) {
        return durationFieldType == getFieldType();
    }

    public void setValue(int i2) {
        this.iPeriod = i2;
    }

    @Override // defpackage.zm8
    public int size() {
        return 1;
    }

    public MutablePeriod toMutablePeriod() {
        MutablePeriod mutablePeriod = new MutablePeriod();
        mutablePeriod.add(this);
        return mutablePeriod;
    }

    public Period toPeriod() {
        return Period.ZERO.withFields(this);
    }

    public int getValue() {
        return this.iPeriod;
    }

    public static int between(rm8 rm8Var, rm8 rm8Var2, DurationFieldType durationFieldType) {
        if (rm8Var != null && rm8Var2 != null) {
            return durationFieldType.getField(j32.c(rm8Var)).getDifference(rm8Var2.getMillis(), rm8Var.getMillis());
        }
        zg0.p("ReadableInstant objects must not be null");
        return 0;
    }
}
