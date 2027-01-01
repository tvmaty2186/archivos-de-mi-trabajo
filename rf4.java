package defpackage;

import android.os.Parcelable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rf4 {
    public List a;
    public Parcelable b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rf4)) {
            return false;
        }
        rf4 rf4Var = (rf4) obj;
        return Intrinsics.b(this.a, rf4Var.a) && Intrinsics.b(this.b, rf4Var.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Parcelable parcelable = this.b;
        return iHashCode + (parcelable != null ? parcelable.hashCode() : 0);
    }

    public final String toString() {
        return "HallRankCacheBean(books=" + this.a + ", state=" + this.b + ")";
    }
}
