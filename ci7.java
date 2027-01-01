package defpackage;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ci7 {
    public xe2 a;
    public boolean b;
    public final Outline c;
    public long d;
    public zg9 e;
    public cm f;
    public vl7 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f449h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f450i;
    public vl7 j;
    public o09 k;
    public float l;
    public long m;
    public long n;
    public boolean o;
    public LayoutDirection p;
    public jx6 q;

    public ci7(xe2 xe2Var) {
        xe2Var.getClass();
        this.a = xe2Var;
        this.b = true;
        Outline outline = new Outline();
        outline.setAlpha(1.0f);
        this.c = outline;
        long j = mm9.b;
        this.d = j;
        this.e = sa2.f4106h;
        this.m = vc7.b;
        this.n = j;
        this.p = LayoutDirection.Ltr;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b4  */
    public final void a(d01 d01Var) {
        d01Var.getClass();
        e();
        vl7 vl7Var = this.g;
        if (vl7Var != null) {
            d01Var.i(vl7Var);
            return;
        }
        float f = this.l;
        if (f <= 0.0f) {
            d01Var.b(vc7.b(this.m), vc7.c(this.m), mm9.d(this.n) + vc7.b(this.m), vc7.c(this.m) + mm9.b(this.n), 1);
            return;
        }
        vl7 vl7VarA = this.j;
        o09 o09Var = this.k;
        if (vl7VarA != null) {
            long j = this.m;
            long j2 = this.n;
            if (o09Var != null && te6.m0(o09Var) && o09Var.a == vc7.b(j) && o09Var.b == vc7.c(j)) {
                if (o09Var.c == mm9.d(j2) + vc7.b(j)) {
                    if (o09Var.d != mm9.b(j2) + vc7.c(j) || gs1.b(o09Var.e) != f) {
                        float fB = vc7.b(this.m);
                        float fC = vc7.c(this.m);
                        float fD = mm9.d(this.n) + vc7.b(this.m);
                        float fB2 = mm9.b(this.n) + vc7.c(this.m);
                        float f2 = this.l;
                        long jB = e94.b(f2, f2);
                        long jB2 = e94.b(gs1.b(jB), gs1.c(jB));
                        o09 o09Var2 = new o09(fB, fC, fD, fB2, jB2, jB2, jB2, jB2);
                        if (vl7VarA == null) {
                            vl7VarA = lb0.a();
                        } else {
                            ((cm) vl7VarA).c();
                        }
                        ((cm) vl7VarA).a(o09Var2);
                        this.k = o09Var2;
                        this.j = vl7VarA;
                    }
                } else {
                    float fB3 = vc7.b(this.m);
                    float fC2 = vc7.c(this.m);
                    float fD2 = mm9.d(this.n) + vc7.b(this.m);
                    float fB4 = mm9.b(this.n) + vc7.c(this.m);
                    float f3 = this.l;
                    long jB3 = e94.b(f3, f3);
                    long jB4 = e94.b(gs1.b(jB3), gs1.c(jB3));
                    o09 o09Var3 = new o09(fB3, fC2, fD2, fB4, jB4, jB4, jB4, jB4);
                    if (vl7VarA == null) {
                        vl7VarA = lb0.a();
                    } else {
                        ((cm) vl7VarA).c();
                    }
                    ((cm) vl7VarA).a(o09Var3);
                    this.k = o09Var3;
                    this.j = vl7VarA;
                }
            } else {
                float fB5 = vc7.b(this.m);
                float fC3 = vc7.c(this.m);
                float fD3 = mm9.d(this.n) + vc7.b(this.m);
                float fB6 = mm9.b(this.n) + vc7.c(this.m);
                float f4 = this.l;
                long jB5 = e94.b(f4, f4);
                long jB6 = e94.b(gs1.b(jB5), gs1.c(jB5));
                o09 o09Var4 = new o09(fB5, fC3, fD3, fB6, jB6, jB6, jB6, jB6);
                if (vl7VarA == null) {
                    vl7VarA = lb0.a();
                } else {
                    ((cm) vl7VarA).c();
                }
                ((cm) vl7VarA).a(o09Var4);
                this.k = o09Var4;
                this.j = vl7VarA;
            }
        } else {
            float fB7 = vc7.b(this.m);
            float fC4 = vc7.c(this.m);
            float fD4 = mm9.d(this.n) + vc7.b(this.m);
            float fB8 = mm9.b(this.n) + vc7.c(this.m);
            float f5 = this.l;
            long jB7 = e94.b(f5, f5);
            long jB8 = e94.b(gs1.b(jB7), gs1.c(jB7));
            o09 o09Var5 = new o09(fB7, fC4, fD4, fB8, jB8, jB8, jB8, jB8);
            if (vl7VarA == null) {
                vl7VarA = lb0.a();
            } else {
                ((cm) vl7VarA).c();
            }
            ((cm) vl7VarA).a(o09Var5);
            this.k = o09Var5;
            this.j = vl7VarA;
        }
        d01Var.i(vl7VarA);
    }

    public final Outline b() {
        e();
        if (this.o && this.b) {
            return this.c;
        }
        return null;
    }

    public final boolean c(long j) {
        jx6 jx6Var;
        if (this.o && (jx6Var = this.q) != null) {
            float fB = vc7.b(j);
            float fC = vc7.c(j);
            if (!(jx6Var instanceof yh7)) {
                if (!(jx6Var instanceof zh7)) {
                    l2c.g();
                    return false;
                }
                o09 o09Var = ((zh7) jx6Var).e;
                float f = o09Var.a;
                long j2 = o09Var.f;
                long j3 = o09Var.f3772h;
                long j4 = o09Var.g;
                float f2 = o09Var.d;
                float f3 = o09Var.b;
                float f4 = o09Var.c;
                long j5 = o09Var.e;
                if (fB < f || fB >= f4 || fC < f3 || fC >= f2) {
                    return false;
                }
                if (gs1.b(j2) + gs1.b(j5) <= o09Var.b()) {
                    if (gs1.b(j4) + gs1.b(j3) <= o09Var.b()) {
                        if (gs1.c(j3) + gs1.c(j5) <= o09Var.a()) {
                            if (gs1.c(j4) + gs1.c(j2) <= o09Var.a()) {
                                float fB2 = gs1.b(j5) + f;
                                float fC2 = gs1.c(j5) + f3;
                                float fB3 = f4 - gs1.b(j2);
                                float fC3 = gs1.c(j2) + f3;
                                float fB4 = f4 - gs1.b(j4);
                                float fC4 = f2 - gs1.c(j4);
                                float fC5 = f2 - gs1.c(j3);
                                float fB5 = gs1.b(j3) + f;
                                if (fB < fB2 && fC < fC2) {
                                    return bh7.x(fB, fC, o09Var.e, fB2, fC2);
                                }
                                if (fB < fB5 && fC > fC5) {
                                    return bh7.x(fB, fC, o09Var.f3772h, fB5, fC5);
                                }
                                if (fB > fB3 && fC < fC3) {
                                    return bh7.x(fB, fC, o09Var.f, fB3, fC3);
                                }
                                if (fB > fB4 && fC > fC4) {
                                    return bh7.x(fB, fC, o09Var.g, fB4, fC4);
                                }
                            }
                        }
                    }
                }
                cm cmVarA = lb0.a();
                cmVarA.a(o09Var);
                float f5 = fB - 0.005f;
                float f6 = fC - 0.005f;
                float f7 = fB + 0.005f;
                float f8 = fC + 0.005f;
                cm cmVarA2 = lb0.a();
                RectF rectF = cmVarA2.b;
                if (Float.isNaN(f5)) {
                    j2b.h("Rect.left is NaN");
                    return false;
                }
                if (Float.isNaN(f6)) {
                    j2b.h("Rect.top is NaN");
                    return false;
                }
                if (Float.isNaN(f7)) {
                    j2b.h("Rect.right is NaN");
                    return false;
                }
                if (Float.isNaN(f8)) {
                    j2b.h("Rect.bottom is NaN");
                    return false;
                }
                rectF.set(new RectF(f5, f6, f7, f8));
                cmVarA2.a.addRect(rectF, Path.Direction.CCW);
                cm cmVarA3 = lb0.a();
                cmVarA3.b(cmVarA, cmVarA2, 1);
                boolean zIsEmpty = cmVarA3.a.isEmpty();
                cmVarA3.c();
                cmVarA2.c();
                return !zIsEmpty;
            }
            bp8 bp8Var = ((yh7) jx6Var).e;
            if (bp8Var.a > fB || fB >= bp8Var.c || bp8Var.b > fC || fC >= bp8Var.d) {
                return false;
            }
        }
        return true;
    }

    public final boolean d(zg9 zg9Var, float f, boolean z, float f2, LayoutDirection layoutDirection, xe2 xe2Var) {
        zg9Var.getClass();
        layoutDirection.getClass();
        xe2Var.getClass();
        this.c.setAlpha(f);
        boolean zB = Intrinsics.b(this.e, zg9Var);
        boolean z2 = !zB;
        if (!zB) {
            this.e = zg9Var;
            this.f449h = true;
        }
        boolean z3 = z || f2 > 0.0f;
        if (this.o != z3) {
            this.o = z3;
            this.f449h = true;
        }
        if (this.p != layoutDirection) {
            this.p = layoutDirection;
            this.f449h = true;
        }
        if (!Intrinsics.b(this.a, xe2Var)) {
            this.a = xe2Var;
            this.f449h = true;
        }
        return z2;
    }

    public final void e() {
        if (this.f449h) {
            this.m = vc7.b;
            long j = this.d;
            this.n = j;
            this.l = 0.0f;
            this.g = null;
            this.f449h = false;
            this.f450i = false;
            boolean z = this.o;
            Outline outline = this.c;
            if (!z || mm9.d(j) <= 0.0f || mm9.b(this.d) <= 0.0f) {
                outline.setEmpty();
                return;
            }
            this.b = true;
            jx6 jx6VarL = this.e.l(this.d, this.p, this.a);
            this.q = jx6VarL;
            if (jx6VarL instanceof yh7) {
                bp8 bp8Var = ((yh7) jx6VarL).e;
                float f = bp8Var.a;
                float f2 = bp8Var.b;
                this.m = lu0.c(f, f2);
                this.n = bxb.b(bp8Var.d(), bp8Var.c());
                outline.setRect(m96.c(f), m96.c(f2), m96.c(bp8Var.c), m96.c(bp8Var.d));
                return;
            }
            if (jx6VarL instanceof zh7) {
                o09 o09Var = ((zh7) jx6VarL).e;
                float fB = gs1.b(o09Var.e);
                float f3 = o09Var.a;
                float f4 = o09Var.b;
                this.m = lu0.c(f3, f4);
                this.n = bxb.b(o09Var.b(), o09Var.a());
                if (te6.m0(o09Var)) {
                    this.c.setRoundRect(m96.c(f3), m96.c(f4), m96.c(o09Var.c), m96.c(o09Var.d), fB);
                    this.l = fB;
                    return;
                }
                cm cmVarA = this.f;
                if (cmVarA == null) {
                    cmVarA = lb0.a();
                    this.f = cmVarA;
                }
                Path path = cmVarA.a;
                cmVarA.c();
                cmVarA.a(o09Var);
                if (Build.VERSION.SDK_INT > 28 || path.isConvex()) {
                    outline.setConvexPath(path);
                    this.f450i = true ^ outline.canClip();
                } else {
                    this.b = false;
                    outline.setEmpty();
                    this.f450i = true;
                }
                this.g = cmVarA;
            }
        }
    }
}
