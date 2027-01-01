package org.joda.time.field;

import defpackage.f33;
import defpackage.yk7;
import defpackage.zg0;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class ScaledDurationField extends DecoratedDurationField {
    private static final long serialVersionUID = -3205227092378684157L;
    private final int iScalar;

    public ScaledDurationField(f33 f33Var, DurationFieldType durationFieldType, int i2) {
        super(f33Var, durationFieldType);
        if (i2 == 0 || i2 == 1) {
            zg0.p("The scalar must not be 0 or 1");
            throw null;
        }
        this.iScalar = i2;
    }

    @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
    public long add(long j, long j2) {
        return getWrappedField().add(j, yk7.W(this.iScalar, j2));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ScaledDurationField) {
            ScaledDurationField scaledDurationField = (ScaledDurationField) obj;
            if (getWrappedField().equals(scaledDurationField.getWrappedField()) && getType() == scaledDurationField.getType() && this.iScalar == scaledDurationField.iScalar) {
                return true;
            }
        }
        return false;
    }

    @Override // org.joda.time.field.BaseDurationField, defpackage.f33
    public int getDifference(long j, long j2) {
        return getWrappedField().getDifference(j, j2) / this.iScalar;
    }

    @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
    public long getDifferenceAsLong(long j, long j2) {
        return getWrappedField().getDifferenceAsLong(j, j2) / ((long) this.iScalar);
    }

    @Override // org.joda.time.field.BaseDurationField, defpackage.f33
    public long getMillis(long j) {
        return getWrappedField().getMillis(yk7.W(this.iScalar, j));
    }

    public int getScalar() {
        return this.iScalar;
    }

    @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
    public long getUnitMillis() {
        return getWrappedField().getUnitMillis() * ((long) this.iScalar);
    }

    @Override // org.joda.time.field.BaseDurationField, defpackage.f33
    public int getValue(long j) {
        return getWrappedField().getValue(j) / this.iScalar;
    }

    @Override // org.joda.time.field.BaseDurationField, defpackage.f33
    public long getValueAsLong(long j) {
        return getWrappedField().getValueAsLong(j) / ((long) this.iScalar);
    }

    public int hashCode() {
        long j = this.iScalar;
        return getWrappedField().hashCode() + getType().hashCode() + ((int) (j ^ (j >>> 32)));
    }

    @Override // org.joda.time.field.BaseDurationField, defpackage.f33
    public int getValue(long j, long j2) {
        return getWrappedField().getValue(j, j2) / this.iScalar;
    }

    @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
    public long getValueAsLong(long j, long j2) {
        return getWrappedField().getValueAsLong(j, j2) / ((long) this.iScalar);
    }

    @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
    public long add(long j, int i2) {
        return getWrappedField().add(j, ((long) i2) * ((long) this.iScalar));
    }

    @Override // org.joda.time.field.BaseDurationField, defpackage.f33
    public long getMillis(int i2) {
        return getWrappedField().getMillis(((long) i2) * ((long) this.iScalar));
    }

    @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
    public long getMillis(int i2, long j) {
        return getWrappedField().getMillis(((long) i2) * ((long) this.iScalar), j);
    }

    @Override // org.joda.time.field.DecoratedDurationField, defpackage.f33
    public long getMillis(long j, long j2) {
        return getWrappedField().getMillis(yk7.W(this.iScalar, j), j2);
    }
}
