package defpackage;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class sd3 implements psb {
    public final psb a;
    public final psb b;

    public sd3(psb psbVar, psb psbVar2) {
        psbVar.getClass();
        this.a = psbVar;
        this.b = psbVar2;
    }

    @Override // defpackage.psb
    public final int a(xe2 xe2Var) {
        xe2Var.getClass();
        int iA = this.a.a(xe2Var) - this.b.a(xe2Var);
        if (iA < 0) {
            return 0;
        }
        return iA;
    }

    @Override // defpackage.psb
    public final int b(xe2 xe2Var, LayoutDirection layoutDirection) {
        xe2Var.getClass();
        layoutDirection.getClass();
        int iB = this.a.b(xe2Var, layoutDirection) - this.b.b(xe2Var, layoutDirection);
        if (iB < 0) {
            return 0;
        }
        return iB;
    }

    @Override // defpackage.psb
    public final int c(xe2 xe2Var) {
        xe2Var.getClass();
        int iC = this.a.c(xe2Var) - this.b.c(xe2Var);
        if (iC < 0) {
            return 0;
        }
        return iC;
    }

    @Override // defpackage.psb
    public final int d(xe2 xe2Var, LayoutDirection layoutDirection) {
        xe2Var.getClass();
        layoutDirection.getClass();
        int iD = this.a.d(xe2Var, layoutDirection) - this.b.d(xe2Var, layoutDirection);
        if (iD < 0) {
            return 0;
        }
        return iD;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sd3)) {
            return false;
        }
        sd3 sd3Var = (sd3) obj;
        return Intrinsics.b(sd3Var.a, this.a) && sd3Var.b.equals(this.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "(" + this.a + " - " + this.b + ')';
    }
}
