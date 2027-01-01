package defpackage;

import java.util.Map;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class m7a {
    public static final m7a b = new m7a(b.d());
    public final Map a;

    public m7a(Map map) {
        this.a = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m7a) {
            return Intrinsics.b(this.a, ((m7a) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return jl5.l(new StringBuilder("Tags(tags="), this.a, ')');
    }
}
