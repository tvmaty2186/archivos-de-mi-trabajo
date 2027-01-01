package com.crazymaple.eventtracking;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
final /* synthetic */ class EventTrackingClient$createRuntime$4 extends FunctionReferenceImpl implements Function1<TrackingCallback, Unit> {
    public EventTrackingClient$createRuntime$4(Object obj) {
        super(1, obj, EventTrackingClient.class, "notifySuccess", "notifySuccess(Lcom/crazymaple/eventtracking/TrackingCallback;)V", 0);
    }

    public final void invoke(@NotNull TrackingCallback trackingCallback) {
        trackingCallback.getClass();
        EventTrackingClient.access$notifySuccess((EventTrackingClient) this.receiver, trackingCallback);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((TrackingCallback) obj);
        return Unit.a;
    }
}
