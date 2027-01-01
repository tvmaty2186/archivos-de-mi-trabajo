package org.joda.time.field;

import defpackage.yk7;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class PreciseDurationField extends BaseDurationField {
    private static final long serialVersionUID = -8346152187724495365L;
    private final long iUnitMillis;

    public PreciseDurationField(DurationFieldType durationFieldType, long j) {
        super(durationFieldType);
        this.iUnitMillis = j;
    }

    @Override // defpackage.f33
    public long add(long j, long j2) {
        return yk7.U(j, yk7.X(j2, this.iUnitMillis));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreciseDurationField) {
            PreciseDurationField preciseDurationField = (PreciseDurationField) obj;
            if (getType() == preciseDurationField.getType() && this.iUnitMillis == preciseDurationField.iUnitMillis) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.f33
    public long getDifferenceAsLong(long j, long j2) {
        return yk7.Z(j, j2) / this.iUnitMillis;
    }

    @Override // defpackage.f33
    public long getMillis(long j, long j2) {
        return yk7.X(j, this.iUnitMillis);
    }

    @Override // defpackage.f33
    public final long getUnitMillis() {
        return this.iUnitMillis;
    }

    @Override // defpackage.f33
    public long getValueAsLong(long j, long j2) {
        return j / this.iUnitMillis;
    }

    public int hashCode() {
        long j = this.iUnitMillis;
        return getType().hashCode() + ((int) (j ^ (j >>> 32)));
    }

    @Override // defpackage.f33
    public final boolean isPrecise() {
        return true;
    }

    @Override // defpackage.f33
    public long getMillis(int i2, long j) {
        return ((long) i2) * this.iUnitMillis;
    }

    @Override // defpackage.f33
    public long add(long j, int i2) {
        return yk7.U(j, ((long) i2) * this.iUnitMillis);
    }
}
