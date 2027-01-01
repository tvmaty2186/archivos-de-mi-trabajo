package com.mbridge.msdk.config.component.sen;

import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.config.component.common.util.c;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class SenCpt extends com.mbridge.msdk.config.component.base.a {
    private static b j;
    private static Map<String, a> k;
    private String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f1248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1249i;

    private String c(String str) {
        if (c.c("331").equals(str)) {
            return "accelerometer";
        }
        if (c.c("332").equals(str)) {
            return "magnetic";
        }
        if (c.c("333").equals(str)) {
            return "gyroscope";
        }
        return c.c("334").equals(str) ? TJAdUnitConstants.String.ROTATION : str;
    }

    private int f() {
        if (c.c("331").equals(this.f1248h)) {
            return 1;
        }
        if (c.c("332").equals(this.f1248h)) {
            return 2;
        }
        if (c.c("333").equals(this.f1248h)) {
            return 4;
        }
        return c.c("334").equals(this.f1248h) ? 11 : -1;
    }

    private void g() {
        if (j == null) {
            j = new b();
        }
        if (k == null) {
            k = new HashMap();
        }
        a aVar = new a() { // from class: db9
            @Override // com.mbridge.msdk.config.component.sen.a
            public final void a(b bVar) {
                this.a.c(bVar);
            }
        };
        k.put(this.f1248h, aVar);
        j.a(aVar);
        j.a(f(), c(this.f1248h), this.f1249i);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        this.f = "917001";
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!TextUtils.isEmpty(key)) {
                if (key.equals(c.c("149"))) {
                    this.f1248h = String.valueOf(entry.getValue());
                } else if (key.equals(c.c("150"))) {
                    double d = Double.parseDouble(String.valueOf(entry.getValue()));
                    if (d > 0.0d) {
                        this.f1249i = (int) (d * 1000.0d * 1000.0d);
                    }
                } else if (key.equals(c.c(StatisticData.ERROR_CODE_NOT_FOUND))) {
                    this.g = String.valueOf(entry.getValue());
                }
            }
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<com.mbridge.msdk.config.component.base.b> d() {
        Map<String, a> map;
        ArrayList arrayList = new ArrayList(super.d());
        if (this.g.equals(c.c("310"))) {
            g();
        }
        if (this.g.equals(c.c("318")) && j != null && (map = k) != null) {
            j.b(map.get(this.f1248h));
            k.remove(this.f1248h);
            if (k.isEmpty()) {
                j.a();
                j = null;
            }
        }
        arrayList.addAll(a(b("917003", null)));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(com.mbridge.msdk.config.component.base.b bVar) {
        b(a(bVar.c(), bVar.b()));
    }
}
