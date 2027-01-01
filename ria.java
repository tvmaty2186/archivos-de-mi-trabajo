package defpackage;

import android.graphics.Matrix;
import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ria {
    public final Matrix a = new Matrix();
    public final Matrix b;
    public final Matrix c;
    public final Matrix d;
    public final float[] e;
    public re0 f;
    public re0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public re0 f4052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public re0 f4053i;
    public re0 j;
    public pq3 k;
    public pq3 l;
    public re0 m;
    public re0 n;
    public final boolean o;

    public ria(dn dnVar) {
        ym ymVar = dnVar.a;
        this.f = ymVar == null ? null : ymVar.c();
        fn fnVar = dnVar.b;
        this.g = fnVar == null ? null : fnVar.c();
        wm wmVar = dnVar.c;
        this.f4052h = wmVar == null ? null : wmVar.c();
        xm xmVar = dnVar.d;
        this.f4053i = xmVar == null ? null : xmVar.c();
        xm xmVar2 = dnVar.f;
        pq3 pq3VarC = xmVar2 == null ? null : xmVar2.c();
        this.k = pq3VarC;
        this.o = dnVar.j;
        if (pq3VarC != null) {
            this.b = new Matrix();
            this.c = new Matrix();
            this.d = new Matrix();
            this.e = new float[9];
        } else {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = null;
        }
        xm xmVar3 = dnVar.g;
        this.l = xmVar3 == null ? null : xmVar3.c();
        wm wmVar2 = dnVar.e;
        if (wmVar2 != null) {
            this.j = wmVar2.c();
        }
        xm xmVar4 = dnVar.f2630h;
        if (xmVar4 != null) {
            this.m = xmVar4.c();
        } else {
            this.m = null;
        }
        xm xmVar5 = dnVar.f2631i;
        if (xmVar5 != null) {
            this.n = xmVar5.c();
        } else {
            this.n = null;
        }
    }

    public final void a(ue0 ue0Var) {
        ue0Var.d(this.j);
        ue0Var.d(this.m);
        ue0Var.d(this.n);
        ue0Var.d(this.f);
        ue0Var.d(this.g);
        ue0Var.d(this.f4052h);
        ue0Var.d(this.f4053i);
        ue0Var.d(this.k);
        ue0Var.d(this.l);
    }

    public final void b(ne0 ne0Var) {
        re0 re0Var = this.j;
        if (re0Var != null) {
            re0Var.a(ne0Var);
        }
        re0 re0Var2 = this.m;
        if (re0Var2 != null) {
            re0Var2.a(ne0Var);
        }
        re0 re0Var3 = this.n;
        if (re0Var3 != null) {
            re0Var3.a(ne0Var);
        }
        re0 re0Var4 = this.f;
        if (re0Var4 != null) {
            re0Var4.a(ne0Var);
        }
        re0 re0Var5 = this.g;
        if (re0Var5 != null) {
            re0Var5.a(ne0Var);
        }
        re0 re0Var6 = this.f4052h;
        if (re0Var6 != null) {
            re0Var6.a(ne0Var);
        }
        re0 re0Var7 = this.f4053i;
        if (re0Var7 != null) {
            re0Var7.a(ne0Var);
        }
        pq3 pq3Var = this.k;
        if (pq3Var != null) {
            pq3Var.a(ne0Var);
        }
        pq3 pq3Var2 = this.l;
        if (pq3Var2 != null) {
            pq3Var2.a(ne0Var);
        }
    }

    public final boolean c(j72 j72Var, Object obj) {
        Float fValueOf = Float.valueOf(100.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        if (obj == q26.a) {
            re0 re0Var = this.f;
            if (re0Var == null) {
                this.f = new hza(j72Var, new PointF());
                return true;
            }
            re0Var.k(j72Var);
            return true;
        }
        if (obj == q26.b) {
            re0 re0Var2 = this.g;
            if (re0Var2 == null) {
                this.g = new hza(j72Var, new PointF());
                return true;
            }
            re0Var2.k(j72Var);
            return true;
        }
        if (obj == q26.c) {
            re0 re0Var3 = this.g;
            if (re0Var3 instanceof ss9) {
                ((ss9) re0Var3).m = j72Var;
                return true;
            }
        }
        if (obj == q26.d) {
            re0 re0Var4 = this.g;
            if (re0Var4 instanceof ss9) {
                ((ss9) re0Var4).n = j72Var;
                return true;
            }
        }
        if (obj == q26.j) {
            re0 re0Var5 = this.f4052h;
            if (re0Var5 == null) {
                this.f4052h = new hza(j72Var, new c69());
                return true;
            }
            re0Var5.k(j72Var);
            return true;
        }
        if (obj == q26.k) {
            re0 re0Var6 = this.f4053i;
            if (re0Var6 == null) {
                this.f4053i = new hza(j72Var, fValueOf2);
                return true;
            }
            re0Var6.k(j72Var);
            return true;
        }
        if (obj == 3) {
            re0 re0Var7 = this.j;
            if (re0Var7 == null) {
                this.j = new hza(j72Var, 100);
                return true;
            }
            re0Var7.k(j72Var);
            return true;
        }
        if (obj == q26.x) {
            re0 re0Var8 = this.m;
            if (re0Var8 == null) {
                this.m = new hza(j72Var, fValueOf);
                return true;
            }
            re0Var8.k(j72Var);
            return true;
        }
        if (obj == q26.y) {
            re0 re0Var9 = this.n;
            if (re0Var9 == null) {
                this.n = new hza(j72Var, fValueOf);
                return true;
            }
            re0Var9.k(j72Var);
            return true;
        }
        if (obj == q26.l) {
            if (this.k == null) {
                this.k = new pq3(Collections.singletonList(new hm5(fValueOf2)));
            }
            this.k.k(j72Var);
            return true;
        }
        if (obj != q26.m) {
            return false;
        }
        if (this.l == null) {
            this.l = new pq3(Collections.singletonList(new hm5(fValueOf2)));
        }
        this.l.k(j72Var);
        return true;
    }

    public final void d() {
        for (int i2 = 0; i2 < 9; i2++) {
            this.e[i2] = 0.0f;
        }
    }

    public final Matrix e() {
        PointF pointF;
        c69 c69Var;
        PointF pointF2;
        Matrix matrix = this.a;
        matrix.reset();
        re0 re0Var = this.g;
        if (re0Var != null && (pointF2 = (PointF) re0Var.f()) != null) {
            float f = pointF2.x;
            if (f != 0.0f || pointF2.y != 0.0f) {
                matrix.preTranslate(f, pointF2.y);
            }
        }
        if (!this.o) {
            re0 re0Var2 = this.f4053i;
            if (re0Var2 != null) {
                float fFloatValue = re0Var2 instanceof hza ? ((Float) re0Var2.f()).floatValue() : ((pq3) re0Var2).m();
                if (fFloatValue != 0.0f) {
                    matrix.preRotate(fFloatValue);
                }
            }
        } else if (re0Var != null) {
            float f2 = re0Var.d;
            PointF pointF3 = (PointF) re0Var.f();
            float f3 = pointF3.x;
            float f4 = pointF3.y;
            re0Var.j(1.0E-4f + f2);
            PointF pointF4 = (PointF) re0Var.f();
            re0Var.j(f2);
            matrix.preRotate((float) Math.toDegrees(Math.atan2(pointF4.y - f4, pointF4.x - f3)));
        }
        pq3 pq3Var = this.k;
        if (pq3Var != null) {
            pq3 pq3Var2 = this.l;
            float fCos = pq3Var2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-pq3Var2.m()) + 90.0f));
            pq3 pq3Var3 = this.l;
            float fSin = pq3Var3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-pq3Var3.m()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(pq3Var.m()));
            d();
            float[] fArr = this.e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f5 = -fSin;
            fArr[3] = f5;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix2 = this.b;
            matrix2.setValues(fArr);
            d();
            fArr[0] = 1.0f;
            fArr[3] = fTan;
            fArr[4] = 1.0f;
            fArr[8] = 1.0f;
            Matrix matrix3 = this.c;
            matrix3.setValues(fArr);
            d();
            fArr[0] = fCos;
            fArr[1] = f5;
            fArr[3] = fSin;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            Matrix matrix4 = this.d;
            matrix4.setValues(fArr);
            matrix3.preConcat(matrix2);
            matrix4.preConcat(matrix3);
            matrix.preConcat(matrix4);
        }
        re0 re0Var3 = this.f4052h;
        if (re0Var3 != null && (c69Var = (c69) re0Var3.f()) != null) {
            float f6 = c69Var.a;
            if (f6 != 1.0f || c69Var.b != 1.0f) {
                matrix.preScale(f6, c69Var.b);
            }
        }
        re0 re0Var4 = this.f;
        if (re0Var4 != null && (pointF = (PointF) re0Var4.f()) != null) {
            float f7 = pointF.x;
            if (f7 != 0.0f || pointF.y != 0.0f) {
                matrix.preTranslate(-f7, -pointF.y);
            }
        }
        return matrix;
    }

    public final Matrix f(float f) {
        re0 re0Var = this.g;
        PointF pointF = re0Var == null ? null : (PointF) re0Var.f();
        re0 re0Var2 = this.f4052h;
        c69 c69Var = re0Var2 == null ? null : (c69) re0Var2.f();
        Matrix matrix = this.a;
        matrix.reset();
        if (pointF != null) {
            matrix.preTranslate(pointF.x * f, pointF.y * f);
        }
        if (c69Var != null) {
            double d = f;
            matrix.preScale((float) Math.pow(c69Var.a, d), (float) Math.pow(c69Var.b, d));
        }
        re0 re0Var3 = this.f4053i;
        if (re0Var3 != null) {
            float fFloatValue = ((Float) re0Var3.f()).floatValue();
            re0 re0Var4 = this.f;
            PointF pointF2 = re0Var4 != null ? (PointF) re0Var4.f() : null;
            matrix.preRotate(fFloatValue * f, pointF2 == null ? 0.0f : pointF2.x, pointF2 != null ? pointF2.y : 0.0f);
        }
        return matrix;
    }
}
