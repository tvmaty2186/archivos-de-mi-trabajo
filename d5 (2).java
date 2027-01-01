package io.adjoe.core.net;

import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import io.adjoe.storage.Storage;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d5 extends g1 {
    public final /* synthetic */ PlaytimeExecuteEngagementListener b;
    public final /* synthetic */ l5 c;
    public final /* synthetic */ String d;

    public d5(PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener, l5 l5Var, String str) {
        this.b = playtimeExecuteEngagementListener;
        this.c = l5Var;
        this.d = str;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(JSONObject jSONObject) {
        this.b.onFinished();
        ng ngVar = this.c.c;
        String str = this.d;
        ngVar.getClass();
        str.getClass();
        if (ngVar.a(str)) {
            return;
        }
        Time timeNow = TimeKt.now();
        rg rgVar = ngVar.a;
        rgVar.getClass();
        Map mapD = rgVar.b;
        if (mapD == null) {
            mapD = kotlin.collections.b.d();
        }
        HashMap map = new HashMap(mapD);
        map.put(str, timeNow);
        Storage.trySetObjectMap$default(rgVar.a, "viewedCampaigns", map, Time.class, false, 8, null);
        rgVar.b = map;
    }

    @Override // io.adjoe.core.net.g1
    public final void a(x5 x5Var) {
        x5Var.getClass();
        this.b.onError(new PlaytimeResponseError(x5Var));
    }
}
