package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jo extends lo {
    public float a;
    public float b;

    public jo(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // defpackage.lo
    public final float a(int i2) {
        if (i2 == 0) {
            return this.a;
        }
        if (i2 != 1) {
            return 0.0f;
        }
        return this.b;
    }

    @Override // defpackage.lo
    public final int b() {
        return 2;
    }

    @Override // defpackage.lo
    public final lo c() {
        return new jo(0.0f, 0.0f);
    }

    @Override // defpackage.lo
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
    }

    @Override // defpackage.lo
    public final void e(float f, int i2) {
        if (i2 == 0) {
            this.a = f;
        } else {
            if (i2 != 1) {
                return;
            }
            this.b = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jo)) {
            return false;
        }
        jo joVar = (jo) obj;
        return joVar.a == this.a && joVar.b == this.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.a + ", v2 = " + this.b;
    }
}
