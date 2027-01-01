package org.joda.time.base;

import defpackage.e33;
import defpackage.j32;
import defpackage.j8c;
import defpackage.r61;
import defpackage.rm8;
import defpackage.u0;
import defpackage.x72;
import defpackage.yk7;
import java.io.Serializable;
import org.joda.time.Interval;
import org.joda.time.Period;
import org.joda.time.PeriodType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class BaseDuration extends u0 implements Serializable {
    private static final long serialVersionUID = 2581698638990L;
    private volatile long iMillis;

    public BaseDuration(Object obj) {
        e33 e33Var = (e33) ((j8c) x72.d().d).C(obj == null ? null : obj.getClass());
        if (e33Var == null) {
            throw new IllegalArgumentException("No duration converter found for type: ".concat(obj == null ? "null" : obj.getClass().getName()));
        }
        this.iMillis = e33Var.h(obj);
    }

    @Override // defpackage.pm8
    public long getMillis() {
        return this.iMillis;
    }

    public void setMillis(long j) {
        this.iMillis = j;
    }

    public Interval toIntervalFrom(rm8 rm8Var) {
        return new Interval(rm8Var, this);
    }

    public Interval toIntervalTo(rm8 rm8Var) {
        return new Interval(this, rm8Var);
    }

    public Period toPeriod(PeriodType periodType) {
        return new Period(getMillis(), periodType);
    }

    public Period toPeriodFrom(rm8 rm8Var) {
        return new Period(rm8Var, this);
    }

    public Period toPeriodTo(rm8 rm8Var) {
        return new Period(this, rm8Var);
    }

    public Period toPeriodFrom(rm8 rm8Var, PeriodType periodType) {
        return new Period(rm8Var, this, periodType);
    }

    public Period toPeriodTo(rm8 rm8Var, PeriodType periodType) {
        return new Period(this, rm8Var, periodType);
    }

    public Period toPeriod(r61 r61Var) {
        return new Period(getMillis(), r61Var);
    }

    public Period toPeriod(PeriodType periodType, r61 r61Var) {
        return new Period(getMillis(), periodType, r61Var);
    }

    public BaseDuration(long j, long j2) {
        this.iMillis = yk7.Z(j2, j);
    }

    public BaseDuration(rm8 rm8Var, rm8 rm8Var2) {
        if (rm8Var == rm8Var2) {
            this.iMillis = 0L;
        } else {
            this.iMillis = yk7.Z(j32.d(rm8Var2), j32.d(rm8Var));
        }
    }

    public BaseDuration(long j) {
        this.iMillis = j;
    }
}
