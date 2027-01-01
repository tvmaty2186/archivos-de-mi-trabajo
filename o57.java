package defpackage;

import com.newleaf.app.android.victor.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o57 {
    public final String a;
    public final Integer b;

    public o57(String str, int i2) {
        str = (i2 & 1) != 0 ? ji1.o(R.string.no_more_hint) : str;
        Integer numValueOf = Integer.valueOf(ji1.g(R.color.texticon_tertiary));
        this.a = str;
        this.b = numValueOf;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o57)) {
            return false;
        }
        o57 o57Var = (o57) obj;
        return Intrinsics.b(this.a, o57Var.a) && Intrinsics.b(this.b, o57Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "NoMoreDataType(hint=" + this.a + ", textColor=" + this.b + ")";
    }
}
