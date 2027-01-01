package io.bidmachine.ads.networks.gam;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.admanager.AdManagerAdView;
import defpackage.a64;
import defpackage.az5;
import defpackage.c64;
import defpackage.d64;
import defpackage.eb0;
import defpackage.j;
import defpackage.m1b;
import defpackage.p1b;
import defpackage.pra;
import defpackage.q1b;
import defpackage.qra;
import defpackage.rya;
import defpackage.sra;
import defpackage.te6;
import defpackage.y1b;
import defpackage.zg0;
import io.bidmachine.AdsFormat;
import io.bidmachine.AdsType;
import io.bidmachine.ContextProvider;
import io.bidmachine.HeaderBiddingAdRequestParams;
import io.bidmachine.HeaderBiddingAdapter;
import io.bidmachine.HeaderBiddingCollectParamsCallback;
import io.bidmachine.InitializationParams;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.NetworkConfigParams;
import io.bidmachine.NetworkInitializationCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class GAMAdapter extends HeaderBiddingAdapter {
    public d a;

    public GAMAdapter() {
        super("gam", "", "3.8.0.3", 16, new AdsType[]{AdsType.Banner, AdsType.Interstitial, AdsType.Rewarded});
    }

    @Override // io.bidmachine.NetworkAdapter
    public final void clearAuction(NetworkAdUnit networkAdUnit) {
        d dVar = this.a;
        if (dVar != null) {
            dVar.d.e(networkAdUnit);
        }
    }

    @Override // io.bidmachine.NetworkAdapter
    public final qra createBanner() {
        d dVar = this.a;
        if (dVar != null) {
            return new a(dVar);
        }
        zg0.p("GAMNetwork is null");
        return null;
    }

    @Override // io.bidmachine.NetworkAdapter
    public final sra createInterstitial() {
        d dVar = this.a;
        if (dVar != null) {
            return new b(dVar, 0);
        }
        zg0.p("GAMNetwork is null");
        return null;
    }

    @Override // io.bidmachine.NetworkAdapter
    public final sra createRewarded() {
        d dVar = this.a;
        if (dVar != null) {
            return new b(dVar, 1);
        }
        zg0.p("GAMNetwork is null");
        return null;
    }

    @Override // io.bidmachine.NetworkAdapter
    public final String getNetworkSdkVersion() {
        d dVar = this.a;
        if (dVar == null) {
            return null;
        }
        try {
            return dVar.c.b().toString();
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
        d dVar = this.a;
        return dVar != null && dVar.b.get();
    }

    @Override // io.bidmachine.HeaderBiddingAdapter
    public final void onCollectHeaderBiddingParams(ContextProvider contextProvider, pra praVar, NetworkAdUnit networkAdUnit, HeaderBiddingAdRequestParams headerBiddingAdRequestParams, HeaderBiddingCollectParamsCallback headerBiddingCollectParamsCallback) {
        d64 d64Var;
        AdsFormat parent;
        String mediationParameter = networkAdUnit.getMediationParameter("ad_unit_id");
        if (TextUtils.isEmpty(mediationParameter)) {
            headerBiddingCollectParamsCallback.onCollectFail(eb0.a("ad_unit_id not found"));
            return;
        }
        d dVar = this.a;
        if (dVar == null) {
            headerBiddingCollectParamsCallback.onCollectFail(eb0.a("GAM network is null"));
            return;
        }
        a64 a64Var = dVar.d;
        synchronized (a64Var.k) {
            f fVarA = a64Var.a(mediationParameter);
            if (fVarA != null) {
                synchronized (a64Var.l) {
                    az5.b(a64Var.a, new j(25, networkAdUnit, fVarA));
                    a64Var.j.put(networkAdUnit, fVarA);
                }
                d64Var = fVarA.d;
            } else {
                d64Var = null;
            }
        }
        d dVar2 = this.a;
        AdsFormat adsFormat = praVar.getAdRequestParameters().getAdsFormat();
        a64 a64Var2 = dVar2.d;
        if (!a64Var2.c(adsFormat) && (parent = adsFormat.getParent()) != null) {
            a64Var2.c(parent);
        }
        if (d64Var == null) {
            headerBiddingCollectParamsCallback.onCollectFail(eb0.a("Can't find idle ad"));
            return;
        }
        HashMap map = new HashMap();
        map.put("ad_unit_id", d64Var.a);
        map.put("score", String.valueOf(d64Var.b));
        map.put("price", String.valueOf(d64Var.c));
        headerBiddingCollectParamsCallback.onCollectFinished(map);
    }

    @Override // io.bidmachine.NetworkAdapter
    public final void onLossAuction(NetworkAdUnit networkAdUnit) {
        d dVar = this.a;
        if (dVar != null) {
            dVar.d.e(networkAdUnit);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:8:0x0022 A[EDGE_INSN: B:8:0x0022->B:30:0x0070 BREAK  A[LOOP:3: B:26:0x0057->B:138:?]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:34:0x0083. Please report as an issue. */
    @Override // io.bidmachine.NetworkAdapter
    public final void onNetworkInitialize(ContextProvider contextProvider, InitializationParams initializationParams, NetworkConfigParams networkConfigParams, NetworkInitializationCallback networkInitializationCallback) {
        m1b m1bVarB;
        y1b y1bVar;
        boolean z;
        HashMap map;
        c64 c64VarV;
        boolean z2;
        boolean z3;
        boolean z4;
        String strRemoveFromNetworkParams = networkConfigParams.removeFromNetworkParams("supported_versions_range");
        if (TextUtils.isEmpty(strRemoveFromNetworkParams)) {
            networkInitializationCallback.onFail("supported_versions_range not provided");
            return;
        }
        ArrayList arrayList = p1b.a;
        q1b q1bVarB = q1b.b(strRemoveFromNetworkParams);
        if (q1bVarB == null) {
            y1bVar = null;
            break;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                m1bVarB = null;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            y1b y1bVar2 = (y1b) ((Pair) obj).second;
            if (Build.VERSION.SDK_INT >= y1bVar2.a) {
                try {
                    m1bVarB = y1bVar2.b();
                } catch (Throwable unused) {
                    m1bVarB = null;
                }
                if (m1bVarB != null) {
                    break;
                }
            }
        }
        if (m1bVarB == null || !q1bVarB.a(m1bVarB)) {
            y1bVar = null;
            break;
        }
        int size2 = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size2) {
                y1bVar = null;
                break;
            }
            Object obj2 = arrayList.get(i3);
            i3++;
            Pair pair = (Pair) obj2;
            if (((q1b) pair.first).a(m1bVarB)) {
                y1bVar = (y1b) pair.second;
                break;
            }
        }
        if (y1bVar == null) {
            networkInitializationCallback.onFail("Unsupported GAM version (VersionWrapper not found)");
            return;
        }
        Context applicationContext = contextProvider.getApplicationContext();
        try {
            switch (y1bVar.c) {
                case 0:
                    try {
                        Bundle bundle = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128).metaData;
                        z4 = bundle == null ? false : !TextUtils.isEmpty(bundle.getString("com.google.android.gms.ads.APPLICATION_ID"));
                    } catch (Exception unused2) {
                    }
                    if (z4) {
                        int i4 = AdManagerAdView.a;
                        z = true;
                    } else {
                        z = false;
                    }
                    break;
                case 1:
                    try {
                        Bundle bundle2 = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128).metaData;
                        z3 = bundle2 == null ? false : !TextUtils.isEmpty(bundle2.getString("com.google.android.gms.ads.APPLICATION_ID"));
                    } catch (Exception unused3) {
                    }
                    if (z3) {
                        int i5 = AdManagerAdView.a;
                        z = true;
                    } else {
                        z = false;
                    }
                    break;
                default:
                    try {
                        Bundle bundle3 = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128).metaData;
                        z2 = bundle3 == null ? false : !TextUtils.isEmpty(bundle3.getString("com.google.android.gms.ads.APPLICATION_ID"));
                    } catch (Exception unused4) {
                    }
                    if (z2) {
                        int i6 = AdManagerAdView.a;
                        z = true;
                    } else {
                        z = false;
                    }
                    break;
            }
        } catch (Exception unused5) {
        }
        if (!z) {
            networkInitializationCallback.onFail("GAM is absent or used unsupported version");
            return;
        }
        String strRemoveFromNetworkParams2 = networkConfigParams.removeFromNetworkParams("waterfall_configurations");
        if (TextUtils.isEmpty(strRemoveFromNetworkParams2)) {
            networkInitializationCallback.onFail("waterfall_configurations not provided");
            return;
        }
        HashMap map2 = new HashMap();
        try {
            JSONArray jSONArray = new JSONArray(strRemoveFromNetworkParams2);
            for (int i7 = 0; i7 < jSONArray.length(); i7++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i7);
                if (jSONObjectOptJSONObject != null && (c64VarV = te6.V(jSONObjectOptJSONObject)) != null) {
                    map2.put(c64VarV.a, c64VarV);
                }
            }
            map = map2;
        } catch (Throwable unused6) {
            map = null;
        }
        if (map == null || map.isEmpty()) {
            networkInitializationCallback.onFail("waterfall_configurations is empty");
            return;
        }
        String strRemoveFromNetworkParams3 = networkConfigParams.removeFromNetworkParams("request_agent");
        String strRemoveFromNetworkParams4 = networkConfigParams.removeFromNetworkParams("expiration_time");
        Handler handler = rya.a;
        int i8 = 3600;
        if (!TextUtils.isEmpty(strRemoveFromNetworkParams4)) {
            try {
                i8 = Integer.parseInt(strRemoveFromNetworkParams4);
            } catch (Throwable unused7) {
            }
        }
        d dVar = new d(applicationContext, y1bVar, map, strRemoveFromNetworkParams3, TimeUnit.SECONDS.toMillis(i8), Boolean.parseBoolean(networkConfigParams.removeFromNetworkParams("override_callbacks")));
        this.a = dVar;
        if (!dVar.b.getAndSet(true)) {
            try {
                switch (dVar.c.c) {
                    case 0:
                        MobileAds.initialize(applicationContext);
                        break;
                    case 1:
                        MobileAds.initialize(applicationContext);
                        break;
                    default:
                        MobileAds.initialize(applicationContext);
                        break;
                }
            } catch (Throwable unused8) {
            }
        }
        a64 a64Var = this.a.d;
        a64Var.getClass();
        for (AdsFormat adsFormat : AdsFormat.values()) {
            a64Var.c(adsFormat);
        }
        networkInitializationCallback.onSuccess();
    }
}
