package defpackage;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jd8 {
    public final HashMap a = new HashMap();
    public yt9 b = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jd8)) {
            return false;
        }
        jd8 jd8Var = (jd8) obj;
        return Intrinsics.b(this.a, jd8Var.a) && Intrinsics.b(this.b, jd8Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        yt9 yt9Var = this.b;
        return iHashCode + (yt9Var == null ? 0 : yt9Var.hashCode());
    }

    public final String toString() {
        return "PvCache(pvHashMap=" + this.a + ", delayJob=" + this.b + ")";
    }
}
