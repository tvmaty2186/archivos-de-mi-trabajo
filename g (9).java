package org.joda.time.chrono;

import defpackage.f33;
import defpackage.q22;
import defpackage.r42;
import defpackage.xm8;
import defpackage.yk7;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class g extends r42 {
    public final BasicChronology c;

    public g(d dVar, BasicChronology basicChronology) {
        super(dVar, DateTimeFieldType.yearOfEra());
        this.c = basicChronology;
    }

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
        return i2 <= 0 ? 1 - i2 : i2;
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
        return 1;
    }

    @Override // defpackage.r42, defpackage.q22
    public final f33 getRangeDurationField() {
        return this.c.eras();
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
        yk7.i0(this, i2, 1, q22Var.getMaximumValue());
        if (this.c.getYear(j) <= 0) {
            i2 = 1 - i2;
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
