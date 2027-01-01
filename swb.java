package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class swb extends r42 {
    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, int i2) {
        return this.b.add(j, i2);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long addWrapField(long j, int i2) {
        return this.b.addWrapField(j, i2);
    }

    @Override // defpackage.q22
    public final int get(long j) {
        int i2 = this.b.get(j);
        return i2 == 0 ? getMaximumValue() : i2;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getDifference(long j, long j2) {
        return this.b.getDifference(j, j2);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long getDifferenceAsLong(long j, long j2) {
        return this.b.getDifferenceAsLong(j, j2);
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
        return this.b.getMaximumValue() + 1;
    }

    @Override // defpackage.r42, defpackage.q22
    public final int getMinimumValue() {
        return 1;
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
        int maximumValue = getMaximumValue();
        yk7.i0(this, i2, 1, maximumValue);
        if (i2 == maximumValue) {
            i2 = 0;
        }
        return this.b.set(j, i2);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMinimumValue(long j) {
        return 1;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMinimumValue(xm8 xm8Var) {
        return 1;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMinimumValue(xm8 xm8Var, int[] iArr) {
        return 1;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, long j2) {
        return this.b.add(j, j2);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int[] addWrapField(xm8 xm8Var, int i2, int[] iArr, int i3) {
        return this.b.addWrapField(xm8Var, i2, iArr, i3);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumValue(long j) {
        return this.b.getMaximumValue(j) + 1;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumValue(xm8 xm8Var) {
        return this.b.getMaximumValue(xm8Var) + 1;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getMaximumValue(xm8 xm8Var, int[] iArr) {
        return this.b.getMaximumValue(xm8Var, iArr) + 1;
    }
}
