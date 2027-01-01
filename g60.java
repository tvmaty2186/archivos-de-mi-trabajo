package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class g60 {
    public int a;
    public int b;
    public float c;
    public float d;
    public long e;
    public long f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2829h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2830i;

    public final float a(long j) {
        long j2 = this.e;
        if (j < j2) {
            return 0.0f;
        }
        long j3 = this.g;
        if (j3 < 0 || j < j3) {
            return yu5.b((j - j2) / this.a, 0.0f, 1.0f) * 0.5f;
        }
        float f = this.f2829h;
        return (yu5.b((j - j3) / this.f2830i, 0.0f, 1.0f) * f) + (1.0f - f);
    }
}
