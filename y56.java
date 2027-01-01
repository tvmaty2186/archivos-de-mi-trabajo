package defpackage;

import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.text.StringsKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class y56 implements KSerializer {
    public final KSerializer a;
    public final KSerializer b;
    public final /* synthetic */ int c;
    public final yb9 d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y56(KSerializer kSerializer, KSerializer kSerializer2, int i2) {
        this(kSerializer, kSerializer2, (byte) 0);
        this.c = i2;
        switch (i2) {
            case 1:
                this(kSerializer, kSerializer2, (byte) 0);
                SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[0];
                if (StringsKt.V("kotlin.Pair")) {
                    zg0.p("Blank serial names are prohibited");
                    throw null;
                }
                d81 d81Var = new d81("kotlin.Pair");
                d81.a(d81Var, "first", kSerializer.getDescriptor());
                d81.a(d81Var, "second", kSerializer2.getDescriptor());
                Unit unit = Unit.a;
                this.d = new yb9("kotlin.Pair", pz9.r, d81Var.c.size(), oz.N(serialDescriptorArr), d81Var);
                return;
            default:
                this.d = w34.i("kotlin.collections.Map.Entry", pz9.t, new SerialDescriptor[0], new h63(19, kSerializer, kSerializer2));
                return;
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        Object x56Var;
        SerialDescriptor descriptor = getDescriptor();
        jl1 jl1VarB = decoder.b(descriptor);
        Object obj = f6c.f;
        Object objD = obj;
        Object objD2 = objD;
        while (true) {
            int iT = jl1VarB.t(getDescriptor());
            if (iT == -1) {
                if (objD == obj) {
                    throw new SerializationException("Element 'key' is missing");
                }
                if (objD2 == obj) {
                    throw new SerializationException("Element 'value' is missing");
                }
                switch (this.c) {
                    case 0:
                        x56Var = new x56(objD, objD2);
                        break;
                    default:
                        x56Var = new Pair(objD, objD2);
                        break;
                }
                jl1VarB.c(descriptor);
                return x56Var;
            }
            if (iT == 0) {
                objD = jl1VarB.D(getDescriptor(), 0, this.a, null);
            } else {
                if (iT != 1) {
                    throw new SerializationException(dv9.h("Invalid index: ", iT));
                }
                objD2 = jl1VarB.D(getDescriptor(), 1, this.b, null);
            }
        }
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        switch (this.c) {
            case 0:
                break;
        }
        return this.d;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Object key;
        Object value;
        kl1 kl1VarB = encoder.b(getDescriptor());
        SerialDescriptor descriptor = getDescriptor();
        KSerializer kSerializer = this.a;
        int i2 = this.c;
        switch (i2) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                key = entry.getKey();
                break;
            default:
                Pair pair = (Pair) obj;
                pair.getClass();
                key = pair.getFirst();
                break;
        }
        kl1VarB.e(descriptor, 0, kSerializer, key);
        SerialDescriptor descriptor2 = getDescriptor();
        KSerializer kSerializer2 = this.b;
        switch (i2) {
            case 0:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                value = entry2.getValue();
                break;
            default:
                Pair pair2 = (Pair) obj;
                pair2.getClass();
                value = pair2.getSecond();
                break;
        }
        kl1VarB.e(descriptor2, 1, kSerializer2, value);
        kl1VarB.c(getDescriptor());
    }

    public y56(KSerializer kSerializer, KSerializer kSerializer2, byte b) {
        this.a = kSerializer;
        this.b = kSerializer2;
    }
}
