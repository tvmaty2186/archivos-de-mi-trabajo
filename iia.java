package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class iia {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;

    public iia(double d, double d2, double d3, double d4, double d5) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        if (Double.isNaN(d2) || Double.isNaN(d3) || Double.isNaN(d4) || Double.isNaN(d5) || Double.isNaN(0.0d) || Double.isNaN(0.0d) || Double.isNaN(d)) {
            zg0.p("Parameters cannot be NaN");
            throw null;
        }
        if (d5 < 0.0d || d5 > 1.0d) {
            x7c.l("Parameter d must be in the range [0..1], was ", d5);
            throw null;
        }
        if (d5 == 0.0d && (d2 == 0.0d || d == 0.0d)) {
            zg0.p("Parameter a or g is zero, the transfer function is constant");
            throw null;
        }
        if (d5 >= 1.0d && d4 == 0.0d) {
            zg0.p("Parameter c is zero, the transfer function is constant");
            throw null;
        }
        if ((d2 == 0.0d || d == 0.0d) && d4 == 0.0d) {
            zg0.p("Parameter a or g is zero, and c is zero, the transfer function is constant");
            throw null;
        }
        if (d4 < 0.0d) {
            zg0.p("The transfer function must be increasing");
            throw null;
        }
        if (d2 < 0.0d || d < 0.0d) {
            zg0.p("The transfer function must be positive or increasing");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        Object objValueOf = Double.valueOf(0.0d);
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iia)) {
            return false;
        }
        iia iiaVar = (iia) obj;
        return Double.valueOf(this.a).equals(Double.valueOf(iiaVar.a)) && Double.valueOf(this.b).equals(Double.valueOf(iiaVar.b)) && Double.valueOf(this.c).equals(Double.valueOf(iiaVar.c)) && Double.valueOf(this.d).equals(Double.valueOf(iiaVar.d)) && Double.valueOf(this.e).equals(Double.valueOf(iiaVar.e)) && objValueOf.equals(objValueOf) && objValueOf.equals(objValueOf);
    }

    public final int hashCode() {
        return Double.hashCode(0.0d) + ((Double.hashCode(0.0d) + ((Double.hashCode(this.e) + ((Double.hashCode(this.d) + ((Double.hashCode(this.c) + ((Double.hashCode(this.b) + (Double.hashCode(this.a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.a + ", a=" + this.b + ", b=" + this.c + ", c=" + this.d + ", d=" + this.e + ", e=0.0, f=0.0)";
    }
}
