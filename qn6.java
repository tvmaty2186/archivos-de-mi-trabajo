package defpackage;

import androidx.constraintlayout.widget.c;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.tapjoy.TJAdUnitConstants;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qn6 implements Comparable {
    public static final String[] r = {RequestParameters.POSITION, "x", "y", TJAdUnitConstants.String.WIDTH, TJAdUnitConstants.String.HEIGHT, "pathRotate"};
    public a53 a;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3979h;
    public int b = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3980i = Float.NaN;
    public int j = -1;
    public int k = -1;
    public float l = Float.NaN;
    public gn6 m = null;
    public LinkedHashMap n = new LinkedHashMap();
    public int o = 0;
    public double[] p = new double[18];
    public double[] q = new double[18];

    public static boolean b(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return Float.isNaN(f) != Float.isNaN(f2);
        }
        return Math.abs(f - f2) > 1.0E-6f;
    }

    public static void f(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f7 = (float) dArr[i2];
            double d = dArr2[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f3 = f7;
            } else if (i3 == 2) {
                f5 = f7;
            } else if (i3 == 3) {
                f4 = f7;
            } else if (i3 == 4) {
                f6 = f7;
            }
        }
        float f8 = f3 - ((0.0f * f4) / 2.0f);
        float f9 = f5 - ((0.0f * f6) / 2.0f);
        fArr[0] = (((f4 * 1.0f) + f8) * f) + ((1.0f - f) * f8) + 0.0f;
        fArr[1] = (((f6 * 1.0f) + f9) * f2) + ((1.0f - f2) * f9) + 0.0f;
    }

    public final void a(c cVar) {
        int i2;
        this.a = a53.f(cVar.d.d);
        eo1 eo1Var = cVar.d;
        this.j = eo1Var.e;
        this.k = eo1Var.b;
        this.f3980i = eo1Var.f2701h;
        this.b = eo1Var.f;
        this.l = cVar.e.C;
        for (String str : cVar.g.keySet()) {
            vn1 vn1Var = (vn1) cVar.g.get(str);
            if (vn1Var != null && (i2 = un1.a[vn1Var.c.ordinal()]) != 1 && i2 != 2 && i2 != 3) {
                this.n.put(str, vn1Var);
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.d, ((qn6) obj).d);
    }

    public final void d(double d, int[] iArr, double[] dArr, float[] fArr, int i2) {
        float f = this.e;
        float fCos = this.f;
        float f2 = this.g;
        float f3 = this.f3979h;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            float f4 = (float) dArr[i3];
            int i4 = iArr[i3];
            if (i4 == 1) {
                f = f4;
            } else if (i4 == 2) {
                fCos = f4;
            } else if (i4 == 3) {
                f2 = f4;
            } else if (i4 == 4) {
                f3 = f4;
            }
        }
        gn6 gn6Var = this.m;
        if (gn6Var != null) {
            float[] fArr2 = new float[2];
            gn6Var.c(d, fArr2, new float[2]);
            float f5 = fArr2[0];
            float f6 = fArr2[1];
            double d2 = f;
            double d3 = fCos;
            double dSin = Math.sin(d3) * d2;
            fCos = (float) ((((double) f6) - (Math.cos(d3) * d2)) - ((double) (f3 / 2.0f)));
            f = (float) ((dSin + ((double) f5)) - ((double) (f2 / 2.0f)));
        }
        fArr[i2] = (f2 / 2.0f) + f + 0.0f;
        fArr[i2 + 1] = (f3 / 2.0f) + fCos + 0.0f;
    }

    public final void e(float f, float f2, float f3, float f4) {
        this.e = f;
        this.f = f2;
        this.g = f3;
        this.f3979h = f4;
    }

    public final void g(gn6 gn6Var, qn6 qn6Var) {
        double d = (((this.g / 2.0f) + this.e) - qn6Var.e) - (qn6Var.g / 2.0f);
        double d2 = (((this.f3979h / 2.0f) + this.f) - qn6Var.f) - (qn6Var.f3979h / 2.0f);
        this.m = gn6Var;
        this.e = (float) Math.hypot(d2, d);
        if (Float.isNaN(this.l)) {
            this.f = (float) (Math.atan2(d2, d) + 1.5707963267948966d);
        } else {
            this.f = (float) Math.toRadians(this.l);
        }
    }
}
