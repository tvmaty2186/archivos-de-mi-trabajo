package com.vungle.ads.fpd;

import defpackage.ff2;
import defpackage.hq0;
import defpackage.hya;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.sq3;
import defpackage.w64;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"com/vungle/ads/fpd/Revenue.$serializer", "Lw64;", "Lcom/vungle/ads/fpd/Revenue;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/vungle/ads/fpd/Revenue;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/vungle/ads/fpd/Revenue;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@ff2
public final class Revenue$$serializer implements w64 {

    @NotNull
    public static final Revenue$$serializer INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        Revenue$$serializer revenue$$serializer = new Revenue$$serializer();
        INSTANCE = revenue$$serializer;
        j18 j18Var = new j18("com.vungle.ads.fpd.Revenue", revenue$$serializer, 4);
        j18Var.j("iaa_revenue_usd", true);
        j18Var.j("iap_revenue_usd", true);
        j18Var.j("total_revenue_usd", true);
        j18Var.j("is_user_a_purchaser", true);
        descriptor = j18Var;
    }

    @Override // defpackage.w64
    @NotNull
    public KSerializer[] childSerializers() {
        sq3 sq3Var = sq3.a;
        return new KSerializer[]{mq5.E(sq3Var), mq5.E(sq3Var), mq5.E(sq3Var), mq5.E(hq0.a)};
    }

    @Override // kotlinx.serialization.KSerializer
    @NotNull
    public Revenue deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor descriptor2 = getDescriptor();
        jl1 jl1VarB = decoder.b(descriptor2);
        boolean z = true;
        int i2 = 0;
        Object objB = null;
        Object objB2 = null;
        Object objB3 = null;
        Object objB4 = null;
        while (z) {
            int iT = jl1VarB.t(descriptor2);
            if (iT == -1) {
                z = false;
            } else if (iT == 0) {
                objB = jl1VarB.B(descriptor2, 0, sq3.a, objB);
                i2 |= 1;
            } else if (iT == 1) {
                objB2 = jl1VarB.B(descriptor2, 1, sq3.a, objB2);
                i2 |= 2;
            } else if (iT == 2) {
                objB3 = jl1VarB.B(descriptor2, 2, sq3.a, objB3);
                i2 |= 4;
            } else {
                if (iT != 3) {
                    j2b.d(iT);
                    return null;
                }
                objB4 = jl1VarB.B(descriptor2, 3, hq0.a, objB4);
                i2 |= 8;
            }
        }
        jl1VarB.c(descriptor2);
        return new Revenue(i2, (Float) objB, (Float) objB2, (Float) objB3, (Boolean) objB4, null);
    }

    @Override // kotlinx.serialization.KSerializer
    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public void serialize(@NotNull Encoder encoder, @NotNull Revenue value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor descriptor2 = getDescriptor();
        kl1 kl1VarB = encoder.b(descriptor2);
        Revenue.write$Self(value, kl1VarB, descriptor2);
        kl1VarB.c(descriptor2);
    }

    @Override // defpackage.w64
    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
