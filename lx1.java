package defpackage;

import com.newleaf.app.android.victor.player.bean.CurrentVipInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lx1 {
    public String a;
    public CurrentVipInfo b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lx1)) {
            return false;
        }
        lx1 lx1Var = (lx1) obj;
        return Intrinsics.b(this.a, lx1Var.a) && Intrinsics.b(this.b, lx1Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "CurrentVipModel(title=" + this.a + ", currentVip=" + this.b + ")";
    }
}
