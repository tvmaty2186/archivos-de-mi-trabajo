package com.mbridge.msdk.config.component.vc;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.view.ViewGroup;
import com.mbridge.msdk.config.activity.MBRewardVideoActivity;
import com.mbridge.msdk.config.component.common.util.c;
import com.mbridge.msdk.foundation.tools.q0;
import defpackage.do3;
import defpackage.eya;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class VCCpt extends com.mbridge.msdk.config.component.base.a {
    private static final ConcurrentHashMap<String, VCCpt> l = new ConcurrentHashMap<>();
    final String g = "1200001";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final String f1260h = "1200002";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final String f1261i = "1200003";
    private String j;
    private com.mbridge.msdk.config.component.vc.model.a k;

    /* JADX INFO: Access modifiers changed from: private */
    public void a(ViewGroup viewGroup) {
        com.mbridge.msdk.config.component.vc.model.a aVar;
        if (Build.VERSION.SDK_INT < 33 || viewGroup == null || (aVar = this.k) == null) {
            return;
        }
        int i2 = 1;
        if (aVar.f() == 1) {
            return;
        }
        try {
            Context context = viewGroup.getContext();
            if (context != null && (context instanceof Activity)) {
                com.mbridge.msdk.config.activity.backdispatcher.a aVar2 = new com.mbridge.msdk.config.activity.backdispatcher.a();
                aVar2.a(((Activity) context).getWindow(), new eya(this, i2));
                a(aVar2);
            }
        } catch (Throwable th) {
            q0.b("VCCpt", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(String str) {
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar = this.d;
        if (aVar == null) {
            return;
        }
        Object objB = aVar.b((Object) c.c("sdk_context"));
        try {
            if (objB instanceof Map) {
                Object obj = ((Map) objB).get("lifecycleListeners");
                if (obj instanceof List) {
                    List<com.mbridge.msdk.config.component.vc.inter.a> list = (List) obj;
                    if (list.isEmpty()) {
                        return;
                    }
                    synchronized (list) {
                        try {
                            for (com.mbridge.msdk.config.component.vc.inter.a aVar2 : list) {
                                if (aVar2 != null) {
                                    aVar2.a(str);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            q0.b("VCCpt", th2.getMessage(), th2);
        }
    }

    private void g() {
        if (e() == null || !(e().getContext() instanceof Activity)) {
            a("902008", "1200003", "Failed to close: root view is null or not attached to an activity");
            k();
        } else {
            b(a("902004", (Map<String, Object>) new HashMap()));
            b(a("902005", (Map<String, Object>) new HashMap()));
            k();
            ((Activity) e().getContext()).finish();
        }
    }

    private void h() {
        String strA = this.k.a();
        try {
            if (strA.equals(c.c("319"))) {
                l();
            } else if (strA.equals(c.c("307"))) {
                g();
            }
            if (this.k.f() == 1) {
                m();
            }
        } catch (Exception e) {
            q0.b("VCCpt", "Error in doRenderTemplateAction", e);
            a("1200002", do3.g(e, new StringBuilder("Root view render fail : ")));
        }
    }

    private com.mbridge.msdk.config.activity.backdispatcher.a i() {
        try {
            com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar = this.d;
            if (aVar == null) {
                return null;
            }
            Object objB = aVar.b((Object) c.c("sdk_context"));
            if (objB instanceof Map) {
                Object obj = ((Map) objB).get("backInvocationCallback");
                if (obj instanceof com.mbridge.msdk.config.activity.backdispatcher.a) {
                    return (com.mbridge.msdk.config.activity.backdispatcher.a) obj;
                }
            }
        } catch (Throwable th) {
            q0.b("VCCpt", th.getMessage());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        b(a("902010", (Map<String, Object>) new HashMap()));
    }

    private void k() {
        try {
            Object objB = this.d.b((Object) c.c("sdk_context"));
            if (objB instanceof Map) {
                Map map = (Map) objB;
                Object obj = map.get("lifecycleListeners");
                if (obj instanceof List) {
                    ((List) obj).clear();
                }
                Object obj2 = map.get(c.c("component_cache"));
                if (obj2 instanceof Map) {
                    ((Map) obj2).clear();
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    m();
                }
                map.remove("backInvocationCallback");
            }
            l.remove(this.j);
        } catch (Throwable th) {
            q0.b("VCCpt", th.getMessage(), th);
        }
    }

    private void l() {
        Intent intent = new Intent(com.mbridge.msdk.foundation.controller.c.n().d(), (Class<?>) MBRewardVideoActivity.class);
        intent.putExtra("155", this.k.c());
        intent.putExtra("154", this.k.d());
        intent.putExtra("157", this.k.g());
        intent.putExtra("158", this.k.b());
        intent.putExtra("156", this.k.e());
        b bVar = new b();
        bVar.a(this.j);
        intent.putExtra("lifecycleCallbackByActivity", bVar);
        try {
            if (com.mbridge.msdk.foundation.controller.c.n() != null && com.mbridge.msdk.foundation.controller.c.n().f() != null) {
                ((Activity) com.mbridge.msdk.foundation.controller.c.n().f()).startActivity(intent);
                return;
            }
        } catch (Throwable th) {
            q0.b("VCCpt", th.getMessage());
        }
        intent.addFlags(268435456);
        com.mbridge.msdk.foundation.controller.c.n().d().startActivity(intent);
    }

    private void m() {
        Context context;
        com.mbridge.msdk.config.activity.backdispatcher.a aVarI;
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                ViewGroup viewGroupE = e();
                if (viewGroupE != null && (context = viewGroupE.getContext()) != null && (context instanceof Activity) && (aVarI = i()) != null) {
                    aVarI.a(((Activity) context).getWindow());
                }
            } catch (Throwable th) {
                q0.b("VCCpt", th.getMessage());
            }
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        this.f = "902001";
        this.k = new com.mbridge.msdk.config.component.vc.model.a(map);
        String string = UUID.randomUUID().toString();
        this.j = string;
        l.put(string, this);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<com.mbridge.msdk.config.component.base.b> d() {
        ArrayList arrayList = new ArrayList(super.d());
        h();
        arrayList.addAll(a(b("902011", null)));
        return arrayList;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class b implements com.mbridge.msdk.config.activity.lifecycle.a, Serializable {
        private String a;

        private b() {
        }

        @Override // com.mbridge.msdk.config.activity.lifecycle.a
        public void a(ViewGroup viewGroup) {
            VCCpt vCCpt;
            if (VCCpt.l == null || VCCpt.l.isEmpty() || (vCCpt = (VCCpt) VCCpt.l.get(this.a)) == null) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                vCCpt.a(viewGroup);
            }
            Object objB = vCCpt.d.b((Object) c.c("sdk_context"));
            if (objB instanceof Map) {
                ((Map) objB).put(c.c("rootView"), viewGroup);
            } else {
                HashMap map = new HashMap();
                map.put(c.c("rootView"), viewGroup);
                vCCpt.d.a(c.c("sdk_context"), map);
            }
            HashMap map2 = new HashMap();
            try {
                Configuration configuration = viewGroup.getContext().getResources().getConfiguration();
                map2.put("current_orientation", String.valueOf(configuration == null ? 0 : configuration.orientation));
            } catch (Throwable th) {
                q0.b("VCCpt", th.getMessage());
            }
            vCCpt.b(vCCpt.a("902002", (Map<String, Object>) new HashMap(map2)));
            vCCpt.b(vCCpt.a("902003", (Map<String, Object>) new HashMap(map2)));
        }

        @Override // com.mbridge.msdk.config.activity.lifecycle.a
        public void b() {
            VCCpt vCCpt;
            if (VCCpt.l == null || VCCpt.l.isEmpty() || (vCCpt = (VCCpt) VCCpt.l.get(this.a)) == null) {
                return;
            }
            vCCpt.b(vCCpt.a("902007", (Map<String, Object>) new HashMap()));
            vCCpt.c("onResume");
        }

        @Override // com.mbridge.msdk.config.activity.lifecycle.a
        public void c() {
            VCCpt vCCpt;
            if (VCCpt.l == null || VCCpt.l.isEmpty() || (vCCpt = (VCCpt) VCCpt.l.get(this.a)) == null) {
                return;
            }
            vCCpt.b(vCCpt.a("902009", (Map<String, Object>) new HashMap()));
        }

        @Override // com.mbridge.msdk.config.activity.lifecycle.a
        public void e() {
        }

        @Override // com.mbridge.msdk.config.activity.lifecycle.a
        public void f() {
        }

        @Override // com.mbridge.msdk.config.activity.lifecycle.a
        public void onStart() {
        }

        public void a(String str) {
            this.a = str;
        }

        @Override // com.mbridge.msdk.config.activity.lifecycle.a
        public void a() {
            VCCpt vCCpt;
            if (VCCpt.l == null || VCCpt.l.isEmpty() || (vCCpt = (VCCpt) VCCpt.l.get(this.a)) == null) {
                return;
            }
            vCCpt.b(vCCpt.a("902006", (Map<String, Object>) new HashMap()));
            vCCpt.c("onStop");
        }
    }

    private void a(String str, String str2) {
        a("902008", str, str2);
        g();
    }

    private void a(Object obj) {
        try {
            com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar = this.d;
            if (aVar == null) {
                return;
            }
            Object objB = aVar.b((Object) c.c("sdk_context"));
            if (objB instanceof Map) {
                ((Map) objB).put("backInvocationCallback", obj);
            }
        } catch (Throwable th) {
            q0.b("VCCpt", th.getMessage());
        }
    }
}
