package androidx.compose.material.ripple;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import defpackage.f35;
import defpackage.gx4;
import defpackage.gx8;
import defpackage.hx4;
import defpackage.hya;
import defpackage.js1;
import defpackage.jz8;
import defpackage.kd1;
import defpackage.ks7;
import defpackage.lz8;
import defpackage.yz2;
import defpackage.zk1;
import defpackage.zr6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d implements gx4 {
    public final boolean a;
    public final zr6 b;

    public d(zr6 zr6Var, boolean z) {
        this.a = z;
        this.b = zr6Var;
    }

    @Override // defpackage.gx4
    public final hx4 a(f35 f35Var, androidx.compose.runtime.d dVar) {
        View rippleContainer;
        jz8 jz8Var;
        f35Var.getClass();
        dVar.O(988743187);
        lz8 lz8Var = (lz8) dVar.j(f.a);
        dVar.O(-1524341038);
        zr6 zr6Var = this.b;
        long jB = ((kd1) zr6Var.getValue()).a != kd1.f3479i ? ((kd1) zr6Var.getValue()).a : lz8Var.b(dVar);
        dVar.p(false);
        zr6 zr6VarH = androidx.compose.runtime.e.h(new kd1(jB), dVar);
        zr6 zr6VarH2 = androidx.compose.runtime.e.h(lz8Var.a(dVar), dVar);
        Object obj = (ks7) this;
        dVar.O(331259447);
        dVar.O(-1737891121);
        Object objJ = dVar.j(AndroidCompositionLocals_androidKt.f);
        while (!(objJ instanceof ViewGroup)) {
            Object parent = ((View) objJ).getParent();
            if (!(parent instanceof View)) {
                gx8.l("Couldn't find a valid parent for ", objJ, ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?");
                return null;
            }
            parent.getClass();
            objJ = parent;
        }
        ViewGroup viewGroup = (ViewGroup) objJ;
        dVar.p(false);
        dVar.O(1643267286);
        boolean zIsInEditMode = viewGroup.isInEditMode();
        boolean z = this.a;
        Object obj2 = zk1.a;
        if (zIsInEditMode) {
            dVar.O(-3686552);
            boolean zE = dVar.e(obj) | dVar.e(f35Var);
            Object objF = dVar.F();
            if (zE || objF == obj2) {
                objF = new b(z, zr6VarH, zr6VarH2);
                dVar.V(objF);
            }
            dVar.p(false);
            jz8Var = (b) objF;
            dVar.p(false);
            dVar.p(false);
        } else {
            dVar.p(false);
            int childCount = viewGroup.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    rippleContainer = null;
                    break;
                }
                rippleContainer = viewGroup.getChildAt(i2);
                if (rippleContainer instanceof RippleContainer) {
                    break;
                }
                i2++;
            }
            if (rippleContainer == null) {
                Context context = viewGroup.getContext();
                context.getClass();
                rippleContainer = new RippleContainer(context);
                viewGroup.addView(rippleContainer);
            }
            dVar.O(-3686095);
            boolean zE2 = dVar.e(obj) | dVar.e(f35Var) | dVar.e(rippleContainer);
            Object objF2 = dVar.F();
            if (zE2 || objF2 == obj2) {
                objF2 = new a(z, zr6VarH, zr6VarH2, (RippleContainer) rippleContainer);
                dVar.V(objF2);
            }
            dVar.p(false);
            jz8Var = (a) objF2;
            dVar.p(false);
        }
        hya.e(jz8Var, f35Var, new Ripple$rememberUpdatedInstance$1(f35Var, jz8Var, null), dVar);
        dVar.p(false);
        return jz8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.a == dVar.a && yz2.a(Float.NaN, Float.NaN) && this.b.equals(dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + js1.a(Float.NaN, Boolean.hashCode(this.a) * 31, 31);
    }
}
