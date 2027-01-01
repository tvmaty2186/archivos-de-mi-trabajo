package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.GradientType;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ib4 implements p13, ne0, zl5 {
    public final String a;
    public final boolean b;
    public final ue0 c;
    public final w06 d = new w06();
    public final w06 e = new w06();
    public final Path f;
    public final vm5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f3004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f3005i;
    public final GradientType j;
    public final bb4 k;
    public final rd1 l;
    public final bb4 m;
    public final bb4 n;
    public hza o;
    public hza p;
    public final b q;
    public final int r;
    public re0 s;
    public float t;

    public ib4(b bVar, v16 v16Var, ue0 ue0Var, hb4 hb4Var) {
        Path path = new Path();
        this.f = path;
        this.g = new vm5(1, 0);
        this.f3004h = new RectF();
        this.f3005i = new ArrayList();
        this.t = 0.0f;
        this.c = ue0Var;
        this.a = hb4Var.g;
        this.b = hb4Var.f2928h;
        this.q = bVar;
        this.j = hb4Var.a;
        path.setFillType(hb4Var.b);
        this.r = (int) (v16Var.b() / 32.0f);
        re0 re0VarC = hb4Var.c.c();
        this.k = (bb4) re0VarC;
        re0VarC.a(this);
        ue0Var.d(re0VarC);
        re0 re0VarC2 = hb4Var.d.c();
        this.l = (rd1) re0VarC2;
        re0VarC2.a(this);
        ue0Var.d(re0VarC2);
        re0 re0VarC3 = hb4Var.e.c();
        this.m = (bb4) re0VarC3;
        re0VarC3.a(this);
        ue0Var.d(re0VarC3);
        re0 re0VarC4 = hb4Var.f.c();
        this.n = (bb4) re0VarC4;
        re0VarC4.a(this);
        ue0Var.d(re0VarC4);
        if (ue0Var.k() != null) {
            pq3 pq3VarC = ((xm) ue0Var.k().b).c();
            this.s = pq3VarC;
            pq3VarC.a(this);
            ue0Var.d(this.s);
        }
    }

    @Override // defpackage.yl5
    public final void a(xl5 xl5Var, int i2, ArrayList arrayList, xl5 xl5Var2) {
        fl6.g(xl5Var, i2, arrayList, xl5Var2, this);
    }

    @Override // defpackage.p13
    public final void b(RectF rectF, Matrix matrix, boolean z) {
        Path path = this.f;
        path.reset();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f3005i;
            if (i2 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((xl7) arrayList.get(i2)).getPath(), matrix);
                i2++;
            }
        }
    }

    @Override // defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        PointF pointF = q26.a;
        if (obj == 4) {
            this.l.k(j72Var);
            return;
        }
        ColorFilter colorFilter = q26.F;
        ue0 ue0Var = this.c;
        if (obj == colorFilter) {
            hza hzaVar = this.o;
            if (hzaVar != null) {
                ue0Var.n(hzaVar);
            }
            hza hzaVar2 = new hza(j72Var, null);
            this.o = hzaVar2;
            hzaVar2.a(this);
            ue0Var.d(this.o);
            return;
        }
        if (obj == q26.G) {
            hza hzaVar3 = this.p;
            if (hzaVar3 != null) {
                ue0Var.n(hzaVar3);
            }
            this.d.a();
            this.e.a();
            hza hzaVar4 = new hza(j72Var, null);
            this.p = hzaVar4;
            hzaVar4.a(this);
            ue0Var.d(this.p);
            return;
        }
        if (obj == q26.e) {
            re0 re0Var = this.s;
            if (re0Var != null) {
                re0Var.k(j72Var);
                return;
            }
            hza hzaVar5 = new hza(j72Var, null);
            this.s = hzaVar5;
            hzaVar5.a(this);
            ue0Var.d(this.s);
        }
    }

    public final int[] d(int[] iArr) {
        hza hzaVar = this.p;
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

    @Override // defpackage.p13
    public final void e(Canvas canvas, Matrix matrix, int i2, m23 m23Var) {
        Shader shader;
        Shader radialGradient;
        if (this.b) {
            return;
        }
        AsyncUpdates asyncUpdates = um5.a;
        Path path = this.f;
        path.reset();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f3005i;
            if (i3 >= arrayList.size()) {
                break;
            }
            path.addPath(((xl7) arrayList.get(i3)).getPath(), matrix);
            i3++;
        }
        path.computeBounds(this.f3004h, false);
        GradientType gradientType = this.j;
        GradientType gradientType2 = GradientType.LINEAR;
        bb4 bb4Var = this.k;
        bb4 bb4Var2 = this.n;
        bb4 bb4Var3 = this.m;
        if (gradientType == gradientType2) {
            long jH = h();
            w06 w06Var = this.d;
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
            w06 w06Var2 = this.e;
            shader = (RadialGradient) w06Var2.b(jH2);
            if (shader == null) {
                PointF pointF3 = (PointF) bb4Var3.f();
                PointF pointF4 = (PointF) bb4Var2.f();
                ab4 ab4Var2 = (ab4) bb4Var.f();
                int[] iArrD = d(ab4Var2.b);
                float[] fArr = ab4Var2.a;
                float f = pointF3.x;
                float f2 = pointF3.y;
                float fHypot = (float) Math.hypot(pointF4.x - f, pointF4.y - f2);
                if (fHypot <= 0.0f) {
                    fHypot = 0.001f;
                }
                radialGradient = new RadialGradient(f, f2, fHypot, iArrD, fArr, Shader.TileMode.CLAMP);
                w06Var2.e(jH2, radialGradient);
                shader = radialGradient;
            }
        }
        shader.setLocalMatrix(matrix);
        vm5 vm5Var = this.g;
        vm5Var.setShader(shader);
        hza hzaVar = this.o;
        if (hzaVar != null) {
            vm5Var.setColorFilter((ColorFilter) hzaVar.f());
        }
        re0 re0Var = this.s;
        if (re0Var != null) {
            float fFloatValue = ((Float) re0Var.f()).floatValue();
            if (fFloatValue == 0.0f) {
                vm5Var.setMaskFilter(null);
            } else if (fFloatValue != this.t) {
                vm5Var.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.t = fFloatValue;
        }
        float fIntValue = ((Integer) this.l.f()).intValue() / 100.0f;
        vm5Var.setAlpha(fl6.c((int) (i2 * fIntValue)));
        if (m23Var != null) {
            m23Var.a((int) (fIntValue * 255.0f), vm5Var);
        }
        canvas.drawPath(path, vm5Var);
        AsyncUpdates asyncUpdates2 = um5.a;
    }

    @Override // defpackage.ne0
    public final void f() {
        this.q.invalidateSelf();
    }

    @Override // defpackage.fp1
    public final void g(List list, List list2) {
        for (int i2 = 0; i2 < list2.size(); i2++) {
            fp1 fp1Var = (fp1) list2.get(i2);
            if (fp1Var instanceof xl7) {
                this.f3005i.add((xl7) fp1Var);
            }
        }
    }

    @Override // defpackage.fp1
    public final String getName() {
        return this.a;
    }

    public final int h() {
        float f = this.m.d;
        float f2 = this.r;
        int iRound = Math.round(f * f2);
        int iRound2 = Math.round(this.n.d * f2);
        int iRound3 = Math.round(this.k.d * f2);
        int i2 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i2 = i2 * 31 * iRound2;
        }
        return iRound3 != 0 ? i2 * 31 * iRound3 : i2;
    }
}
