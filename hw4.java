package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hw4 {
    public final LinkedHashMap a;
    public final long b;
    public final JSONArray c;

    public hw4(LinkedHashMap linkedHashMap, long j, JSONArray jSONArray) {
        this.a = linkedHashMap;
        this.b = j;
        this.c = jSONArray;
    }

    public final Map a() {
        return this.a;
    }

    public final long b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hw4)) {
            return false;
        }
        hw4 hw4Var = (hw4) obj;
        return this.a.equals(hw4Var.a) && this.b == hw4Var.b && this.c.equals(hw4Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + y02.c(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "Allocation(binaries=" + this.a + ", logBytes=" + this.b + ", manifest=" + this.c + ')';
    }
}
