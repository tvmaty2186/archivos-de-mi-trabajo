package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface jl1 {
    Object B(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj);

    double C(SerialDescriptor serialDescriptor, int i2);

    Object D(SerialDescriptor serialDescriptor, int i2, KSerializer kSerializer, Object obj);

    oc2 a();

    void c(SerialDescriptor serialDescriptor);

    Decoder e(j68 j68Var, int i2);

    long f(SerialDescriptor serialDescriptor, int i2);

    byte g(j68 j68Var, int i2);

    int h(SerialDescriptor serialDescriptor, int i2);

    String j(SerialDescriptor serialDescriptor, int i2);

    short n(j68 j68Var, int i2);

    char q(j68 j68Var, int i2);

    int t(SerialDescriptor serialDescriptor);

    float w(SerialDescriptor serialDescriptor, int i2);

    boolean y(SerialDescriptor serialDescriptor, int i2);
}
