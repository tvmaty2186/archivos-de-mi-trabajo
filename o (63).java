package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import defpackage.qub;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class o {
    private final String a;
    private final String b;
    private final q8 c;
    private final List d;
    private final List e;
    private boolean f = false;

    public o(JSONObject jSONObject, Map map, MaxAdFormat maxAdFormat, com.applovin.impl.sdk.l lVar) {
        this.a = JsonUtils.getString(jSONObject, "name", "");
        this.b = JsonUtils.getString(jSONObject, "experiment", null);
        this.c = a(jSONObject);
        this.d = a("bidders", jSONObject, map, maxAdFormat, lVar);
        this.e = a("waterfall", jSONObject, map, maxAdFormat, lVar);
    }

    private List a(String str, JSONObject jSONObject, Map map, MaxAdFormat maxAdFormat, com.applovin.impl.sdk.l lVar) {
        i3 i3Var;
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayO = qub.o(str, jSONObject);
        for (int i2 = 0; i2 < jSONArrayO.length(); i2++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArrayO, i2, (JSONObject) null);
            if (jSONObject2 != null && (i3Var = (i3) map.get(JsonUtils.getString(jSONObject2, "adapter_class", ""))) != null) {
                if (i3Var.C()) {
                    this.f = true;
                }
                arrayList.add(new o8(jSONObject2, maxAdFormat, i3Var, lVar));
            }
        }
        return arrayList;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public q8 d() {
        return this.c;
    }

    public List e() {
        return this.e;
    }

    public boolean f() {
        return this.f;
    }

    private q8 a(JSONObject jSONObject) {
        return new q8(JsonUtils.getJSONObject(jSONObject, "targeting"));
    }

    public List a() {
        return this.d;
    }
}
