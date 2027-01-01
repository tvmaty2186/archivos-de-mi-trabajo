package org.joda.time.field;

import defpackage.f33;
import defpackage.zg0;
import java.io.Serializable;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class DelegatedDurationField extends f33 implements Serializable {
    private static final long serialVersionUID = -5576443481242007829L;
    private final f33 iField;
    private final DurationFieldType iType;

    public DelegatedDurationField(f33 f33Var, DurationFieldType durationFieldType) {
        if (f33Var == null) {
            zg0.p("The field must not be null");
            throw null;
        }
        this.iField = f33Var;
        this.iType = durationFieldType == null ? f33Var.getType() : durationFieldType;
    }

    @Override // defpackage.f33
    public long add(long j, int i2) {
        return this.iField.add(j, i2);
    }

    public boolean equals(Object obj) {
        if (obj instanceof DelegatedDurationField) {
            return this.iField.equals(((DelegatedDurationField) obj).iField);
        }
        return false;
    }

    @Override // defpackage.f33
    public int getDifference(long j, long j2) {
        return this.iField.getDifference(j, j2);
    }

    @Override // defpackage.f33
    public long getDifferenceAsLong(long j, long j2) {
        return this.iField.getDifferenceAsLong(j, j2);
    }

    @Override // defpackage.f33
    public long getMillis(int i2) {
        return this.iField.getMillis(i2);
    }

    @Override // defpackage.f33
    public String getName() {
        return this.iType.getName();
    }

    @Override // defpackage.f33
    public DurationFieldType getType() {
        return this.iType;
    }

    @Override // defpackage.f33
    public long getUnitMillis() {
        return this.iField.getUnitMillis();
    }

    @Override // defpackage.f33
    public int getValue(long j) {
        return this.iField.getValue(j);
    }

    @Override // defpackage.f33
    public long getValueAsLong(long j) {
        return this.iField.getValueAsLong(j);
    }

    public final f33 getWrappedField() {
        return this.iField;
    }

    public int hashCode() {
        return this.iType.hashCode() ^ this.iField.hashCode();
    }

    @Override // defpackage.f33
    public boolean isPrecise() {
        return this.iField.isPrecise();
    }

    @Override // defpackage.f33
    public boolean isSupported() {
        return this.iField.isSupported();
    }

    @Override // defpackage.f33
    public String toString() {
        if (this.iType == null) {
            return this.iField.toString();
        }
        return "DurationField[" + this.iType + ']';
    }

    @Override // defpackage.f33
    public long add(long j, long j2) {
        return this.iField.add(j, j2);
    }

    @Override // java.lang.Comparable
    public int compareTo(f33 f33Var) {
        return this.iField.compareTo(f33Var);
    }

    @Override // defpackage.f33
    public long getMillis(long j) {
        return this.iField.getMillis(j);
    }

    @Override // defpackage.f33
    public int getValue(long j, long j2) {
        return this.iField.getValue(j, j2);
    }

    @Override // defpackage.f33
    public long getValueAsLong(long j, long j2) {
        return this.iField.getValueAsLong(j, j2);
    }

    @Override // defpackage.f33
    public long getMillis(int i2, long j) {
        return this.iField.getMillis(i2, j);
    }

    @Override // defpackage.f33
    public long getMillis(long j, long j2) {
        return this.iField.getMillis(j, j2);
    }

    public DelegatedDurationField(f33 f33Var) {
        this(f33Var, null);
    }
}
