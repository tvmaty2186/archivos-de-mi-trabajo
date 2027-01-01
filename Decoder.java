package kotlinx.serialization.encoding;

import defpackage.jl1;
import defpackage.oc2;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface Decoder {
    boolean A();

    byte E();

    oc2 a();

    jl1 b(SerialDescriptor serialDescriptor);

    long i();

    short k();

    double l();

    char m();

    String o();

    int p(SerialDescriptor serialDescriptor);

    int s();

    Decoder u(SerialDescriptor serialDescriptor);

    float v();

    boolean x();

    default Object z(KSerializer kSerializer) {
        kSerializer.getClass();
        return kSerializer.deserialize(this);
    }
}
