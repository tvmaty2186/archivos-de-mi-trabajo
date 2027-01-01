package com.vungle.ads.internal.network;

import defpackage.ca3;
import defpackage.hya;
import defpackage.w64;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e implements w64 {
    public static final e a = new e();
    public static final /* synthetic */ ca3 b;

    static {
        ca3 ca3Var = new ca3("com.vungle.ads.internal.network.HttpMethod", 2);
        ca3Var.j("GET", false);
        ca3Var.j("POST", false);
        b = ca3Var;
    }

    @Override // defpackage.w64
    public final KSerializer[] childSerializers() {
        return new KSerializer[0];
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        decoder.getClass();
        return g.values()[decoder.p(b)];
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        g gVar = (g) obj;
        encoder.getClass();
        gVar.getClass();
        encoder.i(b, gVar.ordinal());
    }

    @Override // defpackage.w64
    public final KSerializer[] typeParametersSerializers() {
        return hya.g;
    }
}
