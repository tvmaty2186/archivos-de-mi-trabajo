package com.moloco.sdk.internal.ortb.model;

import defpackage.hq0;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.uy9;
import defpackage.w64;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class r implements w64 {
    public static final r a;
    public static final j18 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return v0.a;
        }
    }

    static {
        r rVar = new r();
        a = rVar;
        j18 j18Var = new j18("com.moloco.sdk.internal.ortb.model.AutoInline", rVar, 4);
        j18Var.j("on_skip", false);
        j18Var.j("event_link", false);
        j18Var.j("click_through", true);
        j18Var.j("force_fullscreen", true);
        b = j18Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        hq0 hq0Var = hq0.a;
        uy9 uy9Var = uy9.a;
        return new KSerializer[]{hq0Var, uy9Var, mq5.E(uy9Var), mq5.E(hq0Var)};
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        j18 j18Var = b;
        jl1 jl1VarB = decoder.b(j18Var);
        boolean z = true;
        int i2 = 0;
        boolean zY = false;
        String strJ = null;
        String str = null;
        Boolean bool = null;
        while (z) {
            int iT = jl1VarB.t(j18Var);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                zY = jl1VarB.y(j18Var, 0);
                i2 |= 1;
            } else if (iT == 1) {
                strJ = jl1VarB.j(j18Var, 1);
                i2 |= 2;
            } else if (iT == 2) {
                str = (String) jl1VarB.B(j18Var, 2, uy9.a, str);
                i2 |= 4;
            } else {
                if (iT != 3) {
                    j2b.d(iT);
                    return null;
                }
                bool = (Boolean) jl1VarB.B(j18Var, 3, hq0.a, bool);
                i2 |= 8;
            }
        }
        jl1VarB.c(j18Var);
        return new s(i2, zY, strJ, str, bool);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        s sVar = (s) obj;
        sVar.getClass();
        j18 j18Var = b;
        kl1 kl1VarB = encoder.b(j18Var);
        boolean z = sVar.a;
        Boolean bool = sVar.d;
        String str = sVar.c;
        kl1VarB.n(j18Var, 0, z);
        kl1VarB.o(j18Var, 1, sVar.b);
        if (kl1VarB.z(j18Var) || str != null) {
            kl1VarB.h(j18Var, 2, uy9.a, str);
        }
        if (kl1VarB.z(j18Var) || !Intrinsics.b(bool, Boolean.FALSE)) {
            kl1VarB.h(j18Var, 3, hq0.a, bool);
        }
        kl1VarB.c(j18Var);
    }
}
