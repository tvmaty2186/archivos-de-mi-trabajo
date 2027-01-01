package io.adjoe.core.net;

import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j5 extends Lambda implements Function0 {
    public final /* synthetic */ PlaytimeExecuteEngagementListener a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener) {
        super(0);
        this.a = playtimeExecuteEngagementListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.onFinished();
        return Unit.a;
    }
}
