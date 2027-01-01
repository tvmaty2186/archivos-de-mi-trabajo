package io.adjoe.monitoring;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lio/adjoe/monitoring/MetricName;", "", "metric", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getMetric", "()Ljava/lang/String;", "REWARDS_CONNECT_INIT", "REWARDS_CONNECT_AUTO_INIT", "REWARDS_CONNECT_PASSKEY_LOGIN", "PLAYTIME_INIT", "PLAYTIME_AUTO_INIT", "PLAYTIME_SHOW_CATALOG", "PLAYTIME_GET_CAMPAIGNS", "PLAYTIME_GET_CAMPAIGNS_WITH_TOKENS", "PLAYTIME_GET_INSTALLED_CAMPAIGNS", "PLAYTIME_OPEN_IN_STORE", "PLAYTIME_OPEN_INSTALLED_CAMPAIGN", "PLAYTIME_SHOW_APP_DETAILS", "PLAYTIME_SHOW_INSTALLED_APPS", "PLAYTIME_OPEN_CHATBOT", "PLAYTIME_PASSKEY_REGISTER", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum MetricName {
    REWARDS_CONNECT_INIT("RewardsConnectInit"),
    REWARDS_CONNECT_AUTO_INIT("RewardsConnectAutoInit"),
    REWARDS_CONNECT_PASSKEY_LOGIN("RewardsConnectPasskeyLogin"),
    PLAYTIME_INIT("PlaytimeInit"),
    PLAYTIME_AUTO_INIT("PlaytimeAutoInit"),
    PLAYTIME_SHOW_CATALOG("PlaytimeShowCatalog"),
    PLAYTIME_GET_CAMPAIGNS("PlaytimeGetCampaigns"),
    PLAYTIME_GET_CAMPAIGNS_WITH_TOKENS("PlaytimeGetCampaignsWithTokens"),
    PLAYTIME_GET_INSTALLED_CAMPAIGNS("PlaytimeGetInstalledCampaigns"),
    PLAYTIME_OPEN_IN_STORE("PlaytimeOpenInStore"),
    PLAYTIME_OPEN_INSTALLED_CAMPAIGN("PlaytimeOpenInstalledCampaign"),
    PLAYTIME_SHOW_APP_DETAILS("PlaytimeShowAppDetails"),
    PLAYTIME_SHOW_INSTALLED_APPS("PlaytimeShowInstalledApps"),
    PLAYTIME_OPEN_CHATBOT("PlaytimeOpenChatBot"),
    PLAYTIME_PASSKEY_REGISTER("PlaytimePasskeyRegister");

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    @NotNull
    private final String metric;

    MetricName(String str) {
        this.metric = str;
    }

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getMetric() {
        return this.metric;
    }
}
