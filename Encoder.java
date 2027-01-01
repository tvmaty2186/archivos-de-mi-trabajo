package kotlinx.serialization.encoding;

import defpackage.kl1;
import defpackage.oc2;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface Encoder {
    void A();

    void D(char c);

    oc2 a();

    kl1 b(SerialDescriptor serialDescriptor);

    void f(byte b);

    void i(SerialDescriptor serialDescriptor, int i2);

    Encoder j(SerialDescriptor serialDescriptor);

    void k(short s);

    void l(boolean z);

    void m(float f);

    void q(int i2);

    default kl1 r(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return b(serialDescriptor);
    }

    void t(String str);

    void u(double d);

    default void w(KSerializer kSerializer, Object obj) {
        kSerializer.getClass();
        kSerializer.serialize(this, obj);
    }

    void x(long j);
}
