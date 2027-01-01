package org.joda.time.field;

import defpackage.f33;
import defpackage.q22;
import defpackage.xm8;
import defpackage.zg0;
import java.io.Serializable;
import java.util.Locale;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class DelegatedDateTimeField extends q22 implements Serializable {
    private static final long serialVersionUID = -4730164440214502503L;
    private final q22 iField;
    private final f33 iRangeDurationField;
    private final DateTimeFieldType iType;

    public DelegatedDateTimeField(q22 q22Var, f33 f33Var, DateTimeFieldType dateTimeFieldType) {
        if (q22Var == null) {
            zg0.p("The field must not be null");
            throw null;
        }
        this.iField = q22Var;
        this.iRangeDurationField = f33Var;
        this.iType = dateTimeFieldType == null ? q22Var.getType() : dateTimeFieldType;
    }

    @Override // defpackage.q22
    public long add(long j, int i2) {
        return this.iField.add(j, i2);
    }

    @Override // defpackage.q22
    public long addWrapField(long j, int i2) {
        return this.iField.addWrapField(j, i2);
    }

    @Override // defpackage.q22
    public int[] addWrapPartial(xm8 xm8Var, int i2, int[] iArr, int i3) {
        return this.iField.addWrapPartial(xm8Var, i2, iArr, i3);
    }

    @Override // defpackage.q22
    public int get(long j) {
        return this.iField.get(j);
    }

    @Override // defpackage.q22
    public String getAsShortText(long j, Locale locale) {
        return this.iField.getAsShortText(j, locale);
    }

    @Override // defpackage.q22
    public String getAsText(long j, Locale locale) {
        return this.iField.getAsText(j, locale);
    }

    @Override // defpackage.q22
    public int getDifference(long j, long j2) {
        return this.iField.getDifference(j, j2);
    }

    @Override // defpackage.q22
    public long getDifferenceAsLong(long j, long j2) {
        return this.iField.getDifferenceAsLong(j, j2);
    }

    @Override // defpackage.q22
    public f33 getDurationField() {
        return this.iField.getDurationField();
    }

    @Override // defpackage.q22
    public int getLeapAmount(long j) {
        return this.iField.getLeapAmount(j);
    }

    @Override // defpackage.q22
    public f33 getLeapDurationField() {
        return this.iField.getLeapDurationField();
    }

    @Override // defpackage.q22
    public int getMaximumShortTextLength(Locale locale) {
        return this.iField.getMaximumShortTextLength(locale);
    }

    @Override // defpackage.q22
    public int getMaximumTextLength(Locale locale) {
        return this.iField.getMaximumTextLength(locale);
    }

    @Override // defpackage.q22
    public int getMaximumValue() {
        return this.iField.getMaximumValue();
    }

    @Override // defpackage.q22
    public int getMinimumValue() {
        return this.iField.getMinimumValue();
    }

    @Override // defpackage.q22
    public String getName() {
        return this.iType.getName();
    }

    @Override // defpackage.q22
    public f33 getRangeDurationField() {
        f33 f33Var = this.iRangeDurationField;
        return f33Var != null ? f33Var : this.iField.getRangeDurationField();
    }

    @Override // defpackage.q22
    public DateTimeFieldType getType() {
        return this.iType;
    }

    public final q22 getWrappedField() {
        return this.iField;
    }

    @Override // defpackage.q22
    public boolean isLeap(long j) {
        return this.iField.isLeap(j);
    }

    @Override // defpackage.q22
    public boolean isLenient() {
        return this.iField.isLenient();
    }

    @Override // defpackage.q22
    public boolean isSupported() {
        return this.iField.isSupported();
    }

    @Override // defpackage.q22
    public long remainder(long j) {
        return this.iField.remainder(j);
    }

    @Override // defpackage.q22
    public long roundCeiling(long j) {
        return this.iField.roundCeiling(j);
    }

    @Override // defpackage.q22
    public long roundFloor(long j) {
        return this.iField.roundFloor(j);
    }

    @Override // defpackage.q22
    public long roundHalfCeiling(long j) {
        return this.iField.roundHalfCeiling(j);
    }

    @Override // defpackage.q22
    public long roundHalfEven(long j) {
        return this.iField.roundHalfEven(j);
    }

    @Override // defpackage.q22
    public long roundHalfFloor(long j) {
        return this.iField.roundHalfFloor(j);
    }

    @Override // defpackage.q22
    public long set(long j, int i2) {
        return this.iField.set(j, i2);
    }

    public String toString() {
        return "DateTimeField[" + getName() + ']';
    }

    @Override // defpackage.q22
    public long add(long j, long j2) {
        return this.iField.add(j, j2);
    }

    @Override // defpackage.q22
    public int[] addWrapField(xm8 xm8Var, int i2, int[] iArr, int i3) {
        return this.iField.addWrapField(xm8Var, i2, iArr, i3);
    }

    @Override // defpackage.q22
    public String getAsShortText(long j) {
        return this.iField.getAsShortText(j);
    }

    @Override // defpackage.q22
    public String getAsText(long j) {
        return this.iField.getAsText(j);
    }

    @Override // defpackage.q22
    public int getMaximumValue(long j) {
        return this.iField.getMaximumValue(j);
    }

    @Override // defpackage.q22
    public int getMinimumValue(long j) {
        return this.iField.getMinimumValue(j);
    }

    @Override // defpackage.q22
    public long set(long j, String str, Locale locale) {
        return this.iField.set(j, str, locale);
    }

    @Override // defpackage.q22
    public int[] add(xm8 xm8Var, int i2, int[] iArr, int i3) {
        return this.iField.add(xm8Var, i2, iArr, i3);
    }

    @Override // defpackage.q22
    public String getAsShortText(xm8 xm8Var, int i2, Locale locale) {
        return this.iField.getAsShortText(xm8Var, i2, locale);
    }

    @Override // defpackage.q22
    public String getAsText(xm8 xm8Var, int i2, Locale locale) {
        return this.iField.getAsText(xm8Var, i2, locale);
    }

    @Override // defpackage.q22
    public int getMaximumValue(xm8 xm8Var) {
        return this.iField.getMaximumValue(xm8Var);
    }

    @Override // defpackage.q22
    public int getMinimumValue(xm8 xm8Var) {
        return this.iField.getMinimumValue(xm8Var);
    }

    @Override // defpackage.q22
    public long set(long j, String str) {
        return this.iField.set(j, str);
    }

    @Override // defpackage.q22
    public String getAsShortText(xm8 xm8Var, Locale locale) {
        return this.iField.getAsShortText(xm8Var, locale);
    }

    @Override // defpackage.q22
    public String getAsText(xm8 xm8Var, Locale locale) {
        return this.iField.getAsText(xm8Var, locale);
    }

    @Override // defpackage.q22
    public int getMaximumValue(xm8 xm8Var, int[] iArr) {
        return this.iField.getMaximumValue(xm8Var, iArr);
    }

    @Override // defpackage.q22
    public int getMinimumValue(xm8 xm8Var, int[] iArr) {
        return this.iField.getMinimumValue(xm8Var, iArr);
    }

    @Override // defpackage.q22
    public int[] set(xm8 xm8Var, int i2, int[] iArr, int i3) {
        return this.iField.set(xm8Var, i2, iArr, i3);
    }

    @Override // defpackage.q22
    public String getAsShortText(int i2, Locale locale) {
        return this.iField.getAsShortText(i2, locale);
    }

    @Override // defpackage.q22
    public String getAsText(int i2, Locale locale) {
        return this.iField.getAsText(i2, locale);
    }

    @Override // defpackage.q22
    public int[] set(xm8 xm8Var, int i2, int[] iArr, String str, Locale locale) {
        return this.iField.set(xm8Var, i2, iArr, str, locale);
    }

    public DelegatedDateTimeField(q22 q22Var) {
        this(q22Var, null);
    }

    public DelegatedDateTimeField(q22 q22Var, DateTimeFieldType dateTimeFieldType) {
        this(q22Var, null, dateTimeFieldType);
    }
}
