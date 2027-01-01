package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class t41 {
    public static final s41 b = new s41();
    public final Object a;

    public static final Object a(Object obj) {
        if (obj instanceof s41) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t41) {
            return Intrinsics.b(this.a, ((t41) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof r41) {
            return ((r41) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
