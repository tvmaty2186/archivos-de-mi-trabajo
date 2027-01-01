package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.mediation.MaxAdWaterfallInfoImpl;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MaxNetworkResponseInfoImpl;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxErrorCode;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinSdkUtils;
import defpackage.d5c;
import defpackage.ij6;
import defpackage.iub;
import defpackage.k5c;
import defpackage.qub;
import defpackage.yz0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class k6 extends n5 {
    private static final AtomicBoolean o = new AtomicBoolean();
    private final e3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final JSONObject f571h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f572i;
    private final com.applovin.impl.mediation.ads.a.InterfaceC0023a j;
    private final WeakReference k;
    private final String l;
    private long m;
    private final List n;

    public k6(e3 e3Var, JSONObject jSONObject, Context context, com.applovin.impl.sdk.l lVar, com.applovin.impl.mediation.ads.a.InterfaceC0023a interfaceC0023a) {
        super("TaskProcessMediationWaterfall", lVar, e3Var.b());
        this.g = e3Var;
        this.f571h = jSONObject;
        this.j = interfaceC0023a;
        this.k = new WeakReference(context);
        this.l = JsonUtils.getString(jSONObject, "mcode", "");
        JSONArray jSONArrayO = qub.o(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, jSONObject);
        this.f572i = new ArrayList(jSONArrayO.length());
        for (int i2 = 0; i2 < jSONArrayO.length(); i2++) {
            this.f572i.add(c3.a(e3Var, JsonUtils.getJSONObject(jSONArrayO, i2, (JSONObject) null), jSONObject, lVar));
        }
        this.n = new ArrayList(this.f572i.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(MaxError maxError) {
        ArrayList arrayList = new ArrayList(this.n.size());
        for (MaxNetworkResponseInfo maxNetworkResponseInfo : this.n) {
            if (maxNetworkResponseInfo.getAdLoadState() == MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD) {
                arrayList.add(maxNetworkResponseInfo);
            }
        }
        if (arrayList.size() > 0) {
            StringBuilder sb = new StringBuilder("======FAILED AD LOADS======\n");
            int i2 = 0;
            while (i2 < arrayList.size()) {
                MaxNetworkResponseInfo maxNetworkResponseInfo2 = (MaxNetworkResponseInfo) arrayList.get(i2);
                i2++;
                sb.append(i2);
                sb.append(") ");
                sb.append(maxNetworkResponseInfo2.getMediatedNetwork().getName());
                sb.append("\n..code: ");
                sb.append(maxNetworkResponseInfo2.getError().getCode());
                sb.append("\n..message: ");
                sb.append(maxNetworkResponseInfo2.getError().getMessage());
                sb.append("\n");
            }
            ((MaxErrorImpl) maxError).setAdLoadFailureInfo(sb.toString());
        }
        String strB = this.g.b();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.m;
        if (com.applovin.impl.sdk.p.a()) {
            com.applovin.impl.sdk.p pVar = this.c;
            String str = this.b;
            StringBuilder sbR = ij6.r(jElapsedRealtime, "Waterfall failed in ", "ms for ");
            sbR.append(this.g.a().getLabel());
            sbR.append(" ad unit ");
            sbR.append(strB);
            sbR.append(" with error: ");
            sbR.append(maxError);
            pVar.d(str, sbR.toString());
        }
        ((MaxErrorImpl) maxError).setWaterfall(new MaxAdWaterfallInfoImpl(null, JsonUtils.getString(this.f571h, "waterfall_name", ""), JsonUtils.getString(this.f571h, "waterfall_test_name", ""), jElapsedRealtime, this.n, this.g, JsonUtils.optList(JsonUtils.getJSONArray(this.f571h, "mwf_info_urls", null), Collections.EMPTY_LIST), this.l, JsonUtils.getString(this.f571h, "event_id", "")));
        x2.a(this.j, strB, maxError);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(c3 c3Var) {
        this.a.c0().c(c3Var);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.m;
        if (com.applovin.impl.sdk.p.a()) {
            com.applovin.impl.sdk.p pVar = this.c;
            String str = this.b;
            StringBuilder sbR = ij6.r(jElapsedRealtime, "Waterfall loaded in ", "ms from ");
            sbR.append(c3Var.c());
            sbR.append(" for ");
            sbR.append(this.g.a().getLabel());
            sbR.append(" ad unit ");
            sbR.append(this.g.b());
            pVar.d(str, sbR.toString());
        }
        c3Var.a(new MaxAdWaterfallInfoImpl(c3Var, jElapsedRealtime, this.n, this.l));
        x2.f(this.j, c3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        u7.a("MAX SDK Not Initialized In Test Mode", "Test ads may not load. Please force close and restart the app if you experience issues.", this.a.w0());
    }

    @Override // java.lang.Runnable
    public void run() {
        MaxErrorImpl maxErrorImpl;
        this.m = SystemClock.elapsedRealtime();
        int i2 = 0;
        if (this.f571h.optBoolean("is_testing", false) && !this.a.u0().c() && o.compareAndSet(false, true)) {
            AppLovinSdkUtils.runOnUiThread(new iub(this, 27));
        }
        String strB = this.g.b();
        MaxAdFormat maxAdFormatA = this.g.a();
        if (this.f572i.size() > 0) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.b, "Starting waterfall for " + maxAdFormatA.getLabel() + " ad unit " + strB + " with " + this.f572i.size() + " ad(s)...");
            }
            this.a.s0().a(new b(i2, this.f572i));
            return;
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.c.k(this.b, "No ads were returned from the server for " + maxAdFormatA.getLabel() + " ad unit " + strB);
        }
        u7.a(strB, maxAdFormatA, this.f571h, this.a);
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f571h, "settings", new JSONObject());
        long j = JsonUtils.getLong(jSONObject, "alfdcs", 0L);
        if (a4.a(this.f571h, strB, this.a)) {
            maxErrorImpl = new MaxErrorImpl(MaxErrorCode.INVALID_AD_UNIT_ID, yz0.h("Ad Unit ID ", strB, " is invalid or disabled.\nMake sure to use an Ad Unit ID from the MAX dashboard that is enabled and configured for the current application.\nFor more information, see https://support.axon.ai/en/max/getting-started#step-2-create-an-ad-unit\nNote: New ad units cannot load ads until 30-60 minutes after they are created"));
            if (u7.c(this.a) && ((Boolean) this.a.a(c5.L6)).booleanValue()) {
                j = 0;
            }
        } else {
            maxErrorImpl = new MaxErrorImpl(204, "MAX returned no eligible ads from any mediated networks for this app/device");
        }
        if (j <= 0) {
            b(maxErrorImpl);
            return;
        }
        long millis = TimeUnit.SECONDS.toMillis(j);
        d5c d5cVar = new d5c(3, this, maxErrorImpl);
        if (JsonUtils.getBoolean(jSONObject, "alfdcs_iba", Boolean.FALSE).booleanValue()) {
            i0.a(millis, this.a, d5cVar);
        } else {
            AppLovinSdkUtils.runOnUiThreadDelayed(d5cVar, millis);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class b extends n5 {
        private final long g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f573h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final c3 f574i;
        private final List j;

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public class a extends m3 {
            final /* synthetic */ MaxAdFormat b;
            final /* synthetic */ String c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(com.applovin.impl.mediation.ads.a.InterfaceC0023a interfaceC0023a, MaxAdFormat maxAdFormat, String str) {
                super(interfaceC0023a);
                this.b = maxAdFormat;
                this.c = str;
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoadFailed(String str, MaxError maxError) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - b.this.g;
                com.applovin.impl.sdk.p unused = b.this.c;
                if (com.applovin.impl.sdk.p.a()) {
                    com.applovin.impl.sdk.p pVar = b.this.c;
                    String str2 = b.this.b;
                    StringBuilder sbR = ij6.r(jElapsedRealtime, "Ad failed to load in ", " ms for ");
                    sbR.append(this.b.getLabel());
                    sbR.append(" ad unit ");
                    sbR.append(str);
                    sbR.append(" with error: ");
                    sbR.append(maxError);
                    pVar.a(str2, sbR.toString());
                }
                b.this.b("failed to load ad: " + maxError.getCode());
                b bVar = b.this;
                bVar.a(bVar.f574i, MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, jElapsedRealtime, maxError);
                if (b.this.f573h >= b.this.j.size() - 1) {
                    k6.this.b(new MaxErrorImpl(-5001, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info."));
                } else {
                    b bVar2 = b.this;
                    b.this.a.s0().a((n5) new b(bVar2.f573h + 1, b.this.j), i6.b.MEDIATION);
                }
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoaded(MaxAd maxAd) {
                b.this.b("loaded ad");
                long jElapsedRealtime = SystemClock.elapsedRealtime() - b.this.g;
                com.applovin.impl.sdk.p unused = b.this.c;
                if (com.applovin.impl.sdk.p.a()) {
                    com.applovin.impl.sdk.p pVar = b.this.c;
                    String str = b.this.b;
                    StringBuilder sbR = ij6.r(jElapsedRealtime, "Ad loaded in ", "ms for ");
                    k5c.q(this.b, sbR, " ad unit ");
                    qub.x(sbR, this.c, pVar, str);
                }
                c3 c3Var = (c3) maxAd;
                b.this.a(c3Var, MaxNetworkResponseInfo.AdLoadState.AD_LOADED, jElapsedRealtime, null);
                int i2 = b.this.f573h;
                while (true) {
                    i2++;
                    int size = b.this.j.size();
                    b bVar = b.this;
                    if (i2 >= size) {
                        k6.this.b(c3Var);
                        return;
                    }
                    bVar.a((c3) bVar.j.get(i2), MaxNetworkResponseInfo.AdLoadState.AD_LOAD_NOT_ATTEMPTED, -1L, null);
                }
            }
        }

        private b(int i2, List list) {
            super(k6.this.b, k6.this.a, k6.this.g.b());
            this.g = SystemClock.elapsedRealtime();
            this.f573h = i2;
            this.f574i = (c3) list.get(i2);
            this.j = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(c3 c3Var, MaxNetworkResponseInfo.AdLoadState adLoadState, long j, MaxError maxError) {
            k6.this.n.add(new MaxNetworkResponseInfoImpl(adLoadState, a4.a(c3Var.b()), c3Var.F(), c3Var.Z(), j, c3Var.C(), maxError));
        }

        @Override // java.lang.Runnable
        public void run() {
            String strB = k6.this.g.b();
            MaxAdFormat maxAdFormatA = k6.this.g.a();
            if (com.applovin.impl.sdk.p.a()) {
                com.applovin.impl.sdk.p pVar = this.c;
                String str = this.b;
                StringBuilder sb = new StringBuilder("Loading ad ");
                sb.append(this.f573h + 1);
                sb.append(" of ");
                sb.append(this.j.size());
                sb.append(" from ");
                sb.append(this.f574i.c());
                sb.append(" for ");
                sb.append(maxAdFormatA.getLabel());
                sb.append(" ad unit ");
                qub.x(sb, strB, pVar, str);
            }
            b("started to load ad");
            Context context = (Context) k6.this.k.get();
            Activity activityW0 = context instanceof Activity ? (Activity) context : this.a.w0();
            this.a.c0().b(this.f574i);
            this.a.Z().loadThirdPartyMediatedAd(strB, this.f574i, activityW0, new a(k6.this.j, maxAdFormatA, strB));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(String str) {
        }
    }
}
