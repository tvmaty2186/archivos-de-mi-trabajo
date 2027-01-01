package defpackage;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rd1 extends im5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4035i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rd1(List list, int i2) {
        super(list);
        this.f4035i = i2;
    }

    @Override // defpackage.re0
    public final Object g(hm5 hm5Var, float f) {
        int i2;
        int iIntValue;
        Integer num;
        Object obj;
        switch (this.f4035i) {
            case 0:
                return Integer.valueOf(m(hm5Var, f));
            case 1:
                Object obj2 = hm5Var.b;
                if (obj2 == null) {
                    j2b.h("Missing values for keyframe.");
                    return null;
                }
                Object obj3 = hm5Var.c;
                if (obj3 == null) {
                    if (hm5Var.k == 784923401) {
                        hm5Var.k = ((Integer) obj2).intValue();
                    }
                    i2 = hm5Var.k;
                } else {
                    if (hm5Var.l == 784923401) {
                        hm5Var.l = ((Integer) obj3).intValue();
                    }
                    i2 = hm5Var.l;
                }
                int i3 = i2;
                j72 j72Var = this.e;
                if (j72Var == null || (num = (Integer) j72Var.t(hm5Var.g, hm5Var.f2942h.floatValue(), (Integer) obj2, Integer.valueOf(i3), f, e(), this.d)) == null) {
                    if (hm5Var.k == 784923401) {
                        hm5Var.k = ((Integer) obj2).intValue();
                    }
                    int i4 = hm5Var.k;
                    PointF pointF = fl6.a;
                    iIntValue = (int) ((f * (i3 - i4)) + i4);
                } else {
                    iIntValue = num.intValue();
                }
                return Integer.valueOf(iIntValue);
            default:
                Object obj4 = hm5Var.b;
                j72 j72Var2 = this.e;
                if (j72Var2 == null) {
                    return (f != 1.0f || (obj = hm5Var.c) == null) ? (rx2) obj4 : (rx2) obj;
                }
                float f2 = hm5Var.g;
                Float f3 = hm5Var.f2942h;
                float fFloatValue = f3 == null ? Float.MAX_VALUE : f3.floatValue();
                rx2 rx2Var = (rx2) obj4;
                Object obj5 = hm5Var.c;
                return (rx2) j72Var2.t(f2, fFloatValue, rx2Var, obj5 == null ? rx2Var : (rx2) obj5, f, d(), this.d);
        }
    }

    public int m(hm5 hm5Var, float f) {
        float f2;
        Float f3;
        Object obj = hm5Var.b;
        Object obj2 = hm5Var.b;
        if (obj == null || hm5Var.c == null) {
            j2b.h("Missing values for keyframe.");
            return 0;
        }
        j72 j72Var = this.e;
        if (j72Var == null || (f3 = hm5Var.f2942h) == null) {
            f2 = f;
        } else {
            f2 = f;
            Integer num = (Integer) j72Var.t(hm5Var.g, f3.floatValue(), (Integer) obj2, (Integer) hm5Var.c, f2, e(), this.d);
            if (num != null) {
                return num.intValue();
            }
        }
        return hw6.b0(fl6.b(f2, 0.0f, 1.0f), ((Integer) obj2).intValue(), ((Integer) hm5Var.c).intValue());
    }
}
