package com.cms.ad.sdk.strategy.admob;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cms/ad/sdk/strategy/admob/AdAdmobPreloadManager;", "", "<init>", "()V", "preloadUnitIdMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "", "setUnitIdPreload", "", CampaignEx.JSON_KEY_CAMPAIGN_UNITID, "getUnitIdPreload", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AdAdmobPreloadManager {

    @NotNull
    private final ConcurrentHashMap<String, Boolean> preloadUnitIdMap = new ConcurrentHashMap<>();

    public final boolean getUnitIdPreload(@NotNull String unitId) {
        unitId.getClass();
        Boolean bool = this.preloadUnitIdMap.get(unitId);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void setUnitIdPreload(@NotNull String unitId) {
        unitId.getClass();
        this.preloadUnitIdMap.put(unitId, Boolean.TRUE);
    }
}
