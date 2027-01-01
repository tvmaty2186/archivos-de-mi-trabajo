package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class hj5 implements KSerializer {
    public static final hj5 a = new hj5();
    public static final gj5 b = gj5.b;

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        yk7.g(decoder);
        return new a((List) new ly(sj5.a, 0).e(decoder));
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        a aVar = (a) obj;
        aVar.getClass();
        yk7.h(encoder);
        sj5 sj5Var = sj5.a;
        SerialDescriptor descriptor = sj5Var.getDescriptor();
        descriptor.getClass();
        ey eyVar = new ey(descriptor, 1);
        int size = aVar.size();
        kl1 kl1VarR = encoder.r(eyVar);
        Iterator<b> it = aVar.iterator();
        for (int i2 = 0; i2 < size; i2++) {
            kl1VarR.e(eyVar, i2, sj5Var, it.next());
        }
        kl1VarR.c(eyVar);
    }
}
