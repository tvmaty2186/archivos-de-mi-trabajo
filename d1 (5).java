package com.tapjoy.internal;

import android.os.SystemClock;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.appsflyer.AdRevenueScheme;
import com.crazymaple.eventtracking.ApmOkHttpEventUploader;
import com.mbridge.msdk.MBridgeConstans;
import com.tapjoy.TJError;
import com.tapjoy.TJOfferwallDiscoverRequestListener;
import com.tapjoy.TJPlacementData;
import com.tapjoy.TJPlacementManager;
import com.tapjoy.TJPlacementRequestListener;
import com.tapjoy.TapjoyCache;
import com.tapjoy.TapjoyConnectCore;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.TapjoyException;
import com.tapjoy.TapjoyLog;
import com.tapjoy.TapjoyUtil;
import defpackage.a2c;
import defpackage.dd1;
import defpackage.do3;
import defpackage.eya;
import defpackage.js1;
import defpackage.qub;
import defpackage.v76;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d1 extends t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f2477i;
    public final c1 j;

    public d1() {
        EmptyList emptyList = EmptyList.INSTANCE;
        c1 c1Var = new c1();
        emptyList.getClass();
        this.f2477i = emptyList;
        this.j = c1Var;
    }

    public final void a(String str, String str2, boolean z, String str3, HashMap map, com.tapjoy.a0 a0Var) {
        str.getClass();
        str2.getClass();
        map.getClass();
        a0Var.getClass();
        c1 c1Var = this.j;
        c1Var.a = str2;
        c1Var.d = z;
        c1Var.c = str3;
        List<Pair> listS = v76.s(map);
        ArrayList arrayList = new ArrayList(dd1.o(listS, 10));
        for (Pair pair : listS) {
            String str4 = (String) pair.getFirst();
            Integer num = (Integer) ((Pair) pair.getSecond()).getFirst();
            arrayList.add(new x0(str4, (num != null && num.intValue() == -9999) ? null : (Integer) ((Pair) pair.getSecond()).getFirst(), (Integer) ((Pair) pair.getSecond()).getSecond()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            x0 x0Var = (x0) obj;
            if (x0Var.b != null || x0Var.c != null) {
                arrayList2.add(obj);
            }
        }
        this.f2477i = arrayList2;
        f2 f2VarA = e2.a(c(), b(), a().toString());
        TJPlacementData tJPlacementData = new TJPlacementData(c(), str, str2, f2VarA.b, UUID.randomUUID().toString());
        if (!Intrinsics.b(f2VarA.a("x-tapjoy-prerender"), MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
            tJPlacementData.setPrerenderingRequested(true);
        }
        TapjoyLog.d("Tapjoy-Server-Debug: " + f2VarA.a("X-Tapjoy-Debug"));
        if (!Intrinsics.b(f2VarA.a("x-tapjoy-handle-dismiss-on-pause"), MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
            tJPlacementData.setHandleDismissOnPause(true);
        }
        long j = f2VarA.e;
        if (j > 0) {
            long jElapsedRealtime = f2VarA.d;
            if (jElapsedRealtime <= 0) {
                int i3 = h2.d;
                jElapsedRealtime = SystemClock.elapsedRealtime() + h2.c;
            }
            long j2 = j - jElapsedRealtime;
            if (j2 > 0) {
                tJPlacementData.setRequestExpiration(Long.valueOf(SystemClock.elapsedRealtime() + j2));
            }
        } else {
            tJPlacementData.setRequestExpiration(0L);
        }
        int i4 = f2VarA.a;
        if (i4 == 0) {
            String str5 = f2VarA.b;
            if (str5 == null) {
                str5 = TapjoyErrorMessage.NETWORK_ERROR;
            }
            a0Var.b.a(a0Var.a, new TJError(i4, str5));
            return;
        }
        if (i4 != 200) {
            a0Var.b.a(a0Var.a);
            return;
        }
        String strA = f2VarA.a("Content-Type");
        if (!TextUtils.isEmpty(strA) && StringsKt.M(strA, "json", false)) {
            if (Intrinsics.b(f2VarA.a("X-Tapjoy-Disable-Preload"), "1")) {
                try {
                    if (f2VarA.b == null) {
                        throw new TapjoyException("PlacementRequest request failed due to null response");
                    }
                    try {
                        TapjoyLog.d("Disable preload flag is set for placement " + tJPlacementData.getPlacementName());
                        String str6 = f2VarA.b;
                        if (str6 == null) {
                            str6 = JsonUtils.EMPTY_JSON;
                        }
                        tJPlacementData.setRedirectURL(new JSONObject(str6).getString("redirect_url"));
                        tJPlacementData.setPreloadDisabled(true);
                        tJPlacementData.setHasProgressSpinner(true);
                        TapjoyLog.d("redirect_url:" + tJPlacementData.getRedirectURL());
                        a0Var.onContentRequestSuccess(tJPlacementData);
                        a0Var.b.a();
                        return;
                    } catch (JSONException unused) {
                        throw new TapjoyException("PlacementRequest request failed, malformed server response");
                    }
                } catch (TapjoyException e) {
                    a0Var.b.a(a0Var.a, new TJError(f2VarA.a, js1.i(e.getMessage(), " for placement ", tJPlacementData.getPlacementName())));
                    return;
                }
            }
            return;
        }
        a0Var.onContentRequestSuccess(tJPlacementData);
        String strA2 = f2VarA.a("x-tapjoy-cacheable-assets");
        try {
            if (!TJPlacementManager.canCachePlacement()) {
                TapjoyLog.i("Placement caching limit reached. No content will be cached for placement " + tJPlacementData.getPlacementName());
                a0Var.onCachingCompleted();
                return;
            }
            JSONArray jSONArray = new JSONArray(strA2);
            if (jSONArray.length() <= 0) {
                a0Var.onCachingCompleted();
                return;
            }
            TapjoyLog.i("Begin caching content for placement " + tJPlacementData.getPlacementName());
            TJPlacementManager.incrementPlacementCacheCount();
            tJPlacementData.setDidIncrementCache(true);
            TapjoyCache.getInstance().cacheAssetGroup(jSONArray, new eya(a0Var, 16));
        } catch (Exception e2) {
            a0Var.onCachingCompleted();
            TapjoyLog.d("Error while handling placement cache: " + e2.getMessage());
        }
    }

    public final HashMap b() {
        return qub.l("Content-Type", ApmOkHttpEventUploader.CONTENT_TYPE_JSON);
    }

    public final String c() {
        return do3.i(TapjoyConnectCore.getInstance().getPlacementURL(), "v2/content?");
    }

    public static final void a(f2 f2Var, TJOfferwallDiscoverRequestListener tJOfferwallDiscoverRequestListener) {
        f2Var.getClass();
        tJOfferwallDiscoverRequestListener.getClass();
        int i2 = f2Var.a;
        if (i2 == 200) {
            tJOfferwallDiscoverRequestListener.onContentRequestSuccess(f2Var);
        } else {
            tJOfferwallDiscoverRequestListener.onContentRequestFailure(new TJError(i2, "Unknown Error"));
        }
    }

    public static final void a(TJPlacementRequestListener tJPlacementRequestListener, int i2) {
        tJPlacementRequestListener.getClass();
        tJPlacementRequestListener.onCachingCompleted();
    }

    public final void a(String str, com.tapjoy.b0 b0Var) {
        str.getClass();
        b0Var.getClass();
        c1 c1Var = this.j;
        c1Var.a = str;
        c1Var.b = true;
        TapjoyUtil.runOnMainThread(new a2c(21, e2.a(c(), b(), a().toString()), b0Var));
    }

    @Override // com.tapjoy.internal.t0
    public final JSONObject a() throws JSONException {
        JSONObject jSONObjectA = super.a();
        c1 c1Var = this.j;
        c1Var.getClass();
        JSONObject jSONObject = new JSONObject();
        q.a(jSONObject, "name", c1Var.a);
        q.a(jSONObject, "entry_point", c1Var.c);
        q.a(jSONObject, "system_placement", Boolean.valueOf(c1Var.d));
        q.a(jSONObject, "offerwall_discover", Boolean.valueOf(c1Var.b));
        q.a(jSONObjectA, AdRevenueScheme.PLACEMENT, jSONObject);
        JSONArray jSONArray = new JSONArray();
        for (x0 x0Var : this.f2477i) {
            x0Var.getClass();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", x0Var.a);
            Integer num = x0Var.b;
            if (num != null) {
                q.a(jSONObject2, "balance", Integer.valueOf(num.intValue()));
            }
            Integer num2 = x0Var.c;
            if (num2 != null) {
                q.a(jSONObject2, "amount_required", Integer.valueOf(num2.intValue()));
            }
            jSONArray.put(jSONObject2);
        }
        Unit unit = Unit.a;
        q.a(jSONObjectA, "currencies", jSONArray);
        q.a(jSONObjectA, "retry", null);
        return jSONObjectA;
    }
}
