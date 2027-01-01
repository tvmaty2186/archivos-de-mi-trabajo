package com.mbridge.msdk.config.component.status;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class StatusCpt extends com.mbridge.msdk.config.component.base.a {
    private static c j;
    private static e k;
    private static d l;
    private static a m;
    String g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Map<String, Object> f1250h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Map<String, Object> f1251i = null;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(com.mbridge.msdk.config.component.base.b bVar) {
        String strC = bVar.c();
        strC.getClass();
        switch (strC) {
            case "916002":
                String strValueOf = String.valueOf(bVar.b().get("networkType"));
                if (!TextUtils.isEmpty(this.g)) {
                    if (!this.g.equals(strValueOf)) {
                        this.g = strValueOf;
                        b(a(bVar.c(), bVar.b()));
                        break;
                    }
                } else {
                    this.g = strValueOf;
                    break;
                }
                break;
            case "916003":
            case "916004":
            case "916005":
            case "916006":
                b(a(bVar.c(), bVar.b()));
                break;
        }
    }

    private void f() {
        boolean zC = c("916002");
        boolean zC2 = c("916005");
        boolean z = c("916004") || c("916003");
        boolean zC3 = c("916006");
        if (zC || zC2 || z || zC3) {
            return;
        }
        m = null;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        this.f = "916001";
        if (map == null) {
            return;
        }
        this.f1251i = map;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<com.mbridge.msdk.config.component.base.b> d() {
        String strValueOf;
        List<String> list;
        ArrayList arrayList = new ArrayList(super.d());
        Map<String, Object> map = this.f1250h;
        if (map != null && !map.isEmpty()) {
            if (m == null) {
                m = new a() { // from class: mw9
                    @Override // com.mbridge.msdk.config.component.status.a
                    public final void a(b bVar) {
                        this.a.c(bVar);
                    }
                };
            }
            if (d("916002")) {
                if (!c("916002")) {
                    c cVar = j;
                    if (cVar != null) {
                        cVar.b(m);
                        j.d();
                    }
                    j = null;
                } else if (j == null) {
                    c cVar2 = new c();
                    j = cVar2;
                    cVar2.a(m);
                }
            }
            if (d("916003") || d("916004")) {
                if (c("916003") || c("916004")) {
                    b bVar = com.mbridge.msdk.foundation.controller.a.s;
                    if (bVar != null) {
                        bVar.a(m);
                    }
                } else {
                    b bVar2 = com.mbridge.msdk.foundation.controller.a.s;
                    if (bVar2 != null) {
                        bVar2.b(m);
                    }
                }
            }
            if (d("916005")) {
                if (!c("916005")) {
                    e eVar = k;
                    if (eVar != null) {
                        eVar.b(m);
                        k.d();
                    }
                    k = null;
                } else if (k == null) {
                    e eVar2 = new e();
                    k = eVar2;
                    eVar2.a(m);
                }
            }
            if (d("916006")) {
                Map<String, Object> map2 = this.f1251i;
                if (map2 != null) {
                    Object obj = map2.get(com.mbridge.msdk.config.component.common.util.c.c(DownloadModel.FILE_NAME));
                    if (obj == null) {
                        obj = "";
                    }
                    strValueOf = String.valueOf(obj);
                    list = (this.f1251i.containsKey(com.mbridge.msdk.config.component.common.util.c.c("key_list")) && (this.f1251i.get(com.mbridge.msdk.config.component.common.util.c.c("key_list")) instanceof List)) ? (List) this.f1251i.get(com.mbridge.msdk.config.component.common.util.c.c("key_list")) : null;
                } else {
                    strValueOf = null;
                    list = null;
                }
                if (!c("916006")) {
                    d dVar = l;
                    if (dVar != null) {
                        dVar.b(m);
                    }
                    l = null;
                } else if (l == null) {
                    d dVar2 = new d(strValueOf);
                    l = dVar2;
                    dVar2.a(list);
                    l.a(m);
                }
            }
            f();
            arrayList.addAll(a(b("916007", null)));
        }
        return arrayList;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void c(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        this.f1250h = map;
    }

    private boolean c(String str) {
        Object obj = this.f1250h.get(str);
        if (obj instanceof Map) {
            return String.valueOf(((Map) obj).get(com.mbridge.msdk.config.component.common.util.c.c("17"))).equals("1");
        }
        return false;
    }

    private boolean d(String str) {
        Object obj;
        Object obj2 = this.f1250h.get(str);
        if (!(obj2 instanceof Map) || (obj = ((Map) obj2).get(com.mbridge.msdk.config.component.common.util.c.c("17"))) == null) {
            return false;
        }
        String strValueOf = String.valueOf(obj);
        return strValueOf.equals("1") || strValueOf.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL);
    }
}
