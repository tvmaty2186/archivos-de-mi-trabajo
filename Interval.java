package org.joda.time;

import defpackage.do7;
import defpackage.fq4;
import defpackage.j32;
import defpackage.pm8;
import defpackage.r22;
import defpackage.r61;
import defpackage.rm8;
import defpackage.sm8;
import defpackage.w34;
import defpackage.zg0;
import defpackage.zm8;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.base.BaseInterval;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class Interval extends BaseInterval implements Serializable {
    private static final long serialVersionUID = 4922451897541386752L;

    public Interval(long j, long j2) {
        super(j, j2, null);
    }

    public static Interval parse(String str) {
        return new Interval(str);
    }

    public static Interval parseWithOffset(String str) {
        Period periodB;
        DateTime dateTimeA;
        int iIndexOf = str.indexOf(47);
        if (iIndexOf < 0) {
            zg0.p("Format requires a '/' separator: ".concat(str));
            return null;
        }
        String strSubstring = str.substring(0, iIndexOf);
        if (strSubstring.length() <= 0) {
            zg0.p("Format invalid: ".concat(str));
            return null;
        }
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() <= 0) {
            zg0.p("Format invalid: ".concat(str));
            return null;
        }
        r22 r22VarJ = fq4.e0.j();
        do7 do7VarR = w34.R();
        char cCharAt = strSubstring.charAt(0);
        if (cCharAt == 'P' || cCharAt == 'p') {
            periodB = do7VarR.d(PeriodType.standard()).b(strSubstring);
            dateTimeA = null;
        } else {
            dateTimeA = r22VarJ.a(strSubstring);
            periodB = null;
        }
        char cCharAt2 = strSubstring2.charAt(0);
        if (cCharAt2 != 'P' && cCharAt2 != 'p') {
            DateTime dateTimeA2 = r22VarJ.a(strSubstring2);
            return periodB != null ? new Interval(periodB, dateTimeA2) : new Interval(dateTimeA, dateTimeA2);
        }
        if (periodB == null) {
            return new Interval(dateTimeA, do7VarR.d(PeriodType.standard()).b(strSubstring2));
        }
        zg0.p("Interval composed of two durations: ".concat(str));
        return null;
    }

    public boolean abuts(sm8 sm8Var) {
        if (sm8Var != null) {
            return sm8Var.getEndMillis() == getStartMillis() || getEndMillis() == sm8Var.getStartMillis();
        }
        AtomicReference atomicReference = j32.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        return getStartMillis() == jCurrentTimeMillis || getEndMillis() == jCurrentTimeMillis;
    }

    public Interval gap(sm8 sm8Var) {
        AtomicReference atomicReference = j32.a;
        if (sm8Var == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            sm8Var = new Interval(jCurrentTimeMillis, jCurrentTimeMillis);
        }
        long startMillis = sm8Var.getStartMillis();
        long endMillis = sm8Var.getEndMillis();
        long startMillis2 = getStartMillis();
        long endMillis2 = getEndMillis();
        if (startMillis2 > endMillis) {
            return new Interval(endMillis, startMillis2, getChronology());
        }
        if (startMillis > endMillis2) {
            return new Interval(endMillis2, startMillis, getChronology());
        }
        return null;
    }

    public Interval overlap(sm8 sm8Var) {
        AtomicReference atomicReference = j32.a;
        if (sm8Var == null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            sm8Var = new Interval(jCurrentTimeMillis, jCurrentTimeMillis);
        }
        if (overlaps(sm8Var)) {
            return new Interval(Math.max(getStartMillis(), sm8Var.getStartMillis()), Math.min(getEndMillis(), sm8Var.getEndMillis()), getChronology());
        }
        return null;
    }

    public Interval withChronology(r61 r61Var) {
        return getChronology() == r61Var ? this : new Interval(getStartMillis(), getEndMillis(), r61Var);
    }

    public Interval withDurationAfterStart(pm8 pm8Var) {
        long jB = j32.b(pm8Var);
        if (jB == toDurationMillis()) {
            return this;
        }
        r61 chronology = getChronology();
        long startMillis = getStartMillis();
        return new Interval(startMillis, chronology.add(startMillis, jB, 1), chronology);
    }

    public Interval withDurationBeforeEnd(pm8 pm8Var) {
        long jB = j32.b(pm8Var);
        if (jB == toDurationMillis()) {
            return this;
        }
        r61 chronology = getChronology();
        long endMillis = getEndMillis();
        return new Interval(chronology.add(endMillis, jB, -1), endMillis, chronology);
    }

    public Interval withEnd(rm8 rm8Var) {
        return withEndMillis(j32.d(rm8Var));
    }

    public Interval withEndMillis(long j) {
        return j == getEndMillis() ? this : new Interval(getStartMillis(), j, getChronology());
    }

    public Interval withPeriodAfterStart(zm8 zm8Var) {
        if (zm8Var == null) {
            return withDurationAfterStart(null);
        }
        r61 chronology = getChronology();
        long startMillis = getStartMillis();
        return new Interval(startMillis, chronology.add(zm8Var, startMillis, 1), chronology);
    }

    public Interval withPeriodBeforeEnd(zm8 zm8Var) {
        if (zm8Var == null) {
            return withDurationBeforeEnd(null);
        }
        r61 chronology = getChronology();
        long endMillis = getEndMillis();
        return new Interval(chronology.add(zm8Var, endMillis, -1), endMillis, chronology);
    }

    public Interval withStart(rm8 rm8Var) {
        return withStartMillis(j32.d(rm8Var));
    }

    public Interval withStartMillis(long j) {
        return j == getStartMillis() ? this : new Interval(j, getEndMillis(), getChronology());
    }

    public Interval(long j, long j2, DateTimeZone dateTimeZone) {
        super(j, j2, ISOChronology.getInstance(dateTimeZone));
    }

    public Interval(long j, long j2, r61 r61Var) {
        super(j, j2, r61Var);
    }

    public Interval(rm8 rm8Var, rm8 rm8Var2) {
        super(rm8Var, rm8Var2);
    }

    public Interval(rm8 rm8Var, pm8 pm8Var) {
        super(rm8Var, pm8Var);
    }

    public Interval(pm8 pm8Var, rm8 rm8Var) {
        super(pm8Var, rm8Var);
    }

    public Interval(rm8 rm8Var, zm8 zm8Var) {
        super(rm8Var, zm8Var);
    }

    public Interval(zm8 zm8Var, rm8 rm8Var) {
        super(zm8Var, rm8Var);
    }

    public Interval(Object obj) {
        super(obj, (r61) null);
    }

    public Interval(Object obj, r61 r61Var) {
        super(obj, r61Var);
    }

    @Override // defpackage.z0
    public Interval toInterval() {
        return this;
    }
}
