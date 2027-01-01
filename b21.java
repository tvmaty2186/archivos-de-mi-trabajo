package defpackage;

import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b21 {
    public final boolean a;
    public final DiscoverCategoryInfo b;
    public ArrayList c;
    public z11 d;
    public final List e;

    public b21(boolean z, DiscoverCategoryInfo discoverCategoryInfo, int i2) {
        discoverCategoryInfo = (i2 & 2) != 0 ? null : discoverCategoryInfo;
        ArrayList arrayList = new ArrayList();
        this.a = z;
        this.b = discoverCategoryInfo;
        this.c = null;
        this.d = null;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b21)) {
            return false;
        }
        b21 b21Var = (b21) obj;
        return this.a == b21Var.a && Intrinsics.b(this.b, b21Var.b) && Intrinsics.b(this.c, b21Var.c) && Intrinsics.b(this.d, b21Var.d) && Intrinsics.b(this.e, b21Var.e);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        DiscoverCategoryInfo discoverCategoryInfo = this.b;
        int iHashCode2 = (iHashCode + (discoverCategoryInfo == null ? 0 : discoverCategoryInfo.hashCode())) * 31;
        ArrayList arrayList = this.c;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        z11 z11Var = this.d;
        return this.e.hashCode() + ((iHashCode3 + (z11Var != null ? z11Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        ArrayList arrayList = this.c;
        z11 z11Var = this.d;
        StringBuilder sb = new StringBuilder("ItemGroup(isSort=");
        sb.append(this.a);
        sb.append(", data=");
        sb.append(this.b);
        sb.append(", items=");
        sb.append(arrayList);
        sb.append(", checkItemData=");
        sb.append(z11Var);
        sb.append(", checkItemDataList=");
        return dv9.m(sb, this.e, ")");
    }
}
