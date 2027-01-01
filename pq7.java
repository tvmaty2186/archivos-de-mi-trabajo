package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.components.DraweeEventTracker$Event;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class pq7 extends q0 {
    public final j72 t;
    public final qg6 u;
    public gn0 v;
    public l2a w;
    public boolean x;

    public pq7(Resources resources, oc2 oc2Var, ck6 ck6Var, era eraVar, qg6 qg6Var) {
        super(oc2Var, eraVar);
        this.t = new j72(1, resources, ck6Var);
        this.u = qg6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static z59 q(Drawable drawable) {
        if (drawable == 0) {
            return null;
        }
        if (drawable instanceof z59) {
            return (z59) drawable;
        }
        if (drawable instanceof s03) {
            return q(((s03) drawable).getDrawable());
        }
        if (!(drawable instanceof ak3)) {
            return null;
        }
        ak3 ak3Var = (ak3) drawable;
        int length = ak3Var.c.length;
        for (int i2 = 0; i2 < length; i2++) {
            z59 z59VarQ = q(ak3Var.c(i2));
            if (z59VarQ != null) {
                return z59VarQ;
            }
        }
        return null;
    }

    @Override // defpackage.q0
    public final Drawable b(Object obj) {
        u62 u62Var = (u62) obj;
        try {
            w34.y();
            gf8.n(u62.U(u62Var));
            za1 za1Var = (za1) u62Var.r();
            r(za1Var);
            Drawable drawableD = this.t.d(za1Var);
            if (drawableD != null) {
                w34.y();
                return drawableD;
            }
            throw new UnsupportedOperationException("Unrecognized image class: " + za1Var);
        } catch (Throwable th) {
            w34.y();
            throw th;
        }
    }

    @Override // defpackage.q0
    public final ps4 d(Object obj) {
        u62 u62Var = (u62) obj;
        gf8.n(u62.U(u62Var));
        cd0 cd0Var = (cd0) ((za1) u62Var.r());
        if (cd0Var.b == null) {
            int width = cd0Var.getWidth();
            int height = cd0Var.getHeight();
            cd0Var.A();
            cd0Var.s0();
            cd0Var.b = new ps4(cd0Var.a, width, height);
        }
        return cd0Var.b;
    }

    public final void r(za1 za1Var) {
        z59 z59VarQ;
        if (this.x) {
            if (this.g == null) {
                n32 n32Var = new n32();
                a(new bt4(n32Var));
                this.g = n32Var;
                d74 d74Var = this.f;
                if (d74Var != null) {
                    f09 f09Var = d74Var.d;
                    f09Var.d = n32Var;
                    f09Var.invalidateSelf();
                }
            }
            n32 n32Var2 = this.g;
            if (n32Var2 != null) {
                String str = this.f3921h;
                if (str == null) {
                    str = "none";
                }
                n32Var2.a = str;
                n32Var2.invalidateSelf();
                d74 d74Var2 = this.f;
                n32Var2.e = (d74Var2 == null || (z59VarQ = q(d74Var2.d)) == null) ? null : z59VarQ.d;
                Object obj = this.f3922i;
                String string = obj != null ? obj.toString() : null;
                if (string != null) {
                    n32Var2.f.put("cc", string);
                }
                if (za1Var == null) {
                    n32Var2.b();
                    return;
                }
                int width = za1Var.getWidth();
                int height = za1Var.getHeight();
                n32Var2.b = width;
                n32Var2.c = height;
                n32Var2.invalidateSelf();
                n32Var2.d = za1Var.A();
            }
        }
    }

    public final void s(f13 f13Var) {
        xi3.a.getClass();
        if (nl4.z(2)) {
            xi3.j(q0.s, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.f3921h, f13Var);
        }
        this.a.a(f13Var != null ? DraweeEventTracker$Event.ON_SET_HIERARCHY : DraweeEventTracker$Event.ON_CLEAR_HIERARCHY);
        if (this.k) {
            this.b.d(this);
            m();
        }
        d74 d74Var = this.f;
        if (d74Var != null) {
            f09 f09Var = d74Var.d;
            f09Var.d = null;
            f09Var.invalidateSelf();
            this.f = null;
        }
        if (f13Var != null) {
            gf8.h(Boolean.valueOf(f13Var instanceof d74));
            d74 d74Var2 = (d74) f13Var;
            this.f = d74Var2;
            n32 n32Var = this.g;
            f09 f09Var2 = d74Var2.d;
            f09Var2.d = n32Var;
            f09Var2.invalidateSelf();
        }
        r(null);
    }

    @Override // defpackage.q0
    public final String toString() {
        i93 i93VarJ0 = tv.j0(this);
        i93VarJ0.y(super.toString(), "super");
        i93VarJ0.y(this.w, "dataSourceSupplier");
        return i93VarJ0.toString();
    }
}
