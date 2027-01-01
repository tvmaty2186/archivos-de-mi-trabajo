package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bb4 extends im5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f328i;
    public final Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb4(List list, int i2) {
        super(list);
        this.f328i = i2;
        switch (i2) {
            case 1:
                super(list);
                this.j = new PointF();
                break;
            case 2:
                super(list);
                this.j = new c69();
                break;
            default:
                int iMax = 0;
                for (int i3 = 0; i3 < list.size(); i3++) {
                    ab4 ab4Var = (ab4) ((hm5) list.get(i3)).b;
                    if (ab4Var != null) {
                        iMax = Math.max(iMax, ab4Var.b.length);
                    }
                }
                this.j = new ab4(new float[iMax], new int[iMax]);
                break;
        }
    }

    @Override // defpackage.re0
    public final Object g(hm5 hm5Var, float f) {
        Object obj;
        float f2;
        int i2 = this.f328i;
        Object obj2 = this.j;
        switch (i2) {
            case 0:
                ab4 ab4Var = (ab4) obj2;
                ab4 ab4Var2 = (ab4) hm5Var.b;
                ab4 ab4Var3 = (ab4) hm5Var.c;
                int[] iArr = ab4Var.b;
                float[] fArr = ab4Var.a;
                boolean zEquals = ab4Var2.equals(ab4Var3);
                int[] iArr2 = ab4Var2.b;
                if (zEquals || f <= 0.0f) {
                    ab4Var.a(ab4Var2);
                } else if (f >= 1.0f) {
                    ab4Var.a(ab4Var3);
                } else {
                    int length = iArr2.length;
                    int[] iArr3 = ab4Var3.b;
                    if (length != iArr3.length) {
                        StringBuilder sb = new StringBuilder("Cannot interpolate between gradients. Lengths vary (");
                        sb.append(iArr2.length);
                        sb.append(" vs ");
                        zg0.p(js1.k(sb, ")", iArr3.length));
                        return null;
                    }
                    for (int i3 = 0; i3 < iArr2.length; i3++) {
                        fArr[i3] = fl6.f(ab4Var2.a[i3], ab4Var3.a[i3], f);
                        iArr[i3] = hw6.b0(f, iArr2[i3], iArr3[i3]);
                    }
                    for (int length2 = iArr2.length; length2 < fArr.length; length2++) {
                        fArr[length2] = fArr[iArr2.length - 1];
                        iArr[length2] = iArr[iArr2.length - 1];
                    }
                }
                return ab4Var;
            case 1:
                return m(hm5Var, f, f, f);
            default:
                c69 c69Var = (c69) obj2;
                Object obj3 = hm5Var.b;
                if (obj3 == null || (obj = hm5Var.c) == null) {
                    j2b.h("Missing values for keyframe.");
                    return null;
                }
                c69 c69Var2 = (c69) obj3;
                c69 c69Var3 = (c69) obj;
                j72 j72Var = this.e;
                if (j72Var != null) {
                    f2 = f;
                    c69 c69Var4 = (c69) j72Var.t(hm5Var.g, hm5Var.f2942h.floatValue(), c69Var2, c69Var3, f2, e(), this.d);
                    if (c69Var4 != null) {
                        return c69Var4;
                    }
                } else {
                    f2 = f;
                }
                float f3 = fl6.f(c69Var2.a, c69Var3.a, f2);
                float f4 = fl6.f(c69Var2.b, c69Var3.b, f2);
                c69Var.a = f3;
                c69Var.b = f4;
                return c69Var;
        }
    }

    @Override // defpackage.re0
    public /* bridge */ /* synthetic */ Object h(hm5 hm5Var, float f, float f2, float f3) {
        switch (this.f328i) {
            case 1:
                return m(hm5Var, f, f2, f3);
            default:
                return super.h(hm5Var, f, f2, f3);
        }
    }

    public PointF m(hm5 hm5Var, float f, float f2, float f3) {
        Object obj;
        PointF pointF;
        PointF pointF2 = (PointF) this.j;
        Object obj2 = hm5Var.b;
        if (obj2 == null || (obj = hm5Var.c) == null) {
            j2b.h("Missing values for keyframe.");
            return null;
        }
        PointF pointF3 = (PointF) obj2;
        PointF pointF4 = (PointF) obj;
        j72 j72Var = this.e;
        if (j72Var != null && (pointF = (PointF) j72Var.t(hm5Var.g, hm5Var.f2942h.floatValue(), pointF3, pointF4, f, e(), this.d)) != null) {
            return pointF;
        }
        float f4 = pointF3.x;
        float fA = y02.a(pointF4.x, f4, f2, f4);
        float f5 = pointF3.y;
        pointF2.set(fA, y02.a(pointF4.y, f5, f3, f5));
        return pointF2;
    }
}
