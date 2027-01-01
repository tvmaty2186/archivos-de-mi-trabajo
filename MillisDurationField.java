package org.joda.time.field;

import defpackage.f33;
import defpackage.yk7;
import java.io.Serializable;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class MillisDurationField extends f33 implements Serializable {
    public static final f33 INSTANCE = new MillisDurationField();
    private static final long serialVersionUID = 2656707858124633367L;

    private MillisDurationField() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // defpackage.f33
    public long add(long j, int i2) {
        return yk7.U(j, i2);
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

    public boolean equals(Object obj) {
        return (obj instanceof MillisDurationField) && getUnitMillis() == ((MillisDurationField) obj).getUnitMillis();
    }

    @Override // defpackage.f33
    public int getDifference(long j, long j2) {
        return yk7.a0(yk7.Z(j, j2));
    }

    @Override // defpackage.f33
    public long getDifferenceAsLong(long j, long j2) {
        return yk7.Z(j, j2);
    }

    @Override // defpackage.f33
    public long getMillis(int i2) {
        return i2;
    }

    @Override // defpackage.f33
    public String getName() {
        return "millis";
    }

    @Override // defpackage.f33
    public DurationFieldType getType() {
        return DurationFieldType.millis();
    }

    @Override // defpackage.f33
    public final long getUnitMillis() {
        return 1L;
    }

    @Override // defpackage.f33
    public int getValue(long j) {
        return yk7.a0(j);
    }

    public int hashCode() {
        return (int) getUnitMillis();
    }

    @Override // defpackage.f33
    public final boolean isPrecise() {
        return true;
    }

    @Override // defpackage.f33
    public boolean isSupported() {
        return true;
    }

    @Override // defpackage.f33
    public String toString() {
        return "DurationField[millis]";
    }

    @Override // defpackage.f33
    public long getValueAsLong(long j, long j2) {
        return j;
    }

    @Override // defpackage.f33
    public long getMillis(int i2, long j) {
        return i2;
    }

    @Override // defpackage.f33
    public long getMillis(long j) {
        return j;
    }

    @Override // defpackage.f33
    public long getMillis(long j, long j2) {
        return j;
    }

    @Override // defpackage.f33
    public int getValue(long j, long j2) {
        return yk7.a0(j);
    }

    @Override // defpackage.f33
    public long add(long j, long j2) {
        return yk7.U(j, j2);
    }

    @Override // defpackage.f33
    public long getValueAsLong(long j) {
        return j;
    }
}
