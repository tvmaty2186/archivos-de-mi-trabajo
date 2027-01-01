package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e5 extends Lambda implements Function0 {
    public final /* synthetic */ l5 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ String c;
    public final /* synthetic */ PlaytimeExecuteEngagementListener d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(l5 l5Var, Context context, String str, PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener, String str2) {
        super(0);
        this.a = l5Var;
        this.b = context;
        this.c = str;
        this.d = playtimeExecuteEngagementListener;
        this.e = str2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            l5 l5Var = this.a;
            l5Var.a.a(this.b, this.c, new d5(this.d, l5Var, this.e));
        } catch (Exception e) {
            this.d.onError(new PlaytimeResponseError(e));
        }
        l5 l5Var2 = this.a;
        String str = this.e;
        JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Adding appID to in progress");
        logDebug.withData(new Pair("appID", str));
        logDebug.withTag(f7.z);
        logDebug.log();
        l5Var2.e.remove(str);
        return Unit.a;
    }
}
