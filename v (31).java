package com.moloco.sdk.internal.ortb.model;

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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class v implements w64 {
    public static final v a;
    public static final j18 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return d1.a;
        }
    }

    static {
        v vVar = new v();
        a = vVar;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.BannerClickMetaData", vVar, 2);
        j18Var.j("click_tracking", true);
        j18Var.j("click_through", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        return new KSerializer[]{mq5.E(uy9Var), mq5.E(uy9Var)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                str = (String) jl1VarB.B(j18Var, 0, uy9.a, str);
                i2 |= 1;
            } else {
                if (iT != 1) {
                    j2b.d(iT);
                    return null;
                }
                str2 = (String) jl1VarB.B(j18Var, 1, uy9.a, str2);
                i2 |= 2;
            }
        }
        jl1VarB.c(j18Var);
        return new x(i2, str, str2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        x xVar = (x) obj;
        xVar.getClass();
        String str = xVar.b;
        String str2 = xVar.a;
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        if (kl1VarB.z(j18Var) || str2 != null) {
            kl1VarB.h(j18Var, 0, uy9.a, str2);
        }
        if (kl1VarB.z(j18Var) || str != null) {
            kl1VarB.h(j18Var, 1, uy9.a, str);
        }
        kl1VarB.c(j18Var);
    }
}
