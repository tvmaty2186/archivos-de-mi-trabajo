package io.bidmachine;

import defpackage.ab0;
import defpackage.az5;
import defpackage.eb0;
import defpackage.kd;
import defpackage.m0c;
import io.bidmachine.protobuf.AdCachePlacementControl;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n implements ab0 {
    public final /* synthetic */ o a;

    public n(o oVar) {
        this.a = oVar;
    }

    @Override // defpackage.ab0
    public final void k(eb0 eb0Var) {
        o oVar = this.a;
        NetworkAdUnitManager networkAdUnitManager = oVar.d;
        networkAdUnitManager.notifyNetworkAuctionResult(null);
        networkAdUnitManager.notifyNetworkClearAuction();
        m0c m0cVarB = oVar.b();
        if (m0cVarB != null) {
            b bVar = (b) m0cVarB;
            bVar.c.processApiRequestLoadedFail(bVar.b, eb0Var);
        }
        oVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00d3  */
    @Override // defpackage.ab0
    public final void l(AdResponse adResponse) {
        o oVar = this.a;
        boolean z = oVar.g.get() || oVar.f.get() || oVar.e.get() == null;
        adResponse.setStatus(z ? d.a : d.b);
        q qVarA = q.a();
        if (adResponse.canCache()) {
            az5.b("AdResponseManager", new kd(18, adResponse));
            synchronized (qVarA.a) {
                try {
                    AdRequestParameters adRequestParameters = adResponse.getAdRequestParameters();
                    ArrayList arrayList = qVarA.b;
                    int size = arrayList.size();
                    AdResponse adResponse2 = null;
                    AdResponse adResponse3 = null;
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        AdResponse adResponse4 = (AdResponse) obj;
                        if (adRequestParameters.isParametersMatched(adResponse4.getAdRequestParameters())) {
                            i3++;
                            if (adResponse4.getStatus() == d.a) {
                                if (adResponse3 == null || adResponse3.getPrice() > adResponse4.getPrice()) {
                                    adResponse3 = adResponse4;
                                }
                            } else if (adResponse4.getStatus() == d.b) {
                                i2++;
                                if (adResponse2 == null) {
                                    adResponse2 = adResponse4;
                                }
                            }
                        }
                    }
                    if (adResponse.getStatus() != d.b || adResponse2 == null) {
                        adResponse2 = adResponse3;
                    } else {
                        AdCachePlacementControl adCachePlacementControl = (AdCachePlacementControl) q.d.get(adRequestParameters.getAdsType().getName());
                        int maxRetainCount = adCachePlacementControl != null ? adCachePlacementControl.getMaxRetainCount() : 0;
                        if (maxRetainCount <= 0) {
                            maxRetainCount = 2;
                        }
                        if (i2 >= maxRetainCount) {
                            adResponse2.setStatus(d.a);
                            if (adResponse3 != null && adResponse3.getPrice() <= adResponse2.getPrice()) {
                                adResponse2 = adResponse3;
                            }
                        } else {
                            adResponse2 = adResponse3;
                        }
                    }
                    AdCachePlacementControl adCachePlacementControl2 = (AdCachePlacementControl) q.d.get(adRequestParameters.getAdsType().getName());
                    int maxCacheSize = adCachePlacementControl2 != null ? adCachePlacementControl2.getMaxCacheSize() : 0;
                    if (maxCacheSize <= 0) {
                        maxCacheSize = 8;
                    }
                    if (i3 < maxCacheSize || adResponse2 == null) {
                        qVarA.b.add(adResponse);
                    } else if (adResponse.getPrice() >= adResponse2.getPrice()) {
                        adResponse2.notifyExpired(true);
                        qVarA.b.remove(adResponse2);
                        qVarA.b.add(adResponse);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            adResponse.release();
            return;
        }
        this.a.d.notifyNetworkAuctionResult(adResponse.getWinnerNetworkAdUnit());
        o oVar2 = this.a;
        m0c m0cVarB = oVar2.b();
        if (m0cVarB != null) {
            b bVar = (b) m0cVarB;
            AdRequest adRequest = bVar.c;
            adRequest.setAuctionUrl(bVar.a);
            adRequest.processApiRequestSuccess(adResponse);
        } else {
            adResponse.setStatus(d.a);
        }
        oVar2.a();
    }
}
