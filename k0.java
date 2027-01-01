package defpackage;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class k0 implements KSerializer {
    public abstract Object a();

    public abstract int b(Object obj);

    public abstract Iterator c(Object obj);

    public abstract int d(Object obj);

    @Override // kotlinx.serialization.KSerializer
    public Object deserialize(Decoder decoder) {
        return e(decoder);
    }

    public final Object e(Decoder decoder) {
        Object objA = a();
        int iB = b(objA);
        jl1 jl1VarB = decoder.b(getDescriptor());
        while (true) {
            int iT = jl1VarB.t(getDescriptor());
            if (iT == -1) {
                jl1VarB.c(getDescriptor());
                return h(objA);
            }
            f(jl1VarB, iT + iB, objA);
        }
    }

    public abstract void f(jl1 jl1Var, int i2, Object obj);

    public abstract Object g(Object obj);

    public abstract Object h(Object obj);
}
