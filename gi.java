package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class gi {
    public final hi a;
    public final long b;

    public gi(hi hiVar, long j) {
        this.a = hiVar;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gi)) {
            return false;
        }
        gi giVar = (gi) obj;
        return Intrinsics.b(this.a, giVar.a) && this.b == giVar.b;
    }

    public final int hashCode() {
        hi hiVar = this.a;
        return Long.hashCode(this.b) + ((hiVar == null ? 0 : hiVar.hashCode()) * 31);
    }

    public final String toString() {
        return "AlgorithmAdCacheSnapshot(cache=" + this.a + ", generation=" + this.b + ")";
    }
}
