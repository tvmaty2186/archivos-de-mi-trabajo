package org.joda.time.base;

import defpackage.h55;
import defpackage.j32;
import defpackage.j8c;
import defpackage.l55;
import defpackage.pm8;
import defpackage.r61;
import defpackage.rm8;
import defpackage.sm8;
import defpackage.tm8;
import defpackage.x72;
import defpackage.yk7;
import defpackage.z0;
import defpackage.zm8;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.MutableInterval;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class BaseInterval extends z0 implements Serializable {
    private static final long serialVersionUID = 576586928732749278L;
    private volatile r61 iChronology;
    private volatile long iEndMillis;
    private volatile long iStartMillis;

    /* JADX WARN: Multi-variable type inference failed */
    public BaseInterval(Object obj, r61 r61Var) {
        h55 h55Var = (h55) ((j8c) x72.d().f).C(obj == null ? null : obj.getClass());
        if (h55Var == 0) {
            throw new IllegalArgumentException("No interval converter found for type: ".concat(obj == null ? "null" : obj.getClass().getName()));
        }
        if (((l55) h55Var) instanceof tm8) {
            sm8 sm8Var = (sm8) obj;
            this.iChronology = r61Var == null ? sm8Var.getChronology() : r61Var;
            this.iStartMillis = sm8Var.getStartMillis();
            this.iEndMillis = sm8Var.getEndMillis();
        } else if (this instanceof MutableInterval) {
            h55Var.c((MutableInterval) this, obj, r61Var);
        } else {
            MutableInterval mutableInterval = new MutableInterval();
            h55Var.c(mutableInterval, obj, r61Var);
            this.iChronology = mutableInterval.getChronology();
            this.iStartMillis = mutableInterval.getStartMillis();
            this.iEndMillis = mutableInterval.getEndMillis();
        }
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    @Override // defpackage.sm8
    public r61 getChronology() {
        return this.iChronology;
    }

    @Override // defpackage.sm8
    public long getEndMillis() {
        return this.iEndMillis;
    }

    @Override // defpackage.sm8
    public long getStartMillis() {
        return this.iStartMillis;
    }

    public void setInterval(long j, long j2, r61 r61Var) {
        checkInterval(j, j2);
        this.iStartMillis = j;
        this.iEndMillis = j2;
        AtomicReference atomicReference = j32.a;
        if (r61Var == null) {
            r61Var = ISOChronology.getInstance();
        }
        this.iChronology = r61Var;
    }

    public BaseInterval(pm8 pm8Var, rm8 rm8Var) {
        this.iChronology = j32.c(rm8Var);
        this.iEndMillis = j32.d(rm8Var);
        this.iStartMillis = yk7.U(this.iEndMillis, -j32.b(pm8Var));
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    public BaseInterval(rm8 rm8Var, pm8 pm8Var) {
        this.iChronology = j32.c(rm8Var);
        this.iStartMillis = j32.d(rm8Var);
        this.iEndMillis = yk7.U(this.iStartMillis, j32.b(pm8Var));
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    public BaseInterval(rm8 rm8Var, rm8 rm8Var2) {
        if (rm8Var == null && rm8Var2 == null) {
            AtomicReference atomicReference = j32.a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.iEndMillis = jCurrentTimeMillis;
            this.iStartMillis = jCurrentTimeMillis;
            this.iChronology = ISOChronology.getInstance();
            return;
        }
        this.iChronology = j32.c(rm8Var);
        this.iStartMillis = j32.d(rm8Var);
        this.iEndMillis = j32.d(rm8Var2);
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    public BaseInterval(rm8 rm8Var, zm8 zm8Var) {
        r61 r61VarC = j32.c(rm8Var);
        this.iChronology = r61VarC;
        this.iStartMillis = j32.d(rm8Var);
        long j = this.iStartMillis;
        if (zm8Var == null) {
            this.iEndMillis = j;
        } else {
            this.iEndMillis = r61VarC.add(zm8Var, j, 1);
        }
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    public BaseInterval(zm8 zm8Var, rm8 rm8Var) {
        r61 r61VarC = j32.c(rm8Var);
        this.iChronology = r61VarC;
        this.iEndMillis = j32.d(rm8Var);
        long j = this.iEndMillis;
        if (zm8Var == null) {
            this.iStartMillis = j;
        } else {
            this.iStartMillis = r61VarC.add(zm8Var, j, -1);
        }
        checkInterval(this.iStartMillis, this.iEndMillis);
    }

    public BaseInterval(long j, long j2, r61 r61Var) {
        AtomicReference atomicReference = j32.a;
        this.iChronology = r61Var == null ? ISOChronology.getInstance() : r61Var;
        checkInterval(j, j2);
        this.iStartMillis = j;
        this.iEndMillis = j2;
    }
}
