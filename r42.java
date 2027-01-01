package defpackage;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class r42 extends nd0 {
    public final q22 b;

    public r42(q22 q22Var, DateTimeFieldType dateTimeFieldType) {
        super(dateTimeFieldType);
        if (q22Var == null) {
            zg0.p("The field must not be null");
            throw null;
        }
        if (q22Var.isSupported()) {
            this.b = q22Var;
        } else {
            zg0.p("The field must be supported");
            throw null;
        }
    }

    @Override // defpackage.q22
    public f33 getDurationField() {
        return this.b.getDurationField();
    }

    @Override // defpackage.q22
    public int getMaximumValue() {
        return this.b.getMaximumValue();
    }

    @Override // defpackage.q22
    public int getMinimumValue() {
        return this.b.getMinimumValue();
    }

    @Override // defpackage.q22
    public f33 getRangeDurationField() {
        return this.b.getRangeDurationField();
    }

    @Override // defpackage.q22
    public final boolean isLenient() {
        return this.b.isLenient();
    }
}
