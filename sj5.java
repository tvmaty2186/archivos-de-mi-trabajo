package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class sj5 implements KSerializer {
    public static final sj5 a = new sj5();
    public static final yb9 b = w34.i("kotlinx.serialization.json.JsonElement", p28.s, new SerialDescriptor[0], new c35(2));

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return yk7.g(decoder).r();
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        b bVar = (b) obj;
        bVar.getClass();
        yk7.h(encoder);
        if (bVar instanceof d) {
            encoder.w(mk5.a, bVar);
            return;
        }
        if (bVar instanceof c) {
            encoder.w(fk5.a, bVar);
        } else if (bVar instanceof a) {
            encoder.w(hj5.a, bVar);
        } else {
            l2c.g();
        }
    }
}
