package defpackage;

import org.joda.time.DateTimeFieldType;
import org.joda.time.chrono.GregorianChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class gq4 extends r42 {
    public static final gq4 c = new gq4(GregorianChronology.getInstanceUTC().year(), DateTimeFieldType.yearOfEra());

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
        return i2 < 0 ? -i2 : i2;
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int getDifference(long j, long j2) {
        return this.b.getDifference(j, j2);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long getDifferenceAsLong(long j, long j2) {
        return this.b.getDifferenceAsLong(j, j2);
    }

    @Override // defpackage.r42, defpackage.q22
    public final int getMaximumValue() {
        return this.b.getMaximumValue();
    }

    @Override // defpackage.r42, defpackage.q22
    public final int getMinimumValue() {
        return 0;
    }

    @Override // defpackage.r42, defpackage.q22
    public final f33 getRangeDurationField() {
        return GregorianChronology.getInstanceUTC().eras();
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

    @Override // defpackage.q22
    public final long set(long j, int i2) {
        q22 q22Var = this.b;
        yk7.i0(this, i2, 0, q22Var.getMaximumValue());
        if (q22Var.get(j) < 0) {
            i2 = -i2;
        }
        return q22Var.set(j, i2);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final long add(long j, long j2) {
        return this.b.add(j, j2);
    }

    @Override // defpackage.nd0, defpackage.q22
    public final int[] addWrapField(xm8 xm8Var, int i2, int[] iArr, int i3) {
        return this.b.addWrapField(xm8Var, i2, iArr, i3);
    }
}
