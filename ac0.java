package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ac0 {
    public final int a;
    public final Integer b;
    public final int c;

    public ac0(int i2, int i3, Integer num) {
        this.a = i2;
        this.b = num;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ac0)) {
            return false;
        }
        ac0 ac0Var = (ac0) obj;
        return this.a == ac0Var.a && Intrinsics.b(this.b, ac0Var.b) && this.c == ac0Var.c;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        return Integer.hashCode(this.c) + ((iHashCode + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BalanceBeanV2(episodePrice=");
        sb.append(this.a);
        sb.append(", origEpisodePrice=");
        sb.append(this.b);
        sb.append(", bookType=");
        return js1.k(sb, ")", this.c);
    }

    public /* synthetic */ ac0(int i2, int i3) {
        this(i2, i3, 0);
    }
}
