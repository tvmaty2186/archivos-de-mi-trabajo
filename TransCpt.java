package com.mbridge.msdk.config.component.trans;

import com.mbridge.msdk.config.component.base.a;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.config.component.common.express.d;
import com.mbridge.msdk.config.component.common.util.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class TransCpt extends a {
    private com.mbridge.msdk.config.component.trans.model.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, Object> f1258h;

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        this.f = "911001";
        if (this.a.containsKey(c.c("50")) && (this.a.get(c.c("50")) instanceof Map)) {
            this.f1258h = (Map) this.a.get(c.c("50"));
        }
        this.g = new com.mbridge.msdk.config.component.trans.model.a(map);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<b> d() {
        ArrayList arrayList = new ArrayList(super.d());
        Object objA = new d().a(this.g.a(), this.d);
        HashMap map = new HashMap();
        if (objA != null) {
            map.put(c.c("500"), objA);
        }
        arrayList.addAll(a(b("911002", map)));
        return arrayList;
    }
}
