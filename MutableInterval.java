package org.joda.time;

import defpackage.j32;
import defpackage.pm8;
import defpackage.r61;
import defpackage.rm8;
import defpackage.sm8;
import defpackage.yk7;
import defpackage.zg0;
import defpackage.zm8;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.base.BaseInterval;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class MutableInterval extends BaseInterval implements Cloneable, Serializable {
    private static final long serialVersionUID = -5982824024992428470L;

    public MutableInterval() {
        super(0L, 0L, null);
    }

    public static MutableInterval parse(String str) {
        return new MutableInterval(str);
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError("Clone error");
        }
    }

    public MutableInterval copy() {
        return (MutableInterval) clone();
    }

    public void setChronology(r61 r61Var) {
        super.setInterval(getStartMillis(), getEndMillis(), r61Var);
    }

    public void setDurationAfterStart(pm8 pm8Var) {
        setEndMillis(yk7.U(getStartMillis(), j32.b(pm8Var)));
    }

    public void setDurationBeforeEnd(pm8 pm8Var) {
        setStartMillis(yk7.U(getEndMillis(), -j32.b(pm8Var)));
    }

    public void setEnd(rm8 rm8Var) {
        super.setInterval(getStartMillis(), j32.d(rm8Var), getChronology());
    }

    public void setEndMillis(long j) {
        super.setInterval(getStartMillis(), j, getChronology());
    }

    public void setInterval(rm8 rm8Var, rm8 rm8Var2) {
        if (rm8Var != null || rm8Var2 != null) {
            super.setInterval(j32.d(rm8Var), j32.d(rm8Var2), j32.c(rm8Var));
            return;
        }
        AtomicReference atomicReference = j32.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        setInterval(jCurrentTimeMillis, jCurrentTimeMillis);
    }

    public void setPeriodAfterStart(zm8 zm8Var) {
        if (zm8Var == null) {
            setEndMillis(getStartMillis());
        } else {
            setEndMillis(getChronology().add(zm8Var, getStartMillis(), 1));
        }
    }

    public void setPeriodBeforeEnd(zm8 zm8Var) {
        if (zm8Var == null) {
            setStartMillis(getEndMillis());
        } else {
            setStartMillis(getChronology().add(zm8Var, getEndMillis(), -1));
        }
    }

    public void setStart(rm8 rm8Var) {
        super.setInterval(j32.d(rm8Var), getEndMillis(), getChronology());
    }

    public void setStartMillis(long j) {
        super.setInterval(j, getEndMillis(), getChronology());
    }

    public MutableInterval(long j, long j2) {
        super(j, j2, null);
    }

    public MutableInterval(long j, long j2, r61 r61Var) {
        super(j, j2, r61Var);
    }

    public MutableInterval(rm8 rm8Var, rm8 rm8Var2) {
        super(rm8Var, rm8Var2);
    }

    public MutableInterval(rm8 rm8Var, pm8 pm8Var) {
        super(rm8Var, pm8Var);
    }

    public MutableInterval(pm8 pm8Var, rm8 rm8Var) {
        super(pm8Var, rm8Var);
    }

    public MutableInterval(rm8 rm8Var, zm8 zm8Var) {
        super(rm8Var, zm8Var);
    }

    public MutableInterval(zm8 zm8Var, rm8 rm8Var) {
        super(zm8Var, rm8Var);
    }

    public void setDurationAfterStart(long j) {
        setEndMillis(yk7.U(getStartMillis(), j));
    }

    public MutableInterval(Object obj) {
        super(obj, (r61) null);
    }

    public void setDurationBeforeEnd(long j) {
        setStartMillis(yk7.U(getEndMillis(), -j));
    }

    public MutableInterval(Object obj, r61 r61Var) {
        super(obj, r61Var);
    }

    public void setInterval(sm8 sm8Var) {
        if (sm8Var != null) {
            super.setInterval(sm8Var.getStartMillis(), sm8Var.getEndMillis(), sm8Var.getChronology());
        } else {
            zg0.p("Interval must not be null");
        }
    }

    public void setInterval(long j, long j2) {
        super.setInterval(j, j2, getChronology());
    }
}
