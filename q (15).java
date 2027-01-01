package io.bidmachine;

import android.util.Pair;
import defpackage.az5;
import defpackage.c79;
import defpackage.kd;
import defpackage.oyb;
import io.bidmachine.protobuf.AdCachePlacementControl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class q implements oyb {
    public static volatile q c;
    public static final ConcurrentHashMap d = new ConcurrentHashMap();
    public final Object a = new Object();
    public final ArrayList b = new ArrayList();

    public static q a() {
        q qVar;
        q qVar2 = c;
        if (qVar2 != null) {
            return qVar2;
        }
        synchronized (q.class) {
            try {
                qVar = c;
                if (qVar == null) {
                    qVar = new q();
                    c = qVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qVar;
    }

    public final ArrayList b(AdRequestParameters adRequestParameters) {
        ArrayList arrayList;
        synchronized (this.a) {
            try {
                arrayList = new ArrayList();
                ArrayList arrayList2 = this.b;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    AdResponse adResponse = (AdResponse) obj;
                    if (adRequestParameters.isParametersMatched(adResponse.getAdRequestParameters())) {
                        arrayList.add(new Pair(Double.valueOf(adResponse.getPrice()), adResponse.responseId));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    public final List c(AdRequestParameters adRequestParameters) {
        synchronized (this.a) {
            try {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = this.b;
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    AdResponse adResponse = (AdResponse) obj;
                    if (adResponse.getStatus() == d.a && adRequestParameters.isParametersMatched(adResponse.getAdRequestParameters())) {
                        arrayList.add(adResponse);
                    }
                }
                if (arrayList.isEmpty()) {
                    return arrayList;
                }
                Collections.sort(arrayList, new c79(7));
                AdCachePlacementControl adCachePlacementControl = (AdCachePlacementControl) d.get(adRequestParameters.getAdsType().getName());
                int maxRetainCount = adCachePlacementControl != null ? adCachePlacementControl.getMaxRetainCount() : 0;
                if (maxRetainCount <= 0) {
                    maxRetainCount = 2;
                }
                return arrayList.subList(0, Math.min(maxRetainCount, arrayList.size()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(AdResponse adResponse) {
        az5.b("AdResponseManager", new kd(17, adResponse));
        adResponse.setCached(false);
        synchronized (this.a) {
            this.b.remove(adResponse);
        }
    }

    public final AdResponse e(AdRequestParameters adRequestParameters) {
        synchronized (this.a) {
            try {
                AdCachePlacementControl adCachePlacementControl = (AdCachePlacementControl) d.get(adRequestParameters.getAdsType().getName());
                int i2 = 0;
                int maxRetainCount = adCachePlacementControl != null ? adCachePlacementControl.getMaxRetainCount() : 0;
                if (maxRetainCount <= 0) {
                    maxRetainCount = 2;
                }
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                int i3 = 0;
                AdResponse adResponse = null;
                AdResponse adResponse2 = null;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    AdResponse adResponse3 = (AdResponse) obj;
                    if (!adResponse3.wasShown() && adRequestParameters.isParametersMatched(adResponse3.getAdRequestParameters())) {
                        d status = adResponse3.getStatus();
                        d dVar = d.a;
                        if (status == dVar) {
                            if (adResponse == null || adResponse3.getPrice() > adResponse.getPrice()) {
                                adResponse = adResponse3;
                            }
                        } else if (adResponse3.getStatus() == d.b) {
                            i2++;
                            if (adResponse2 == null) {
                                adResponse2 = adResponse3;
                            }
                            if (i2 >= maxRetainCount) {
                                adResponse2.expireAdRequests(null);
                                adResponse2.clearAdRequestList();
                                adResponse2.setStatus(dVar);
                                if (adResponse == null || adResponse2.getPrice() >= adResponse.getPrice()) {
                                    adResponse = adResponse2;
                                }
                            }
                        }
                    }
                }
                if (adResponse == null || !adRequestParameters.isPricePassedByPriceFloor(adResponse.getPrice())) {
                    return null;
                }
                adResponse.setCached(true);
                adResponse.setStatus(d.b);
                az5.b("AdResponseManager", new kd(19, adResponse));
                this.b.remove(adResponse);
                this.b.add(adResponse);
                return adResponse;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
