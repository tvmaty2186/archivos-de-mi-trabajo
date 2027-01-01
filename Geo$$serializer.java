package com.moloco.sdk.publisher.bidrequest;

import com.appsflyer.AdRevenueScheme;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.ff2;
import defpackage.hya;
import defpackage.j18;
import defpackage.j2b;
import defpackage.jl1;
import defpackage.kl1;
import defpackage.mq5;
import defpackage.sq3;
import defpackage.uy9;
import defpackage.w64;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00100\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0014\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"com/moloco/sdk/publisher/bidrequest/Geo.$serializer", "Lw64;", "Lcom/moloco/sdk/publisher/bidrequest/Geo;", "<init>", "()V", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "", "serialize", "(Lkotlinx/serialization/encoding/Encoder;Lcom/moloco/sdk/publisher/bidrequest/Geo;)V", "Lkotlinx/serialization/encoding/Decoder;", "decoder", "deserialize", "(Lkotlinx/serialization/encoding/Decoder;)Lcom/moloco/sdk/publisher/bidrequest/Geo;", "", "Lkotlinx/serialization/KSerializer;", "childSerializers", "()[Lkotlinx/serialization/KSerializer;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "moloco-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@ff2
public /* synthetic */ class Geo$$serializer implements w64 {
    public static final int $stable;

    @NotNull
    public static final Geo$$serializer INSTANCE;

    @NotNull
    private static final SerialDescriptor descriptor;

    static {
        Geo$$serializer geo$$serializer = new Geo$$serializer();
        INSTANCE = geo$$serializer;
        $stable = 8;
        j18 j18Var = new j18("com.moloco.sdk.publisher.bidrequest.Geo", geo$$serializer, 6);
        j18Var.j("city", false);
        j18Var.j(AdRevenueScheme.COUNTRY, false);
        j18Var.j(TtmlNode.TAG_REGION, false);
        j18Var.j("zipCode", false);
        j18Var.j("latitude", false);
        j18Var.j("longitude", false);
        descriptor = j18Var;
    }

    private Geo$$serializer() {
    }

    @Override // defpackage.w64
    @NotNull
    public final KSerializer[] childSerializers() {
        uy9 uy9Var = uy9.a;
        KSerializer kSerializerE = mq5.E(uy9Var);
        KSerializer kSerializerE2 = mq5.E(uy9Var);
        KSerializer kSerializerE3 = mq5.E(uy9Var);
        KSerializer kSerializerE4 = mq5.E(uy9Var);
        sq3 sq3Var = sq3.a;
        return new KSerializer[]{kSerializerE, kSerializerE2, kSerializerE3, kSerializerE4, mq5.E(sq3Var), mq5.E(sq3Var)};
    }

    @Override // kotlinx.serialization.KSerializer
    @NotNull
    public final Geo deserialize(@NotNull Decoder decoder) {
        decoder.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        jl1 jl1VarB = decoder.b(serialDescriptor);
        boolean z = true;
        int i2 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        Float f = null;
        Float f2 = null;
        while (z) {
            int iT = jl1VarB.t(serialDescriptor);
            switch (iT) {
                case -1:
                    z = false;
                    break;
                case 0:
                    str = (String) jl1VarB.B(serialDescriptor, 0, uy9.a, str);
                    i2 |= 1;
                    break;
                case 1:
                    str2 = (String) jl1VarB.B(serialDescriptor, 1, uy9.a, str2);
                    i2 |= 2;
                    break;
                case 2:
                    str3 = (String) jl1VarB.B(serialDescriptor, 2, uy9.a, str3);
                    i2 |= 4;
                    break;
                case 3:
                    str4 = (String) jl1VarB.B(serialDescriptor, 3, uy9.a, str4);
                    i2 |= 8;
                    break;
                case 4:
                    f = (Float) jl1VarB.B(serialDescriptor, 4, sq3.a, f);
                    i2 |= 16;
                    break;
                case 5:
                    f2 = (Float) jl1VarB.B(serialDescriptor, 5, sq3.a, f2);
                    i2 |= 32;
                    break;
                default:
                    j2b.d(iT);
                    return null;
            }
        }
        jl1VarB.c(serialDescriptor);
        return new Geo(i2, str, str2, str3, str4, f, f2, null);
    }

    @Override // kotlinx.serialization.KSerializer
    @NotNull
    public final SerialDescriptor getDescriptor() {
        return descriptor;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(@NotNull Encoder encoder, @NotNull Geo value) {
        encoder.getClass();
        value.getClass();
        SerialDescriptor serialDescriptor = descriptor;
        kl1 kl1VarB = encoder.b(serialDescriptor);
        Geo.write$Self$moloco_sdk_release(value, kl1VarB, serialDescriptor);
        kl1VarB.c(serialDescriptor);
    }

    @Override // defpackage.w64
    @NotNull
    public /* bridge */ /* synthetic */ KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
