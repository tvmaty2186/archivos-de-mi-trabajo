package com.mbridge.msdk.config.component.eac;

import com.mbridge.msdk.config.component.base.a;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.config.component.common.express.d;
import com.mbridge.msdk.config.component.common.util.c;
import com.tapjoy.TJKeyValueStorageKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class EacCpt extends a {
    private com.mbridge.msdk.config.component.eac.model.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private d f1211h;

    private List<b> a(Iterable<?> iterable, int i2) {
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        for (Object obj : iterable) {
            Object objA = this.f1211h.a(this.g.b(), this.d);
            if (!(objA instanceof Integer) || ((Integer) objA).intValue() == 1) {
                Object objA2 = this.f1211h.a(this.g.a(), this.d);
                if ((objA2 instanceof Integer) && ((Integer) objA2).intValue() == 1) {
                    break;
                }
                HashMap map = new HashMap();
                map.put(c.c("count"), i2 + "");
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    map.put(c.c(TJKeyValueStorageKt.KEY), entry.getKey().toString());
                    map.put(c.c("value"), entry.getValue());
                } else {
                    map.put(c.c(TJKeyValueStorageKt.KEY), i3 + "");
                    map.put(c.c("value"), obj);
                }
                arrayList.addAll(a(b("921002", map)));
            }
            i3++;
        }
        HashMap map2 = new HashMap();
        map2.put(c.c("count"), Integer.valueOf(i2));
        arrayList.addAll(a(b("921003", map2)));
        return arrayList;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        this.f = "921001";
        this.g = new com.mbridge.msdk.config.component.eac.model.a(map);
        this.f1211h = new d();
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<b> d() {
        ArrayList arrayList = new ArrayList(super.d());
        Object objC = this.g.c();
        if (objC == null) {
            HashMap map = new HashMap();
            map.put(c.c("code"), "");
            map.put(c.c("reason"), "iterationData is null");
            map.put(c.c("count"), 0);
            arrayList.addAll(a(b("921003", map)));
            return arrayList;
        }
        if (objC instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) {
            com.mbridge.msdk.config.dynamic.binddata.wrapper.a aVar = (com.mbridge.msdk.config.dynamic.binddata.wrapper.a) objC;
            arrayList.addAll(a(aVar.a(), aVar.f()));
            return arrayList;
        }
        if (objC instanceof Map) {
            Map map2 = (Map) objC;
            arrayList.addAll(a(map2.entrySet(), map2.size()));
            return arrayList;
        }
        if (objC instanceof List) {
            List list = (List) objC;
            arrayList.addAll(a(list, list.size()));
            return arrayList;
        }
        HashMap map3 = new HashMap();
        map3.put(c.c("code"), "");
        map3.put(c.c("reason"), "iterationData type not match");
        map3.put(c.c("count"), 0);
        arrayList.addAll(a(b("921003", map3)));
        return arrayList;
    }
}
