package com.mbridge.msdk.config.component.mat;

import com.mbridge.msdk.config.component.base.a;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.config.component.common.express.d;
import com.mbridge.msdk.config.component.common.util.c;
import defpackage.qub;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class MatCpt extends a {
    ArrayList<Map<String, Object>> g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    d f1234h;

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        super.b(map);
        this.f = "920001";
        Object obj = map.get(c.c("118"));
        if (obj instanceof List) {
            this.g = (ArrayList) obj;
        }
        this.f1234h = new d();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0050  */
    @Override // com.mbridge.msdk.config.component.base.a
    public List<b> d() {
        boolean zEquals;
        ArrayList arrayList = new ArrayList(super.d());
        ArrayList<Map<String, Object>> arrayList2 = this.g;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            ArrayList<Map<String, Object>> arrayList3 = this.g;
            int size = arrayList3.size();
            Object objA = null;
            int i2 = 0;
            while (i2 < size) {
                Map<String, Object> map = arrayList3.get(i2);
                i2++;
                Map<String, Object> map2 = map;
                String strH = qub.h("142", map2);
                String strH2 = qub.h("118", map2);
                String strH3 = qub.h("143", map2);
                Object objA2 = this.f1234h.a(strH, this.d);
                if (objA2 instanceof Integer) {
                    zEquals = true;
                    if (((Integer) objA2).intValue() != 1) {
                        zEquals = false;
                    }
                } else if (objA2 instanceof String) {
                    zEquals = String.valueOf(objA2).equals("1");
                } else {
                    zEquals = false;
                }
                if (zEquals) {
                    objA = this.f1234h.a(strH2, this.d);
                    if (strH3.equals("N")) {
                        break;
                    }
                }
            }
            HashMap map3 = new HashMap();
            map3.put(c.c("data"), objA);
            arrayList.addAll(a(b("920002", map3)));
        }
        return arrayList;
    }
}
