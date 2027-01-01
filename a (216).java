package androidx.compose.foundation.interaction;

import androidx.compose.runtime.d;
import androidx.compose.runtime.e;
import defpackage.ck6;
import defpackage.f35;
import defpackage.hya;
import defpackage.zk1;
import defpackage.zr6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final zr6 a(f35 f35Var, d dVar) {
        f35Var.getClass();
        dVar.O(-1805515472);
        dVar.O(-492369756);
        Object objF = dVar.F();
        if (objF == zk1.a) {
            objF = e.f(Boolean.FALSE, ck6.e);
            dVar.V(objF);
        }
        dVar.p(false);
        zr6 zr6Var = (zr6) objF;
        hya.c(dVar, f35Var, new FocusInteractionKt$collectIsFocusedAsState$1(f35Var, zr6Var, null));
        dVar.p(false);
        return zr6Var;
    }

    public static final zr6 b(f35 f35Var, d dVar) {
        f35Var.getClass();
        dVar.O(1206586544);
        dVar.O(-492369756);
        Object objF = dVar.F();
        if (objF == zk1.a) {
            objF = e.f(Boolean.FALSE, ck6.e);
            dVar.V(objF);
        }
        dVar.p(false);
        zr6 zr6Var = (zr6) objF;
        hya.c(dVar, f35Var, new HoverInteractionKt$collectIsHoveredAsState$1(f35Var, zr6Var, null));
        dVar.p(false);
        return zr6Var;
    }

    public static final zr6 c(f35 f35Var, d dVar) {
        f35Var.getClass();
        dVar.O(-1692965168);
        dVar.O(-492369756);
        Object objF = dVar.F();
        if (objF == zk1.a) {
            objF = e.f(Boolean.FALSE, ck6.e);
            dVar.V(objF);
        }
        dVar.p(false);
        zr6 zr6Var = (zr6) objF;
        hya.c(dVar, f35Var, new PressInteractionKt$collectIsPressedAsState$1(f35Var, zr6Var, null));
        dVar.p(false);
        return zr6Var;
    }
}
