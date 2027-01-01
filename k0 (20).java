package com.vungle.ads.internal.model;

import com.tapjoy.TJAdUnitConstants;
import defpackage.hya;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.uy9;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k0 implements w64 {
    public static final k0 a;
    public static final /* synthetic */ j18 b;

    static {
        k0 k0Var = new k0();
        a = k0Var;
        j18 j18Var = new j18("com.vungle.ads.internal.model.AppNode", k0Var, 3);
        j18Var.j(TJAdUnitConstants.String.BUNDLE, false);
        j18Var.j("ver", false);
        j18Var.j("id", false);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        return new KSerializer[]{uy9Var, uy9Var, uy9Var};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        decoder.getClass();
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        String strJ = null;
        String strJ2 = null;
        String strJ3 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                strJ = jl1VarB.j(j18Var, 0);
                i2 |= 1;
            } else if (iT == 1) {
                strJ2 = jl1VarB.j(j18Var, 1);
                i2 |= 2;
            } else {
                if (iT != 2) {
                    j2b.d(iT);
                    return null;
                }
                strJ3 = jl1VarB.j(j18Var, 2);
                i2 |= 4;
            }
        }
        jl1VarB.c(j18Var);
        return new m0(i2, strJ, strJ2, strJ3);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        m0 m0Var = (m0) obj;
        encoder.getClass();
        m0Var.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        m0.a(m0Var, kl1VarB, j18Var);
        kl1VarB.c(j18Var);
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
