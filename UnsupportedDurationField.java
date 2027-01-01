package org.joda.time.field;

import defpackage.f33;
import java.io.Serializable;
import java.util.HashMap;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class UnsupportedDurationField extends f33 implements Serializable {
    private static HashMap<DurationFieldType, UnsupportedDurationField> cCache = null;
    private static final long serialVersionUID = -6390301302770925357L;
    private final DurationFieldType iType;

    private UnsupportedDurationField(DurationFieldType durationFieldType) {
        this.iType = durationFieldType;
    }

    public static synchronized UnsupportedDurationField getInstance(DurationFieldType durationFieldType) {
        UnsupportedDurationField unsupportedDurationField;
        try {
            HashMap<DurationFieldType, UnsupportedDurationField> map = cCache;
            if (map == null) {
                cCache = new HashMap<>(7);
                unsupportedDurationField = null;
            } else {
                unsupportedDurationField = map.get(durationFieldType);
            }
            if (unsupportedDurationField == null) {
                unsupportedDurationField = new UnsupportedDurationField(durationFieldType);
                cCache.put(durationFieldType, unsupportedDurationField);
            }
        } catch (Throwable th) {
            throw th;
        }
        return unsupportedDurationField;
    }

    private Object readResolve() {
        return getInstance(this.iType);
    }

    private UnsupportedOperationException unsupported() {
        return new UnsupportedOperationException(this.iType + " field is unsupported");
    }

    @Override // defpackage.f33
    public long add(long j, int i2) {
        throw unsupported();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnsupportedDurationField)) {
            return false;
        }
        UnsupportedDurationField unsupportedDurationField = (UnsupportedDurationField) obj;
        if (unsupportedDurationField.getName() == null) {
            return getName() == null;
        }
        return unsupportedDurationField.getName().equals(getName());
    }

    @Override // defpackage.f33
    public int getDifference(long j, long j2) {
        throw unsupported();
    }

    @Override // defpackage.f33
    public long getDifferenceAsLong(long j, long j2) {
        throw unsupported();
    }

    @Override // defpackage.f33
    public long getMillis(int i2) {
        throw unsupported();
    }

    @Override // defpackage.f33
    public String getName() {
        return this.iType.getName();
    }

    @Override // defpackage.f33
    public final DurationFieldType getType() {
        return this.iType;
    }

    @Override // defpackage.f33
    public long getUnitMillis() {
        return 0L;
    }

    @Override // defpackage.f33
    public int getValue(long j) {
        throw unsupported();
    }

    @Override // defpackage.f33
    public long getValueAsLong(long j) {
        throw unsupported();
    }

    public int hashCode() {
        return getName().hashCode();
    }

    @Override // defpackage.f33
    public boolean isPrecise() {
        return true;
    }

    @Override // defpackage.f33
    public boolean isSupported() {
        return false;
    }

    @Override // defpackage.f33
    public String toString() {
        return "UnsupportedDurationField[" + getName() + ']';
    }

    @Override // defpackage.f33
    public long add(long j, long j2) {
        throw unsupported();
    }

    @Override // defpackage.f33
    public long getMillis(long j) {
        throw unsupported();
    }

    @Override // defpackage.f33
    public int getValue(long j, long j2) {
        throw unsupported();
    }

    @Override // defpackage.f33
    public long getValueAsLong(long j, long j2) {
        throw unsupported();
    }

    @Override // defpackage.f33
    public long getMillis(int i2, long j) {
        throw unsupported();
    }

    @Override // java.lang.Comparable
    public int compareTo(f33 f33Var) {
        return 0;
    }

    @Override // defpackage.f33
    public long getMillis(long j, long j2) {
        throw unsupported();
    }
}
