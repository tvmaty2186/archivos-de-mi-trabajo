package defpackage;

import com.newleaf.app.android.victor.player.bean.Cast;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k08 {
    public final Cast a;
    public final int b;
    public final List c;

    public k08(Cast cast, int i2, List list) {
        this.a = cast;
        this.b = i2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k08)) {
            return false;
        }
        k08 k08Var = (k08) obj;
        return this.a.equals(k08Var.a) && this.b == k08Var.b && this.c.equals(k08Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ij6.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayingDetailSameCastModel(cast=");
        sb.append(this.a);
        sb.append(", openSeeAll=");
        sb.append(this.b);
        sb.append(", list=");
        return dv9.m(sb, this.c, ")");
    }
}
