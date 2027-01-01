package defpackage;

import kotlin.Triple;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class yka implements KSerializer {
    public final KSerializer a;
    public final KSerializer b;
    public final KSerializer c;
    public final yb9 d = w34.h("kotlin.Triple", new SerialDescriptor[0], new l7a(this, 1));

    public yka(KSerializer kSerializer, KSerializer kSerializer2, KSerializer kSerializer3) {
        this.a = kSerializer;
        this.b = kSerializer2;
        this.c = kSerializer3;
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        yb9 yb9Var = this.d;
        jl1 jl1VarB = decoder.b(yb9Var);
        Object obj = f6c.f;
        Object objD = obj;
        Object objD2 = objD;
        Object objD3 = objD2;
        while (true) {
            int iT = jl1VarB.t(yb9Var);
            if (iT == -1) {
                jl1VarB.c(yb9Var);
                if (objD == obj) {
                    throw new SerializationException("Element 'first' is missing");
                }
                if (objD2 == obj) {
                    throw new SerializationException("Element 'second' is missing");
                }
                if (objD3 != obj) {
                    return new Triple(objD, objD2, objD3);
                }
                throw new SerializationException("Element 'third' is missing");
            }
            if (iT == 0) {
                objD = jl1VarB.D(yb9Var, 0, this.a, null);
            } else if (iT == 1) {
                objD2 = jl1VarB.D(yb9Var, 1, this.b, null);
            } else {
                if (iT != 2) {
                    throw new SerializationException(dv9.h("Unexpected index ", iT));
                }
                objD3 = jl1VarB.D(yb9Var, 2, this.c, null);
            }
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return this.d;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Triple triple = (Triple) obj;
        triple.getClass();
        yb9 yb9Var = this.d;
        kl1 kl1VarB = encoder.b(yb9Var);
        kl1VarB.e(yb9Var, 0, this.a, triple.getFirst());
        kl1VarB.e(yb9Var, 1, this.b, triple.getSecond());
        kl1VarB.e(yb9Var, 2, this.c, triple.getThird());
        kl1VarB.c(yb9Var);
    }
}
