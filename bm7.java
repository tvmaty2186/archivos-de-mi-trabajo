package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bm7 extends im5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f368i;
    public final float[] j;
    public final float[] k;
    public final PathMeasure l;
    public am7 m;

    public bm7(ArrayList arrayList) {
        super(arrayList);
        this.f368i = new PointF();
        this.j = new float[2];
        this.k = new float[2];
        this.l = new PathMeasure();
    }

    @Override // defpackage.re0
    public final Object g(hm5 hm5Var, float f) {
        float f2;
        am7 am7Var = (am7) hm5Var;
        Path path = am7Var.q;
        j72 j72Var = this.e;
        if (j72Var == null || hm5Var.f2942h == null) {
            f2 = f;
        } else {
            f2 = f;
            PointF pointF = (PointF) j72Var.t(am7Var.g, am7Var.f2942h.floatValue(), (PointF) am7Var.b, (PointF) am7Var.c, e(), f2, this.d);
            if (pointF != null) {
                return pointF;
            }
        }
        if (path == null) {
            return (PointF) hm5Var.b;
        }
        am7 am7Var2 = this.m;
        PathMeasure pathMeasure = this.l;
        if (am7Var2 != am7Var) {
            pathMeasure.setPath(path, false);
            this.m = am7Var;
        }
        float length = pathMeasure.getLength();
        float f3 = f2 * length;
        float[] fArr = this.j;
        float[] fArr2 = this.k;
        pathMeasure.getPosTan(f3, fArr, fArr2);
        float f4 = fArr[0];
        float f5 = fArr[1];
        PointF pointF2 = this.f368i;
        pointF2.set(f4, f5);
        if (f3 < 0.0f) {
            pointF2.offset(fArr2[0] * f3, fArr2[1] * f3);
            return pointF2;
        }
        if (f3 > length) {
            float f6 = f3 - length;
            pointF2.offset(fArr2[0] * f6, fArr2[1] * f6);
        }
        return pointF2;
    }
}
