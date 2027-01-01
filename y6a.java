package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class y6a {
    public final String a;
    public final boolean b;
    public final List c;
    public final List d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    public y6a(String str, List list, List list2, boolean z) {
        str.getClass();
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = z;
        this.c = list;
        this.d = list2;
        List arrayList = list2;
        if (arrayList.isEmpty()) {
            int size = list.size();
            arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add("ASC");
            }
        }
        this.d = (List) arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y6a) {
            y6a y6aVar = (y6a) obj;
            String str = y6aVar.a;
            if (this.b == y6aVar.b && Intrinsics.b(this.c, y6aVar.c) && Intrinsics.b(this.d, y6aVar.d)) {
                String str2 = this.a;
                return d.y(str2, "index_", false) ? d.y(str, "index_", false) : str2.equals(str);
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        return this.d.hashCode() + dv9.a((((d.y(str, "index_", false) ? -1184239155 : str.hashCode()) * 31) + (this.b ? 1 : 0)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |Index {\n            |   name = '");
        sb.append(this.a);
        sb.append("',\n            |   unique = '");
        sb.append(this.b);
        sb.append("',\n            |   columns = {");
        zy9.b(CollectionsKt.U(this.c, ",", null, null, null, 62));
        zy9.b("},");
        Unit unit = Unit.a;
        sb.append(unit);
        sb.append("\n            |   orders = {");
        zy9.b(CollectionsKt.U(this.d, ",", null, null, null, 62));
        zy9.b(" }");
        sb.append(unit);
        sb.append("\n            |}\n        ");
        return zy9.b(zy9.d(sb.toString()));
    }
}
