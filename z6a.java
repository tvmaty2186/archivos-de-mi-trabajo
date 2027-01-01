package defpackage;

import androidx.sqlite.driver.a;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class z6a {
    public final String a;
    public final Map b;
    public final Set c;
    public final Set d;

    public z6a(String str, Map map, Set set, Set set2) {
        map.getClass();
        set.getClass();
        this.a = str;
        this.b = map;
        this.c = set;
        this.d = set2;
    }

    public static final z6a a(l34 l34Var, String str) {
        return ofa.N(str, new a(l34Var));
    }

    public static final z6a b(String str, g29 g29Var) {
        return ofa.N(str, g29Var);
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z6a)) {
            return false;
        }
        z6a z6aVar = (z6a) obj;
        if (!this.a.equals(z6aVar.a) || !Intrinsics.b(this.b, z6aVar.b) || !Intrinsics.b(this.c, z6aVar.c)) {
            return false;
        }
        Set set2 = this.d;
        if (set2 == null || (set = z6aVar.d) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.c.hashCode() + dv9.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        Collection collectionI0;
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = '");
        sb.append(this.a);
        sb.append("',\n            |    columns = {");
        sb.append(jna.u(CollectionsKt.i0(this.b.values(), new c79(2))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(jna.u(this.c));
        sb.append("\n            |    indices = {");
        Set set = this.d;
        if (set == null || (collectionI0 = CollectionsKt.i0(set, new c79(3))) == null) {
            collectionI0 = EmptyList.INSTANCE;
        }
        sb.append(jna.u(collectionI0));
        sb.append("\n            |}\n        ");
        return zy9.d(sb.toString());
    }
}
