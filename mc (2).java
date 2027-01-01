package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.internal.InitType;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.PlaytimeOptions;
import io.adjoe.sdk.custom.PlaytimeCampaignResponseError;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class mc extends Lambda implements Function0 {
    public final /* synthetic */ io.adjoe.sdk.internal.j a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ PlaytimeOptions c;
    public final /* synthetic */ jc d;
    public final /* synthetic */ r5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mc(io.adjoe.sdk.internal.j jVar, Context context, PlaytimeOptions playtimeOptions, jc jcVar, r5 r5Var) {
        super(0);
        this.a = jVar;
        this.b = context;
        this.c = playtimeOptions;
        this.d = jcVar;
        this.e = r5Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        a9 a9Var = this.a.a;
        Context context = this.b;
        PlaytimeOptions playtimeOptions = this.c;
        jc jcVar = this.d;
        r5 r5Var = this.e;
        jcVar.getClass();
        Context contextX = io.adjoe.sdk.internal.o.x(context);
        if (contextX == null) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Cannot get campaigns because the context is null");
            logInfo.withTag(f7.a);
            logInfo.log();
            jcVar.onCampaignsReceivedError(new PlaytimeCampaignResponseError(PlaytimeException.Errors.CONTEXT_IS_NULL.m669getThrowable()));
        } else {
            k9.a(playtimeOptions, InitType.IMPLICIT, new y8(a9Var, contextX, null, false, playtimeOptions, jcVar, r5Var), new z8(jcVar));
        }
        return Unit.a;
    }
}
