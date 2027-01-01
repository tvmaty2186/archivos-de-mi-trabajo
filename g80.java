package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class g80 {
    public Double a;
    public int b;
    public boolean c;
    public int d;
    public long e;
    public long f;
    public byte g;

    public final h80 a() {
        if (this.g == 31) {
            return new h80(this.a, this.b, this.c, this.d, this.e, this.f);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.g & 1) == 0) {
            sb.append(" batteryVelocity");
        }
        if ((this.g & 2) == 0) {
            sb.append(" proximityOn");
        }
        if ((this.g & 4) == 0) {
            sb.append(" orientation");
        }
        if ((this.g & 8) == 0) {
            sb.append(" ramUsed");
        }
        if ((this.g & 16) == 0) {
            sb.append(" diskUsed");
        }
        j2b.h(v10.h(sb, "Missing required properties:"));
        return null;
    }

    public final void b(Double d) {
        this.a = d;
    }

    public final void c(int i2) {
        this.b = i2;
        this.g = (byte) (this.g | 1);
    }

    public final void d(long j) {
        this.f = j;
        this.g = (byte) (this.g | 16);
    }

    public final void e(int i2) {
        this.d = i2;
        this.g = (byte) (this.g | 4);
    }

    public final void f(boolean z) {
        this.c = z;
        this.g = (byte) (this.g | 2);
    }

    public final void g(long j) {
        this.e = j;
        this.g = (byte) (this.g | 8);
    }
}
