package org.joda.time.field;

import defpackage.f33;
import defpackage.yk7;
import defpackage.zg0;
import java.io.Serializable;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class BaseDurationField extends f33 implements Serializable {
    private static final long serialVersionUID = -2554245107589433218L;
    private final DurationFieldType iType;

    public BaseDurationField(DurationFieldType durationFieldType) {
        if (durationFieldType != null) {
            this.iType = durationFieldType;
        } else {
            zg0.p("The type must not be null");
            throw null;
        }
    }

    @Override // java.lang.Comparable
    public int compareTo(f33 f33Var) {
        long unitMillis = f33Var.getUnitMillis();
        long unitMillis2 = getUnitMillis();
        if (unitMillis2 == unitMillis) {
            return 0;
        }
        return unitMillis2 < unitMillis ? -1 : 1;
    }

    @Override // defpackage.f33
    public int getDifference(long j, long j2) {
        return yk7.a0(getDifferenceAsLong(j, j2));
    }

    @Override // defpackage.f33
    public long getMillis(long j) {
        return yk7.X(j, getUnitMillis());
    }

    @Override // defpackage.f33
    public final String getName() {
        return this.iType.getName();
    }

    @Override // defpackage.f33
    public final DurationFieldType getType() {
        return this.iType;
    }

    @Override // defpackage.f33
    public int getValue(long j) {
        return yk7.a0(getValueAsLong(j));
    }

    @Override // defpackage.f33
    public long getValueAsLong(long j) {
        return j / getUnitMillis();
    }

    @Override // defpackage.f33
    public final boolean isSupported() {
        return true;
    }

    @Override // defpackage.f33
    public String toString() {
        return "DurationField[" + getName() + ']';
    }

    @Override // defpackage.f33
    public long getMillis(int i2) {
        return getUnitMillis() * ((long) i2);
    }

    @Override // defpackage.f33
    public int getValue(long j, long j2) {
        return yk7.a0(getValueAsLong(j, j2));
    }
}
