package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;
import io.adjoe.sdk.internal.PlaytimePartnerApp;
import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import io.adjoe.storage.Storage;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k5 implements PlaytimePartnerApp.ViewListener {
    public final /* synthetic */ PlaytimeExecuteEngagementListener a;
    public final /* synthetic */ l5 b;
    public final /* synthetic */ String c;

    public k5(PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener, l5 l5Var, String str) {
        this.a = playtimeExecuteEngagementListener;
        this.b = l5Var;
        this.c = str;
    }

    @Override // io.adjoe.sdk.internal.PlaytimePartnerApp.ViewListener
    public final void onAlreadyViewing() {
        this.a.onAlreadyEngaging();
    }

    @Override // io.adjoe.sdk.internal.PlaytimePartnerApp.ViewListener
    public final void onError() {
        ng ngVar = this.b.c;
        String str = this.c;
        ngVar.getClass();
        str.getClass();
        rg rgVar = ngVar.a;
        rgVar.getClass();
        str.getClass();
        Map mapD = rgVar.b;
        if (mapD == null) {
            mapD = kotlin.collections.b.d();
        }
        HashMap map = new HashMap(mapD);
        map.remove(str);
        Storage.trySetObjectMap$default(rgVar.a, "viewedCampaigns", map, Time.class, false, 8, null);
        rgVar.b = map;
        this.a.onError(new PlaytimeResponseError(new PlaytimeException("View request failed", null, null, false, null, 30, null)));
    }

    @Override // io.adjoe.sdk.internal.PlaytimePartnerApp.ViewListener
    public final void onFinished() {
        this.a.onFinished();
        ng ngVar = this.b.c;
        String str = this.c;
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
}
