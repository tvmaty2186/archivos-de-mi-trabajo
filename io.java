package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class io extends lo {
    public float a;

    public io(float f) {
        this.a = f;
    }

    @Override // defpackage.lo
    public final float a(int i2) {
        if (i2 == 0) {
            return this.a;
        }
        return 0.0f;
    }

    @Override // defpackage.lo
    public final int b() {
        return 1;
    }

    @Override // defpackage.lo
    public final lo c() {
        return new io(0.0f);
    }

    @Override // defpackage.lo
    public final void d() {
        this.a = 0.0f;
    }

    @Override // defpackage.lo
    public final void e(float f, int i2) {
        if (i2 == 0) {
            this.a = f;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof io) && ((io) obj).a == this.a;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.a;
    }
}
