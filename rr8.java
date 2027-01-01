package defpackage;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class rr8 extends r42 {
    public final int c;
    public final f33 d;
    public final f33 e;

    public rr8(kx2 kx2Var, f33 f33Var, DateTimeFieldType dateTimeFieldType) {
        super(kx2Var.b, dateTimeFieldType);
        this.c = kx2Var.c;
        this.d = f33Var;
        this.e = kx2Var.d;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long addWrapField(long j, int i2) {
        return set(j, yk7.y(get(j), i2, 0, this.c - 1));
    }

    @Override // defpackage.q22
    public final int get(long j) {
        int i2 = this.b.get(j);
        int i3 = this.c;
        if (i2 >= 0) {
            return i2 % i3;
        }
        return ((i2 + 1) % i3) + (i3 - 1);
    }

    @Override // defpackage.r42, defpackage.q22
    public final f33 getDurationField() {
        return this.d;
    }

    @Override // defpackage.r42, defpackage.q22
    public final int getMaximumValue() {
        return this.c - 1;
    }

    @Override // defpackage.r42, defpackage.q22
    public final int getMinimumValue() {
        return 0;
    }

    @Override // defpackage.r42, defpackage.q22
    public final f33 getRangeDurationField() {
        return this.e;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long remainder(long j) {
        return this.b.remainder(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundCeiling(long j) {
        return this.b.roundCeiling(j);
    }

    @Override // defpackage.q22
    public final long roundFloor(long j) {
        return this.b.roundFloor(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundHalfCeiling(long j) {
        return this.b.roundHalfCeiling(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundHalfEven(long j) {
        return this.b.roundHalfEven(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long roundHalfFloor(long j) {
        return this.b.roundHalfFloor(j);
    }

    @Override // defpackage.q22
    public final long set(long j, int i2) {
        int i3 = this.c;
        yk7.i0(this, i2, 0, i3 - 1);
        q22 q22Var = this.b;
        int i4 = q22Var.get(j);
        return q22Var.set(j, ((i4 >= 0 ? i4 / i3 : ((i4 + 1) / i3) - 1) * i3) + i2);
    }

    public rr8(kx2 kx2Var) {
        this(kx2Var, kx2Var.b.getDurationField(), kx2Var.a);
    }

    public rr8(q22 q22Var, f33 f33Var, DateTimeFieldType dateTimeFieldType) {
        super(q22Var, dateTimeFieldType);
        this.e = f33Var;
        this.d = q22Var.getDurationField();
        this.c = 100;
    }
}
