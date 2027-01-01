package io.bidmachine.ads.networks.gam_dynamic;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import defpackage.a2b;
import defpackage.b2b;
import defpackage.eb0;
import defpackage.m1b;
import defpackage.m54;
import defpackage.oh0;
import defpackage.pra;
import defpackage.q1b;
import defpackage.q80;
import defpackage.qra;
import defpackage.r1b;
import defpackage.sra;
import defpackage.v54;
import defpackage.z1b;
import defpackage.zg0;
import io.bidmachine.AdsFormat;
import io.bidmachine.ContextProvider;
import io.bidmachine.HeaderBiddingAdRequestParams;
import io.bidmachine.HeaderBiddingAdapter;
import io.bidmachine.HeaderBiddingCollectParamsCallback;
import io.bidmachine.InitializationParams;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.NetworkConfigParams;
import io.bidmachine.NetworkInitializationCallback;
import io.bidmachine.protobuf.Waterfall;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class GAMAdapter extends HeaderBiddingAdapter {
    public c a;

    @Override // io.bidmachine.NetworkAdapter
    public final void clearAuction(NetworkAdUnit networkAdUnit) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.d.i(networkAdUnit);
        }
    }

    @Override // io.bidmachine.NetworkAdapter
    public final qra createBanner() {
        c cVar = this.a;
        if (cVar != null) {
            return new a(cVar);
        }
        zg0.p("GAMNetwork is null");
        return null;
    }

    @Override // io.bidmachine.NetworkAdapter
    public final sra createInterstitial() {
        c cVar = this.a;
        if (cVar != null) {
            return new b(cVar, 0);
        }
        zg0.p("GAMNetwork is null");
        return null;
    }

    @Override // io.bidmachine.NetworkAdapter
    public final sra createRewarded() {
        c cVar = this.a;
        if (cVar != null) {
            return new b(cVar, 1);
        }
        zg0.p("GAMNetwork is null");
        return null;
    }

    @Override // io.bidmachine.NetworkAdapter
    public final String getNetworkSdkVersion() {
        c cVar = this.a;
        if (cVar == null) {
            return null;
        }
        try {
            return cVar.c.getVersion().toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // io.bidmachine.NetworkAdapter
    public final boolean isNetworkInitializationStatusCheckSupported() {
        return true;
    }

    @Override // io.bidmachine.NetworkAdapter
    public final boolean isNetworkInitialized(ContextProvider contextProvider) {
        c cVar = this.a;
        return cVar != null && cVar.b.get();
    }

    @Override // io.bidmachine.HeaderBiddingAdapter
    public final void onCollectHeaderBiddingParams(ContextProvider contextProvider, pra praVar, NetworkAdUnit networkAdUnit, HeaderBiddingAdRequestParams headerBiddingAdRequestParams, HeaderBiddingCollectParamsCallback headerBiddingCollectParamsCallback) {
        AdsFormat parent;
        c cVar = this.a;
        if (cVar == null) {
            headerBiddingCollectParamsCallback.onCollectFail(eb0.a("GAM network is null"));
            return;
        }
        AdsFormat adFormat = networkAdUnit.getAdFormat();
        m54 m54Var = cVar.d;
        e eVarG = m54Var.g(networkAdUnit, adFormat);
        if (eVarG == null && (parent = adFormat.getParent()) != null) {
            eVarG = m54Var.g(networkAdUnit, parent);
        }
        if (eVarG == null) {
            headerBiddingCollectParamsCallback.onCollectFail(eb0.a("Can't find idle ad"));
            return;
        }
        HashMap map = new HashMap();
        Waterfall.Configuration.AdUnit adUnit = eVarG.d;
        map.put("ad_unit_id", adUnit.getAdUnitId());
        map.put("price", String.valueOf(adUnit.getPrice()));
        for (Map.Entry entry : eVarG.g.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (!TextUtils.isEmpty(str) && value != null) {
                map.put(str, String.valueOf(value));
            }
        }
        headerBiddingCollectParamsCallback.onCollectFinished(map);
    }

    @Override // io.bidmachine.NetworkAdapter
    public final void onLossAuction(NetworkAdUnit networkAdUnit) {
        c cVar = this.a;
        if (cVar != null) {
            cVar.d.i(networkAdUnit);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b A[EDGE_INSN: B:8:0x001b->B:41:0x00b8 BREAK  A[LOOP:3: B:37:0x00a0->B:84:?]] */
    @Override // io.bidmachine.NetworkAdapter
    public final void onNetworkInitialize(ContextProvider contextProvider, InitializationParams initializationParams, NetworkConfigParams networkConfigParams, NetworkInitializationCallback networkInitializationCallback) {
        m1b version;
        r1b r1bVar;
        String strRemoveFromNetworkParams = networkConfigParams.removeFromNetworkParams("supported_versions_range");
        if (TextUtils.isEmpty(strRemoveFromNetworkParams)) {
            networkInitializationCallback.onFail("supported_versions_range not provided");
            return;
        }
        q1b q1bVarB = q1b.b(strRemoveFromNetworkParams);
        Waterfall.Context from = null;
        if (q1bVarB == null) {
            r1bVar = null;
            break;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<r1b> arrayList2 = new ArrayList<r1b>() { // from class: io.bidmachine.ads.networks.gam_dynamic.VersionManager$1
            {
                add(new z1b(19, new m1b(21, 0, 0)));
                add(new a2b(19, new m1b(22, 0, 0)));
                add(new b2b(21, new m1b(23, 0, 0)));
            }
        };
        Collections.sort(arrayList2, new v54(16));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            r1b r1bVar2 = arrayList2.get(i2);
            r1b r1bVar3 = i2 < size + (-1) ? arrayList2.get(i2 + 1) : null;
            arrayList.add(new Pair(new q1b(((oh0) r1bVar2).b, r1bVar3 != null ? ((oh0) r1bVar3).b : null, true, false), r1bVar2));
            i2++;
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                version = null;
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            r1b r1bVar4 = (r1b) ((Pair) obj).second;
            if (Build.VERSION.SDK_INT >= ((oh0) r1bVar4).a) {
                try {
                    version = r1bVar4.getVersion();
                } catch (Throwable unused) {
                    version = null;
                }
                if (version != null) {
                    break;
                }
            }
        }
        if (version == null || !q1bVarB.a(version)) {
            r1bVar = null;
            break;
        }
        int size3 = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size3) {
                r1bVar = null;
                break;
            }
            Object obj2 = arrayList.get(i4);
            i4++;
            Pair pair = (Pair) obj2;
            if (((q1b) pair.first).a(version)) {
                r1bVar = (r1b) pair.second;
                break;
            }
        }
        if (r1bVar == null) {
            networkInitializationCallback.onFail("Unsupported GAM version (VersionWrapper not found)");
            return;
        }
        Context applicationContext = contextProvider.getApplicationContext();
        if (!r1bVar.c(applicationContext)) {
            networkInitializationCallback.onFail("GAM is absent or used unsupported version");
            return;
        }
        String strRemoveFromNetworkParams2 = networkConfigParams.removeFromNetworkParams("context");
        if (TextUtils.isEmpty(strRemoveFromNetworkParams2)) {
            networkInitializationCallback.onFail("context not provided");
            return;
        }
        try {
            from = Waterfall.Context.parseFrom(Base64.decode(strRemoveFromNetworkParams2, 0));
        } catch (Throwable unused2) {
        }
        if (from == null) {
            networkInitializationCallback.onFail("context can't transform to model");
            return;
        }
        c cVar = new c(applicationContext, new q80(getKey()), from, r1bVar);
        this.a = cVar;
        if (!cVar.b.getAndSet(true)) {
            try {
                cVar.c.b(applicationContext);
            } catch (Throwable unused3) {
            }
        }
        c cVar2 = this.a;
        cVar2.getClass();
        for (AdsFormat adsFormat : AdsFormat.values()) {
            cVar2.a(adsFormat, false);
        }
        networkInitializationCallback.onSuccess();
    }
}
