package io.adjoe.sdk.internal.pendingInstalls;

import io.adjoe.joshi.JsonClass;
import io.adjoe.sdk.studio.PlaytimeCampaign;
import io.adjoe.utils.Time;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@JsonClass
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"io/adjoe/sdk/internal/pendingInstalls/PendingInstallsHolder$PendingInstall", "", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PendingInstallsHolder$PendingInstall {
    public final Time a;
    public PlaytimeCampaign b;

    public PendingInstallsHolder$PendingInstall(Time time, PlaytimeCampaign playtimeCampaign) {
        time.getClass();
        playtimeCampaign.getClass();
        this.a = time;
        this.b = playtimeCampaign;
    }
}
