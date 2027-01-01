package io.adjoe.core.net;

import defpackage.dd1;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.internal.pendingInstalls.PendingInstallsHolder$PendingInstall;
import io.adjoe.sdk.studio.PlaytimeCampaign;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class vc extends Lambda implements Function1 {
    public final /* synthetic */ io.adjoe.sdk.internal.j a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vc(io.adjoe.sdk.internal.j jVar) {
        super(1);
        this.a = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object obj2;
        List<PlaytimeCampaign> list = (List) obj;
        list.getClass();
        l7 l7Var = (l7) this.a.f3100h.getValue();
        l7Var.getClass();
        if (!l7Var.b.a.get("config_UsePendingInstalls", false)) {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Skipping reconciliateInstalledCampaigns, UsePendingInstalls config is disabled");
            logDebug.withTag(f7.w);
            logDebug.log();
            return list;
        }
        l7Var.a.a();
        List listQ0 = CollectionsKt.q0(l7Var.a.b.values());
        ArrayList arrayList = new ArrayList(dd1.o(listQ0, 10));
        Iterator it = listQ0.iterator();
        while (it.hasNext()) {
            arrayList.add(((PendingInstallsHolder$PendingInstall) it.next()).b);
        }
        JoeLogger.Log logDebug2 = ((JoeLogger) e7.a.getValue()).debug("Returned " + arrayList.size() + " items from getPendingCampaigns");
        logDebug2.withData(new Pair("mappedPendingCampaigns", arrayList));
        logDebug2.withTag(f7.v);
        logDebug2.log();
        ArrayList arrayList2 = new ArrayList(arrayList);
        ArrayList arrayList3 = new ArrayList();
        for (PlaytimeCampaign playtimeCampaign : list) {
            int size = arrayList2.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList2.get(i2);
                i2++;
            } while (!Intrinsics.b(((PlaytimeCampaign) obj2).appID, playtimeCampaign.appID));
            PlaytimeCampaign playtimeCampaign2 = (PlaytimeCampaign) obj2;
            if (playtimeCampaign2 != null) {
                arrayList2.remove(playtimeCampaign2);
                arrayList3.add(playtimeCampaign.appID);
            }
        }
        l7Var.a.a(arrayList3);
        JoeLogger.Log logDebug3 = ((JoeLogger) e7.a.getValue()).debug("Removed following campaigns during reconciliateInstalledCampaigns");
        logDebug3.withData(new Pair("campaignsToRemove", arrayList3));
        logDebug3.withTag(f7.w);
        logDebug3.log();
        return CollectionsKt.b0(list, arrayList2);
    }
}
