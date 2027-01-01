package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.GradientType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lb4 extends bh0 {
    public hza A;
    public final String q;
    public final boolean r;
    public final w06 s;
    public final w06 t;
    public final RectF u;
    public final GradientType v;
    public final int w;
    public final bb4 x;
    public final bb4 y;
    public final bb4 z;

    public lb4(b bVar, ue0 ue0Var, kb4 kb4Var) {
        super(bVar, ue0Var, kb4Var.f3472h.toPaintCap(), kb4Var.f3473i.toPaintJoin(), kb4Var.j, kb4Var.d, kb4Var.g, kb4Var.k, kb4Var.l);
        this.s = new w06();
        this.t = new w06();
        this.u = new RectF();
        this.q = kb4Var.a;
        this.v = kb4Var.b;
        this.r = kb4Var.m;
        this.w = (int) (bVar.a.b() / 32.0f);
        re0 re0VarC = kb4Var.c.c();
        this.x = (bb4) re0VarC;
        re0VarC.a(this);
        ue0Var.d(re0VarC);
        re0 re0VarC2 = kb4Var.e.c();
        this.y = (bb4) re0VarC2;
        re0VarC2.a(this);
        ue0Var.d(re0VarC2);
        re0 re0VarC3 = kb4Var.f.c();
        this.z = (bb4) re0VarC3;
        re0VarC3.a(this);
        ue0Var.d(re0VarC3);
    }

    @Override // defpackage.bh0, defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        super.c(j72Var, obj);
        if (obj == q26.G) {
            hza hzaVar = this.A;
            ue0 ue0Var = this.f;
            if (hzaVar != null) {
                ue0Var.n(hzaVar);
            }
            hza hzaVar2 = new hza(j72Var, null);
            this.A = hzaVar2;
            hzaVar2.a(this);
            ue0Var.d(this.A);
        }
    }

    public final int[] d(int[] iArr) {
        hza hzaVar = this.A;
        if (hzaVar != null) {
            Integer[] numArr = (Integer[]) hzaVar.f();
            int i2 = 0;
            if (iArr.length == numArr.length) {
                while (i2 < iArr.length) {
                    iArr[i2] = numArr[i2].intValue();
                    i2++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i2 < numArr.length) {
                    iArr[i2] = numArr[i2].intValue();
                    i2++;
                }
            }
        }
        return iArr;
    }

    @Override // defpackage.bh0, defpackage.p13
    public final void e(Canvas canvas, Matrix matrix, int i2, m23 m23Var) {
        Shader shader;
        Shader radialGradient;
        if (this.r) {
            return;
        }
        b(this.u, matrix, false);
        GradientType gradientType = this.v;
        GradientType gradientType2 = GradientType.LINEAR;
        bb4 bb4Var = this.x;
        bb4 bb4Var2 = this.z;
        bb4 bb4Var3 = this.y;
        if (gradientType == gradientType2) {
            long jH = h();
            w06 w06Var = this.s;
            shader = (LinearGradient) w06Var.b(jH);
            if (shader == null) {
                PointF pointF = (PointF) bb4Var3.f();
                PointF pointF2 = (PointF) bb4Var2.f();
                ab4 ab4Var = (ab4) bb4Var.f();
                radialGradient = new LinearGradient(pointF.x, pointF.y, pointF2.x, pointF2.y, d(ab4Var.b), ab4Var.a, Shader.TileMode.CLAMP);
                w06Var.e(jH, radialGradient);
                shader = radialGradient;
            }
        } else {
            long jH2 = h();
            w06 w06Var2 = this.t;
            shader = (RadialGradient) w06Var2.b(jH2);
            if (shader == null) {
                PointF pointF3 = (PointF) bb4Var3.f();
                PointF pointF4 = (PointF) bb4Var2.f();
                ab4 ab4Var2 = (ab4) bb4Var.f();
                int[] iArrD = d(ab4Var2.b);
                float[] fArr = ab4Var2.a;
                float f = pointF3.x;
                float f2 = pointF3.y;
                radialGradient = new RadialGradient(f, f2, (float) Math.hypot(pointF4.x - f, pointF4.y - f2), iArrD, fArr, Shader.TileMode.CLAMP);
                w06Var2.e(jH2, radialGradient);
                shader = radialGradient;
            }
        }
        this.f348i.setShader(shader);
        super.e(canvas, matrix, i2, m23Var);
    }

    @Override // defpackage.fp1
    public final String getName() {
        return this.q;
    }

    public final int h() {
        float f = this.y.d;
        float f2 = this.w;
        int iRound = Math.round(f * f2);
        int iRound2 = Math.round(this.z.d * f2);
        int iRound3 = Math.round(this.x.d * f2);
        int i2 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i2 = i2 * 31 * iRound2;
        }
        return iRound3 != 0 ? i2 * 31 * iRound3 : i2;
    }
}
