package defpackage;

import org.joda.time.DateTime;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class h2 implements xm8, Comparable {
    @Override // java.lang.Comparable
    public int compareTo(xm8 xm8Var) {
        if (this == xm8Var) {
            return 0;
        }
        if (size() != xm8Var.size()) {
            throw new ClassCastException("ReadablePartial objects must have matching field types");
        }
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (getFieldType(i2) != xm8Var.getFieldType(i2)) {
                throw new ClassCastException("ReadablePartial objects must have matching field types");
            }
        }
        int size2 = size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (getValue(i3) > xm8Var.getValue(i3)) {
                return 1;
            }
            if (getValue(i3) < xm8Var.getValue(i3)) {
                return -1;
            }
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xm8)) {
            return false;
        }
        xm8 xm8Var = (xm8) obj;
        if (size() != xm8Var.size()) {
            return false;
        }
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (getValue(i2) != xm8Var.getValue(i2) || getFieldType(i2) != xm8Var.getFieldType(i2)) {
                return false;
            }
        }
        return yk7.r(getChronology(), xm8Var.getChronology());
    }

    @Override // defpackage.xm8
    public int get(DateTimeFieldType dateTimeFieldType) {
        return getValue(indexOfSupported(dateTimeFieldType));
    }

    @Override // defpackage.xm8
    public q22 getField(int i2) {
        return getField(i2, getChronology());
    }

    public abstract q22 getField(int i2, r61 r61Var);

    @Override // defpackage.xm8
    public DateTimeFieldType getFieldType(int i2) {
        return getField(i2, getChronology()).getType();
    }

    public DateTimeFieldType[] getFieldTypes() {
        int size = size();
        DateTimeFieldType[] dateTimeFieldTypeArr = new DateTimeFieldType[size];
        for (int i2 = 0; i2 < size; i2++) {
            dateTimeFieldTypeArr[i2] = getFieldType(i2);
        }
        return dateTimeFieldTypeArr;
    }

    public q22[] getFields() {
        int size = size();
        q22[] q22VarArr = new q22[size];
        for (int i2 = 0; i2 < size; i2++) {
            q22VarArr[i2] = getField(i2);
        }
        return q22VarArr;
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
        int iHashCode = 157;
        for (int i2 = 0; i2 < size; i2++) {
            iHashCode = getFieldType(i2).hashCode() + ((getValue(i2) + (iHashCode * 23)) * 23);
        }
        return getChronology().hashCode() + iHashCode;
    }

    public int indexOf(DurationFieldType durationFieldType) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (getFieldType(i2).getDurationType() == durationFieldType) {
                return i2;
            }
        }
        return -1;
    }

    public int indexOfSupported(DateTimeFieldType dateTimeFieldType) {
        int iIndexOf = indexOf(dateTimeFieldType);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        my5.i("Field '", dateTimeFieldType, "' is not supported");
        return 0;
    }

    public boolean isAfter(xm8 xm8Var) {
        if (xm8Var != null) {
            return compareTo(xm8Var) > 0;
        }
        zg0.p("Partial cannot be null");
        return false;
    }

    public boolean isBefore(xm8 xm8Var) {
        if (xm8Var != null) {
            return compareTo(xm8Var) < 0;
        }
        zg0.p("Partial cannot be null");
        return false;
    }

    public boolean isEqual(xm8 xm8Var) {
        if (xm8Var != null) {
            return compareTo(xm8Var) == 0;
        }
        zg0.p("Partial cannot be null");
        return false;
    }

    @Override // defpackage.xm8
    public boolean isSupported(DateTimeFieldType dateTimeFieldType) {
        return indexOf(dateTimeFieldType) != -1;
    }

    public DateTime toDateTime(rm8 rm8Var) {
        r61 r61VarC = j32.c(rm8Var);
        return new DateTime(r61VarC.set(this, j32.d(rm8Var)), r61VarC);
    }

    public String toString(r22 r22Var) {
        return r22Var == null ? toString() : r22Var.e(this);
    }

    public int indexOfSupported(DurationFieldType durationFieldType) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf != -1) {
            return iIndexOf;
        }
        my5.i("Field '", durationFieldType, "' is not supported");
        return 0;
    }

    public int indexOf(DateTimeFieldType dateTimeFieldType) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (getFieldType(i2) == dateTimeFieldType) {
                return i2;
            }
        }
        return -1;
    }
}
