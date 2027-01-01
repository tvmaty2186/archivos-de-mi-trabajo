package defpackage;

import androidx.compose.ui.graphics.painter.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class i00 extends l00 {
    public final a a;
    public final pb3 b;

    public i00(a aVar, pb3 pb3Var) {
        this.a = aVar;
        this.b = pb3Var;
    }

    @Override // defpackage.l00
    public final a a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i00)) {
            return false;
        }
        i00 i00Var = (i00) obj;
        return Intrinsics.b(this.a, i00Var.a) && this.b.equals(i00Var.b);
    }

    public final int hashCode() {
        a aVar = this.a;
        return this.b.hashCode() + ((aVar == null ? 0 : aVar.hashCode()) * 31);
    }

    public final String toString() {
        return "Error(painter=" + this.a + ", result=" + this.b + ')';
    }
}
