package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface kl1 {
    void B(SerialDescriptor serialDescriptor, int i2, float f);

    void C(int i2, int i3, SerialDescriptor serialDescriptor);

    void E(j68 j68Var, int i2, char c);

    void F(SerialDescriptor serialDescriptor, int i2, double d);

    void c(SerialDescriptor serialDescriptor);

    void e(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj);

    void g(j68 j68Var, int i2, byte b);

    void h(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj);

    void n(SerialDescriptor serialDescriptor, int i2, boolean z);

    void o(SerialDescriptor serialDescriptor, int i2, String str);

    void s(SerialDescriptor serialDescriptor, int i2, long j);

    void v(j68 j68Var, int i2, short s);

    Encoder y(j68 j68Var, int i2);

    default boolean z(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return true;
    }
}
