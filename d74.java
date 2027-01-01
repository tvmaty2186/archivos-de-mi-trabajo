package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class d74 implements f13 {
    public final ColorDrawable a;
    public final Resources b;
    public g19 c;
    public final f09 d;
    public final ak3 e;
    public final zx3 f;

    public d74(e74 e74Var) {
        int i2;
        ColorDrawable colorDrawable = new ColorDrawable(0);
        this.a = colorDrawable;
        w34.y();
        this.b = e74Var.a;
        this.c = e74Var.p;
        zx3 zx3Var = new zx3(colorDrawable);
        this.f = zx3Var;
        List list = e74Var.n;
        int size = list != null ? list.size() : 1;
        int i3 = (size == 0 ? 1 : size) + (e74Var.o != null ? 1 : 0);
        Drawable[] drawableArr = new Drawable[i3 + 6];
        drawableArr[0] = a(e74Var.m, null);
        drawableArr[1] = a(e74Var.d, e74Var.e);
        d69 d69Var = e74Var.l;
        zx3Var.setColorFilter(null);
        drawableArr[2] = ewb.e(zx3Var, d69Var);
        drawableArr[3] = a(e74Var.j, e74Var.k);
        drawableArr[4] = a(e74Var.f, e74Var.g);
        drawableArr[5] = a(e74Var.f2663h, e74Var.f2664i);
        if (i3 > 0) {
            List list2 = e74Var.n;
            if (list2 != null) {
                Iterator it = list2.iterator();
                i2 = 0;
                while (it.hasNext()) {
                    drawableArr[i2 + 6] = a((Drawable) it.next(), null);
                    i2++;
                }
            } else {
                i2 = 1;
            }
            StateListDrawable stateListDrawable = e74Var.o;
            if (stateListDrawable != null) {
                drawableArr[i2 + 6] = a(stateListDrawable, null);
            }
        }
        ak3 ak3Var = new ak3(drawableArr);
        this.e = ak3Var;
        ak3Var.l = e74Var.b;
        if (ak3Var.k == 1) {
            ak3Var.k = 0;
        }
        f09 f09Var = new f09(ewb.d(ak3Var, this.c));
        f09Var.d = null;
        this.d = f09Var;
        f09Var.mutate();
        g();
        w34.y();
    }

    public final Drawable a(Drawable drawable, d69 d69Var) {
        return ewb.e(ewb.c(drawable, this.c, this.b), d69Var);
    }

    public final void b(int i2) {
        if (i2 >= 0) {
            ak3 ak3Var = this.e;
            ak3Var.k = 0;
            ak3Var.q[i2] = true;
            ak3Var.invalidateSelf();
        }
    }

    public final void c() {
        d(1);
        d(2);
        d(3);
        d(4);
        d(5);
    }

    public final void d(int i2) {
        if (i2 >= 0) {
            ak3 ak3Var = this.e;
            ak3Var.k = 0;
            ak3Var.q[i2] = false;
            ak3Var.invalidateSelf();
        }
    }

    public final s03 e(int i2) {
        ak3 ak3Var = this.e;
        s03[] s03VarArr = ak3Var.d;
        gf8.h(Boolean.valueOf(i2 >= 0));
        gf8.h(Boolean.valueOf(i2 < s03VarArr.length));
        if (s03VarArr[i2] == null) {
            s03VarArr[i2] = new jy(ak3Var, i2);
        }
        s03 s03Var = s03VarArr[i2];
        s03Var.getDrawable();
        return s03Var.getDrawable() instanceof z59 ? (z59) s03Var.getDrawable() : s03Var;
    }

    public final z59 f(int i2) {
        s03 s03VarE = e(i2);
        if (s03VarE instanceof z59) {
            return (z59) s03VarE;
        }
        Drawable drawableE = ewb.e(s03VarE.m(ewb.a), b69.C);
        s03VarE.m(drawableE);
        gf8.l(drawableE, "Parent has no child drawable!");
        return (z59) drawableE;
    }

    public final void g() {
        ak3 ak3Var = this.e;
        if (ak3Var != null) {
            ak3Var.r++;
            ak3Var.k = 0;
            Arrays.fill(ak3Var.q, true);
            ak3Var.invalidateSelf();
            c();
            b(1);
            ak3Var.b();
            ak3Var.a();
        }
    }

    public final void h(Drawable drawable, float f, boolean z) {
        Drawable drawableC = ewb.c(drawable, this.c, this.b);
        drawableC.mutate();
        this.f.v(drawableC);
        ak3 ak3Var = this.e;
        ak3Var.r++;
        c();
        b(2);
        i(f);
        if (z) {
            ak3Var.b();
        }
        ak3Var.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i(float f) {
        Drawable drawableC = this.e.c(3);
        if (drawableC == 0) {
            return;
        }
        if (f >= 0.999f) {
            if (drawableC instanceof Animatable) {
                ((Animatable) drawableC).stop();
            }
            d(3);
        } else {
            if (drawableC instanceof Animatable) {
                ((Animatable) drawableC).start();
            }
            b(3);
        }
        drawableC.setLevel(Math.round(f * 10000.0f));
    }
}
