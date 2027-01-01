package org.joda.time.chrono;

import defpackage.q22;
import defpackage.r61;
import defpackage.wz;
import defpackage.zg0;
import org.joda.time.DateTimeZone;
import org.joda.time.field.StrictDateTimeField;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class StrictChronology extends AssembledChronology {
    private static final long serialVersionUID = 6633006628097111960L;
    private transient r61 iWithUTC;

    private StrictChronology(r61 r61Var) {
        super(r61Var, null);
    }

    private static final q22 convertField(q22 q22Var) {
        return StrictDateTimeField.getInstance(q22Var);
    }

    public static StrictChronology getInstance(r61 r61Var) {
        if (r61Var != null) {
            return new StrictChronology(r61Var);
        }
        zg0.p("Must supply a chronology");
        return null;
    }

    @Override // org.joda.time.chrono.AssembledChronology
    public void assemble(wz wzVar) {
        wzVar.E = convertField(wzVar.E);
        wzVar.F = convertField(wzVar.F);
        wzVar.G = convertField(wzVar.G);
        wzVar.H = convertField(wzVar.H);
        wzVar.I = convertField(wzVar.I);
        wzVar.x = convertField(wzVar.x);
        wzVar.y = convertField(wzVar.y);
        wzVar.z = convertField(wzVar.z);
        wzVar.D = convertField(wzVar.D);
        wzVar.A = convertField(wzVar.A);
        wzVar.B = convertField(wzVar.B);
        wzVar.C = convertField(wzVar.C);
        wzVar.m = convertField(wzVar.m);
        wzVar.n = convertField(wzVar.n);
        wzVar.o = convertField(wzVar.o);
        wzVar.p = convertField(wzVar.p);
        wzVar.q = convertField(wzVar.q);
        wzVar.r = convertField(wzVar.r);
        wzVar.s = convertField(wzVar.s);
        wzVar.u = convertField(wzVar.u);
        wzVar.t = convertField(wzVar.t);
        wzVar.v = convertField(wzVar.v);
        wzVar.w = convertField(wzVar.w);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StrictChronology) {
            return getBase().equals(((StrictChronology) obj).getBase());
        }
        return false;
    }

    public int hashCode() {
        return (getBase().hashCode() * 7) + 352831696;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public String toString() {
        return "StrictChronology[" + getBase().toString() + ']';
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public r61 withUTC() {
        if (this.iWithUTC == null) {
            if (getZone() == DateTimeZone.UTC) {
                this.iWithUTC = this;
            } else {
                this.iWithUTC = getInstance(getBase().withUTC());
            }
        }
        return this.iWithUTC;
    }

    @Override // org.joda.time.chrono.BaseChronology, defpackage.r61
    public r61 withZone(DateTimeZone dateTimeZone) {
        if (dateTimeZone == null) {
            dateTimeZone = DateTimeZone.getDefault();
        }
        if (dateTimeZone == DateTimeZone.UTC) {
            return withUTC();
        }
        return dateTimeZone == getZone() ? this : getInstance(getBase().withZone(dateTimeZone));
    }
}
