package com.vungle.ads.fpd;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import defpackage.ff2;
import defpackage.hya;
import defpackage.ih4;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.uy9;
import defpackage.w64;
import java.util.Map;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VXÖ\u0005¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"com/vungle/ads/fpd/FirstPartyData.$serializer", "Lw64;", "Lcom/vungle/ads/fpd/FirstPartyData;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/vungle/ads/fpd/FirstPartyData;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/vungle/ads/fpd/FirstPartyData;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
@ff2
public final class FirstPartyData$$serializer implements w64 {

    @NotNull
    public static final FirstPartyData$$serializer INSTANCE;
    public static final /* synthetic */ SerialDescriptor descriptor;

    static {
        FirstPartyData$$serializer firstPartyData$$serializer = new FirstPartyData$$serializer();
        INSTANCE = firstPartyData$$serializer;
        j18 j18Var = new j18("com.vungle.ads.fpd.FirstPartyData", firstPartyData$$serializer, 6);
        j18Var.j("model_version", true);
        j18Var.j("session_context", true);
        j18Var.j("demographic", true);
        j18Var.j(RequestParameters.SUBRESOURCE_LOCATION, true);
        j18Var.j("revenue", true);
        j18Var.j("custom_data", true);
        descriptor = j18Var;
    }

    @Override // defpackage.w64
    @NotNull
    public KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        return new KSerializer[]{uy9Var, mq5.E(SessionContext$$serializer.INSTANCE), mq5.E(Demographic$$serializer.INSTANCE), mq5.E(Location$$serializer.INSTANCE), mq5.E(Revenue$$serializer.INSTANCE), mq5.E(new ih4(uy9Var, uy9Var, 1))};
    }

    @Override // kotlinx.serialization.KSerializer
    @NotNull
    public FirstPartyData deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor descriptor2 = getDescriptor();
        jl1 jl1VarB = decoder.b(descriptor2);
        boolean z = true;
        int i2 = 0;
        Object objB = null;
        String strJ = null;
        Object objB2 = null;
        Object objB3 = null;
        Object objB4 = null;
        Object objB5 = null;
        while (z) {
            int iT = jl1VarB.t(descriptor2);
            switch (iT) {
                case -1:
                    z = false;
                    break;
                case 0:
                    strJ = jl1VarB.j(descriptor2, 0);
                    i2 |= 1;
                    break;
                case 1:
                    objB = jl1VarB.B(descriptor2, 1, SessionContext$$serializer.INSTANCE, objB);
                    i2 |= 2;
                    break;
                case 2:
                    objB2 = jl1VarB.B(descriptor2, 2, Demographic$$serializer.INSTANCE, objB2);
                    i2 |= 4;
                    break;
                case 3:
                    objB3 = jl1VarB.B(descriptor2, 3, Location$$serializer.INSTANCE, objB3);
                    i2 |= 8;
                    break;
                case 4:
                    objB4 = jl1VarB.B(descriptor2, 4, Revenue$$serializer.INSTANCE, objB4);
                    i2 |= 16;
                    break;
                case 5:
                    uy9 uy9Var = uy9.a;
                    objB5 = jl1VarB.B(descriptor2, 5, new ih4(uy9Var, uy9Var, 1), objB5);
                    i2 |= 32;
                    break;
                default:
                    j2b.d(iT);
                    return null;
            }
        }
        jl1VarB.c(descriptor2);
        return new FirstPartyData(i2, strJ, (SessionContext) objB, (Demographic) objB2, (Location) objB3, (Revenue) objB4, (Map) objB5, null);
    }

    @Override // kotlinx.serialization.KSerializer
    @NotNull
    public SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public void serialize(@NotNull Encoder encoder, @NotNull FirstPartyData value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor descriptor2 = getDescriptor();
        kl1 kl1VarB = encoder.b(descriptor2);
        FirstPartyData.write$Self(value, kl1VarB, descriptor2);
        kl1VarB.c(descriptor2);
    }

    @Override // defpackage.w64
    @NotNull
    public KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
