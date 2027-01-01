package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ko extends lo {
    public float a;
    public float b;
    public float c;
    public float d;

    public ko(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // defpackage.lo
    public final float a(int i2) {
        if (i2 == 0) {
            return this.a;
        }
        if (i2 == 1) {
            return this.b;
        }
        if (i2 == 2) {
            return this.c;
        }
        if (i2 != 3) {
            return 0.0f;
        }
        return this.d;
    }

    @Override // defpackage.lo
    public final int b() {
        return 4;
    }

    @Override // defpackage.lo
    public final lo c() {
        return new ko(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.lo
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
    }

    @Override // defpackage.lo
    public final void e(float f, int i2) {
        if (i2 == 0) {
            this.a = f;
            return;
        }
        if (i2 == 1) {
            this.b = f;
        } else if (i2 == 2) {
            this.c = f;
        } else {
            if (i2 != 3) {
                return;
            }
            this.d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ko)) {
            return false;
        }
        ko koVar = (ko) obj;
        return koVar.a == this.a && koVar.b == this.b && koVar.c == this.c && koVar.d == this.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + js1.a(this.c, js1.a(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.a + ", v2 = " + this.b + ", v3 = " + this.c + ", v4 = " + this.d;
    }
}
