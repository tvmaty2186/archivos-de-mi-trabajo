package defpackage;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class h48 extends nd0 {
    public final long b;
    public final f33 c;

    public h48(DateTimeFieldType dateTimeFieldType, f33 f33Var) {
        super(dateTimeFieldType);
        if (!f33Var.isPrecise()) {
            zg0.p("Unit duration field must be precise");
            throw null;
        }
        long unitMillis = f33Var.getUnitMillis();
        this.b = unitMillis;
        if (unitMillis >= 1) {
            this.c = f33Var;
        } else {
            zg0.p("The unit milliseconds must be at least 1");
            throw null;
        }
    }

    @Override // defpackage.q22
    public final f33 getDurationField() {
        return this.c;
    }

    @Override // defpackage.q22
    public int getMinimumValue() {
        return 0;
    }

    @Override // defpackage.q22
    public final boolean isLenient() {
        return false;
    }

    @Override // defpackage.nd0, defpackage.q22
    public long remainder(long j) {
        long j2 = this.b;
        return j >= 0 ? j % j2 : (((j + 1) % j2) + j2) - 1;
    }

    @Override // defpackage.nd0, defpackage.q22
    public long roundCeiling(long j) {
        long j2 = this.b;
        if (j <= 0) {
            return j - (j % j2);
        }
        long j3 = j - 1;
        return (j3 - (j3 % j2)) + j2;
    }

    @Override // defpackage.q22
    public long roundFloor(long j) {
        long j2 = this.b;
        if (j >= 0) {
            return j - (j % j2);
        }
        long j3 = j + 1;
        return (j3 - (j3 % j2)) - j2;
    }

    @Override // defpackage.q22
    public long set(long j, int i2) {
        yk7.i0(this, i2, getMinimumValue(), a(j, i2));
        return (((long) (i2 - get(j))) * this.b) + j;
    }
}
