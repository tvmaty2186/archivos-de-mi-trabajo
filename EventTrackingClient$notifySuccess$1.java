package com.crazymaple.eventtracking;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
final class EventTrackingClient$notifySuccess$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ TrackingCallback $callback;
    final /* synthetic */ EventTrackingClient this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventTrackingClient$notifySuccess$1(TrackingCallback trackingCallback, EventTrackingClient eventTrackingClient) {
        super(0);
        this.$callback = trackingCallback;
        this.this$0 = eventTrackingClient;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m340invoke() {
        try {
            this.$callback.onSuccess();
        } catch (Exception e) {
            this.this$0.e("Tracking success callback failed", e);
        }
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m340invoke();
        return Unit.a;
    }
}
