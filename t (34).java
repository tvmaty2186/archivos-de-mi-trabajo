package com.moloco.sdk.internal.ortb.model;

import com.tapjoy.TJAdUnitConstants;
import defpackage.hq0;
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
public final /* synthetic */ class t implements w64 {
    public static final t a;
    public static final j18 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return z0.a;
        }
    }

    static {
        t tVar = new t();
        a = tVar;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.AutoStore", tVar, 3);
        j18Var.j(TJAdUnitConstants.String.ENABLED, false);
        j18Var.j("on_skip", true);
        j18Var.j("event_link", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        KSerializer kSerializerE = mq5.E(uy9.a);
        hq0 hq0Var = hq0.a;
        return new KSerializer[]{hq0Var, hq0Var, kSerializerE};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        boolean zY = false;
        boolean zY2 = false;
        String str = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                zY = jl1VarB.y(j18Var, 0);
                i2 |= 1;
            } else if (iT == 1) {
                zY2 = jl1VarB.y(j18Var, 1);
                i2 |= 2;
            } else {
                if (iT != 2) {
                    j2b.d(iT);
                    return null;
                }
                str = (String) jl1VarB.B(j18Var, 2, uy9.a, str);
                i2 |= 4;
            }
        }
        jl1VarB.c(j18Var);
        return new u(str, i2, zY, zY2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        u uVar = (u) obj;
        uVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        boolean z = uVar.a;
        String str = uVar.c;
        boolean z2 = uVar.b;
        kl1VarB.n(j18Var, 0, z);
        if (kl1VarB.z(j18Var) || !z2) {
            kl1VarB.n(j18Var, 1, z2);
        }
        if (kl1VarB.z(j18Var) || str != null) {
            kl1VarB.h(j18Var, 2, uy9.a, str);
        }
        kl1VarB.c(j18Var);
    }
}
