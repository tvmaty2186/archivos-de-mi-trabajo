package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class z43 extends a53 {
    public final double e;
    public final double f;
    public final double g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final double f4691h;

    public z43(String str) {
        super(0);
        this.b = str;
        int iIndexOf = str.indexOf(40);
        int iIndexOf2 = str.indexOf(44, iIndexOf);
        this.e = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
        int i2 = iIndexOf2 + 1;
        int iIndexOf3 = str.indexOf(44, i2);
        this.f = Double.parseDouble(str.substring(i2, iIndexOf3).trim());
        int i3 = iIndexOf3 + 1;
        int iIndexOf4 = str.indexOf(44, i3);
        this.g = Double.parseDouble(str.substring(i3, iIndexOf4).trim());
        int i4 = iIndexOf4 + 1;
        this.f4691h = Double.parseDouble(str.substring(i4, str.indexOf(41, i4)).trim());
    }

    @Override // defpackage.a53
    public final double d(double d) {
        if (d <= 0.0d) {
            return 0.0d;
        }
        if (d >= 1.0d) {
            return 1.0d;
        }
        double d2 = 0.5d;
        double d3 = 0.5d;
        while (d2 > 0.01d) {
            d2 *= 0.5d;
            d3 = i(d3) < d ? d3 + d2 : d3 - d2;
        }
        double d4 = d3 - d2;
        double dI = i(d4);
        double d5 = d3 + d2;
        double dI2 = i(d5);
        double dJ = j(d4);
        return (((d - dI) * (j(d5) - dJ)) / (dI2 - dI)) + dJ;
    }

    @Override // defpackage.a53
    public final double e(double d) {
        double d2 = 0.5d;
        double d3 = 0.5d;
        while (d2 > 1.0E-4d) {
            d2 *= 0.5d;
            d3 = i(d3) < d ? d3 + d2 : d3 - d2;
        }
        double d4 = d3 - d2;
        double d5 = d3 + d2;
        return (j(d5) - j(d4)) / (i(d5) - i(d4));
    }

    public final double i(double d) {
        double d2 = 1.0d - d;
        double d3 = 3.0d * d2;
        double d4 = d2 * d3 * d;
        double d5 = d3 * d * d;
        return (this.g * d5) + (this.e * d4) + (d * d * d);
    }

    public final double j(double d) {
        double d2 = 1.0d - d;
        double d3 = 3.0d * d2;
        double d4 = d2 * d3 * d;
        double d5 = d3 * d * d;
        return (this.f4691h * d5) + (this.f * d4) + (d * d * d);
    }
}
