package com.mbridge.msdk.config.manager;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.config.dynamic.binddata.wrapper.c;
import com.mbridge.msdk.config.dynamic.utils.e;
import com.mbridge.msdk.foundation.tools.m0;
import com.mbridge.msdk.foundation.tools.q0;
import defpackage.qub;
import defpackage.shb;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static volatile a p = null;
    private static final Object q = new Object();
    public static int r = 1500;
    private volatile com.mbridge.msdk.config.component.pipeline.a b;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f1290i;
    private String j;
    private Map<String, Object> c = null;
    private com.mbridge.msdk.config.manager.callback.a d = null;
    private final String e = "g0.npc";
    protected final AtomicInteger f = new AtomicInteger(-1);
    private final AtomicBoolean g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f1289h = 0;
    protected final AtomicReference<com.mbridge.msdk.config.component.common.util.a<Integer>> k = new AtomicReference<>(new com.mbridge.msdk.config.component.common.util.a());
    private volatile int l = 0;
    private volatile int m = 0;
    private volatile int n = 0;
    private final c o = new C0221a();
    private com.mbridge.msdk.config.dynamic.binddata.wrapper.a a = new com.mbridge.msdk.config.dynamic.binddata.wrapper.a();

    /* JADX INFO: renamed from: com.mbridge.msdk.config.manager.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class C0221a extends c {
        public C0221a() {
        }

        @Override // com.mbridge.msdk.config.dynamic.binddata.wrapper.b
        public void a(String str, Object obj) {
            Map map;
            int i2 = 2;
            if (TextUtils.isEmpty(str) || !str.equals("g0.npc")) {
                return;
            }
            String message = "";
            try {
                String strValueOf = String.valueOf(obj);
                if (!TextUtils.isEmpty(strValueOf) && !strValueOf.equalsIgnoreCase("null")) {
                    Map<String, Object> mapA = new e().a(strValueOf);
                    if (mapA != null && !mapA.isEmpty()) {
                        if (a.this.b != null) {
                            a.this.b.a(mapA);
                        }
                        if (!b.a.get()) {
                            if (a.this.c != null) {
                                map = a.this.c;
                            } else {
                                HashMap map2 = new HashMap();
                                map2.put(MBridgeConstans.APP_ID, a.this.f1290i);
                                map2.put("app_key", a.this.j);
                                map = map2;
                            }
                            b.a(com.mbridge.msdk.foundation.controller.c.n().d(), (Map<String, Object>) map, a.this.d);
                        }
                        i2 = 1;
                    }
                    a.this.f.set(0);
                    HashMap map3 = new HashMap();
                    map3.put("duration", Long.valueOf(System.currentTimeMillis() - a.this.f1289h));
                    map3.put("result", 2);
                    if (!TextUtils.isEmpty("Pipeline is null or empty")) {
                        map3.put("reason", "Pipeline is null or empty");
                    }
                    com.mbridge.msdk.config.component.common.metrics.b.a("m_pipe_init_end", map3);
                    return;
                }
                message = "Pipeline is null";
                a.this.f.set(0);
                HashMap map4 = new HashMap();
                map4.put("duration", Long.valueOf(System.currentTimeMillis() - a.this.f1289h));
                map4.put("result", Integer.valueOf(i2));
                if (!TextUtils.isEmpty(message)) {
                    map4.put("reason", message);
                }
                com.mbridge.msdk.config.component.common.metrics.b.a("m_pipe_init_end", map4);
            } catch (Throwable th) {
                try {
                    message = th.getMessage();
                    q0.b("ComponentManager", th.getMessage());
                    a.this.f.set(0);
                } finally {
                    HashMap map5 = new HashMap();
                    map5.put("duration", Long.valueOf(System.currentTimeMillis() - a.this.f1289h));
                    map5.put("result", 2);
                    if (!TextUtils.isEmpty(message)) {
                        map5.put("reason", message);
                    }
                    com.mbridge.msdk.config.component.common.metrics.b.a("m_pipe_init_end", map5);
                }
            }
        }
    }

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Context context, String str) {
        try {
            this.f1290i = com.mbridge.msdk.foundation.controller.c.n().b();
            this.j = com.mbridge.msdk.foundation.controller.c.n().c();
            if (TextUtils.isEmpty(this.f1290i)) {
                this.f1290i = com.mbridge.msdk.config.component.common.util.b.a(context).a(MBridgeConstans.APP_ID, "");
            }
            if (TextUtils.isEmpty(this.j)) {
                this.j = com.mbridge.msdk.config.component.common.util.b.a(context).a("app_key", "");
            }
            if (TextUtils.isEmpty(this.f1290i)) {
                this.g.compareAndSet(true, false);
                return;
            }
            Map<String, Object> mapA = !TextUtils.isEmpty(str) ? new e().a(str) : com.mbridge.msdk.config.component.common.util.c.b(this.f1290i);
            if (mapA == null || mapA.isEmpty()) {
                return;
            }
            if (com.mbridge.msdk.config.component.common.util.c.a(mapA.get("p_p_c_id")) <= 0) {
                this.f.set(0);
                return;
            }
            String strValueOf = String.valueOf(mapA.get("p_p_c"));
            if (!TextUtils.isEmpty(strValueOf) && !strValueOf.equalsIgnoreCase("null")) {
                int iA = com.mbridge.msdk.config.component.common.util.c.a(mapA.get("p_m_v"));
                if (iA == 1) {
                    a(strValueOf, this.f1290i, this.j, mapA);
                    return;
                }
                q0.a("ComponentManager", "Pipeline model version not supported: " + iA + ", componentization closed");
                this.f.set(0);
                return;
            }
            this.f.set(0);
        } catch (Throwable unused) {
            this.g.set(false);
            this.f.set(0);
        }
    }

    public static a c() {
        if (p == null) {
            synchronized (q) {
                try {
                    if (p == null) {
                        p = new a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return p;
    }

    public Object b(String str, String str2, Map<String, Object> map) {
        try {
            com.mbridge.msdk.config.component.base.b bVarA = a(str, str2, map);
            if (this.b == null) {
                return null;
            }
            return a(this.b.c(bVarA));
        } catch (Exception e) {
            qub.t(e, new StringBuilder("executeSyncWithAPIName error: "), "ComponentManager", e);
            return null;
        }
    }

    public boolean d() {
        if (this.f.get() == -1) {
            a("");
        }
        return this.f.get() > 0;
    }

    public boolean e() {
        return this.f.get() == 2;
    }

    public void c(String str, String str2, Map<String, Object> map) {
        try {
            com.mbridge.msdk.config.component.base.b bVarA = a(str, str2, map);
            if (this.b != null) {
                this.b.b(bVarA);
            }
        } catch (Exception e) {
            qub.t(e, new StringBuilder("sendComponentEvent error: "), "ComponentManager", e);
        }
    }

    public com.mbridge.msdk.config.dynamic.binddata.wrapper.a b() {
        return this.a;
    }

    public void a(Map<String, Object> map, com.mbridge.msdk.config.manager.callback.a aVar) {
        if (map != null) {
            this.c = map;
        }
        this.d = aVar;
    }

    public void a() {
        this.c = null;
        this.d = null;
    }

    private synchronized void a(String str) {
        try {
            if (!TextUtils.isEmpty(str) && this.g.get()) {
                this.g.compareAndSet(true, false);
            }
            if (this.g.compareAndSet(false, true)) {
                Context contextD = com.mbridge.msdk.foundation.controller.c.n().d();
                if (contextD == null) {
                    this.g.compareAndSet(true, false);
                } else {
                    com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new shb(this, str, 2, contextD));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void a(String str, String str2, String str3, Map<String, Object> map) {
        int i2;
        a(map);
        do {
            i2 = this.f.get();
            if (i2 == 1 || i2 == 2) {
                return;
            }
        } while (!this.f.compareAndSet(i2, 1));
        if (this.b == null) {
            this.f1289h = System.currentTimeMillis();
            this.a.a("g0.npc", (com.mbridge.msdk.config.dynamic.binddata.wrapper.b<String>) this.o);
            Map<String, Object> mapA = new e().a(str);
            HashMap map2 = new HashMap();
            if (mapA != null && !mapA.isEmpty()) {
                this.b = new com.mbridge.msdk.config.component.pipeline.a(this.a);
                this.b.a(mapA);
                HashMap map3 = new HashMap();
                map3.put(MBridgeConstans.APP_ID, str2);
                map3.put("app_key", str3);
                HashMap map4 = new HashMap();
                map4.put("app_setting", map);
                map4.put("device_info", m0.k());
                map3.put("info", map4);
                c(com.mbridge.msdk.config.component.common.util.c.a(), "c30", map3);
            } else {
                map2.put("reason", "pre pipeline is null");
                this.f.set(0);
            }
            com.mbridge.msdk.config.component.common.metrics.b.a("m_pipe_init_start", map2);
        }
    }

    private Object a(com.mbridge.msdk.config.component.base.b bVar) {
        if (bVar == null || bVar.b() == null) {
            return null;
        }
        Object obj = bVar.b().get(com.mbridge.msdk.config.component.common.util.c.c("50"));
        if (obj instanceof Map) {
            return ((Map) obj).get(com.mbridge.msdk.config.component.common.util.c.c("28"));
        }
        return null;
    }

    private com.mbridge.msdk.config.component.base.b a(String str, String str2, Map<String, Object> map) {
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap(map);
        map2.put(com.mbridge.msdk.config.component.common.util.c.c("577"), str2);
        ArrayList arrayList = new ArrayList();
        arrayList.add("922001_" + str2);
        map2.put(com.mbridge.msdk.config.component.common.util.c.c("27"), arrayList);
        HashMap map4 = new HashMap();
        map4.put("id", str);
        if (map3.containsKey("sdk_context")) {
            map2.put("sdk_context", map3.get("sdk_context"));
            map3.remove("sdk_context");
        }
        map4.put("api_params", map3);
        HashMap map5 = new HashMap();
        map5.put("context_id", str);
        map4.put("metrics", map5);
        map2.put(com.mbridge.msdk.config.component.common.util.c.c("51"), map4);
        com.mbridge.msdk.config.component.base.b bVar = new com.mbridge.msdk.config.component.base.b();
        bVar.a("_");
        bVar.b("922001");
        bVar.a(map2);
        return bVar;
    }

    private void a(Map<String, Object> map) {
        try {
            if (map.containsKey("t_o_al")) {
                String strValueOf = String.valueOf(map.get("t_o_al"));
                if (!TextUtils.isEmpty(strValueOf) && TextUtils.isDigitsOnly(strValueOf)) {
                    r = Integer.parseInt(strValueOf) * 1000;
                }
            }
            if (map.containsKey("b_pipe_on")) {
                String strValueOf2 = String.valueOf(map.get("b_pipe_on"));
                if (!TextUtils.isEmpty(strValueOf2) && TextUtils.isDigitsOnly(strValueOf2)) {
                    this.l = Integer.parseInt(strValueOf2);
                }
            }
            if (map.containsKey("s_pipe_on")) {
                String strValueOf3 = String.valueOf(map.get("s_pipe_on"));
                if (!TextUtils.isEmpty(strValueOf3) && TextUtils.isDigitsOnly(strValueOf3)) {
                    this.m = Integer.parseInt(strValueOf3);
                }
            }
            if (map.containsKey("n_pipe_on")) {
                String strValueOf4 = String.valueOf(map.get("n_pipe_on"));
                if (TextUtils.isEmpty(strValueOf4) || !TextUtils.isDigitsOnly(strValueOf4)) {
                    return;
                }
                this.n = Integer.parseInt(strValueOf4);
            }
        } catch (Throwable th) {
            q0.b("ComponentManager", "refreshTimeout error: " + th.getMessage(), th);
        }
    }

    public void a(String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            a(str2);
            com.mbridge.msdk.config.component.common.util.c.b(str, str2);
        } catch (Throwable th) {
            q0.b("ComponentManager", th.getMessage());
        }
    }

    public boolean a(long j) {
        if (this.f.get() == 2) {
            return true;
        }
        try {
            Integer numA = this.k.get().a(j);
            return numA != null && numA.intValue() == 2;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            q0.b("ComponentManager", "awaitComponentReady interrupted: " + e.getMessage(), e);
            return false;
        }
    }

    public boolean a(int i2) {
        if (i2 == 42) {
            return this.n == 1;
        }
        if (i2 != 296) {
            return i2 == 297 && this.m == 1;
        }
        return this.l == 1;
    }
}
