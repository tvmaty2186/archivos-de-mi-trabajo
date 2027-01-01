package com.mbridge.msdk.config.component.info;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.config.component.base.a;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.v0;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class InfoCpt extends a {
    private com.mbridge.msdk.config.component.info.model.a g;

    private Object a(String str, Context context) {
        com.mbridge.msdk.config.component.info.model.a aVar = this.g;
        if (aVar == null || context == null) {
            return null;
        }
        return aVar.b(str);
    }

    private Map<String, Object> f() {
        HashMap map = new HashMap();
        com.mbridge.msdk.config.component.info.model.a aVar = this.g;
        return aVar != null ? aVar.c() : map;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        super.b(map);
        this.f = "918001";
        this.g = new com.mbridge.msdk.config.component.info.model.a(map);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<b> d() {
        com.mbridge.msdk.config.component.info.model.a aVar;
        ArrayList arrayList = new ArrayList(super.d());
        arrayList.addAll(a(b("918001", new HashMap<>())));
        String strF = this.g.f();
        List<String> listD = this.g.d();
        HashMap map = new HashMap();
        Context contextD = c.n().d();
        HashMap map2 = new HashMap();
        if (strF != null) {
            if (TextUtils.isEmpty(strF)) {
                if (listD != null && !listD.isEmpty()) {
                    for (String str : listD) {
                        map2.put(str, a(str, contextD));
                    }
                }
            } else if (strF.equals(com.mbridge.msdk.config.component.common.util.c.c("330"))) {
                map2.putAll(f());
            } else {
                map2.put(strF, a(strF, contextD));
            }
        }
        if (this.g.e() != null && !this.g.e().isEmpty()) {
            int size = this.g.e().size();
            int[] iArr = new int[size];
            int i2 = 0;
            while (true) {
                int size2 = this.g.e().size();
                aVar = this.g;
                if (i2 < size2) {
                    iArr[i2] = v0.c(contextD, aVar.e().get(i2)) ? 1 : 0;
                    i2++;
                } else {
                    try {
                        break;
                    } catch (Exception e) {
                        q0.a("InfoCpt", e.getMessage());
                    }
                }
            }
            List<String> listB = aVar.b();
            List<String> listA = this.g.a();
            if (listB != null && listB.size() == this.g.e().size()) {
                ArrayList arrayList2 = new ArrayList();
                for (int i3 = 0; i3 < size; i3++) {
                    HashMap map3 = new HashMap();
                    map3.put(com.mbridge.msdk.config.component.common.util.c.c("ind"), Integer.valueOf(iArr[i3]));
                    map3.put(com.mbridge.msdk.config.component.common.util.c.c(BidResponsedEx.KEY_CID), listB.get(i3));
                    map3.put(com.mbridge.msdk.config.component.common.util.c.c(CampaignEx.JSON_KEY_RETARGET_OFFER), listA.get(i3));
                    arrayList2.add(map3);
                }
                map2.put(com.mbridge.msdk.config.component.common.util.c.c("filter_list"), arrayList2);
            }
            map2.put(com.mbridge.msdk.config.component.common.util.c.c("575"), iArr);
        }
        map.put(com.mbridge.msdk.config.component.common.util.c.c("500"), map2);
        arrayList.addAll(a(b("918002", map)));
        return arrayList;
    }
}
