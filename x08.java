package defpackage;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class x08 extends r34 {
    public final ObservableArrayList m;
    public final int n;
    public final String o;

    public x08(ObservableArrayList observableArrayList, int i2, String str) {
        this.m = observableArrayList;
        this.n = i2;
        this.o = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x08)) {
            return false;
        }
        x08 x08Var = (x08) obj;
        return this.m.equals(x08Var.m) && this.n == x08Var.n && Intrinsics.b(this.o, x08Var.o);
    }

    public final int hashCode() {
        int iD = ij6.d(this.n, this.m.hashCode() * 31, 31);
        String str = this.o;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayingDetailSeriesBookAllModel(list=");
        sb.append(this.m);
        sb.append(", count=");
        sb.append(this.n);
        sb.append(", name=");
        return dv9.l(sb, this.o, ")");
    }
}
