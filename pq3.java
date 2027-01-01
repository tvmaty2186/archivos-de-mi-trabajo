package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pq3 extends im5 {
    @Override // defpackage.re0
    public final Object g(hm5 hm5Var, float f) {
        return Float.valueOf(n(hm5Var, f));
    }

    public final float m() {
        return n(b(), d());
    }

    public final float n(hm5 hm5Var, float f) {
        float f2;
        Object obj = hm5Var.b;
        Object obj2 = hm5Var.b;
        if (obj == null || hm5Var.c == null) {
            j2b.h("Missing values for keyframe.");
            return 0.0f;
        }
        j72 j72Var = this.e;
        if (j72Var != null) {
            f2 = f;
            Float f3 = (Float) j72Var.t(hm5Var.g, hm5Var.f2942h.floatValue(), (Float) obj2, (Float) hm5Var.c, f2, e(), this.d);
            if (f3 != null) {
                return f3.floatValue();
            }
        } else {
            f2 = f;
        }
        if (hm5Var.f2943i == -3987645.8f) {
            hm5Var.f2943i = ((Float) obj2).floatValue();
        }
        float f4 = hm5Var.f2943i;
        if (hm5Var.j == -3987645.8f) {
            hm5Var.j = ((Float) hm5Var.c).floatValue();
        }
        return fl6.f(f4, hm5Var.j, f2);
    }
}
