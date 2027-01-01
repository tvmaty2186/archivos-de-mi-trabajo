package org.joda.time.field;

import defpackage.f33;
import defpackage.gx8;
import defpackage.q22;
import defpackage.xm8;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class UnsupportedDateTimeField extends q22 implements Serializable {
    private static HashMap<DateTimeFieldType, UnsupportedDateTimeField> cCache = null;
    private static final long serialVersionUID = -1934618396111902255L;
    private final f33 iDurationField;
    private final DateTimeFieldType iType;

    private UnsupportedDateTimeField(DateTimeFieldType dateTimeFieldType, f33 f33Var) {
        if (dateTimeFieldType == null || f33Var == null) {
            gx8.c();
            throw null;
        }
        this.iType = dateTimeFieldType;
        this.iDurationField = f33Var;
    }

    public static synchronized UnsupportedDateTimeField getInstance(DateTimeFieldType dateTimeFieldType, f33 f33Var) {
        UnsupportedDateTimeField unsupportedDateTimeField;
        try {
            HashMap<DateTimeFieldType, UnsupportedDateTimeField> map = cCache;
            unsupportedDateTimeField = null;
            if (map == null) {
                cCache = new HashMap<>(7);
            } else {
                UnsupportedDateTimeField unsupportedDateTimeField2 = map.get(dateTimeFieldType);
                if (unsupportedDateTimeField2 == null || unsupportedDateTimeField2.getDurationField() == f33Var) {
                    unsupportedDateTimeField = unsupportedDateTimeField2;
                }
            }
            if (unsupportedDateTimeField == null) {
                unsupportedDateTimeField = new UnsupportedDateTimeField(dateTimeFieldType, f33Var);
                cCache.put(dateTimeFieldType, unsupportedDateTimeField);
            }
        } catch (Throwable th) {
            throw th;
        }
        return unsupportedDateTimeField;
    }

    private Object readResolve() {
        return getInstance(this.iType, this.iDurationField);
    }

    private UnsupportedOperationException unsupported() {
        return new UnsupportedOperationException(this.iType + " field is unsupported");
    }

    @Override // defpackage.q22
    public long add(long j, int i2) {
        return getDurationField().add(j, i2);
    }

    @Override // defpackage.q22
    public long addWrapField(long j, int i2) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public int[] addWrapPartial(xm8 xm8Var, int i2, int[] iArr, int i3) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public int get(long j) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public String getAsShortText(long j, Locale locale) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public String getAsText(long j, Locale locale) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public int getDifference(long j, long j2) {
        return getDurationField().getDifference(j, j2);
    }

    @Override // defpackage.q22
    public long getDifferenceAsLong(long j, long j2) {
        return getDurationField().getDifferenceAsLong(j, j2);
    }

    @Override // defpackage.q22
    public f33 getDurationField() {
        return this.iDurationField;
    }

    @Override // defpackage.q22
    public int getLeapAmount(long j) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public f33 getLeapDurationField() {
        return null;
    }

    @Override // defpackage.q22
    public int getMaximumShortTextLength(Locale locale) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public int getMaximumTextLength(Locale locale) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public int getMaximumValue() {
        throw unsupported();
    }

    @Override // defpackage.q22
    public int getMinimumValue() {
        throw unsupported();
    }

    @Override // defpackage.q22
    public String getName() {
        return this.iType.getName();
    }

    @Override // defpackage.q22
    public f33 getRangeDurationField() {
        return null;
    }

    @Override // defpackage.q22
    public DateTimeFieldType getType() {
        return this.iType;
    }

    @Override // defpackage.q22
    public boolean isLeap(long j) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public boolean isLenient() {
        return false;
    }

    @Override // defpackage.q22
    public boolean isSupported() {
        return false;
    }

    @Override // defpackage.q22
    public long remainder(long j) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public long roundCeiling(long j) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public long roundFloor(long j) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public long roundHalfCeiling(long j) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public long roundHalfEven(long j) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public long roundHalfFloor(long j) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public long set(long j, int i2) {
        throw unsupported();
    }

    public String toString() {
        return "UnsupportedDateTimeField";
    }

    @Override // defpackage.q22
    public int[] addWrapField(xm8 xm8Var, int i2, int[] iArr, int i3) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public String getAsShortText(long j) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public String getAsText(long j) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public int getMaximumValue(long j) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public int getMinimumValue(long j) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public int[] set(xm8 xm8Var, int i2, int[] iArr, int i3) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public String getAsShortText(xm8 xm8Var, int i2, Locale locale) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public String getAsText(xm8 xm8Var, int i2, Locale locale) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public int getMaximumValue(xm8 xm8Var) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public int getMinimumValue(xm8 xm8Var) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public long set(long j, String str, Locale locale) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public String getAsShortText(xm8 xm8Var, Locale locale) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public String getAsText(xm8 xm8Var, Locale locale) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public int getMaximumValue(xm8 xm8Var, int[] iArr) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public int getMinimumValue(xm8 xm8Var, int[] iArr) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public long set(long j, String str) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public String getAsShortText(int i2, Locale locale) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public String getAsText(int i2, Locale locale) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public int[] set(xm8 xm8Var, int i2, int[] iArr, String str, Locale locale) {
        throw unsupported();
    }

    @Override // defpackage.q22
    public long add(long j, long j2) {
        return getDurationField().add(j, j2);
    }

    @Override // defpackage.q22
    public int[] add(xm8 xm8Var, int i2, int[] iArr, int i3) {
        throw unsupported();
    }
}
