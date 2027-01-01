package defpackage;

import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class wc7 extends r42 {
    public final int c;
    public final int d;
    public final int e;

    public wc7(q22 q22Var, DateTimeFieldType dateTimeFieldType, int i2) {
        super(q22Var, dateTimeFieldType);
        if (i2 == 0) {
            zg0.p("The offset cannot be zero");
            throw null;
        }
        this.c = i2;
        if (Integer.MIN_VALUE < q22Var.getMinimumValue() + i2) {
            this.d = q22Var.getMinimumValue() + i2;
        } else {
            this.d = Integer.MIN_VALUE;
        }
        if (Integer.MAX_VALUE > q22Var.getMaximumValue() + i2) {
            this.e = q22Var.getMaximumValue() + i2;
        } else {
            this.e = Integer.MAX_VALUE;
        }
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, int i2) {
        long jAdd = super.add(j, i2);
        yk7.i0(this, get(jAdd), this.d, this.e);
        return jAdd;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long addWrapField(long j, int i2) {
        return set(j, yk7.y(get(j), i2, this.d, this.e));
    }

    @Override // defpackage.q22
    public final int get(long j) {
        return this.b.get(j) + this.c;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getLeapAmount(long j) {
        return this.b.getLeapAmount(j);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final f33 getLeapDurationField() {
        return this.b.getLeapDurationField();
    }

    @Override // defpackage.r42, defpackage.q22
    public final int getMaximumValue() {
        return this.e;
    }

    @Override // defpackage.r42, defpackage.q22
    public final int getMinimumValue() {
        return this.d;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final boolean isLeap(long j) {
        return this.b.isLeap(j);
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
        yk7.i0(this, i2, this.d, this.e);
        return this.b.set(j, i2 - this.c);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, long j2) {
        long jAdd = super.add(j, j2);
        yk7.i0(this, get(jAdd), this.d, this.e);
        return jAdd;
    }

    public wc7(q22 q22Var, int i2) {
        this(q22Var, q22Var == null ? null : q22Var.getType(), i2);
    }
}
