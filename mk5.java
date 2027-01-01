package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class mk5 implements KSerializer {
    public static final mk5 a = new mk5();
    public static final yb9 b = w34.j("kotlinx.serialization.json.JsonPrimitive", l68.z, new SerialDescriptor[0]);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        b bVarR = yk7.g(decoder).r();
        if (bVarR instanceof d) {
            return (d) bVarR;
        }
        throw in7.g("Unexpected JSON element, expected JsonPrimitive, had " + wq8.a(bVarR.getClass()), bVarR.toString(), -1);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        d dVar = (d) obj;
        dVar.getClass();
        yk7.h(encoder);
        if (dVar instanceof JsonNull) {
            encoder.w(ck5.a, JsonNull.INSTANCE);
        } else {
            encoder.w(ak5.a, (zj5) dVar);
        }
    }
}
