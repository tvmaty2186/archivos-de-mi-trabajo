package androidx.compose.ui.node;

import android.graphics.Paint;
import defpackage.b17;
import defpackage.cp5;
import defpackage.d01;
import defpackage.dp5;
import defpackage.es6;
import defpackage.fp5;
import defpackage.gp5;
import defpackage.j2b;
import defpackage.ju1;
import defpackage.kd1;
import defpackage.li7;
import defpackage.lj;
import defpackage.lj4;
import defpackage.lu0;
import defpackage.ma6;
import defpackage.mi7;
import defpackage.ml9;
import defpackage.re7;
import defpackage.tv;
import defpackage.vq7;
import defpackage.xe2;
import defpackage.y73;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends f implements xe2 {
    public static final b17 C;
    public final /* synthetic */ cp5 B;

    static {
        b17 b17VarA = tv.a();
        b17VarA.h(kd1.e);
        Paint paint = (Paint) b17VarA.c;
        paint.getClass();
        paint.setStrokeWidth(1.0f);
        b17VarA.j(1);
        C = b17VarA;
    }

    public d(e eVar) {
        super(eVar);
        this.B = eVar.p;
    }

    @Override // defpackage.xe2
    public final int B(float f) {
        return this.B.B(f);
    }

    @Override // defpackage.xe2
    public final float C(long j) {
        return this.B.C(j);
    }

    @Override // androidx.compose.ui.node.f
    public final int E(lj ljVar) {
        ljVar.getClass();
        e eVar = this.e;
        eVar.C.getClass();
        LayoutNode$LayoutState layoutNode$LayoutState = eVar.f146i;
        LayoutNode$LayoutState layoutNode$LayoutState2 = LayoutNode$LayoutState.Measuring;
        dp5 dp5Var = eVar.s;
        if (layoutNode$LayoutState == layoutNode$LayoutState2) {
            dp5Var.d = true;
            if (dp5Var.b) {
                eVar.P = true;
            }
        } else {
            dp5Var.e = true;
        }
        eVar.r();
        Integer num = (Integer) dp5Var.g.get(ljVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // defpackage.xe2
    public final float G(float f) {
        return this.B.getDensity() * f;
    }

    @Override // androidx.compose.ui.node.f
    public final ma6 Q() {
        return this.e.p;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    @Override // androidx.compose.ui.node.f
    public final void X(gp5 gp5Var, long j, lj4 lj4Var, boolean z, boolean z2) {
        boolean z3;
        li7 li7Var;
        gp5Var.getClass();
        lj4Var.getClass();
        e eVar = this.e;
        boolean z4 = false;
        if (gp5Var.n(eVar)) {
            if (lu0.W(j) && ((li7Var = this.v) == null || !this.g || li7Var.g(j))) {
                z3 = z2;
            } else {
                if (z) {
                    float fJ = J(j, R());
                    if (!Float.isInfinite(fJ) && !Float.isNaN(fJ)) {
                        z3 = false;
                    }
                }
                z3 = z2;
            }
            z4 = true;
        } else {
            z3 = z2;
        }
        if (z4) {
            int i2 = lj4Var.c;
            es6 es6VarK = eVar.k();
            int i3 = es6VarK.c;
            if (i3 > 0) {
                Object[] objArr = es6VarK.a;
                int i4 = i3 - 1;
                do {
                    e eVar2 = (e) objArr[i4];
                    if (eVar2.t) {
                        gp5Var.c(eVar2, j, lj4Var, z, z3);
                        long jB = lj4Var.b();
                        if (Float.intBitsToFloat((int) (jB >> 32)) < 0.0f && ((int) (jB & 4294967295L)) != 0) {
                            if (!eVar2.C.f.j0()) {
                                break;
                            }
                            lj4Var.c = lj4Var.d - 1;
                            i4--;
                        } else {
                            i4--;
                        }
                    } else {
                        i4--;
                    }
                } while (i4 >= 0);
            }
            lj4Var.c = i2;
        }
    }

    @Override // defpackage.ia6
    public final vq7 b(long j) {
        q(j);
        e eVar = this.e;
        es6 es6VarL = eVar.l();
        int i2 = es6VarL.c;
        if (i2 > 0) {
            Object[] objArr = es6VarL.a;
            int i3 = 0;
            do {
                e eVar2 = (e) objArr[i3];
                LayoutNode$UsageByParent layoutNode$UsageByParent = LayoutNode$UsageByParent.NotUsed;
                eVar2.getClass();
                layoutNode$UsageByParent.getClass();
                eVar2.x = layoutNode$UsageByParent;
                i3++;
            } while (i3 < i2);
        }
        y73 y73VarA = eVar.m.a(eVar.p, eVar.i(), j);
        y73VarA.getClass();
        eVar.B.i0(y73VarA);
        f0();
        return this;
    }

    @Override // androidx.compose.ui.node.f
    public final void g0(d01 d01Var) {
        d01Var.getClass();
        e eVar = this.e;
        mi7 mi7VarX = ju1.X(eVar);
        es6 es6VarK = eVar.k();
        int i2 = es6VarK.c;
        if (i2 > 0) {
            Object[] objArr = es6VarK.a;
            int i3 = 0;
            do {
                e eVar2 = (e) objArr[i3];
                if (eVar2.t) {
                    eVar2.h(d01Var);
                }
                i3++;
            } while (i3 < i2);
        }
        if (mi7VarX.getShowLayoutBounds()) {
            L(d01Var, C);
        }
    }

    @Override // defpackage.xe2
    public final float getDensity() {
        return this.B.getDensity();
    }

    @Override // defpackage.xe2
    public final float getFontScale() {
        return this.B.getFontScale();
    }

    @Override // androidx.compose.ui.node.f, defpackage.vq7
    public final void j(long j, float f, Function1 function1) {
        super.j(j, f, function1);
        f fVar = this.f;
        if (fVar == null || !fVar.q) {
            for (fp5 fp5Var = this.s[4]; fp5Var != null; fp5Var = fp5Var.c) {
                ((re7) ((ml9) fp5Var).b).j(this);
            }
            e eVar = this.e;
            e eVarJ = eVar.j();
            d dVar = eVar.B;
            float f2 = dVar.p;
            f fVar2 = eVar.C.f;
            while (!Intrinsics.b(fVar2, dVar)) {
                g gVar = (g) fVar2;
                f2 += gVar.p;
                fVar2 = gVar.B;
            }
            if (f2 != eVar.D) {
                eVar.D = f2;
                if (eVarJ != null) {
                    eVarJ.w();
                }
                if (eVarJ != null) {
                    eVarJ.n();
                }
            }
            if (!eVar.t) {
                if (eVarJ != null) {
                    eVarJ.n();
                }
                eVar.s();
            }
            if (eVarJ == null) {
                eVar.u = 0;
            } else if (!eVar.N && eVarJ.f146i == LayoutNode$LayoutState.LayingOut) {
                if (eVar.u != Integer.MAX_VALUE) {
                    j2b.h("Place was called on a node which was placed already");
                    return;
                } else {
                    int i2 = eVarJ.w;
                    eVar.u = i2;
                    eVarJ.w = i2 + 1;
                }
            }
            eVar.r();
        }
    }

    @Override // defpackage.xe2
    public final long t(long j) {
        return this.B.t(j);
    }
}
