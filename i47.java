package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i47 {
    public final List a;
    public final List b;

    public i47(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.a = list;
        this.b = list2;
    }

    public static i47 a(i47 i47Var, List list, List list2, int i2) {
        if ((i2 & 1) != 0) {
            list = i47Var.a;
        }
        if ((i2 & 2) != 0) {
            list2 = i47Var.b;
        }
        i47Var.getClass();
        list.getClass();
        list2.getClass();
        return new i47(list, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i47)) {
            return false;
        }
        i47 i47Var = (i47) obj;
        return Intrinsics.b(this.a, i47Var.a) && Intrinsics.b(this.b, i47Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "IaaPanelDisplayPlan(vipList=" + this.a + ", iapList=" + this.b + ")";
    }
}
