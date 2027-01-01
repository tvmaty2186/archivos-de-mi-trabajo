package defpackage;

import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class rj5 {
    public static final zx4 a;

    static {
        mq5.U(py9.a);
        a = lu0.b("kotlinx.serialization.json.JsonUnquotedLiteral", uy9.a);
    }

    public static final d a(Boolean bool) {
        return bool == null ? JsonNull.INSTANCE : new zj5(bool, false, null);
    }

    public static final d b(Number number) {
        return number == null ? JsonNull.INSTANCE : new zj5(number, false, null);
    }

    public static final d c(String str) {
        return str == null ? JsonNull.INSTANCE : new zj5(str, true, null);
    }

    public static final void d(String str, b bVar) {
        throw new IllegalArgumentException("Element " + wq8.a(bVar.getClass()) + " is not a " + str);
    }

    public static final d e(b bVar) {
        bVar.getClass();
        d dVar = bVar instanceof d ? (d) bVar : null;
        if (dVar != null) {
            return dVar;
        }
        d("JsonPrimitive", bVar);
        throw null;
    }

    public static final long f(d dVar) {
        ry9 ry9Var = new ry9(dVar.b());
        long jI = ry9Var.i();
        if (ry9Var.f() == 10) {
            return jI;
        }
        int i2 = ry9Var.b;
        int i3 = i2 - 1;
        String str = ry9Var.f;
        b1.q(ry9Var, yz0.h("Expected input to contain a single valid number, but got '", (i2 == str.length() || i3 < 0) ? "EOF" : String.valueOf(str.charAt(i3)), "' after it"), i3, null, 4);
        throw null;
    }
}
