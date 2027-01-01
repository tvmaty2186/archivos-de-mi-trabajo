package org.joda.time.field;

import defpackage.f33;
import defpackage.zg0;
import org.joda.time.DurationFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class DecoratedDurationField extends BaseDurationField {
    private static final long serialVersionUID = 8019982251647420015L;
    private final f33 iField;

    public DecoratedDurationField(f33 f33Var, DurationFieldType durationFieldType) {
        super(durationFieldType);
        if (f33Var == null) {
            zg0.p("The field must not be null");
            throw null;
        }
        if (f33Var.isSupported()) {
            this.iField = f33Var;
        } else {
            zg0.p("The field must be supported");
            throw null;
        }
    }

    @Override // defpackage.f33
    public long add(long j, int i2) {
        return this.iField.add(j, i2);
    }

    @Override // defpackage.f33
    public long getDifferenceAsLong(long j, long j2) {
        return this.iField.getDifferenceAsLong(j, j2);
    }

    @Override // defpackage.f33
    public long getMillis(int i2, long j) {
        return this.iField.getMillis(i2, j);
    }

    @Override // defpackage.f33
    public long getUnitMillis() {
        return this.iField.getUnitMillis();
    }

    @Override // defpackage.f33
    public long getValueAsLong(long j, long j2) {
        return this.iField.getValueAsLong(j, j2);
    }

    public final f33 getWrappedField() {
        return this.iField;
    }

    @Override // defpackage.f33
    public boolean isPrecise() {
        return this.iField.isPrecise();
    }

    @Override // defpackage.f33
    public long add(long j, long j2) {
        return this.iField.add(j, j2);
    }

    @Override // defpackage.f33
    public long getMillis(long j, long j2) {
        return this.iField.getMillis(j, j2);
    }
}
