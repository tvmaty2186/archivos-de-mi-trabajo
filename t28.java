package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.PolystarShape$Type;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class t28 implements xl7, ne0, zl5 {
    public final String e;
    public final b f;
    public final PolystarShape$Type g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4166h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f4167i;
    public final pq3 j;
    public final re0 k;
    public final pq3 l;
    public final pq3 m;
    public final pq3 n;
    public final pq3 o;
    public final pq3 p;
    public boolean r;
    public final Path a = new Path();
    public final Path b = new Path();
    public final PathMeasure c = new PathMeasure();
    public final float[] d = new float[2];
    public final yr q = new yr(1);

    public t28(b bVar, ue0 ue0Var, u28 u28Var) {
        this.f = bVar;
        this.e = u28Var.a;
        PolystarShape$Type polystarShape$Type = u28Var.b;
        this.g = polystarShape$Type;
        this.f4166h = u28Var.j;
        this.f4167i = u28Var.k;
        pq3 pq3VarC = u28Var.c.c();
        this.j = pq3VarC;
        re0 re0VarC = u28Var.d.c();
        this.k = re0VarC;
        pq3 pq3VarC2 = u28Var.e.c();
        this.l = pq3VarC2;
        pq3 pq3VarC3 = u28Var.g.c();
        this.n = pq3VarC3;
        pq3 pq3VarC4 = u28Var.f4256i.c();
        this.p = pq3VarC4;
        PolystarShape$Type polystarShape$Type2 = PolystarShape$Type.STAR;
        if (polystarShape$Type == polystarShape$Type2) {
            this.m = u28Var.f.c();
            this.o = u28Var.f4255h.c();
        } else {
            this.m = null;
            this.o = null;
        }
        ue0Var.d(pq3VarC);
        ue0Var.d(re0VarC);
        ue0Var.d(pq3VarC2);
        ue0Var.d(pq3VarC3);
        ue0Var.d(pq3VarC4);
        if (polystarShape$Type == polystarShape$Type2) {
            ue0Var.d(this.m);
            ue0Var.d(this.o);
        }
        pq3VarC.a(this);
        re0VarC.a(this);
        pq3VarC2.a(this);
        pq3VarC3.a(this);
        pq3VarC4.a(this);
        if (polystarShape$Type == polystarShape$Type2) {
            this.m.a(this);
            this.o.a(this);
        }
    }

    @Override // defpackage.yl5
    public final void a(xl5 xl5Var, int i2, ArrayList arrayList, xl5 xl5Var2) {
        fl6.g(xl5Var, i2, arrayList, xl5Var2, this);
    }

    @Override // defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        pq3 pq3Var;
        pq3 pq3Var2;
        if (obj == q26.r) {
            this.j.k(j72Var);
            return;
        }
        if (obj == q26.s) {
            this.l.k(j72Var);
            return;
        }
        if (obj == q26.f3932i) {
            this.k.k(j72Var);
            return;
        }
        if (obj == q26.t && (pq3Var2 = this.m) != null) {
            pq3Var2.k(j72Var);
            return;
        }
        if (obj == q26.u) {
            this.n.k(j72Var);
            return;
        }
        if (obj == q26.v && (pq3Var = this.o) != null) {
            pq3Var.k(j72Var);
        } else if (obj == q26.w) {
            this.p.k(j72Var);
        }
    }

    @Override // defpackage.ne0
    public final void f() {
        this.r = false;
        this.f.invalidateSelf();
    }

    @Override // defpackage.fp1
    public final void g(List list, List list2) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i2 >= arrayList.size()) {
                return;
            }
            fp1 fp1Var = (fp1) arrayList.get(i2);
            if (fp1Var instanceof vka) {
                vka vkaVar = (vka) fp1Var;
                if (vkaVar.c == ShapeTrimPath$Type.SIMULTANEOUSLY) {
                    this.q.a.add(vkaVar);
                    vkaVar.a(this);
                }
            }
            i2++;
        }
    }

    @Override // defpackage.fp1
    public final String getName() {
        return this.e;
    }

    @Override // defpackage.xl7
    public final Path getPath() {
        boolean z;
        double d;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int i2;
        double d2;
        boolean z2 = this.r;
        Path path = this.a;
        if (z2) {
            return path;
        }
        path.reset();
        if (this.f4166h) {
            this.r = true;
            return path;
        }
        int i3 = s28.a[this.g.ordinal()];
        re0 re0Var = this.k;
        pq3 pq3Var = this.n;
        pq3 pq3Var2 = this.p;
        pq3 pq3Var3 = this.l;
        pq3 pq3Var4 = this.j;
        if (i3 == 1) {
            z = true;
            float fFloatValue = ((Float) pq3Var4.f()).floatValue();
            double radians = Math.toRadians((pq3Var3 != null ? ((Float) pq3Var3.f()).floatValue() : 0.0d) - 90.0d);
            double d3 = fFloatValue;
            float f6 = (float) (6.283185307179586d / d3);
            if (this.f4167i) {
                f6 *= -1.0f;
            }
            float f7 = f6;
            float f8 = 2.0f;
            float f9 = f7 / 2.0f;
            float f10 = fFloatValue - ((int) fFloatValue);
            if (f10 != 0.0f) {
                radians += (double) ((1.0f - f10) * f9);
            }
            float fFloatValue2 = ((Float) pq3Var.f()).floatValue();
            float fFloatValue3 = ((Float) this.m.f()).floatValue();
            pq3 pq3Var5 = this.o;
            float fFloatValue4 = pq3Var5 != null ? ((Float) pq3Var5.f()).floatValue() / 100.0f : 0.0f;
            float fFloatValue5 = pq3Var2 != null ? ((Float) pq3Var2.f()).floatValue() / 100.0f : 0.0f;
            if (f10 != 0.0f) {
                float fA = y02.a(fFloatValue2, fFloatValue3, f10, fFloatValue3);
                double d4 = fA;
                f3 = fA;
                float fCos = (float) (Math.cos(radians) * d4);
                float fSin = (float) (Math.sin(radians) * d4);
                path.moveTo(fCos, fSin);
                d = radians + ((double) ((f7 * f10) / 2.0f));
                f = fCos;
                f2 = fSin;
            } else {
                double d5 = fFloatValue2;
                float fCos2 = (float) (Math.cos(radians) * d5);
                float fSin2 = (float) (Math.sin(radians) * d5);
                path.moveTo(fCos2, fSin2);
                d = radians + ((double) f9);
                f = fCos2;
                f2 = fSin2;
                f3 = 0.0f;
            }
            double dCeil = Math.ceil(d3) * 2.0d;
            double d6 = d;
            int i4 = 0;
            boolean z3 = false;
            while (true) {
                double d7 = i4;
                if (d7 >= dCeil) {
                    break;
                }
                float f11 = z3 ? fFloatValue2 : fFloatValue3;
                float f12 = (f3 == 0.0f || d7 != dCeil - 2.0d) ? f9 : (f7 * f10) / f8;
                if (f3 != 0.0f && d7 == dCeil - 1.0d) {
                    f11 = f3;
                }
                double d8 = f11;
                float fCos3 = (float) (Math.cos(d6) * d8);
                float fSin3 = (float) (Math.sin(d6) * d8);
                if (fFloatValue4 == 0.0f && fFloatValue5 == 0.0f) {
                    path.lineTo(fCos3, fSin3);
                    f4 = f10;
                    f5 = fCos3;
                } else {
                    f4 = f10;
                    Path path2 = path;
                    double dAtan2 = (float) (Math.atan2(f2, f) - 1.5707963267948966d);
                    float fCos4 = (float) Math.cos(dAtan2);
                    float fSin4 = (float) Math.sin(dAtan2);
                    float f13 = f;
                    float f14 = f2;
                    double dAtan3 = (float) (Math.atan2(fSin3, fCos3) - 1.5707963267948966d);
                    float fCos5 = (float) Math.cos(dAtan3);
                    float fSin5 = (float) Math.sin(dAtan3);
                    float f15 = z3 ? fFloatValue4 : fFloatValue5;
                    float f16 = z3 ? fFloatValue5 : fFloatValue4;
                    float f17 = (z3 ? fFloatValue3 : fFloatValue2) * f15 * 0.47829f;
                    float f18 = fCos4 * f17;
                    float f19 = f17 * fSin4;
                    float f20 = (z3 ? fFloatValue2 : fFloatValue3) * f16 * 0.47829f;
                    float f21 = fCos5 * f20;
                    float f22 = f20 * fSin5;
                    if (f10 != 0.0f) {
                        if (i4 == 0) {
                            f18 *= f4;
                            f19 *= f4;
                        } else if (d7 == dCeil - 1.0d) {
                            f21 *= f4;
                            f22 *= f4;
                        }
                    }
                    f5 = fCos3;
                    path = path2;
                    path.cubicTo(f13 - f18, f14 - f19, f21 + fCos3, fSin3 + f22, f5, fSin3);
                }
                d6 += (double) f12;
                z3 = !z3;
                i4++;
                f = f5;
                f2 = fSin3;
                f10 = f4;
                f8 = 2.0f;
            }
            PointF pointF = (PointF) re0Var.f();
            path.offset(pointF.x, pointF.y);
            path.close();
        } else if (i3 != 2) {
            z = true;
        } else {
            int iFloor = (int) Math.floor(((Float) pq3Var4.f()).floatValue());
            double radians2 = Math.toRadians((pq3Var3 != null ? ((Float) pq3Var3.f()).floatValue() : 0.0d) - 90.0d);
            double d9 = iFloor;
            float fFloatValue6 = ((Float) pq3Var2.f()).floatValue() / 100.0f;
            float fFloatValue7 = ((Float) pq3Var.f()).floatValue();
            double d10 = fFloatValue7;
            z = true;
            float fCos6 = (float) (Math.cos(radians2) * d10);
            float fSin6 = (float) (Math.sin(radians2) * d10);
            path.moveTo(fCos6, fSin6);
            double d11 = (float) (6.283185307179586d / d9);
            double dCeil2 = Math.ceil(d9);
            double d12 = radians2 + d11;
            int i5 = 0;
            while (true) {
                double d13 = i5;
                if (d13 >= dCeil2) {
                    break;
                }
                double d14 = dCeil2;
                float fCos7 = (float) (Math.cos(d12) * d10);
                float fSin7 = (float) (Math.sin(d12) * d10);
                if (fFloatValue6 != 0.0f) {
                    i2 = i5;
                    Path path3 = path;
                    d2 = d10;
                    double dAtan4 = (float) (Math.atan2(fSin6, fCos6) - 1.5707963267948966d);
                    float fCos8 = (float) Math.cos(dAtan4);
                    float fSin8 = (float) Math.sin(dAtan4);
                    double dAtan5 = (float) (Math.atan2(fSin7, fCos7) - 1.5707963267948966d);
                    float f23 = fFloatValue7 * fFloatValue6 * 0.25f;
                    float f24 = f23 * fCos8;
                    float f25 = f23 * fSin8;
                    float fCos9 = ((float) Math.cos(dAtan5)) * f23;
                    float fSin9 = f23 * ((float) Math.sin(dAtan5));
                    if (d13 == d14 - 1.0d) {
                        Path path4 = this.b;
                        path4.reset();
                        path4.moveTo(fCos6, fSin6);
                        float f26 = fCos6 - f24;
                        float f27 = fSin6 - f25;
                        float f28 = fCos7 + fCos9;
                        float f29 = fSin7 + fSin9;
                        path4.cubicTo(f26, f27, f28, f29, fCos7, fSin7);
                        PathMeasure pathMeasure = this.c;
                        pathMeasure.setPath(path4, false);
                        float length = pathMeasure.getLength() * 0.9999f;
                        float[] fArr = this.d;
                        pathMeasure.getPosTan(length, fArr, null);
                        path = path3;
                        path.cubicTo(f26, f27, f28, f29, fArr[0], fArr[1]);
                        fCos6 = fCos7;
                        fSin6 = fSin7;
                    } else {
                        float f30 = fSin7 + fSin9;
                        path = path3;
                        fSin6 = fSin7;
                        path.cubicTo(fCos6 - f24, fSin6 - f25, fCos7 + fCos9, f30, fCos7, fSin6);
                        fCos6 = fCos7;
                    }
                } else {
                    i2 = i5;
                    d2 = d10;
                    fCos6 = fCos7;
                    fSin6 = fSin7;
                    if (d13 != d14 - 1.0d) {
                        path.lineTo(fCos6, fSin6);
                    }
                    i5 = i2 + 1;
                    dCeil2 = d14;
                    d10 = d2;
                }
                d12 += d11;
                i5 = i2 + 1;
                dCeil2 = d14;
                d10 = d2;
            }
            PointF pointF2 = (PointF) re0Var.f();
            path.offset(pointF2.x, pointF2.y);
            path.close();
        }
        path.close();
        this.q.c(path);
        this.r = z;
        return path;
    }
}
