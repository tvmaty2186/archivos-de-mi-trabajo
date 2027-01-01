package defpackage;

import org.joda.convert.ToString;
import org.joda.time.DurationFieldType;
import org.joda.time.MutablePeriod;
import org.joda.time.Period;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class j2 implements zm8 {
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zm8)) {
            return false;
        }
        zm8 zm8Var = (zm8) obj;
        if (size() != zm8Var.size()) {
            return false;
        }
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (getValue(i2) != zm8Var.getValue(i2) || getFieldType(i2) != zm8Var.getFieldType(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.zm8
    public int get(DurationFieldType durationFieldType) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf == -1) {
            return 0;
        }
        return getValue(iIndexOf);
    }

    @Override // defpackage.zm8
    public DurationFieldType getFieldType(int i2) {
        return getPeriodType().getFieldType(i2);
    }

    public DurationFieldType[] getFieldTypes() {
        int size = size();
        DurationFieldType[] durationFieldTypeArr = new DurationFieldType[size];
        for (int i2 = 0; i2 < size; i2++) {
            durationFieldTypeArr[i2] = getFieldType(i2);
        }
        return durationFieldTypeArr;
    }

    public int[] getValues() {
        int size = size();
        int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = getValue(i2);
        }
        return iArr;
    }

    public int hashCode() {
        int size = size();
        int iHashCode = 17;
        for (int i2 = 0; i2 < size; i2++) {
            iHashCode = getFieldType(i2).hashCode() + ((getValue(i2) + (iHashCode * 27)) * 27);
        }
        return iHashCode;
    }

    public int indexOf(DurationFieldType durationFieldType) {
        return getPeriodType().indexOf(durationFieldType);
    }

    public boolean isSupported(DurationFieldType durationFieldType) {
        return getPeriodType().isSupported(durationFieldType);
    }

    @Override // defpackage.zm8
    public int size() {
        return getPeriodType().size();
    }

    public MutablePeriod toMutablePeriod() {
        return new MutablePeriod(this);
    }

    public Period toPeriod() {
        return new Period(this);
    }

    public String toString(do7 do7Var) {
        return do7Var == null ? toString() : do7Var.c(this);
    }

    @ToString
    public String toString() {
        return w34.R().c(this);
    }
}
