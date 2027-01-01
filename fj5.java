package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class fj5 {
    public static final ej5 d = new ej5(new kj5(false, false, false, false, false, true, "    ", "type", true, ClassDiscriminatorMode.POLYMORPHIC), oc9.a);
    public final kj5 a;
    public final oc2 b;
    public final wt9 c = new wt9(17);

    public fj5(kj5 kj5Var, oc2 oc2Var) {
        this.a = kj5Var;
        this.b = oc2Var;
    }

    public final Object a(String str, KSerializer kSerializer) {
        kSerializer.getClass();
        str.getClass();
        ry9 ry9Var = new ry9(str);
        Object objZ = new ky9(this, WriteMode.OBJ, ry9Var, kSerializer.getDescriptor(), null).z(kSerializer);
        ry9Var.o();
        return objZ;
    }

    public final String b(KSerializer kSerializer, Object obj) {
        kSerializer.getClass();
        m10 m10Var = new m10(9, false);
        m10Var.c = y41.c.g(128);
        try {
            n39.i(this, m10Var, kSerializer, obj);
            return m10Var.toString();
        } finally {
            y41 y41Var = y41.c;
            char[] cArr = (char[]) m10Var.c;
            y41Var.getClass();
            cArr.getClass();
            y41Var.f(cArr);
        }
    }
}
