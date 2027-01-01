package defpackage;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vs9 extends un {
    public long e;
    public boolean f;
    public double g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f4414h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f4415i;
    public double j;
    public boolean k;
    public final us9 l;
    public double m;
    public double n;
    public double o;
    public double p;
    public double q;
    public int r;
    public int s;
    public double t;

    public vs9(ReadableMap readableMap) {
        readableMap.getClass();
        us9 us9Var = new us9();
        us9Var.a = 0.0d;
        us9Var.b = 0.0d;
        this.l = us9Var;
        us9Var.b = readableMap.getDouble("initialVelocity");
        a(readableMap);
    }

    @Override // defpackage.un
    public final void a(ReadableMap readableMap) {
        readableMap.getClass();
        this.g = readableMap.getDouble("stiffness");
        this.f4414h = readableMap.getDouble("damping");
        this.f4415i = readableMap.getDouble("mass");
        this.j = this.l.b;
        this.n = readableMap.getDouble("toValue");
        this.o = readableMap.getDouble("restSpeedThreshold");
        this.p = readableMap.getDouble("restDisplacementThreshold");
        this.k = readableMap.getBoolean("overshootClamping");
        int i2 = readableMap.hasKey("iterations") ? readableMap.getInt("iterations") : 1;
        this.r = i2;
        this.a = i2 == 0;
        this.s = 0;
        this.q = 0.0d;
        this.f = false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0122  */
    /* JADX WARN: Code duplicated, block: B:37:0x0128  */
    /* JADX WARN: Code duplicated, block: B:39:0x0131  */
    @Override // defpackage.un
    public final void b(long j) {
        double dCos;
        double dCos2;
        eza ezaVar = this.b;
        if (ezaVar == null) {
            zg0.p("Animated value should not be null");
            return;
        }
        long j2 = j / 1000000;
        boolean z = this.f;
        us9 us9Var = this.l;
        if (!z) {
            if (this.s == 0) {
                this.t = ezaVar.e;
                this.s = 1;
            }
            double d = ezaVar.e;
            us9Var.a = d;
            this.m = d;
            this.e = j2;
            this.q = 0.0d;
            this.f = true;
        }
        double d2 = (j2 - this.e) / 1000.0d;
        if (!c()) {
            if (d2 > 0.064d) {
                d2 = 0.064d;
            }
            this.q += d2;
            double d3 = this.f4414h;
            double d4 = this.f4415i;
            double d5 = this.g;
            double d6 = -this.j;
            double dSqrt = d3 / (Math.sqrt(d5 * d4) * 2.0d);
            double dSqrt2 = Math.sqrt(d5 / d4);
            double dSqrt3 = Math.sqrt(1.0d - (dSqrt * dSqrt)) * dSqrt2;
            double d7 = this.n - this.m;
            double d8 = this.q;
            if (dSqrt < 1.0d) {
                double dExp = Math.exp((-dSqrt) * dSqrt2 * d8);
                double d9 = dSqrt2 * dSqrt;
                double d10 = (d9 * d7) + d6;
                double d11 = d8 * dSqrt3;
                dCos2 = this.n - (((Math.cos(d11) * d7) + (Math.sin(d11) * (d10 / dSqrt3))) * dExp);
                dCos = (((Math.cos(d11) * d7) + ((Math.sin(d11) * d10) / dSqrt3)) * (d9 * dExp)) - (((Math.cos(d11) * d10) - (Math.sin(d11) * (dSqrt3 * d7))) * dExp);
            } else {
                double dExp2 = Math.exp((-dSqrt2) * d8);
                dCos = ((dSqrt2 * dSqrt2 * d7 * d8) + (((d8 * dSqrt2) - 1.0d) * d6)) * dExp2;
                dCos2 = this.n - (((((dSqrt2 * d7) + d6) * d8) + d7) * dExp2);
            }
            double d12 = dCos;
            us9Var.a = dCos2;
            us9Var.b = d12;
            if (c()) {
                if (this.g > 0.0d) {
                    double d13 = this.n;
                    this.m = d13;
                    us9Var.a = d13;
                } else {
                    double d14 = us9Var.a;
                    this.n = d14;
                    this.m = d14;
                }
                us9Var.b = 0.0d;
            } else if (this.k && this.g > 0.0d) {
                double d15 = this.m;
                double d16 = this.n;
                if ((d15 < d16 && us9Var.a > d16) || (d15 > d16 && us9Var.a < d16)) {
                    if (this.g > 0.0d) {
                        double d17 = this.n;
                        this.m = d17;
                        us9Var.a = d17;
                    } else {
                        double d18 = us9Var.a;
                        this.n = d18;
                        this.m = d18;
                    }
                    us9Var.b = 0.0d;
                }
            }
        }
        this.e = j2;
        ezaVar.e = us9Var.a;
        if (c()) {
            int i2 = this.r;
            if (i2 != -1 && this.s >= i2) {
                this.a = true;
                return;
            }
            this.f = false;
            ezaVar.e = this.t;
            this.s++;
        }
    }

    public final boolean c() {
        us9 us9Var = this.l;
        if (Math.abs(us9Var.b) <= this.o) {
            return Math.abs(this.n - us9Var.a) <= this.p || this.g == 0.0d;
        }
        return false;
    }
}
