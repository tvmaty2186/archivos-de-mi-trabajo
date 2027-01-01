package defpackage;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class g48 extends h48 {
    public final int d;
    public final f33 e;

    public g48(DateTimeFieldType dateTimeFieldType, f33 f33Var, f33 f33Var2) {
        super(dateTimeFieldType, f33Var);
        if (!f33Var2.isPrecise()) {
            zg0.p("Range duration field must be precise");
            throw null;
        }
        int unitMillis = (int) (f33Var2.getUnitMillis() / this.b);
        this.d = unitMillis;
        if (unitMillis >= 2) {
            this.e = f33Var2;
        } else {
            zg0.p("The effective range must be at least 2");
            throw null;
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long addWrapField(long j, int i2) {
        int i3 = get(j);
        return (((long) (yk7.y(i3, i2, 0, this.d - 1) - i3)) * this.b) + j;
    }

    @Override // defpackage.q22
    public final int get(long j) {
        int i2 = this.d;
        long j2 = this.b;
        return j >= 0 ? (int) ((j / j2) % ((long) i2)) : (i2 - 1) + ((int) (((j + 1) / j2) % ((long) i2)));
    }

    @Override // defpackage.q22
    public final int getMaximumValue() {
        return this.d - 1;
    }

    @Override // defpackage.q22
    public final f33 getRangeDurationField() {
        return this.e;
    }

    @Override // defpackage.h48, defpackage.q22
    public final long set(long j, int i2) {
        yk7.i0(this, i2, 0, this.d - 1);
        return (((long) (i2 - get(j))) * this.b) + j;
    }
}
