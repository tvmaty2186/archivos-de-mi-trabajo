package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.sdk.internal.PlaytimePartnerApp;
import io.adjoe.sdk.studio.PlaytimeCampaign;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import io.adjoe.sdk.studio.PlaytimeStudio;
import io.adjoe.sdk.studio.PlaytimeStudioException;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.Date;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class rb extends Lambda implements Function0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ PlaytimeCampaign b;
    public final /* synthetic */ n9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb(Context context, PlaytimeCampaign playtimeCampaign, n9 n9Var) {
        super(0);
        this.a = context;
        this.b = playtimeCampaign;
        this.c = n9Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x009f  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:40:0x00db  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Date date;
        io.adjoe.sdk.internal.j jVar = PlaytimeStudio.a;
        Context context = this.a;
        PlaytimeCampaign playtimeCampaign = this.b;
        n9 n9Var = this.c;
        jVar.getClass();
        context.getClass();
        playtimeCampaign.getClass();
        n9Var.getClass();
        jVar.a();
        PlaytimePartnerApp playtimePartnerApp = (PlaytimePartnerApp) jVar.b.get(playtimeCampaign.appID);
        ng ngVar = (ng) jVar.f.getValue();
        String str = playtimeCampaign.appID;
        ngVar.getClass();
        str.getClass();
        if (ngVar.b.a.get("config_EnableOpenInStoreValidation", false) && ngVar.b.a.get("config_EnableViewTracking", false)) {
            ngVar.a();
            rg rgVar = ngVar.a;
            rgVar.getClass();
            str.getClass();
            Map map = rgVar.b;
            Time time = map != null ? (Time) map.get(str) : null;
            long minutes = time != null ? TimeKt.now().toMinutes() - time.toMinutes() : -1L;
            if (minutes != -1 && minutes < 30) {
                if (playtimePartnerApp != null) {
                    date = playtimePartnerApp.f3099i;
                } else {
                    date = null;
                }
                if (date != null) {
                    PlaytimeStudioException.Errors errors = PlaytimeStudioException.Errors.CAMPAIGN_ALREADY_INSTALLED;
                    String message = errors.getMessage();
                    jVar.a(message != null ? message : "");
                    n9Var.onError(new PlaytimeResponseError(errors.m678getThrowable()));
                } else if (playtimePartnerApp == null) {
                    PlaytimeStudioException.Errors errors2 = PlaytimeStudioException.Errors.MISSING_CAMPAIGN_UUID;
                    String message2 = errors2.getMessage();
                    jVar.a(message2 != null ? message2 : "");
                    n9Var.onError(new PlaytimeResponseError(errors2.m678getThrowable()));
                } else {
                    playtimePartnerApp.executeClick(context, null, new io.adjoe.sdk.internal.i(n9Var, jVar, playtimeCampaign, playtimePartnerApp));
                }
            } else {
                PlaytimeStudioException.Errors errors3 = PlaytimeStudioException.Errors.VIEW_NOT_EXECUTED_WITHIN_30_MINUTES;
                String message3 = errors3.getMessage();
                jVar.a(message3 != null ? message3 : "");
                n9Var.onError(new PlaytimeResponseError(errors3.m678getThrowable()));
            }
        } else {
            if (playtimePartnerApp != null) {
                date = playtimePartnerApp.f3099i;
            } else {
                date = null;
            }
            if (date != null) {
                PlaytimeStudioException.Errors errors4 = PlaytimeStudioException.Errors.CAMPAIGN_ALREADY_INSTALLED;
                String message4 = errors4.getMessage();
                jVar.a(message4 != null ? message4 : "");
                n9Var.onError(new PlaytimeResponseError(errors4.m678getThrowable()));
            } else if (playtimePartnerApp == null) {
                PlaytimeStudioException.Errors errors5 = PlaytimeStudioException.Errors.MISSING_CAMPAIGN_UUID;
                String message5 = errors5.getMessage();
                jVar.a(message5 != null ? message5 : "");
                n9Var.onError(new PlaytimeResponseError(errors5.m678getThrowable()));
            } else {
                playtimePartnerApp.executeClick(context, null, new io.adjoe.sdk.internal.i(n9Var, jVar, playtimeCampaign, playtimePartnerApp));
            }
        }
        return Unit.a;
    }
}
