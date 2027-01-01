package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.internal.pendingInstalls.PendingInstallsHolder$PendingInstall;
import io.adjoe.sdk.studio.PlaytimeCampaign;
import io.adjoe.storage.Storage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l7 {
    public final k7 a;
    public final j7 b;

    public l7(k7 k7Var, j7 j7Var) {
        k7Var.getClass();
        j7Var.getClass();
        this.a = k7Var;
        this.b = j7Var;
    }

    public final List a(List list) {
        Object next;
        list.getClass();
        if (!this.b.a.get("config_UsePendingInstalls", false)) {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Skipping reconciliateCampaigns, UsePendingInstalls config is disabled");
            logDebug.withTag(f7.w);
            logDebug.log();
            return list;
        }
        this.a.a();
        k7 k7Var = this.a;
        JoeLogger.Log logDebug2 = ((JoeLogger) e7.a.getValue()).debug("Returned " + k7Var.b.size() + " items from getPendingCampaignsAppIDs");
        logDebug2.withData(new Pair("pendingInstallsKeys", k7Var.b.keySet()));
        logDebug2.withTag(f7.v);
        logDebug2.log();
        Set<String> setKeySet = k7Var.b.keySet();
        ArrayList arrayList = new ArrayList();
        for (String str : setKeySet) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.b(((PlaytimeCampaign) next).appID, str));
            PlaytimeCampaign playtimeCampaign = (PlaytimeCampaign) next;
            if (playtimeCampaign != null) {
                k7 k7Var2 = this.a;
                str.getClass();
                JoeLogger.Log logDebug3 = ((JoeLogger) e7.a.getValue()).debug("Updating pending campaign");
                logDebug3.withData(new Pair("campaign", playtimeCampaign));
                logDebug3.withData(new Pair("appID", str));
                logDebug3.withTag(f7.v);
                logDebug3.log();
                HashMap map = new HashMap(k7Var2.b);
                playtimeCampaign.setStatus(PlaytimeCampaign.PlaytimeCampaignStatus.PENDING);
                PendingInstallsHolder$PendingInstall pendingInstallsHolder$PendingInstall = (PendingInstallsHolder$PendingInstall) map.get(str);
                if (pendingInstallsHolder$PendingInstall != null) {
                    pendingInstallsHolder$PendingInstall.b = playtimeCampaign;
                }
                Storage.trySetObjectMap$default(k7Var2.a, "pc", map, PendingInstallsHolder$PendingInstall.class, false, 8, null);
                k7Var2.b = map;
            } else {
                arrayList.add(str);
            }
        }
        this.a.a(arrayList);
        JoeLogger.Log logDebug4 = ((JoeLogger) e7.a.getValue()).debug("Removed following campaigns during reconciliateCampaigns");
        logDebug4.withData(new Pair("campaignsToRemove", arrayList));
        logDebug4.withTag(f7.w);
        logDebug4.log();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            PlaytimeCampaign playtimeCampaign2 = (PlaytimeCampaign) obj;
            if (!setKeySet.isEmpty()) {
                Iterator it2 = setKeySet.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                } while (!Intrinsics.b((String) it2.next(), playtimeCampaign2.appID));
            }
            arrayList2.add(obj);
        }
        return arrayList2;
    }
}
