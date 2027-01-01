package defpackage;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.e;
import androidx.compose.ui.unit.LayoutDirection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class um implements psb {
    public final int a;
    public final String b;
    public final ParcelableSnapshotMutableState c;
    public final ParcelableSnapshotMutableState d;

    public um(int i2, String str) {
        this.a = i2;
        this.b = str;
        ck6 ck6Var = ck6.e;
        this.c = e.f(wy4.e, ck6Var);
        this.d = e.f(Boolean.TRUE, ck6Var);
    }

    @Override // defpackage.psb
    public final int a(xe2 xe2Var) {
        xe2Var.getClass();
        return e().d;
    }

    @Override // defpackage.psb
    public final int b(xe2 xe2Var, LayoutDirection layoutDirection) {
        xe2Var.getClass();
        layoutDirection.getClass();
        return e().c;
    }

    @Override // defpackage.psb
    public final int c(xe2 xe2Var) {
        xe2Var.getClass();
        return e().b;
    }

    @Override // defpackage.psb
    public final int d(xe2 xe2Var, LayoutDirection layoutDirection) {
        xe2Var.getClass();
        layoutDirection.getClass();
        return e().a;
    }

    public final wy4 e() {
        return (wy4) this.c.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof um) {
            return this.a == ((um) obj).a;
        }
        return false;
    }

    public final void f(ktb ktbVar, int i2) {
        ktbVar.getClass();
        itb itbVar = ktbVar.a;
        int i3 = this.a;
        if (i2 == 0 || (i2 & i3) != 0) {
            wy4 wy4VarF = itbVar.f(i3);
            wy4VarF.getClass();
            this.c.setValue(wy4VarF);
            this.d.setValue(Boolean.valueOf(itbVar.p(i3)));
        }
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b);
        sb.append('(');
        sb.append(e().a);
        sb.append(", ");
        sb.append(e().b);
        sb.append(", ");
        sb.append(e().c);
        sb.append(", ");
        return v10.g(sb, e().d, ')');
    }
}
