package defpackage;

import org.joda.time.DateTimeFieldType;
import org.joda.time.field.ScaledDurationField;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class kx2 extends r42 {
    public final int c;
    public final ScaledDurationField d;
    public final f33 e;
    public final int f;
    public final int g;

    public kx2(q22 q22Var, f33 f33Var, DateTimeFieldType dateTimeFieldType) {
        super(q22Var, dateTimeFieldType);
        f33 durationField = q22Var.getDurationField();
        if (durationField == null) {
            this.d = null;
        } else {
            this.d = new ScaledDurationField(durationField, dateTimeFieldType.getDurationType(), 100);
        }
        this.e = f33Var;
        this.c = 100;
        int minimumValue = q22Var.getMinimumValue();
        int i2 = minimumValue >= 0 ? minimumValue / 100 : ((minimumValue + 1) / 100) - 1;
        int maximumValue = q22Var.getMaximumValue();
        int i3 = maximumValue >= 0 ? maximumValue / 100 : ((maximumValue + 1) / 100) - 1;
        this.f = i2;
        this.g = i3;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, long j2) {
        return this.b.add(j, j2 * ((long) this.c));
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long addWrapField(long j, int i2) {
        return set(j, yk7.y(get(j), i2, this.f, this.g));
    }

    @Override // defpackage.q22
    public final int get(long j) {
        int i2 = this.b.get(j);
        int i3 = this.c;
        return i2 >= 0 ? i2 / i3 : ((i2 + 1) / i3) - 1;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getDifference(long j, long j2) {
        return this.b.getDifference(j, j2) / this.c;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long getDifferenceAsLong(long j, long j2) {
        return this.b.getDifferenceAsLong(j, j2) / ((long) this.c);
    }

    @Override // defpackage.r42, defpackage.q22
    public final f33 getDurationField() {
        return this.d;
    }

    @Override // defpackage.r42, defpackage.q22
    public final int getMaximumValue() {
        return this.g;
    }

    @Override // defpackage.r42, defpackage.q22
    public final int getMinimumValue() {
        return this.f;
    }

    @Override // defpackage.r42, defpackage.q22
    public final f33 getRangeDurationField() {
        f33 f33Var = this.e;
        return f33Var != null ? f33Var : super.getRangeDurationField();
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long remainder(long j) {
        return set(j, get(this.b.remainder(j)));
    }

    @Override // defpackage.q22
    public final long roundFloor(long j) {
        int i2 = get(j) * this.c;
        q22 q22Var = this.b;
        return q22Var.roundFloor(q22Var.set(j, i2));
    }

    @Override // defpackage.q22
    public final long set(long j, int i2) {
        int i3;
        yk7.i0(this, i2, this.f, this.g);
        q22 q22Var = this.b;
        int i4 = q22Var.get(j);
        int i5 = this.c;
        if (i4 >= 0) {
            i3 = i4 % i5;
        } else {
            i3 = ((i4 + 1) % i5) + (i5 - 1);
        }
        return q22Var.set(j, (i2 * i5) + i3);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, int i2) {
        return this.b.add(j, i2 * this.c);
    }
}
