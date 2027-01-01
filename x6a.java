package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class x6a {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final List e;

    public x6a(String str, String str2, String str3, List list, List list2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        list.getClass();
        list2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x6a)) {
            return false;
        }
        x6a x6aVar = (x6a) obj;
        if (Intrinsics.b(this.a, x6aVar.a) && Intrinsics.b(this.b, x6aVar.b) && Intrinsics.b(this.c, x6aVar.c) && Intrinsics.b(this.d, x6aVar.d)) {
            return Intrinsics.b(this.e, x6aVar.e);
        }
        return false;
    }

    public final int hashCode() {
        return this.e.hashCode() + dv9.a(y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |ForeignKey {\n            |   referenceTable = '");
        sb.append(this.a);
        sb.append("',\n            |   onDelete = '");
        sb.append(this.b);
        sb.append("',\n            |   onUpdate = '");
        sb.append(this.c);
        sb.append("',\n            |   columnNames = {");
        zy9.b(CollectionsKt.U(CollectionsKt.h0(this.d), ",", null, null, null, 62));
        zy9.b("},");
        Unit unit = Unit.a;
        sb.append(unit);
        sb.append("\n            |   referenceColumnNames = {");
        zy9.b(CollectionsKt.U(CollectionsKt.h0(this.e), ",", null, null, null, 62));
        zy9.b(" }");
        sb.append(unit);
        sb.append("\n            |}\n        ");
        return zy9.b(zy9.d(sb.toString()));
    }
}
