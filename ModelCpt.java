package com.mbridge.msdk.config.component.model;

import android.text.TextUtils;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.config.component.base.a;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.foundation.tools.q0;
import defpackage.do3;
import defpackage.ol6;
import defpackage.qub;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class ModelCpt extends a {
    private String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, Object> f1241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, Object> f1242i;
    private String j;
    private int k = 0;
    private boolean l = false;
    private String m;

    private b a(boolean z, String str, Object obj) {
        return f(b(z, str, obj));
    }

    private List<b> e(Map<String, Object> map) {
        HashMap map2 = new HashMap(map);
        ArrayList arrayList = new ArrayList();
        b bVarF = f(map);
        if (bVarF != null) {
            arrayList.add(bVarF);
        }
        b bVarB = b("914003", map2);
        if (bVarB != null) {
            arrayList.add(bVarB);
        }
        return arrayList;
    }

    private Map<String, Object> f() {
        Map<String, Object> mapD;
        String strValueOf = String.valueOf(this.m);
        if (strValueOf.startsWith("SELECT") || strValueOf.startsWith("select")) {
            mapD = com.mbridge.msdk.config.component.database.a.a().d(strValueOf);
        } else {
            mapD = (strValueOf.startsWith("DELETE") || strValueOf.startsWith(RequestParameters.SUBRESOURCE_DELETE)) ? com.mbridge.msdk.config.component.database.a.a().a(strValueOf) : com.mbridge.msdk.config.component.database.a.a().c(strValueOf);
        }
        Object obj = mapD.get(c.c("code"));
        return (obj instanceof Integer ? ((Integer) obj).intValue() : 0) == 1 ? b(true, "", mapD.get(c.c("data"))) : b(false, qub.h("reason", mapD), null);
    }

    private Map<String, Object> g() {
        String str;
        boolean z;
        try {
            for (Map.Entry<String, Object> entry : this.f1242i.entrySet()) {
                if (entry != null && !TextUtils.isEmpty(entry.getKey())) {
                    String key = entry.getKey();
                    if (!TextUtils.isEmpty(key)) {
                        com.mbridge.msdk.config.component.common.util.b.a(com.mbridge.msdk.foundation.controller.c.n().d()).b(key, String.valueOf(entry.getValue()));
                    }
                }
            }
            z = true;
            str = "";
        } catch (Exception e) {
            str = "Failed to modify shared preferences: " + e.getMessage();
            q0.b("ModelCpt", str);
            z = false;
        }
        return b(z, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        a(e(f()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        a(e(g()));
    }

    private List<b> j() {
        if (TextUtils.isEmpty(this.m)) {
            return new ArrayList();
        }
        if (this.l) {
            return a(f(f()));
        }
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new ol6(this, 1));
        return new ArrayList();
    }

    private List<b> k() {
        Map<String, Object> map = this.f1241h;
        if (map == null || this.d == null || this.f1242i == null) {
            return a(a(false, "Config parameters is null", (Object) null));
        }
        String str = (String) map.get(c.c("120"));
        if (TextUtils.isEmpty(str)) {
            return a(a(false, "Scope name is empty", (Object) null));
        }
        String str2 = "";
        while (true) {
            boolean z = false;
            for (Map.Entry<String, Object> entry : this.f1242i.entrySet()) {
                if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !c.c("120").equals(entry.getKey())) {
                    try {
                        String key = entry.getKey();
                        String str3 = str + "." + key;
                        com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVarA = c.a(this.d, str3);
                        if (aVarA == null) {
                            continue;
                        } else if (aVarA.a(str3, key, entry.getValue()).intValue() == 1) {
                            z = true;
                        }
                    } catch (Exception e) {
                        str2 = "Failed to modify data in scope: " + e.getMessage();
                        q0.b("ModelCpt", str2);
                    }
                }
            }
            return a(a(z, str2, (Object) null));
        }
    }

    private List<b> l() {
        Map<String, Object> map;
        if (this.f1241h == null || this.d == null || (map = this.f1242i) == null) {
            return a(a(false, "Config parameters is null", (Object) null));
        }
        String str = "";
        while (true) {
            boolean z = false;
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry != null && !TextUtils.isEmpty(entry.getKey())) {
                    try {
                        z = this.d.a(entry.getKey(), entry.getValue()).intValue() == 1;
                        if (!z) {
                            str = "Failed to modify data";
                        }
                    } catch (Exception e) {
                        str = "Failed to modify data without scope: " + e.getMessage();
                        q0.b("ModelCpt", str);
                    }
                }
            }
            return a(a(z, str, (Object) null));
        }
    }

    private List<b> m() {
        if (this.l) {
            return a(f(g()));
        }
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new ol6(this, 0));
        return new ArrayList();
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        this.f = "914001";
        this.f1241h = map;
        if (map.isEmpty()) {
            q0.b("ModelCpt", "Config parameters is null");
            return;
        }
        this.g = map.containsKey(c.c("120")) ? "withScope" : "withoutScope";
        Object obj = map.get(c.c("121"));
        if (obj instanceof Map) {
            this.f1242i = (Map) obj;
        }
        Object obj2 = map.get(c.c("117"));
        if (obj2 != null) {
            this.j = String.valueOf(obj2);
        }
        Object obj3 = map.get(c.c("background"));
        if (obj3 != null) {
            this.k = Integer.parseInt(String.valueOf(obj3));
        }
        Object obj4 = map.get(c.c("209"));
        if (obj4 != null) {
            this.l = "1".equals(String.valueOf(obj4));
        }
        Object obj5 = map.get(c.c("118"));
        if (obj5 != null) {
            this.m = String.valueOf(obj5);
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<b> d() {
        ArrayList arrayList = new ArrayList(super.d());
        try {
            if (c.c("313").equals(this.j)) {
                arrayList.addAll(j());
                return arrayList;
            }
            if (c.c("314").equals(this.j)) {
                arrayList.addAll(m());
                return arrayList;
            }
            if (this.g.equals("withScope")) {
                arrayList.addAll(k());
                return arrayList;
            }
            arrayList.addAll(l());
            return arrayList;
        } catch (Exception e) {
            q0.b("ModelCpt", "Error during execution: " + e.getMessage());
            arrayList.addAll(a(a(false, do3.g(e, new StringBuilder("Execution failed: ")), (Object) null)));
            return arrayList;
        }
    }

    private b f(Map<String, Object> map) {
        return b("914002", map);
    }

    private Map<String, Object> b(boolean z, String str, Object obj) {
        HashMap map = new HashMap();
        map.put(c.c("500"), Integer.valueOf(z ? 1 : 0));
        map.put(c.c("code"), "");
        map.put(c.c("reason"), str);
        if (obj != null) {
            map.put(c.c("data"), obj);
        }
        return map;
    }
}
