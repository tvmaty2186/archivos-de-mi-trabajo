package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qz7 extends r34 {
    public final sp4 m;
    public final String n;

    public qz7(sp4 sp4Var, String str) {
        this.m = sp4Var;
        this.n = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qz7)) {
            return false;
        }
        qz7 qz7Var = (qz7) obj;
        return Intrinsics.b(this.m, qz7Var.m) && Intrinsics.b(this.n, qz7Var.n);
    }

    public final int hashCode() {
        sp4 sp4Var = this.m;
        int iHashCode = (sp4Var == null ? 0 : sp4Var.hashCode()) * 31;
        String str = this.n;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "PlayingDetailDesModel(playletEntity=" + this.m + ", seriesName=" + this.n + ")";
    }
}
