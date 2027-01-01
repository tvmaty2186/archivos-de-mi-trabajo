package io.bidmachine.ads.networks.gam_dynamic;

import com.explorestack.protobuf.UInt32Value;
import defpackage.az5;
import defpackage.eb0;
import defpackage.j45;
import defpackage.l54;
import defpackage.m54;
import defpackage.vlb;
import defpackage.ylb;
import io.bidmachine.AdsFormat;
import io.bidmachine.TrackEventType;
import io.bidmachine.protobuf.Waterfall;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f {
    public final /* synthetic */ ylb a;

    public f(ylb ylbVar) {
        this.a = ylbVar;
    }

    public final void a(e eVar, eb0 eb0Var) {
        Waterfall.Configuration.AdUnit adUnit = eVar.d;
        ylb ylbVar = this.a;
        ylbVar.e(TrackEventType.AdUnitLoadFinish, adUnit, eVar, eb0Var);
        ylbVar.e(TrackEventType.AdUnitLoss, eVar.d, eVar, null);
        ylbVar.a(adUnit, Waterfall.Result.AdUnit.Status.STATUS_ERROR, null, eb0Var);
        InternalAd$Status internalAd$Status = eVar.f3115h;
        eVar.a(internalAd$Status != null && internalAd$Status.ordinal() >= InternalAd$Status.Shown.ordinal());
        UInt32Value sleepTimeAfter = adUnit.hasSleepTimeAfter() ? adUnit.getSleepTimeAfter() : null;
        ylbVar.c(Long.valueOf(sleepTimeAfter != null ? sleepTimeAfter.getValue() : 0L));
    }

    public final void b(e eVar, j45 j45Var) {
        e eVarA;
        this.a.e(TrackEventType.AdUnitLoadFinish, eVar.d, eVar, null);
        this.a.e(TrackEventType.AdUnitWin, eVar.d, eVar, null);
        this.a.a(eVar.d, Waterfall.Result.AdUnit.Status.STATUS_SUCCESS, j45Var, null);
        ylb ylbVar = this.a;
        m54 m54Var = ylbVar.f;
        int i2 = ylbVar.m;
        synchronized (m54Var.c) {
            try {
                AdsFormat adsFormat = eVar.c;
                int i3 = 0;
                if (m54Var.b(adsFormat) >= i2) {
                    eVarA = m54Var.a(adsFormat);
                    if (eVarA == null || eVarA.d.getPrice() > eVar.d.getPrice()) {
                        eVarA = null;
                    } else {
                        az5.b(m54Var.a, new l54(eVarA, i3));
                        m54Var.f(eVarA);
                    }
                } else {
                    eVarA = null;
                }
                m54Var.h(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (eVarA != null) {
            this.a.e(TrackEventType.AdUnitCheapestDequeued, eVarA.d, eVarA, null);
            InternalAd$Status internalAd$Status = eVarA.f3115h;
            eVarA.a(internalAd$Status != null && internalAd$Status.ordinal() >= InternalAd$Status.Shown.ordinal());
        }
        vlb vlbVar = this.a.n;
        vlbVar.a.set(true);
        vlbVar.b.n.set(0);
        this.a.c(null);
    }
}
