package com.mbridge.msdk.config.component.nori;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.config.component.common.network.d;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.foundation.tools.q0;
import defpackage.qub;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class NoriCpt extends com.mbridge.msdk.config.component.base.a {
    private com.mbridge.msdk.config.component.nori.model.a g;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements com.mbridge.msdk.config.component.common.network.a {
        final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // com.mbridge.msdk.config.component.common.network.a
        public void a(com.mbridge.msdk.config.component.common.network.result.a aVar) {
            q0.a("NoriCpt", "Request started: " + this.a);
        }

        @Override // com.mbridge.msdk.config.component.common.network.a
        public void b(com.mbridge.msdk.config.component.common.network.result.a aVar) {
            NoriCpt.this.c(aVar);
        }

        @Override // com.mbridge.msdk.config.component.common.network.a
        public void c(com.mbridge.msdk.config.component.common.network.result.a aVar) {
            NoriCpt.this.a(aVar);
        }

        @Override // com.mbridge.msdk.config.component.common.network.a
        public void d(com.mbridge.msdk.config.component.common.network.result.a aVar) {
            NoriCpt.this.b(aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(com.mbridge.msdk.config.component.common.network.result.a aVar) {
        HashMap map = new HashMap();
        if (aVar != null) {
            if (aVar.a() != null) {
                aVar.a().b();
            }
            if (!aVar.i()) {
                return;
            }
            map.put(c.c("500"), aVar.e() + "");
            map.put(c.c("state_code"), aVar.g() + "");
            map.put(c.c("545"), aVar.f());
            map.put(c.c("is_html"), f(aVar.f()) ? "1" : "2");
        }
        map.put(c.c("request_type"), this.g.f());
        b(a("906002", (Map<String, Object>) map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(com.mbridge.msdk.config.component.common.network.result.a aVar) {
        HashMap map = new HashMap();
        map.put(c.c("500"), MBridgeConstans.ENDCARD_URL_TYPE_PL);
        if (aVar != null) {
            if (aVar.a() != null) {
                aVar.a().b();
            }
            if (!aVar.i()) {
                return;
            }
            map.put(c.c("state_code"), aVar.g() + "");
            map.put(c.c("reason"), aVar.d());
            map.put(c.c("code"), Integer.valueOf(aVar.c()));
        }
        map.put(c.c("request_type"), this.g.f());
        b(a("906002", (Map<String, Object>) map));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(com.mbridge.msdk.config.component.common.network.result.a aVar) {
        String strF = aVar.f();
        if (TextUtils.isEmpty(strF)) {
            aVar.b(0);
            aVar.a("Redirect response without Location, stateCode: " + aVar.g());
            b(aVar);
            return;
        }
        if (!e(strF)) {
            d(strF);
            return;
        }
        a(a(c(strF)));
        if (aVar.a() != null) {
            aVar.a().b();
        }
    }

    private boolean e(String str) {
        if (!TextUtils.isEmpty(str) && this.g.c() != null) {
            try {
                return this.g.c().contains(Uri.parse(str).getHost());
            } catch (Exception e) {
                qub.s(e, new StringBuilder("Error checking host: "), "NoriCpt");
            }
        }
        return false;
    }

    private boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("<htm") || str.contains("<body") || str.contains("<div");
    }

    private List<b> g(String str) {
        if (e(str)) {
            return a(c(str));
        }
        d(str);
        return new ArrayList();
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<b> d() {
        ArrayList arrayList = new ArrayList(super.d());
        com.mbridge.msdk.config.component.nori.model.a aVar = this.g;
        if (aVar == null || aVar.l() == null || this.g.l().isEmpty()) {
            HashMap map = new HashMap();
            map.put(c.c("code"), "500001");
            map.put(c.c("reason"), "Network request model or URLs is null/empty");
            arrayList.addAll(a(b("906002", map)));
            return arrayList;
        }
        for (String str : this.g.l()) {
            if (!TextUtils.isEmpty(str)) {
                arrayList.addAll(g(c.a(str, this.g.d())));
            }
        }
        arrayList.addAll(a(b("906003", (Map<String, Object>) null)));
        return arrayList;
    }

    private b c(String str) {
        HashMap map = new HashMap();
        map.put(c.c("500"), "1");
        map.put(c.c("state_code"), "200");
        map.put(c.c("545"), str);
        map.put(c.c("is_html"), f(str) ? "1" : "2");
        map.put(c.c("request_type"), this.g.f());
        return b("906002", map);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        this.f = "906001";
        this.g = new com.mbridge.msdk.config.component.nori.model.a(map);
    }

    private void d(String str) {
        com.mbridge.msdk.config.component.nori.monitor.a aVar = new com.mbridge.msdk.config.component.nori.monitor.a();
        com.mbridge.msdk.config.component.common.network.result.a aVar2 = new com.mbridge.msdk.config.component.common.network.result.a();
        aVar2.a(aVar);
        a aVar3 = new a(str);
        if (c.c("340").equalsIgnoreCase(this.g.i()) || "TCP".equalsIgnoreCase(this.g.i())) {
            com.mbridge.msdk.config.component.nori.monitor.b bVar = new com.mbridge.msdk.config.component.nori.monitor.b(this.g.k());
            aVar2.a(bVar);
            bVar.a(aVar2);
            bVar.a(aVar3);
            bVar.d();
        }
        d dVar = new d(this.g, aVar2);
        dVar.a(str, aVar3);
        dVar.b();
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void a() {
        super.a();
    }
}
