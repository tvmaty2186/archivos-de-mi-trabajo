package io.adjoe.sdk.internal;

import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.k7;
import io.adjoe.core.net.l7;
import io.adjoe.core.net.n9;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.internal.pendingInstalls.PendingInstallsHolder$PendingInstall;
import io.adjoe.sdk.studio.PlaytimeCampaign;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import io.adjoe.storage.Storage;
import io.adjoe.utils.TimeKt;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i implements PlaytimePartnerApp.ClickListener {
    public final /* synthetic */ n9 a;
    public final /* synthetic */ j b;
    public final /* synthetic */ PlaytimeCampaign c;
    public final /* synthetic */ PlaytimePartnerApp d;

    public i(n9 n9Var, j jVar, PlaytimeCampaign playtimeCampaign, PlaytimePartnerApp playtimePartnerApp) {
        this.a = n9Var;
        this.b = jVar;
        this.c = playtimeCampaign;
        this.d = playtimePartnerApp;
    }

    @Override // io.adjoe.sdk.internal.PlaytimePartnerApp.ClickListener
    public final void onAlreadyClicking() {
        this.b.a("A click is already being executed for " + this.d.b + '.');
        this.a.onAlreadyClicking();
    }

    @Override // io.adjoe.sdk.internal.PlaytimePartnerApp.ClickListener
    public final void onError(Exception exc) {
        Unit unit;
        j jVar = this.b;
        StringBuilder sb = new StringBuilder("An error occurred while opening the store. ");
        sb.append(exc != null ? exc.getMessage() : null);
        jVar.a(sb.toString());
        if (exc != null) {
            exc.printStackTrace();
        }
        if (exc != null) {
            this.a.onError(new PlaytimeResponseError(exc));
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.a.onError(null);
        }
    }

    @Override // io.adjoe.sdk.internal.PlaytimePartnerApp.ClickListener
    public final void onFinished() {
        this.a.onFinished();
        l7 l7Var = (l7) this.b.f3100h.getValue();
        PlaytimeCampaign playtimeCampaign = this.c;
        l7Var.getClass();
        playtimeCampaign.getClass();
        if (l7Var.b.a.get("config_UsePendingInstalls", false)) {
            k7 k7Var = l7Var.a;
            playtimeCampaign.getClass();
            Lazy lazy = e7.a;
            JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("Adding item to pending campaigns");
            logDebug.withData(new Pair("campaign", playtimeCampaign));
            logDebug.withTag(f7.v);
            logDebug.log();
            HashMap map = new HashMap(k7Var.b);
            playtimeCampaign.setStatus(PlaytimeCampaign.PlaytimeCampaignStatus.PENDING);
            map.put(playtimeCampaign.appID, new PendingInstallsHolder$PendingInstall(TimeKt.now(), playtimeCampaign));
            Storage.trySetObjectMap$default(k7Var.a, "pc", map, PendingInstallsHolder$PendingInstall.class, false, 8, null);
            k7Var.b = map;
            JoeLogger.Log logDebug2 = ((JoeLogger) lazy.getValue()).debug("Did add pending campaign");
            logDebug2.withData(new Pair("campaign", playtimeCampaign));
            logDebug2.withTag(f7.w);
            logDebug2.log();
        }
    }
}
