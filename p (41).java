package com.moloco.sdk.internal.ortb.model;

import com.tapjoy.TJAdUnitConstants;
import defpackage.hq0;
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
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class p implements w64 {
    public static final p a;
    public static final j18 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return r0.a;
        }
    }

    static {
        p pVar = new p();
        a = pVar;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.AndroidInline", pVar, 2);
        j18Var.j(TJAdUnitConstants.String.ENABLED, false);
        j18Var.j("url", false);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[]{hq0.a, uy9.a};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        boolean zY = false;
        String strJ = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                zY = jl1VarB.y(j18Var, 0);
                i2 |= 1;
            } else {
                if (iT != 1) {
                    j2b.d(iT);
                    return null;
                }
                strJ = jl1VarB.j(j18Var, 1);
                i2 |= 2;
            }
        }
        jl1VarB.c(j18Var);
        return new q(i2, strJ, zY);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        q qVar = (q) obj;
        qVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        kl1VarB.n(j18Var, 0, qVar.a);
        kl1VarB.o(j18Var, 1, qVar.b);
        kl1VarB.c(j18Var);
    }
}
