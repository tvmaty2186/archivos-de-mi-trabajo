package io.adjoe.core.net;

import io.adjoe.sdk.custom.PlaytimeCampaignResponse;
import io.adjoe.sdk.internal.PlaytimePartnerApp;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class wc extends Lambda implements Function1 {
    public final /* synthetic */ io.adjoe.sdk.internal.j a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc(io.adjoe.sdk.internal.j jVar) {
        super(1);
        this.a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List<PlaytimePartnerApp> list;
        PlaytimeCampaignResponse playtimeCampaignResponse = (PlaytimeCampaignResponse) obj;
        this.a.c.a.clear();
        if (playtimeCampaignResponse != null && (list = playtimeCampaignResponse.partnerApps) != null) {
            io.adjoe.sdk.internal.j jVar = this.a;
            for (PlaytimePartnerApp playtimePartnerApp : list) {
                String str = playtimePartnerApp.x;
                if (str != null) {
                    k6 k6Var = jVar.c;
                    String str2 = playtimePartnerApp.b;
                    str2.getClass();
                    k6Var.getClass();
                    str2.getClass();
                    k6Var.a.put(str2, str);
                }
            }
        }
        return Unit.a;
    }
}
