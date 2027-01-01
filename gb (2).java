package io.adjoe.core.net;

import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class gb extends Lambda implements Function1 {
    public final /* synthetic */ PlaytimeExecuteEngagementListener a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb(PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener) {
        super(1);
        this.a = playtimeExecuteEngagementListener;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        exc.getClass();
        this.a.onError(new PlaytimeResponseError(exc));
        return Unit.a;
    }
}
