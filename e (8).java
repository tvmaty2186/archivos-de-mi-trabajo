package org.joda.time.chrono;

import defpackage.f33;
import defpackage.g64;
import defpackage.q22;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class e extends g64 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ GJChronology f3841i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(GJChronology gJChronology, q22 q22Var, q22 q22Var2, f33 f33Var, long j, boolean z) {
        super(gJChronology, q22Var, q22Var2, null, j, z);
        this.f3841i = gJChronology;
        this.f = f33Var == null ? new GJChronology.LinkedDurationField(this.f, this) : f33Var;
    }

    @Override // defpackage.g64, defpackage.nd0, defpackage.q22
    public final long add(long j, int i2) {
        long j2 = this.d;
        GJChronology gJChronology = this.f3841i;
        if (j < j2) {
            long jAdd = this.b.add(j, i2);
            return (jAdd < j2 || jAdd - gJChronology.iGapDuration < j2) ? jAdd : d(jAdd);
        }
        long jAdd2 = this.c.add(j, i2);
        if (jAdd2 >= j2 || gJChronology.iGapDuration + jAdd2 >= j2) {
            return jAdd2;
        }
        if (this.e) {
            if (gJChronology.iGregorianChronology.weekyear().get(jAdd2) <= 0) {
                jAdd2 = gJChronology.iGregorianChronology.weekyear().add(jAdd2, -1);
            }
        } else if (gJChronology.iGregorianChronology.year().get(jAdd2) <= 0) {
            jAdd2 = gJChronology.iGregorianChronology.year().add(jAdd2, -1);
        }
        return c(jAdd2);
    }

    @Override // defpackage.g64, defpackage.nd0, defpackage.q22
    public final int getDifference(long j, long j2) {
        long j3 = this.d;
        q22 q22Var = this.b;
        q22 q22Var2 = this.c;
        if (j >= j3) {
            return j2 >= j3 ? q22Var2.getDifference(j, j2) : q22Var.getDifference(c(j), j2);
        }
        return j2 < j3 ? q22Var.getDifference(j, j2) : q22Var2.getDifference(d(j), j2);
    }

    @Override // defpackage.g64, defpackage.nd0, defpackage.q22
    public final long getDifferenceAsLong(long j, long j2) {
        long j3 = this.d;
        q22 q22Var = this.b;
        q22 q22Var2 = this.c;
        if (j >= j3) {
            return j2 >= j3 ? q22Var2.getDifferenceAsLong(j, j2) : q22Var.getDifferenceAsLong(c(j), j2);
        }
        return j2 < j3 ? q22Var.getDifferenceAsLong(j, j2) : q22Var2.getDifferenceAsLong(d(j), j2);
    }

    @Override // defpackage.g64, defpackage.nd0, defpackage.q22
    public final int getMaximumValue(long j) {
        return j >= this.d ? this.c.getMaximumValue(j) : this.b.getMaximumValue(j);
    }

    @Override // defpackage.g64, defpackage.nd0, defpackage.q22
    public final int getMinimumValue(long j) {
        return j >= this.d ? this.c.getMinimumValue(j) : this.b.getMinimumValue(j);
    }

    public e(GJChronology gJChronology, q22 q22Var, q22 q22Var2, f33 f33Var, f33 f33Var2, long j) {
        this(gJChronology, q22Var, q22Var2, f33Var, j, false);
        this.g = f33Var2;
    }

    public e(GJChronology gJChronology, q22 q22Var, q22 q22Var2, long j) {
        this(gJChronology, q22Var, q22Var2, (f33) null, j, false);
    }

    @Override // defpackage.g64, defpackage.nd0, defpackage.q22
    public final long add(long j, long j2) {
        long j3 = this.d;
        GJChronology gJChronology = this.f3841i;
        if (j >= j3) {
            long jAdd = this.c.add(j, j2);
            if (jAdd >= j3 || gJChronology.iGapDuration + jAdd >= j3) {
                return jAdd;
            }
            if (this.e) {
                if (gJChronology.iGregorianChronology.weekyear().get(jAdd) <= 0) {
                    jAdd = gJChronology.iGregorianChronology.weekyear().add(jAdd, -1);
                }
            } else if (gJChronology.iGregorianChronology.year().get(jAdd) <= 0) {
                jAdd = gJChronology.iGregorianChronology.year().add(jAdd, -1);
            }
            return c(jAdd);
        }
        long jAdd2 = this.b.add(j, j2);
        return (jAdd2 < j3 || jAdd2 - gJChronology.iGapDuration < j3) ? jAdd2 : d(jAdd2);
    }
}
