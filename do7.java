package defpackage;

import org.joda.time.MutablePeriod;
import org.joda.time.Period;
import org.joda.time.PeriodType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class do7 {
    public final no7 a;
    public final mo7 b;
    public final PeriodType c;

    public do7(no7 no7Var, mo7 mo7Var) {
        this.a = no7Var;
        this.b = mo7Var;
        this.c = null;
    }

    public final MutablePeriod a(String str) {
        mo7 mo7Var = this.b;
        if (mo7Var == null) {
            zg0.v("Parsing not supported");
            return null;
        }
        MutablePeriod mutablePeriod = new MutablePeriod(0L, this.c);
        int iA = mo7Var.a(mutablePeriod, str, 0);
        if (iA < 0) {
            iA = ~iA;
        } else if (iA >= str.length()) {
            return mutablePeriod;
        }
        zg0.p(px3.d(iA, str));
        return null;
    }

    public final Period b(String str) {
        if (this.b != null) {
            return a(str).toPeriod();
        }
        zg0.v("Parsing not supported");
        return null;
    }

    public final String c(j2 j2Var) {
        no7 no7Var = this.a;
        if (no7Var == null) {
            zg0.v("Printing not supported");
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(no7Var.b(j2Var));
        no7Var.d(stringBuffer, j2Var);
        return stringBuffer.toString();
    }

    public final do7 d(PeriodType periodType) {
        return periodType == this.c ? this : new do7(this.a, this.b, periodType);
    }

    public do7(no7 no7Var, mo7 mo7Var, PeriodType periodType) {
        this.a = no7Var;
        this.b = mo7Var;
        this.c = periodType;
    }
}
