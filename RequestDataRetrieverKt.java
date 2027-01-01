package io.bidmachine;

import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.adcom.Context;
import defpackage.b7c;
import defpackage.tv;
import io.bidmachine.protobuf.sdk.MaskedSignals;
import io.bidmachine.protobuf.sdk.Regs;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/explorestack/protobuf/adcom/Context$Regs$Builder;", "Lb7c;", "privacyContext", "Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;", "maskedSignalsBuilder", "", "fill", "(Lcom/explorestack/protobuf/adcom/Context$Regs$Builder;Lb7c;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;)V", "bidmachine-android-sdk_ba_3_8_0"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class RequestDataRetrieverKt {
    public static final void fill(@NotNull Context.Regs.Builder builder, @NotNull b7c b7cVar, @NotNull MaskedSignals.Builder builder2) {
        builder.getClass();
        b7cVar.getClass();
        builder2.getClass();
        Regs.Builder builderNewBuilder = Regs.newBuilder();
        builderNewBuilder.getClass();
        tv.b(builderNewBuilder, builder2, b7cVar);
        builder.addExtProto(Any.pack(builderNewBuilder.build()));
    }
}
