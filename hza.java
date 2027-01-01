package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hza extends re0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f2977i;

    public hza(j72 j72Var, Object obj) {
        super(Collections.EMPTY_LIST);
        k(j72Var);
        this.f2977i = obj;
    }

    @Override // defpackage.re0
    public final float c() {
        return 1.0f;
    }

    @Override // defpackage.re0
    public final Object f() {
        j72 j72Var = this.e;
        Object obj = this.f2977i;
        float f = this.d;
        return j72Var.t(0.0f, 0.0f, obj, obj, f, f, f);
    }

    @Override // defpackage.re0
    public final Object g(hm5 hm5Var, float f) {
        return f();
    }

    @Override // defpackage.re0
    public final void i() {
        if (this.e != null) {
            super.i();
        }
    }

    @Override // defpackage.re0
    public final void j(float f) {
        this.d = f;
    }
}
