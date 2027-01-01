package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import defpackage.do3;
import defpackage.v6c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class u5 extends n5 {
    private static JSONObject j;
    private static final Object k = new Object();
    private static final Map l = do3.o();
    private final e3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f674h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final b f675i;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface b {
        void a(JSONArray jSONArray);
    }

    public u5(e3 e3Var, Context context, com.applovin.impl.sdk.l lVar, b bVar) {
        super("TaskCollectSignals", lVar);
        this.g = e3Var;
        this.f674h = context;
        this.f675i = bVar;
    }

    public static void a(JSONObject jSONObject, com.applovin.impl.sdk.l lVar) {
        try {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "ad_unit_signal_providers", (JSONObject) null);
            if (jSONObject2 != null) {
                for (String str : JsonUtils.toList(jSONObject2.names())) {
                    l.put(str, new HashSet(JsonUtils.getList(jSONObject2, str, null)));
                }
            }
        } catch (JSONException e) {
            com.applovin.impl.sdk.p.c("TaskCollectSignals", "Failed to parse ad unit signal providers for JSON object: " + jSONObject, e);
            lVar.E().a("TaskCollectSignals", "parseAdUnitSignalProvidersJSON", e);
        }
    }

    private void b(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        Set set = (Set) l.get(this.g.b());
        if (set == null || set.isEmpty()) {
            a("No signal providers found for ad unit: " + this.g.b(), (Throwable) null);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
            if (set.contains(JsonUtils.getString(jSONObject2, "name", null))) {
                jSONArray2.put(jSONObject2);
            }
        }
        a(jSONArray2, jSONObject);
    }

    @Override // java.lang.Runnable
    public void run() {
        JSONArray jSONArray;
        try {
            synchronized (k) {
                jSONArray = JsonUtils.getJSONArray(j, "signal_providers", null);
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                if (l.size() > 0) {
                    b(jSONArray, j);
                    return;
                } else {
                    a(jSONArray, j);
                    return;
                }
            }
            if (com.applovin.impl.sdk.p.a()) {
                this.c.k(this.b, "Unable to find cached signal providers, fetching signal providers from SharedPreferences.");
            }
            JSONObject jSONObject = new JSONObject((String) this.a.a(e5.F, JsonUtils.EMPTY_JSON));
            JSONArray jSONArray2 = JsonUtils.getJSONArray(jSONObject, "signal_providers", null);
            if (jSONArray2 != null && jSONArray2.length() != 0) {
                if (l.size() > 0) {
                    b(jSONArray2, jSONObject);
                    return;
                } else {
                    a(jSONArray2, jSONObject);
                    return;
                }
            }
            a("No signal providers found", (Throwable) null);
        } catch (InterruptedException e) {
            a("Failed to wait for signals", e);
            this.a.E().a("TaskCollectSignals", "waitForSignals", e);
        } catch (JSONException e2) {
            a("Failed to parse signals JSON", e2);
            this.a.E().a("TaskCollectSignals", "parseSignalsJSON", e2);
        } catch (Throwable th) {
            a("Failed to collect signals", th);
            this.a.E().a("TaskCollectSignals", "collectSignals", th);
        }
    }

    private void a(i5 i5Var, h5.a aVar) {
        if (i5Var.r()) {
            AppLovinSdkUtils.runOnUiThread(new v6c(this, 2, i5Var, aVar));
        } else {
            this.a.Z().collectSignal(i5Var, this.f674h, aVar);
        }
    }

    private void a(String str, Throwable th) {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "No signals collected: " + str, th);
        }
        b bVar = this.f675i;
        if (bVar != null) {
            bVar.a(new JSONArray());
        }
    }

    public static void a(JSONObject jSONObject) {
        synchronized (k) {
            j = jSONObject;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(i5 i5Var, h5.a aVar) {
        this.a.Z().collectSignal(i5Var, this.f674h, aVar);
    }

    private void a(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        c cVar = new c(jSONArray.length(), this.f675i, this.a);
        this.a.s0().a(new x6(this.a, "timeoutCollectSignal", cVar), i6.b.TIMEOUT, ((Long) this.a.a(v3.M7)).longValue());
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            a(new i5(this.g, jSONArray.getJSONObject(i2), jSONObject, this.a), cVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class c implements h5.a, Runnable {
        private final b a;
        private final Object b;
        private int c;
        private final AtomicBoolean d;
        private final Collection e;
        private final com.applovin.impl.sdk.l f;
        private final com.applovin.impl.sdk.p g;

        private c(int i2, b bVar, com.applovin.impl.sdk.l lVar) {
            this.c = i2;
            this.a = bVar;
            this.f = lVar;
            this.g = lVar.Q();
            this.b = new Object();
            this.e = new ArrayList(i2);
            this.d = new AtomicBoolean();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            ArrayList arrayList;
            synchronized (this.b) {
                arrayList = new ArrayList(this.e);
            }
            JSONArray jSONArray = new JSONArray();
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                h5 h5Var = (h5) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    i5 i5VarF = h5Var.f();
                    jSONObject.put("name", i5VarF.c());
                    jSONObject.put("class", i5VarF.b());
                    jSONObject.put("adapter_version", h5Var.a());
                    jSONObject.put("sdk_version", h5Var.d());
                    JSONObject jSONObject2 = new JSONObject();
                    MaxError maxErrorC = h5Var.c();
                    if (maxErrorC != null) {
                        jSONObject2.put("error_message", maxErrorC.getMessage());
                    } else {
                        jSONObject2.put("signal", h5Var.e());
                    }
                    jSONObject2.put("signal_collection_time_ms", h5Var.b());
                    jSONObject2.put("is_cached", h5Var.g());
                    jSONObject.put("data", jSONObject2);
                    jSONArray.put(jSONObject);
                    if (com.applovin.impl.sdk.p.a()) {
                        this.g.a("TaskCollectSignals", "Collected signal from " + i5VarF);
                    }
                } catch (JSONException e) {
                    if (com.applovin.impl.sdk.p.a()) {
                        this.g.a("TaskCollectSignals", "Failed to create signal data", e);
                    }
                    this.f.E().a("TaskCollectSignals", "createSignalsData", e);
                }
            }
            a(jSONArray);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.d.compareAndSet(false, true)) {
                a();
            }
        }

        @Override // com.applovin.impl.h5.a
        public void a(h5 h5Var) {
            boolean z;
            synchronized (this.b) {
                this.e.add(h5Var);
                int i2 = this.c - 1;
                this.c = i2;
                z = i2 < 1;
            }
            if (z && this.d.compareAndSet(false, true)) {
                if (u7.i() && ((Boolean) this.f.a(c5.Q)).booleanValue()) {
                    this.f.s0().a((n5) new x6(this.f, "handleSignalCollectionCompleted", new z8(this, 2)), i6.b.MEDIATION);
                } else {
                    a();
                }
            }
        }

        private void a(JSONArray jSONArray) {
            b bVar = this.a;
            if (bVar != null) {
                bVar.a(jSONArray);
            }
        }
    }
}
