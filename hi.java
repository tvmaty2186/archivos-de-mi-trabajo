package defpackage;

import com.newleaf.app.android.victor.player.bean.InsertAdStrategyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class hi {
    public final InsertAdStrategyList a;
    public int b;
    public String c;

    public hi(InsertAdStrategyList insertAdStrategyList, int i2, String str) {
        insertAdStrategyList.getClass();
        this.a = insertAdStrategyList;
        this.b = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hi)) {
            return false;
        }
        hi hiVar = (hi) obj;
        return Intrinsics.b(this.a, hiVar.a) && this.b == hiVar.b && Intrinsics.b(this.c, hiVar.c);
    }

    public final int hashCode() {
        int iD = ij6.d(this.b, this.a.hashCode() * 31, 31);
        String str = this.c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        int i2 = this.b;
        String str = this.c;
        StringBuilder sb = new StringBuilder("AlgorithmAdStrategyCache(config=");
        sb.append(this.a);
        sb.append(", nextIndex=");
        sb.append(i2);
        sb.append(", nextStrategyId=");
        return dv9.l(sb, str, ")");
    }
}
