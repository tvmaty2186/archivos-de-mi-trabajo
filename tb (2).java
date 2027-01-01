package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.sdk.studio.PlaytimeCampaign;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import io.adjoe.sdk.studio.PlaytimeStudio;
import io.adjoe.sdk.studio.PlaytimeStudioException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class tb extends Lambda implements Function0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ PlaytimeCampaign b;
    public final /* synthetic */ o9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb(Context context, PlaytimeCampaign playtimeCampaign, o9 o9Var) {
        super(0);
        this.a = context;
        this.b = playtimeCampaign;
        this.c = o9Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        io.adjoe.sdk.internal.j jVar = PlaytimeStudio.a;
        Context context = this.a;
        PlaytimeCampaign playtimeCampaign = this.b;
        o9 o9Var = this.c;
        jVar.getClass();
        context.getClass();
        playtimeCampaign.getClass();
        o9Var.getClass();
        jVar.a();
        if (playtimeCampaign.installedAt == null) {
            jVar.a("The campaign " + playtimeCampaign.appID + " is not installed.");
            o9Var.onError(new PlaytimeResponseError(PlaytimeStudioException.Errors.CAMPAIGN_NOT_INSTALLED.m678getThrowable()));
        } else {
            k6 k6Var = jVar.c;
            String str = playtimeCampaign.appID;
            k6Var.getClass();
            str.getClass();
            String str2 = (String) k6Var.a.get(str);
            try {
                if (str2 != null) {
                    yf.a(context, str2);
                } else {
                    io.adjoe.sdk.internal.o.b(context, playtimeCampaign.appID);
                }
                o9Var.onOpened();
            } catch (Exception e) {
                jVar.a("An error occurred while opening the installed campaign [" + playtimeCampaign.appID + "]. " + e.getMessage());
                e.printStackTrace();
                o9Var.onError(new PlaytimeResponseError(e));
            }
        }
        return Unit.a;
    }
}
