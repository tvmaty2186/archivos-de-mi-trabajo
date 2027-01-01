package defpackage;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.e;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mza implements psb {
    public final String a;
    public final ParcelableSnapshotMutableState b;

    public mza(az4 az4Var, String str) {
        this.a = str;
        this.b = e.f(az4Var, ck6.e);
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

    public final az4 e() {
        return (az4) this.b.getValue();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mza) {
            return Intrinsics.b(e(), ((mza) obj).e());
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append("(left=");
        sb.append(e().a);
        sb.append(", top=");
        sb.append(e().b);
        sb.append(", right=");
        sb.append(e().c);
        sb.append(", bottom=");
        return v10.g(sb, e().d, ')');
    }
}
