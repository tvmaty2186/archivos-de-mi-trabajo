package io.adjoe.core.net;

import com.appsflyer.AdRevenueScheme;
import io.adjoe.sdk.PlaytimeParams;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class w {
    public static PlaytimeParams a() {
        cf cfVar = (cf) z3.Z.getValue();
        PlaytimeParams.Builder builder = new PlaytimeParams.Builder();
        builder.uaNetwork = (String) cfVar.a("ah", String.class, null);
        builder.uaChannel = (String) cfVar.a("ai", String.class, null);
        builder.uaSubPublisherCleartext = (String) cfVar.a("auspc", String.class, null);
        builder.uaSubPublisherEncrypted = (String) cfVar.a("auspe", String.class, null);
        builder.placement = (String) cfVar.a("aop", String.class, null);
        builder.promotionTag = (String) cfVar.a("promotion-tag", String.class, null);
        return new PlaytimeParams(builder);
    }

    public static HashMap b(PlaytimeParams playtimeParams) {
        String str;
        String str2;
        PlaytimeParams playtimeParamsA = (playtimeParams == null || playtimeParams.isEmpty()) ? a() : playtimeParams;
        HashMap map = new HashMap();
        String str3 = playtimeParamsA.uaNetwork;
        if (str3 != null) {
            map.put("ua_network", str3);
        }
        String str4 = playtimeParamsA.uaChannel;
        if (str4 != null) {
            map.put("ua_channel", str4);
        }
        String str5 = playtimeParamsA.uaSubPublisherCleartext;
        if (str5 != null) {
            map.put("ua_subpublisher_cleartext", str5);
        }
        String str6 = playtimeParamsA.uaSubPublisherEncrypted;
        if (str6 != null) {
            map.put("ua_subpublisher_encrypted", str6);
        }
        if (playtimeParams != null && (str2 = playtimeParams.placement) != null) {
            map.put(AdRevenueScheme.PLACEMENT, str2);
        }
        if (playtimeParams != null && (str = playtimeParams.promotionTag) != null) {
            map.put("promotion_tag", str);
        }
        return map;
    }

    public static void a(PlaytimeParams playtimeParams) {
        if (playtimeParams == null) {
            return;
        }
        cf cfVar = (cf) z3.Z.getValue();
        cfVar.a("ah", playtimeParams.uaNetwork);
        cfVar.a("ai", playtimeParams.uaChannel);
        cfVar.a("auspc", playtimeParams.uaSubPublisherCleartext);
        cfVar.a("auspe", playtimeParams.uaSubPublisherEncrypted);
        cfVar.a("aop", playtimeParams.placement);
        cfVar.a("promotion-tag", playtimeParams.promotionTag);
    }
}
