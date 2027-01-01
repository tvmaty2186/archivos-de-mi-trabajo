package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sw9 extends kn6 {
    public final tw9 a;
    public at9 b;
    public rw9 c;

    public sw9() {
        tw9 tw9Var = new tw9();
        tw9Var.k = false;
        this.a = tw9Var;
        this.c = tw9Var;
    }

    @Override // defpackage.kn6
    public final float a() {
        return this.c.a();
    }

    public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
        tw9 tw9Var = this.a;
        this.c = tw9Var;
        tw9Var.l = f;
        boolean z = f > f2;
        tw9Var.k = z;
        if (z) {
            tw9Var.d(-f3, f - f2, f5, f6, f4);
        } else {
            tw9Var.d(f3, f2 - f, f5, f6, f4);
        }
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return this.c.getInterpolation(f);
    }
}
