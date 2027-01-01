package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class cm1 extends ue0 {
    public re0 D;
    public final ArrayList E;
    public final RectF F;
    public final RectF G;
    public final RectF H;
    public final uc7 I;
    public final m10 J;
    public float K;
    public boolean L;
    public final p23 M;

    public cm1(b bVar, co5 co5Var, List list, v16 v16Var) {
        int i2;
        ue0 ue0Var;
        ue0 lh9Var;
        super(bVar, co5Var);
        this.E = new ArrayList();
        this.F = new RectF();
        this.G = new RectF();
        this.H = new RectF();
        this.I = new uc7();
        this.J = new m10(12);
        this.L = true;
        xm xmVar = co5Var.s;
        if (xmVar != null) {
            pq3 pq3VarC = xmVar.c();
            this.D = pq3VarC;
            d(pq3VarC);
            this.D.a(this);
        } else {
            this.D = null;
        }
        w06 w06Var = new w06(v16Var.j.size());
        int size = list.size() - 1;
        ue0 ue0Var2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            co5 co5Var2 = (co5) list.get(size);
            switch (te0.a[co5Var2.e.ordinal()]) {
                case 1:
                    lh9Var = new lh9(bVar, co5Var2, this, v16Var);
                    break;
                case 2:
                    lh9Var = new cm1(bVar, co5Var2, (List) v16Var.c.get(co5Var2.g), v16Var);
                    break;
                case 3:
                    lh9Var = new sp9(bVar, co5Var2);
                    break;
                case 4:
                    lh9Var = new qs4(bVar, co5Var2);
                    break;
                case 5:
                    lh9Var = new za7(bVar, co5Var2);
                    break;
                case 6:
                    lh9Var = new laa(bVar, co5Var2);
                    break;
                default:
                    dz5.b("Unknown layer type " + co5Var2.e);
                    lh9Var = null;
                    break;
            }
            if (lh9Var != null) {
                w06Var.e(lh9Var.p.d, lh9Var);
                if (ue0Var2 != null) {
                    ue0Var2.s = lh9Var;
                    ue0Var2 = null;
                } else {
                    this.E.add(0, lh9Var);
                    int i3 = bm1.a[co5Var2.u.ordinal()];
                    if (i3 == 1 || i3 == 2) {
                        ue0Var2 = lh9Var;
                    }
                }
            }
            size--;
        }
        for (i2 = 0; i2 < w06Var.g(); i2++) {
            ue0 ue0Var3 = (ue0) w06Var.b(w06Var.d(i2));
            if (ue0Var3 != null && (ue0Var = (ue0) w06Var.b(ue0Var3.p.f)) != null) {
                ue0Var3.t = ue0Var;
            }
        }
        x72 x72Var = this.p.x;
        if (x72Var != null) {
            this.M = new p23(this, this, x72Var);
        }
    }

    @Override // defpackage.ue0, defpackage.p13
    public final void b(RectF rectF, Matrix matrix, boolean z) {
        super.b(rectF, matrix, z);
        ArrayList arrayList = this.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.F;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((ue0) arrayList.get(size)).b(rectF2, this.n, true);
            rectF.union(rectF2);
        }
    }

    @Override // defpackage.ue0, defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        super.c(j72Var, obj);
        if (obj == q26.z) {
            hza hzaVar = new hza(j72Var, null);
            this.D = hzaVar;
            hzaVar.a(this);
            d(this.D);
            return;
        }
        p23 p23Var = this.M;
        if (obj == 5 && p23Var != null) {
            p23Var.c.k(j72Var);
            return;
        }
        if (obj == q26.B && p23Var != null) {
            p23Var.b(j72Var);
            return;
        }
        if (obj == q26.C && p23Var != null) {
            p23Var.e.k(j72Var);
            return;
        }
        if (obj == q26.D && p23Var != null) {
            p23Var.f.k(j72Var);
        } else {
            if (obj != q26.E || p23Var == null) {
                return;
            }
            p23Var.g.k(j72Var);
        }
    }

    @Override // defpackage.ue0
    public final void j(Canvas canvas, Matrix matrix, int i2, m23 m23Var) {
        Canvas canvasE;
        AsyncUpdates asyncUpdates = um5.a;
        p23 p23Var = this.M;
        int i3 = 0;
        boolean z = (m23Var == null && p23Var == null) ? false : true;
        b bVar = this.o;
        boolean z2 = bVar.v;
        ArrayList arrayList = this.E;
        boolean z3 = (z2 && arrayList.size() > 1 && i2 != 255) || (z && bVar.w);
        int i4 = z3 ? 255 : i2;
        if (p23Var != null) {
            m23Var = p23Var.a(matrix, i4);
        }
        boolean z4 = this.L;
        co5 co5Var = this.p;
        RectF rectF = this.G;
        if (z4 || !"__container".equals(co5Var.c)) {
            rectF.set(0.0f, 0.0f, co5Var.o, co5Var.p);
            matrix.mapRect(rectF);
        } else {
            rectF.setEmpty();
            int size = arrayList.size();
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                RectF rectF2 = this.H;
                ((ue0) obj).b(rectF2, matrix, true);
                rectF.union(rectF2);
            }
        }
        uc7 uc7Var = this.I;
        if (z3) {
            m10 m10Var = this.J;
            m10Var.c = null;
            m10Var.b = i2;
            if (m23Var != null) {
                if (Color.alpha(m23Var.d) > 0) {
                    m10Var.c = m23Var;
                } else {
                    m10Var.c = null;
                }
                m23Var = null;
            }
            canvasE = uc7Var.e(canvas, rectF, m10Var);
        } else {
            canvasE = canvas;
        }
        canvas.save();
        if (canvas.clipRect(rectF)) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                ((ue0) arrayList.get(size2)).e(canvasE, matrix, i4, m23Var);
            }
        }
        if (z3) {
            uc7Var.c();
        }
        canvas.restore();
        AsyncUpdates asyncUpdates2 = um5.a;
    }

    @Override // defpackage.ue0
    public final void o(xl5 xl5Var, int i2, ArrayList arrayList, xl5 xl5Var2) {
        int i3 = 0;
        while (true) {
            ArrayList arrayList2 = this.E;
            if (i3 >= arrayList2.size()) {
                return;
            }
            ((ue0) arrayList2.get(i3)).a(xl5Var, i2, arrayList, xl5Var2);
            i3++;
        }
    }

    @Override // defpackage.ue0
    public final void p(boolean z) {
        super.p(z);
        ArrayList arrayList = this.E;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((ue0) obj).p(z);
        }
    }

    @Override // defpackage.ue0
    public final void q(float f) {
        AsyncUpdates asyncUpdates = um5.a;
        this.K = f;
        super.q(f);
        re0 re0Var = this.D;
        co5 co5Var = this.p;
        if (re0Var != null) {
            v16 v16Var = this.o.a;
            f = ((((Float) re0Var.f()).floatValue() * co5Var.b.n) - co5Var.b.l) / ((v16Var.m - v16Var.l) + 0.01f);
        }
        if (this.D == null) {
            float f2 = co5Var.n;
            v16 v16Var2 = co5Var.b;
            f -= f2 / (v16Var2.m - v16Var2.l);
        }
        if (co5Var.m != 0.0f && !"__container".equals(co5Var.c)) {
            f /= co5Var.m;
        }
        ArrayList arrayList = this.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((ue0) arrayList.get(size)).q(f);
        }
        AsyncUpdates asyncUpdates2 = um5.a;
    }
}
