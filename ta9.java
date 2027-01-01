package defpackage;

import androidx.compose.ui.semantics.f;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ta9 implements za9, Iterable, bl5 {
    public final LinkedHashMap a = new LinkedHashMap();
    public boolean b;
    public boolean c;

    public final boolean b(f fVar) {
        fVar.getClass();
        return this.a.containsKey(fVar);
    }

    public final Object c(f fVar) {
        fVar.getClass();
        Object obj = this.a.get(fVar);
        if (obj != null) {
            return obj;
        }
        o52.k("Key not present: ", fVar, " - consider getOrElse or getOrNull");
        return null;
    }

    public final void e(f fVar, Object obj) {
        fVar.getClass();
        this.a.put(fVar, obj);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ta9)) {
            return false;
        }
        ta9 ta9Var = (ta9) obj;
        return Intrinsics.b(this.a, ta9Var.a) && this.b == ta9Var.b && this.c == ta9Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + qub.a(this.a.hashCode() * 31, 31, this.b);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.a.entrySet().iterator();
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.b) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.c) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        for (Map.Entry entry : this.a.entrySet()) {
            f fVar = (f) entry.getKey();
            Object value = entry.getValue();
            sb.append(str);
            sb.append(fVar.a);
            sb.append(" : ");
            sb.append(value);
            str = ", ";
        }
        return jna.d0(this) + "{ " + ((Object) sb) + " }";
    }
}
