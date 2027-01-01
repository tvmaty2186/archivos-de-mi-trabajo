package defpackage;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xra implements psb {
    public final psb a;
    public final psb b;

    public xra(psb psbVar, psb psbVar2) {
        psbVar2.getClass();
        this.a = psbVar;
        this.b = psbVar2;
    }

    @Override // defpackage.psb
    public final int a(xe2 xe2Var) {
        xe2Var.getClass();
        return Math.max(this.a.a(xe2Var), this.b.a(xe2Var));
    }

    @Override // defpackage.psb
    public final int b(xe2 xe2Var, LayoutDirection layoutDirection) {
        xe2Var.getClass();
        layoutDirection.getClass();
        return Math.max(this.a.b(xe2Var, layoutDirection), this.b.b(xe2Var, layoutDirection));
    }

    @Override // defpackage.psb
    public final int c(xe2 xe2Var) {
        xe2Var.getClass();
        return Math.max(this.a.c(xe2Var), this.b.c(xe2Var));
    }

    @Override // defpackage.psb
    public final int d(xe2 xe2Var, LayoutDirection layoutDirection) {
        xe2Var.getClass();
        layoutDirection.getClass();
        return Math.max(this.a.d(xe2Var, layoutDirection), this.b.d(xe2Var, layoutDirection));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xra)) {
            return false;
        }
        xra xraVar = (xra) obj;
        return xraVar.a.equals(this.a) && Intrinsics.b(xraVar.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + ')';
    }
}
