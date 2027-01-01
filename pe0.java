package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pe0 implements oe0 {
    public final List a;
    public hm5 c = null;
    public float d = -1.0f;
    public hm5 b = c(0.0f);

    public pe0(List list) {
        this.a = list;
    }

    @Override // defpackage.oe0
    public final hm5 a() {
        return this.b;
    }

    @Override // defpackage.oe0
    public final float b() {
        return ((hm5) this.a.get(0)).b();
    }

    public final hm5 c(float f) {
        List list = this.a;
        hm5 hm5Var = (hm5) v10.c(1, list);
        if (f >= hm5Var.b()) {
            return hm5Var;
        }
        for (int size = list.size() - 2; size >= 1; size--) {
            hm5 hm5Var2 = (hm5) list.get(size);
            if (this.b != hm5Var2 && f >= hm5Var2.b() && f < hm5Var2.a()) {
                return hm5Var2;
            }
        }
        return (hm5) list.get(0);
    }

    @Override // defpackage.oe0
    public final boolean e(float f) {
        hm5 hm5Var = this.c;
        hm5 hm5Var2 = this.b;
        if (hm5Var == hm5Var2 && this.d == f) {
            return true;
        }
        this.c = hm5Var2;
        this.d = f;
        return false;
    }

    @Override // defpackage.oe0
    public final boolean f(float f) {
        hm5 hm5Var = this.b;
        if (f >= hm5Var.b() && f < hm5Var.a()) {
            return !this.b.c();
        }
        this.b = c(f);
        return true;
    }

    @Override // defpackage.oe0
    public final float g() {
        return ((hm5) v10.c(1, this.a)).a();
    }

    @Override // defpackage.oe0
    public final boolean isEmpty() {
        return false;
    }
}
