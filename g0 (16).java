package com.moloco.sdk.internal.ortb.model;

import android.graphics.Color;
import defpackage.in7;
import defpackage.kd1;
import defpackage.p68;
import defpackage.w34;
import kotlin.NotImplementedError;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g0 implements KSerializer {
    public static final g0 a = new g0();
    public static final p68 b = w34.b("Color");

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        return new kd1(in7.b(Color.parseColor(decoder.o())));
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        long j = ((kd1) obj).a;
        throw new NotImplementedError("Color encoding is not supported");
    }
}
