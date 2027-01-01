package com.vungle.ads.internal.model;

import defpackage.h05;
import defpackage.hya;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.uy9;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x2 implements w64 {
    public static final x2 a;
    public static final /* synthetic */ j18 b;

    static {
        x2 x2Var = new x2();
        a = x2Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.DeviceNode", x2Var, 11);
        j18Var.j("make", false);
        j18Var.j("model", false);
        j18Var.j("osv", false);
        j18Var.j("carrier", true);
        j18Var.j("os", false);
        j18Var.j("w", false);
        j18Var.j("h", false);
        j18Var.j("ua", true);
        j18Var.j("ifa", true);
        j18Var.j("lmt", true);
        j18Var.j("ext", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        KSerializer kSerializerE = mq5.E(uy9Var);
        h05 h05Var = h05.a;
        return new KSerializer[]{uy9Var, uy9Var, uy9Var, kSerializerE, uy9Var, h05Var, h05Var, mq5.E(uy9Var), mq5.E(uy9Var), mq5.E(h05Var), mq5.E(z2.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        Object obj = null;
        boolean z = true;
        int i2 = 0;
        int iH = 0;
        int iH2 = 0;
        Object objB = null;
        Object objB2 = null;
        Object objB3 = null;
        Object objB4 = null;
        Object objB5 = null;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        String strJ4 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            switch (iT) {
                case -1:
                    z = false;
                    continue;
                case 0:
                    strJ = jl1VarB.j(j18Var, 0);
                    i2 |= 1;
                    break;
                case 1:
                    strJ2 = jl1VarB.j(j18Var, 1);
                    i2 |= 2;
                    break;
                case 2:
                    strJ3 = jl1VarB.j(j18Var, 2);
                    i2 |= 4;
                    break;
                case 3:
                    objB5 = jl1VarB.B(j18Var, 3, uy9.a, objB5);
                    i2 |= 8;
                    break;
                case 4:
                    strJ4 = jl1VarB.j(j18Var, 4);
                    i2 |= 16;
                    break;
                case 5:
                    iH = jl1VarB.h(j18Var, 5);
                    i2 |= 32;
                    break;
                case 6:
                    iH2 = jl1VarB.h(j18Var, 6);
                    i2 |= 64;
                    break;
                case 7:
                    objB4 = jl1VarB.B(j18Var, 7, uy9.a, objB4);
                    i2 |= 128;
                    break;
                case 8:
                    objB3 = jl1VarB.B(j18Var, 8, uy9.a, objB3);
                    i2 |= 256;
                    break;
                case 9:
                    objB2 = jl1VarB.B(j18Var, 9, h05.a, objB2);
                    i2 |= 512;
                    break;
                case 10:
                    objB = jl1VarB.B(j18Var, 10, z2.a, objB);
                    i2 |= 1024;
                    break;
                default:
                    j2b.d(iT);
                    return obj;
            }
            obj = null;
        }
        jl1VarB.c(j18Var);
        return new c3(i2, strJ, strJ2, strJ3, (String) objB5, strJ4, iH, iH2, (String) objB4, (String) objB3, (Integer) objB2, (b3) objB);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        c3 c3Var = (c3) obj;
        encoder.getClass();
        c3Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        c3.a(c3Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
