package com.crazymaple.eventtracking;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
final /* synthetic */ class EventTrackingClient$createRuntime$5 extends FunctionReferenceImpl implements Function2<TrackingCallback, Throwable, Unit> {
    public EventTrackingClient$createRuntime$5(Object obj) {
        super(2, obj, EventTrackingClient.class, "notifyFailure", "notifyFailure(Lcom/crazymaple/eventtracking/TrackingCallback;Ljava/lang/Throwable;)V", 0);
    }

    public final void invoke(@NotNull TrackingCallback trackingCallback, @NotNull Throwable th) {
        trackingCallback.getClass();
        th.getClass();
        ((EventTrackingClient) this.receiver).f(trackingCallback, th);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((TrackingCallback) obj, (Throwable) obj2);
        return Unit.a;
    }
}
