package defpackage;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class kn5 {
    public final LinkedHashMap a;
    public final String b;

    public kn5(String str, LinkedHashMap linkedHashMap) {
        str.getClass();
        this.a = linkedHashMap;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kn5)) {
            return false;
        }
        kn5 kn5Var = (kn5) obj;
        return this.a.equals(kn5Var.a) && Intrinsics.b(this.b, kn5Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LagThreadSnapshotResult(threads=");
        sb.append(this.a);
        sb.append(", status=");
        return ij6.i(')', this.b, sb);
    }
}
