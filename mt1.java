package defpackage;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class mt1 {
    public static final mt1 c;
    public final List a;
    public final List b;

    static {
        EmptyList emptyList = EmptyList.INSTANCE;
        c = new mt1(emptyList, emptyList);
    }

    public mt1(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.a = list;
        this.b = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mt1)) {
            return false;
        }
        mt1 mt1Var = (mt1) obj;
        return Intrinsics.b(this.a, mt1Var.a) && Intrinsics.b(this.b, mt1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CpuInfo(commonInfo=");
        sb.append(this.a);
        sb.append(", perProcessorInfo=");
        return jl5.k(sb, this.b, ')');
    }
}
