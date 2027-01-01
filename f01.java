package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f01 implements h03 {
    public final e01 a;
    public final pz b;
    public b17 c;
    public b17 d;

    public f01() {
        ye2 ye2Var = l55.b;
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        i83 i83Var = new i83();
        long j = mm9.b;
        e01 e01Var = new e01();
        e01Var.a = ye2Var;
        e01Var.b = layoutDirection;
        e01Var.c = i83Var;
        e01Var.d = j;
        this.a = e01Var;
        pz pzVar = new pz();
        pzVar.b = this;
        pzVar.a = new ab6(pzVar, 11);
        this.b = pzVar;
    }

    public static b17 a(f01 f01Var, long j, i03 i03Var, float f, od1 od1Var, int i2) {
        b17 b17VarD = f01Var.d(i03Var);
        Paint paint = (Paint) b17VarD.c;
        if (f != 1.0f) {
            j = kd1.a(j, kd1.c(j) * f);
        }
        paint.getClass();
        if (!kd1.b(in7.b(paint.getColor()), j)) {
            b17VarD.h(j);
        }
        if (((Shader) b17VarD.d) != null) {
            b17VarD.d = null;
            paint.getClass();
            paint.setShader(null);
        }
        if (!Intrinsics.b((od1) b17VarD.e, od1Var)) {
            b17VarD.i(od1Var);
        }
        if (b17VarD.b != i2) {
            b17VarD.g(i2);
        }
        paint.getClass();
        if (paint.isFilterBitmap()) {
            return b17VarD;
        }
        paint.getClass();
        paint.setFilterBitmap(true);
        return b17VarD;
    }

    public final b17 b(ss0 ss0Var, i03 i03Var, float f, od1 od1Var, int i2) {
        b17 b17VarD = d(i03Var);
        Paint paint = (Paint) b17VarD.c;
        if (ss0Var != null) {
            ss0Var.a(f, c(), b17VarD);
        } else {
            paint.getClass();
            if (paint.getAlpha() / 255.0f != f) {
                b17VarD.f(f);
            }
        }
        if (!Intrinsics.b((od1) b17VarD.e, od1Var)) {
            b17VarD.i(od1Var);
        }
        if (b17VarD.b != 3) {
            b17VarD.g(3);
        }
        paint.getClass();
        if (paint.isFilterBitmap() == i2) {
            return b17VarD;
        }
        paint.getClass();
        paint.setFilterBitmap(true ^ (i2 == 0));
        return b17VarD;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0061  */
    public final b17 d(i03 i03Var) {
        int i2;
        Paint.Join join;
        Paint.Cap cap;
        int i3 = 0;
        if (Intrinsics.b(i03Var, wm3.a)) {
            b17 b17Var = this.c;
            if (b17Var != null) {
                return b17Var;
            }
            b17 b17VarA = tv.a();
            b17VarA.j(0);
            this.c = b17VarA;
            return b17VarA;
        }
        if (!(i03Var instanceof gz9)) {
            l2c.g();
            return null;
        }
        b17 b17VarA2 = this.d;
        if (b17VarA2 == null) {
            b17VarA2 = tv.a();
            b17VarA2.j(1);
            this.d = b17VarA2;
        }
        Paint paint = (Paint) b17VarA2.c;
        paint.getClass();
        float strokeWidth = paint.getStrokeWidth();
        gz9 gz9Var = (gz9) i03Var;
        float f = gz9Var.a;
        if (strokeWidth != f) {
            paint.getClass();
            paint.setStrokeWidth(f);
        }
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i4 = strokeCap == null ? -1 : am.$EnumSwitchMapping$1[strokeCap.ordinal()];
        if (i4 == 1) {
            i2 = 0;
        } else if (i4 == 2) {
            i2 = 1;
        } else if (i4 != 3) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        int i5 = gz9Var.c;
        if (i2 != i5) {
            if (i5 == 2) {
                cap = Paint.Cap.SQUARE;
            } else if (i5 == 1) {
                cap = Paint.Cap.ROUND;
            } else {
                cap = i5 == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT;
            }
            paint.setStrokeCap(cap);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = gz9Var.b;
        if (strokeMiter != f2) {
            paint.setStrokeMiter(f2);
        }
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i6 = strokeJoin != null ? am.$EnumSwitchMapping$2[strokeJoin.ordinal()] : -1;
        if (i6 != 1) {
            if (i6 == 2) {
                i3 = 2;
            } else if (i6 == 3) {
                i3 = 1;
            }
        }
        int i7 = gz9Var.d;
        if (i3 == i7) {
            return b17VarA2;
        }
        if (i7 == 0) {
            join = Paint.Join.MITER;
        } else if (i7 == 2) {
            join = Paint.Join.BEVEL;
        } else {
            join = i7 == 1 ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
        return b17VarA2;
    }

    @Override // defpackage.h03
    public final void e(long j, float f, float f2, long j2, long j3, gz9 gz9Var) {
        this.a.c.e(vc7.b(j2), vc7.c(j2), mm9.d(j3) + vc7.b(j2), mm9.b(j3) + vc7.c(j2), f, f2, a(this, j, gz9Var, 1.0f, null, 3));
    }

    @Override // defpackage.h03
    public final void f(wl wlVar, long j, i03 i03Var) {
        i03Var.getClass();
        this.a.c.a(wlVar, j, b(null, i03Var, 1.0f, null, 1));
    }

    @Override // defpackage.xe2
    public final float getDensity() {
        return this.a.a.getDensity();
    }

    @Override // defpackage.xe2
    public final float getFontScale() {
        return this.a.a.getFontScale();
    }

    @Override // defpackage.h03
    public final LayoutDirection getLayoutDirection() {
        return this.a.b;
    }

    @Override // defpackage.h03
    public final void m(wl wlVar, long j, long j2, long j3, long j4, float f, od1 od1Var, int i2) {
        wlVar.getClass();
        this.a.c.k(wlVar, j, j2, j3, j4, b(null, wm3.a, f, od1Var, i2));
    }

    @Override // defpackage.h03
    public final pz o() {
        return this.b;
    }

    @Override // defpackage.h03
    public final void r(long j, long j2, long j3, float f, i03 i03Var, od1 od1Var, int i2) {
        this.a.c.q(vc7.b(j2), vc7.c(j2), mm9.d(j3) + vc7.b(j2), mm9.b(j3) + vc7.c(j2), a(this, j, i03Var, f, od1Var, i2));
    }

    @Override // defpackage.h03
    public final void y(vl7 vl7Var, ss0 ss0Var, float f, i03 i03Var) {
        vl7Var.getClass();
        ss0Var.getClass();
        i03Var.getClass();
        this.a.c.h(vl7Var, b(ss0Var, i03Var, f, null, 1));
    }

    @Override // defpackage.h03
    public final void z(long j, long j2, long j3, long j4, i03 i03Var) {
        i03Var.getClass();
        this.a.c.j(vc7.b(j2), vc7.c(j2), mm9.d(j3) + vc7.b(j2), mm9.b(j3) + vc7.c(j2), gs1.b(j4), gs1.c(j4), a(this, j, i03Var, 1.0f, null, 3));
    }
}
