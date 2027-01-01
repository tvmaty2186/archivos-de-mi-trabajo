package org.joda.time;

import defpackage.dv9;
import defpackage.f33;
import defpackage.h2;
import defpackage.i2;
import defpackage.iw6;
import defpackage.j32;
import defpackage.l57;
import defpackage.q22;
import defpackage.r22;
import defpackage.r61;
import defpackage.rm8;
import defpackage.xm8;
import defpackage.yk7;
import defpackage.zg0;
import defpackage.zm8;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class Partial extends h2 implements Serializable {
    private static final long serialVersionUID = 12324121189002L;
    private final r61 iChronology;
    private transient r22[] iFormatter;
    private final DateTimeFieldType[] iTypes;
    private final int[] iValues;

    public Partial(DateTimeFieldType[] dateTimeFieldTypeArr, int[] iArr, r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        r61 r61VarWithUTC = (r61Var == null ? ISOChronology.getInstance() : r61Var).withUTC();
        this.iChronology = r61VarWithUTC;
        if (dateTimeFieldTypeArr == null) {
            zg0.p("Types array must not be null");
            throw null;
        }
        if (iArr == null) {
            zg0.p("Values array must not be null");
            throw null;
        }
        if (iArr.length != dateTimeFieldTypeArr.length) {
            zg0.p("Values array must be the same length as the types array");
            throw null;
        }
        if (dateTimeFieldTypeArr.length == 0) {
            this.iTypes = dateTimeFieldTypeArr;
            this.iValues = iArr;
            return;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < dateTimeFieldTypeArr.length; i3++) {
            if (dateTimeFieldTypeArr[i3] == null) {
                zg0.p(dv9.h("Types array must not contain null: index ", i3));
                throw null;
            }
        }
        f33 f33Var = null;
        while (i2 < dateTimeFieldTypeArr.length) {
            DateTimeFieldType dateTimeFieldType = dateTimeFieldTypeArr[i2];
            f33 field = dateTimeFieldType.getDurationType().getField(this.iChronology);
            if (i2 > 0) {
                if (!field.isSupported()) {
                    if (f33Var.isSupported()) {
                        l57.s("Types array must be in order largest-smallest: ", dateTimeFieldTypeArr[i2 - 1].getName(), " < ", dateTimeFieldType.getName());
                        throw null;
                    }
                    l57.s("Types array must not contain duplicate unsupported: ", dateTimeFieldTypeArr[i2 - 1].getName(), " and ", dateTimeFieldType.getName());
                    throw null;
                }
                int iCompareTo = f33Var.compareTo(field);
                if (iCompareTo < 0) {
                    l57.s("Types array must be in order largest-smallest: ", dateTimeFieldTypeArr[i2 - 1].getName(), " < ", dateTimeFieldType.getName());
                    throw null;
                }
                if (iCompareTo != 0) {
                    continue;
                } else if (f33Var.equals(field)) {
                    int i4 = i2 - 1;
                    DurationFieldType rangeDurationType = dateTimeFieldTypeArr[i4].getRangeDurationType();
                    DurationFieldType rangeDurationType2 = dateTimeFieldType.getRangeDurationType();
                    if (rangeDurationType == null) {
                        if (rangeDurationType2 == null) {
                            l57.s("Types array must not contain duplicate: ", dateTimeFieldTypeArr[i4].getName(), " and ", dateTimeFieldType.getName());
                            throw null;
                        }
                    } else {
                        if (rangeDurationType2 == null) {
                            l57.s("Types array must be in order largest-smallest: ", dateTimeFieldTypeArr[i4].getName(), " < ", dateTimeFieldType.getName());
                            throw null;
                        }
                        f33 field2 = rangeDurationType.getField(this.iChronology);
                        f33 field3 = rangeDurationType2.getField(this.iChronology);
                        if (field2.compareTo(field3) < 0) {
                            l57.s("Types array must be in order largest-smallest: ", dateTimeFieldTypeArr[i4].getName(), " < ", dateTimeFieldType.getName());
                            throw null;
                        }
                        if (field2.compareTo(field3) == 0) {
                            l57.s("Types array must not contain duplicate: ", dateTimeFieldTypeArr[i4].getName(), " and ", dateTimeFieldType.getName());
                            throw null;
                        }
                    }
                } else if (f33Var.isSupported() && f33Var.getType() != DurationFieldType.YEARS_TYPE) {
                    l57.s("Types array must be in order largest-smallest, for year-based fields, years is defined as being largest: ", dateTimeFieldTypeArr[i2 - 1].getName(), " < ", dateTimeFieldType.getName());
                    throw null;
                }
            }
            i2++;
            f33Var = field;
        }
        this.iTypes = (DateTimeFieldType[]) dateTimeFieldTypeArr.clone();
        r61VarWithUTC.validate(this, iArr);
        this.iValues = (int[]) iArr.clone();
    }

    @Override // defpackage.xm8
    public r61 getChronology() {
        return this.iChronology;
    }

    @Override // defpackage.h2
    public q22 getField(int i2, r61 r61Var) {
        return this.iTypes[i2].getField(r61Var);
    }

    @Override // defpackage.h2, defpackage.xm8
    public DateTimeFieldType getFieldType(int i2) {
        return this.iTypes[i2];
    }

    @Override // defpackage.h2
    public DateTimeFieldType[] getFieldTypes() {
        return (DateTimeFieldType[]) this.iTypes.clone();
    }

    public r22 getFormatter() {
        r22[] r22VarArr = this.iFormatter;
        if (r22VarArr == null) {
            if (size() == 0) {
                return null;
            }
            r22VarArr = new r22[2];
            try {
                ArrayList arrayList = new ArrayList(Arrays.asList(this.iTypes));
                r22VarArr[0] = iw6.x(arrayList, false);
                if (arrayList.size() == 0) {
                    r22VarArr[1] = r22VarArr[0];
                }
            } catch (IllegalArgumentException unused) {
            }
            this.iFormatter = r22VarArr;
        }
        return r22VarArr[0];
    }

    @Override // defpackage.xm8
    public int getValue(int i2) {
        return this.iValues[i2];
    }

    @Override // defpackage.h2
    public int[] getValues() {
        return (int[]) this.iValues.clone();
    }

    public boolean isMatch(rm8 rm8Var) {
        long jD = j32.d(rm8Var);
        r61 r61VarC = j32.c(rm8Var);
        int i2 = 0;
        while (true) {
            DateTimeFieldType[] dateTimeFieldTypeArr = this.iTypes;
            if (i2 >= dateTimeFieldTypeArr.length) {
                return true;
            }
            if (dateTimeFieldTypeArr[i2].getField(r61VarC).get(jD) != this.iValues[i2]) {
                return false;
            }
            i2++;
        }
    }

    public Partial minus(zm8 zm8Var) {
        return withPeriodAdded(zm8Var, -1);
    }

    public Partial plus(zm8 zm8Var) {
        return withPeriodAdded(zm8Var, 1);
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        return new Property(this, indexOfSupported(dateTimeFieldType));
    }

    @Override // defpackage.xm8
    public int size() {
        return this.iTypes.length;
    }

    public String toString() {
        r22[] r22VarArr = this.iFormatter;
        if (r22VarArr == null) {
            getFormatter();
            r22VarArr = this.iFormatter;
            if (r22VarArr == null) {
                return toStringList();
            }
        }
        r22 r22Var = r22VarArr[1];
        return r22Var == null ? toStringList() : r22Var.e(this);
    }

    public String toStringList() {
        int size = size();
        StringBuilder sb = new StringBuilder(size * 20);
        sb.append('[');
        for (int i2 = 0; i2 < size; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(this.iTypes[i2].getName());
            sb.append('=');
            sb.append(this.iValues[i2]);
        }
        sb.append(']');
        return sb.toString();
    }

    public Partial with(DateTimeFieldType dateTimeFieldType, int i2) {
        int i3;
        int iCompareTo;
        if (dateTimeFieldType == null) {
            zg0.p("The field type must not be null");
            return null;
        }
        int iIndexOf = indexOf(dateTimeFieldType);
        if (iIndexOf != -1) {
            return i2 == getValue(iIndexOf) ? this : new Partial(this, getField(iIndexOf).set(this, iIndexOf, getValues(), i2));
        }
        int length = this.iTypes.length + 1;
        DateTimeFieldType[] dateTimeFieldTypeArr = new DateTimeFieldType[length];
        int[] iArr = new int[length];
        f33 field = dateTimeFieldType.getDurationType().getField(this.iChronology);
        if (field.isSupported()) {
            i3 = 0;
            while (true) {
                DateTimeFieldType[] dateTimeFieldTypeArr2 = this.iTypes;
                if (i3 >= dateTimeFieldTypeArr2.length) {
                    break;
                }
                DateTimeFieldType dateTimeFieldType2 = dateTimeFieldTypeArr2[i3];
                f33 field2 = dateTimeFieldType2.getDurationType().getField(this.iChronology);
                if (field2.isSupported() && ((iCompareTo = field.compareTo(field2)) > 0 || (iCompareTo == 0 && (dateTimeFieldType.getRangeDurationType() == null || (dateTimeFieldType2.getRangeDurationType() != null && dateTimeFieldType.getRangeDurationType().getField(this.iChronology).compareTo(dateTimeFieldType2.getRangeDurationType().getField(this.iChronology)) > 0))))) {
                    break;
                }
                i3++;
            }
        } else {
            i3 = 0;
        }
        System.arraycopy(this.iTypes, 0, dateTimeFieldTypeArr, 0, i3);
        System.arraycopy(this.iValues, 0, iArr, 0, i3);
        dateTimeFieldTypeArr[i3] = dateTimeFieldType;
        iArr[i3] = i2;
        int i4 = i3 + 1;
        int i5 = (length - i3) - 1;
        System.arraycopy(this.iTypes, i3, dateTimeFieldTypeArr, i4, i5);
        System.arraycopy(this.iValues, i3, iArr, i4, i5);
        Partial partial = new Partial(dateTimeFieldTypeArr, iArr, this.iChronology);
        this.iChronology.validate(partial, iArr);
        return partial;
    }

    public Partial withChronologyRetainFields(r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        if (r61Var == null) {
            r61Var = ISOChronology.getInstance();
        }
        r61 r61VarWithUTC = r61Var.withUTC();
        if (r61VarWithUTC == getChronology()) {
            return this;
        }
        Partial partial = new Partial(r61VarWithUTC, this.iTypes, this.iValues);
        r61VarWithUTC.validate(partial, this.iValues);
        return partial;
    }

    public Partial withField(DateTimeFieldType dateTimeFieldType, int i2) {
        int iIndexOfSupported = indexOfSupported(dateTimeFieldType);
        if (i2 == getValue(iIndexOfSupported)) {
            return this;
        }
        return new Partial(this, getField(iIndexOfSupported).set(this, iIndexOfSupported, getValues(), i2));
    }

    public Partial withFieldAddWrapped(DurationFieldType durationFieldType, int i2) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i2 == 0) {
            return this;
        }
        return new Partial(this, getField(iIndexOfSupported).addWrapPartial(this, iIndexOfSupported, getValues(), i2));
    }

    public Partial withFieldAdded(DurationFieldType durationFieldType, int i2) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i2 == 0) {
            return this;
        }
        return new Partial(this, getField(iIndexOfSupported).add(this, iIndexOfSupported, getValues(), i2));
    }

    public Partial withPeriodAdded(zm8 zm8Var, int i2) {
        if (zm8Var == null || i2 == 0) {
            return this;
        }
        int[] values = getValues();
        for (int i3 = 0; i3 < zm8Var.size(); i3++) {
            int iIndexOf = indexOf(zm8Var.getFieldType(i3));
            if (iIndexOf >= 0) {
                values = getField(iIndexOf).add(this, iIndexOf, values, yk7.V(zm8Var.getValue(i3), i2));
            }
        }
        return new Partial(this, values);
    }

    public Partial without(DateTimeFieldType dateTimeFieldType) {
        int iIndexOf = indexOf(dateTimeFieldType);
        if (iIndexOf == -1) {
            return this;
        }
        int size = size() - 1;
        DateTimeFieldType[] dateTimeFieldTypeArr = new DateTimeFieldType[size];
        int size2 = size() - 1;
        int[] iArr = new int[size2];
        System.arraycopy(this.iTypes, 0, dateTimeFieldTypeArr, 0, iIndexOf);
        int i2 = iIndexOf + 1;
        System.arraycopy(this.iTypes, i2, dateTimeFieldTypeArr, iIndexOf, size - iIndexOf);
        System.arraycopy(this.iValues, 0, iArr, 0, iIndexOf);
        System.arraycopy(this.iValues, i2, iArr, iIndexOf, size2 - iIndexOf);
        Partial partial = new Partial(this.iChronology, dateTimeFieldTypeArr, iArr);
        this.iChronology.validate(partial, iArr);
        return partial;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Property extends i2 implements Serializable {
        private static final long serialVersionUID = 53278362873888L;
        private final int iFieldIndex;
        private final Partial iPartial;

        public Property(Partial partial, int i2) {
            this.iPartial = partial;
            this.iFieldIndex = i2;
        }

        public Partial addToCopy(int i2) {
            return new Partial(this.iPartial, getField().add(this.iPartial, this.iFieldIndex, this.iPartial.getValues(), i2));
        }

        public Partial addWrapFieldToCopy(int i2) {
            return new Partial(this.iPartial, getField().addWrapField(this.iPartial, this.iFieldIndex, this.iPartial.getValues(), i2));
        }

        @Override // defpackage.i2
        public int get() {
            return this.iPartial.getValue(this.iFieldIndex);
        }

        @Override // defpackage.i2
        public q22 getField() {
            return this.iPartial.getField(this.iFieldIndex);
        }

        public Partial getPartial() {
            return this.iPartial;
        }

        @Override // defpackage.i2
        public xm8 getReadablePartial() {
            return this.iPartial;
        }

        public Partial setCopy(String str, Locale locale) {
            return new Partial(this.iPartial, getField().set(this.iPartial, this.iFieldIndex, this.iPartial.getValues(), str, locale));
        }

        public Partial withMaximumValue() {
            return setCopy(getMaximumValue());
        }

        public Partial withMinimumValue() {
            return setCopy(getMinimumValue());
        }

        public Partial setCopy(int i2) {
            return new Partial(this.iPartial, getField().set(this.iPartial, this.iFieldIndex, this.iPartial.getValues(), i2));
        }

        public Partial setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public String toString(String str) {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.a(str).e(this);
    }

    public String toString(String str, Locale locale) {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.a(str).i(locale).e(this);
    }

    public boolean isMatch(xm8 xm8Var) {
        if (xm8Var == null) {
            zg0.p("The partial must not be null");
            return false;
        }
        int i2 = 0;
        while (true) {
            DateTimeFieldType[] dateTimeFieldTypeArr = this.iTypes;
            if (i2 >= dateTimeFieldTypeArr.length) {
                return true;
            }
            if (xm8Var.get(dateTimeFieldTypeArr[i2]) != this.iValues[i2]) {
                return false;
            }
            i2++;
        }
    }

    public Partial(r61 r61Var, DateTimeFieldType[] dateTimeFieldTypeArr, int[] iArr) {
        this.iChronology = r61Var;
        this.iTypes = dateTimeFieldTypeArr;
        this.iValues = iArr;
    }

    public Partial(xm8 xm8Var) {
        if (xm8Var != null) {
            r61 chronology = xm8Var.getChronology();
            AtomicReference atomicReference = j32.a;
            this.iChronology = (chronology == null ? ISOChronology.getInstance() : chronology).withUTC();
            this.iTypes = new DateTimeFieldType[xm8Var.size()];
            this.iValues = new int[xm8Var.size()];
            for (int i2 = 0; i2 < xm8Var.size(); i2++) {
                this.iTypes[i2] = xm8Var.getFieldType(i2);
                this.iValues[i2] = xm8Var.getValue(i2);
            }
            return;
        }
        zg0.p("The partial must not be null");
        throw null;
    }

    public Partial(DateTimeFieldType dateTimeFieldType, int i2, r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        r61 r61VarWithUTC = (r61Var == null ? ISOChronology.getInstance() : r61Var).withUTC();
        this.iChronology = r61VarWithUTC;
        if (dateTimeFieldType != null) {
            this.iTypes = new DateTimeFieldType[]{dateTimeFieldType};
            int[] iArr = {i2};
            this.iValues = iArr;
            r61VarWithUTC.validate(this, iArr);
            return;
        }
        zg0.p("The field type must not be null");
        throw null;
    }

    public Partial(Partial partial, int[] iArr) {
        this.iChronology = partial.iChronology;
        this.iTypes = partial.iTypes;
        this.iValues = iArr;
    }

    public Partial(r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        this.iChronology = (r61Var == null ? ISOChronology.getInstance() : r61Var).withUTC();
        this.iTypes = new DateTimeFieldType[0];
        this.iValues = new int[0];
    }

    public Partial() {
        this((r61) null);
    }

    public Partial(DateTimeFieldType dateTimeFieldType, int i2) {
        this(dateTimeFieldType, i2, (r61) null);
    }

    public Partial(DateTimeFieldType[] dateTimeFieldTypeArr, int[] iArr) {
        this(dateTimeFieldTypeArr, iArr, (r61) null);
    }
}
