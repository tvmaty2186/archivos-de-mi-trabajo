package defpackage;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ss9 extends re0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f4145i;
    public final PointF j;
    public final pq3 k;
    public final pq3 l;
    public j72 m;
    public j72 n;

    public ss9(pq3 pq3Var, pq3 pq3Var2) {
        super(Collections.EMPTY_LIST);
        this.f4145i = new PointF();
        this.j = new PointF();
        this.k = pq3Var;
        this.l = pq3Var2;
        j(this.d);
    }

    @Override // defpackage.re0
    public final Object f() {
        return m();
    }

    @Override // defpackage.re0
    public final /* bridge */ /* synthetic */ Object g(hm5 hm5Var, float f) {
        return m();
    }

    @Override // defpackage.re0
    public final void j(float f) {
        pq3 pq3Var = this.k;
        pq3Var.j(f);
        pq3 pq3Var2 = this.l;
        pq3Var2.j(f);
        this.f4145i.set(((Float) pq3Var.f()).floatValue(), ((Float) pq3Var2.f()).floatValue());
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.a;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((ne0) arrayList.get(i2)).f();
            i2++;
        }
    }

    public final PointF m() {
        Float f;
        pq3 pq3Var;
        hm5 hm5VarB;
        pq3 pq3Var2;
        hm5 hm5VarB2;
        Float f2 = null;
        if (this.m == null || (hm5VarB2 = (pq3Var2 = this.k).b()) == null) {
            f = null;
        } else {
            Float f3 = hm5VarB2.f2942h;
            j72 j72Var = this.m;
            float f4 = hm5VarB2.g;
            f = (Float) j72Var.t(f4, f3 == null ? f4 : f3.floatValue(), (Float) hm5VarB2.b, (Float) hm5VarB2.c, pq3Var2.d(), pq3Var2.e(), pq3Var2.d);
        }
        if (this.n != null && (hm5VarB = (pq3Var = this.l).b()) != null) {
            Float f5 = hm5VarB.f2942h;
            j72 j72Var2 = this.n;
            float f6 = hm5VarB.g;
            f2 = (Float) j72Var2.t(f6, f5 == null ? f6 : f5.floatValue(), (Float) hm5VarB.b, (Float) hm5VarB.c, pq3Var.d(), pq3Var.e(), pq3Var.d);
        }
        PointF pointF = this.f4145i;
        PointF pointF2 = this.j;
        if (f == null) {
            pointF2.set(pointF.x, 0.0f);
        } else {
            pointF2.set(f.floatValue(), 0.0f);
        }
        if (f2 == null) {
            pointF2.set(pointF2.x, pointF.y);
            return pointF2;
        }
        pointF2.set(pointF2.x, f2.floatValue());
        return pointF2;
    }
}
