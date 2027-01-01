package org.joda.time.base;

import defpackage.co7;
import defpackage.cp;
import defpackage.j2;
import defpackage.j32;
import defpackage.j8c;
import defpackage.my5;
import defpackage.pm8;
import defpackage.r61;
import defpackage.rm8;
import defpackage.ve0;
import defpackage.x72;
import defpackage.xf0;
import defpackage.xm8;
import defpackage.yk7;
import defpackage.zg0;
import defpackage.zm8;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.Duration;
import org.joda.time.DurationFieldType;
import org.joda.time.MutablePeriod;
import org.joda.time.PeriodType;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class BasePeriod extends j2 implements Serializable {
    private static final zm8 DUMMY_PERIOD = new xf0();
    private static final long serialVersionUID = -2110953284060001145L;
    private final PeriodType iType;
    private final int[] iValues;

    public BasePeriod(xm8 xm8Var, xm8 xm8Var2, PeriodType periodType) {
        if (xm8Var == null || xm8Var2 == null) {
            zg0.p("ReadablePartial objects must not be null");
            throw null;
        }
        if ((xm8Var instanceof ve0) && (xm8Var2 instanceof ve0) && xm8Var.getClass() == xm8Var2.getClass()) {
            PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
            long localMillis = ((ve0) xm8Var).getLocalMillis();
            long localMillis2 = ((ve0) xm8Var2).getLocalMillis();
            r61 chronology = xm8Var.getChronology();
            AtomicReference atomicReference = j32.a;
            chronology = chronology == null ? ISOChronology.getInstance() : chronology;
            this.iType = periodTypeCheckPeriodType;
            this.iValues = chronology.get(this, localMillis, localMillis2);
            return;
        }
        if (xm8Var.size() != xm8Var2.size()) {
            zg0.p("ReadablePartial objects must have the same set of fields");
            throw null;
        }
        int size = xm8Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (xm8Var.getFieldType(i2) != xm8Var2.getFieldType(i2)) {
                zg0.p("ReadablePartial objects must have the same set of fields");
                throw null;
            }
        }
        if (!j32.e(xm8Var)) {
            zg0.p("ReadablePartial objects must be contiguous");
            throw null;
        }
        this.iType = checkPeriodType(periodType);
        r61 chronology2 = xm8Var.getChronology();
        r61 r61VarWithUTC = (chronology2 == null ? ISOChronology.getInstance() : chronology2).withUTC();
        this.iValues = r61VarWithUTC.get(this, r61VarWithUTC.set(xm8Var, 0L), r61VarWithUTC.set(xm8Var2, 0L));
    }

    private void checkAndUpdate(DurationFieldType durationFieldType, int[] iArr, int i2) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf != -1) {
            iArr[iIndexOf] = i2;
        } else {
            if (i2 == 0) {
                return;
            }
            cp.k("Period does not support field '", durationFieldType.getName(), "'");
        }
    }

    private int[] setPeriodInternal(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int[] iArr = new int[size()];
        checkAndUpdate(DurationFieldType.years(), iArr, i2);
        checkAndUpdate(DurationFieldType.months(), iArr, i3);
        checkAndUpdate(DurationFieldType.weeks(), iArr, i4);
        checkAndUpdate(DurationFieldType.days(), iArr, i5);
        checkAndUpdate(DurationFieldType.hours(), iArr, i6);
        checkAndUpdate(DurationFieldType.minutes(), iArr, i7);
        checkAndUpdate(DurationFieldType.seconds(), iArr, i8);
        checkAndUpdate(DurationFieldType.millis(), iArr, i9);
        return iArr;
    }

    public void addField(DurationFieldType durationFieldType, int i2) {
        addFieldInto(this.iValues, durationFieldType, i2);
    }

    public void addFieldInto(int[] iArr, DurationFieldType durationFieldType, int i2) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf != -1) {
            iArr[iIndexOf] = yk7.T(iArr[iIndexOf], i2);
        } else if (i2 != 0 || durationFieldType == null) {
            my5.i("Period does not support field '", durationFieldType, "'");
        }
    }

    public void addPeriod(zm8 zm8Var) {
        if (zm8Var != null) {
            setValues(addPeriodInto(getValues(), zm8Var));
        }
    }

    public int[] addPeriodInto(int[] iArr, zm8 zm8Var) {
        int size = zm8Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            DurationFieldType fieldType = zm8Var.getFieldType(i2);
            int value = zm8Var.getValue(i2);
            if (value != 0) {
                int iIndexOf = indexOf(fieldType);
                if (iIndexOf == -1) {
                    cp.k("Period does not support field '", fieldType.getName(), "'");
                    return null;
                }
                iArr[iIndexOf] = yk7.T(getValue(iIndexOf), value);
            }
        }
        return iArr;
    }

    public PeriodType checkPeriodType(PeriodType periodType) {
        AtomicReference atomicReference = j32.a;
        return periodType == null ? PeriodType.standard() : periodType;
    }

    @Override // defpackage.zm8
    public PeriodType getPeriodType() {
        return this.iType;
    }

    @Override // defpackage.zm8
    public int getValue(int i2) {
        return this.iValues[i2];
    }

    public void mergePeriod(zm8 zm8Var) {
        if (zm8Var != null) {
            setValues(mergePeriodInto(getValues(), zm8Var));
        }
    }

    public int[] mergePeriodInto(int[] iArr, zm8 zm8Var) {
        int size = zm8Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            checkAndUpdate(zm8Var.getFieldType(i2), iArr, zm8Var.getValue(i2));
        }
        return iArr;
    }

    public void setField(DurationFieldType durationFieldType, int i2) {
        setFieldInto(this.iValues, durationFieldType, i2);
    }

    public void setFieldInto(int[] iArr, DurationFieldType durationFieldType, int i2) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf != -1) {
            iArr[iIndexOf] = i2;
        } else if (i2 != 0 || durationFieldType == null) {
            my5.i("Period does not support field '", durationFieldType, "'");
        }
    }

    public void setPeriod(zm8 zm8Var) {
        if (zm8Var == null) {
            setValues(new int[size()]);
        } else {
            setPeriodInternal(zm8Var);
        }
    }

    public void setValue(int i2, int i3) {
        this.iValues[i2] = i3;
    }

    public void setValues(int[] iArr) {
        int[] iArr2 = this.iValues;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
    }

    public Duration toDurationFrom(rm8 rm8Var) {
        long jD = j32.d(rm8Var);
        return new Duration(jD, j32.c(rm8Var).add(this, jD, 1));
    }

    public Duration toDurationTo(rm8 rm8Var) {
        long jD = j32.d(rm8Var);
        return new Duration(j32.c(rm8Var).add(this, jD, -1), jD);
    }

    public void setPeriod(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        setValues(setPeriodInternal(i2, i3, i4, i5, i6, i7, i8, i9));
    }

    private void setPeriodInternal(zm8 zm8Var) {
        int[] iArr = new int[size()];
        int size = zm8Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            checkAndUpdate(zm8Var.getFieldType(i2), iArr, zm8Var.getValue(i2));
        }
        setValues(iArr);
    }

    public BasePeriod(long j) {
        this.iType = PeriodType.standard();
        int[] iArr = ISOChronology.getInstanceUTC().get(DUMMY_PERIOD, j);
        int[] iArr2 = new int[8];
        this.iValues = iArr2;
        System.arraycopy(iArr, 0, iArr2, 4, 4);
    }

    public BasePeriod(long j, long j2, PeriodType periodType, r61 r61Var) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        AtomicReference atomicReference = j32.a;
        r61Var = r61Var == null ? ISOChronology.getInstance() : r61Var;
        this.iType = periodTypeCheckPeriodType;
        this.iValues = r61Var.get(this, j, j2);
    }

    public BasePeriod(long j, PeriodType periodType, r61 r61Var) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        AtomicReference atomicReference = j32.a;
        r61Var = r61Var == null ? ISOChronology.getInstance() : r61Var;
        this.iType = periodTypeCheckPeriodType;
        this.iValues = r61Var.get(this, j);
    }

    public BasePeriod(pm8 pm8Var, rm8 rm8Var, PeriodType periodType) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        long jB = j32.b(pm8Var);
        long jD = j32.d(rm8Var);
        long jZ = yk7.Z(jD, jB);
        r61 r61VarC = j32.c(rm8Var);
        this.iType = periodTypeCheckPeriodType;
        this.iValues = r61VarC.get(this, jZ, jD);
    }

    public BasePeriod(rm8 rm8Var, pm8 pm8Var, PeriodType periodType) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        long jD = j32.d(rm8Var);
        long jU = yk7.U(jD, j32.b(pm8Var));
        r61 r61VarC = j32.c(rm8Var);
        this.iType = periodTypeCheckPeriodType;
        this.iValues = r61VarC.get(this, jD, jU);
    }

    public BasePeriod(rm8 rm8Var, rm8 rm8Var2, PeriodType periodType) {
        r61 chronology;
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        if (rm8Var == null && rm8Var2 == null) {
            this.iType = periodTypeCheckPeriodType;
            this.iValues = new int[size()];
            return;
        }
        long jD = j32.d(rm8Var);
        long jD2 = j32.d(rm8Var2);
        if (rm8Var != null) {
            chronology = rm8Var.getChronology();
        } else {
            chronology = rm8Var2 != null ? rm8Var2.getChronology() : null;
        }
        chronology = chronology == null ? ISOChronology.getInstance() : chronology;
        this.iType = periodTypeCheckPeriodType;
        this.iValues = chronology.get(this, jD, jD2);
    }

    public BasePeriod(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, PeriodType periodType) {
        this.iType = checkPeriodType(periodType);
        this.iValues = setPeriodInternal(i2, i3, i4, i5, i6, i7, i8, i9);
    }

    public BasePeriod(Object obj, PeriodType periodType, r61 r61Var) {
        co7 co7Var = (co7) ((j8c) x72.d().e).C(obj == null ? null : obj.getClass());
        if (co7Var != null) {
            PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType == null ? co7Var.i(obj) : periodType);
            this.iType = periodTypeCheckPeriodType;
            if (this instanceof MutablePeriod) {
                this.iValues = new int[size()];
                AtomicReference atomicReference = j32.a;
                co7Var.e((MutablePeriod) this, obj, r61Var == null ? ISOChronology.getInstance() : r61Var);
                return;
            }
            this.iValues = new MutablePeriod(obj, periodTypeCheckPeriodType, r61Var).getValues();
            return;
        }
        throw new IllegalArgumentException("No period converter found for type: ".concat(obj == null ? "null" : obj.getClass().getName()));
    }

    public BasePeriod(int[] iArr, PeriodType periodType) {
        this.iType = periodType;
        this.iValues = iArr;
    }
}
