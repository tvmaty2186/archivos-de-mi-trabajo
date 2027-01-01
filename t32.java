package defpackage;

import com.facebook.react.bridge.ReadableMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class t32 extends un {
    public double e;
    public double f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f4170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f4171i;
    public int j;
    public int k;

    @Override // defpackage.un
    public final void a(ReadableMap readableMap) {
        readableMap.getClass();
        this.e = readableMap.getDouble("velocity");
        this.f = readableMap.getDouble("deceleration");
        this.g = -1L;
        this.f4170h = 0.0d;
        this.f4171i = 0.0d;
        int i2 = readableMap.hasKey("iterations") ? readableMap.getInt("iterations") : 1;
        this.j = i2;
        this.k = 1;
        this.a = i2 == 0;
    }

    @Override // defpackage.un
    public final void b(long j) {
        eza ezaVar = this.b;
        if (ezaVar == null) {
            zg0.p("Animated value should not be null");
            return;
        }
        long j2 = j / 1000000;
        if (this.g == -1) {
            this.g = j2 - 16;
            double d = this.f4170h;
            if (d == this.f4171i) {
                this.f4170h = ezaVar.e;
            } else {
                ezaVar.e = d;
            }
            this.f4171i = ezaVar.e;
        }
        double d2 = this.f4170h;
        double d3 = this.e;
        double d4 = this.f;
        double dExp = ((1.0d - Math.exp((-(1.0d - d4)) * (j2 - this.g))) * (d3 / (1.0d - d4))) + d2;
        if (Math.abs(this.f4171i - dExp) < 0.1d) {
            int i2 = this.j;
            if (i2 != -1 && this.k >= i2) {
                this.a = true;
                return;
            } else {
                this.g = -1L;
                this.k++;
            }
        }
        this.f4171i = dExp;
        ezaVar.e = dExp;
    }
}
