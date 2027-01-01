package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g5 extends Lambda implements Function0 {
    public final /* synthetic */ PlaytimeExecuteEngagementListener a;
    public final /* synthetic */ l5 b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener, l5 l5Var, String str) {
        super(0);
        this.a = playtimeExecuteEngagementListener;
        this.b = l5Var;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.a.onFinished();
        l5 l5Var = this.b;
        String str = this.c;
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Adding appID to in progress");
        logDebug.withData(new Pair("appID", str));
        logDebug.withTag(f7.z);
        logDebug.log();
        l5Var.e.remove(str);
        return Unit.a;
    }
}
