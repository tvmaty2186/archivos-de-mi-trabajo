package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import defpackage.dv9;
import defpackage.qub;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class x7 implements v4 {
    private final List a;

    private x7(List list) {
        this.a = list;
    }

    public static x7 a(u8 u8Var, x7 x7Var, z7 z7Var, com.applovin.impl.sdk.l lVar) {
        try {
            List listB = x7Var != null ? x7Var.b() : new ArrayList();
            Iterator it = u8Var.a("Verification").iterator();
            while (it.hasNext()) {
                w7 w7VarA = w7.a((u8) it.next(), z7Var, lVar);
                if (w7VarA != null) {
                    listB.add(w7VarA);
                }
            }
            return new x7(listB);
        } catch (Throwable th) {
            lVar.Q();
            if (com.applovin.impl.sdk.p.a()) {
                lVar.Q().a("VastAdVerifications", "Error occurred while initializing", th);
            }
            lVar.E().a("VastAdVerifications", th);
            return null;
        }
    }

    public List b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x7) {
            return this.a.equals(((x7) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return dv9.m(new StringBuilder("VastAdVerification{verifications='"), this.a, "'}");
    }

    public static x7 a(JSONObject jSONObject, com.applovin.impl.sdk.l lVar) {
        if (jSONObject == null) {
            return null;
        }
        JSONArray jSONArrayO = qub.o("verifications", jSONObject);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArrayO.length(); i2++) {
            w7 w7VarA = w7.a(JsonUtils.getJSONObject(jSONArrayO, i2, (JSONObject) null), lVar);
            if (w7VarA != null) {
                arrayList.add(w7VarA);
            }
        }
        return new x7(arrayList);
    }

    @Override // com.applovin.impl.v4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        if (this.a != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                jSONArray.put(((w7) it.next()).a());
            }
            JsonUtils.putJsonArray(jSONObject, "verifications", jSONArray);
        }
        return jSONObject;
    }
}
