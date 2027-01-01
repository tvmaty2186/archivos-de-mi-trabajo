package com.mbridge.msdk.config.component.time;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.statistic.StatisticData;
import com.mbridge.msdk.config.component.base.b;
import com.mbridge.msdk.config.component.base.d;
import com.mbridge.msdk.config.component.common.util.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class TimeCpt extends com.mbridge.msdk.config.component.base.a implements d {
    Map<String, Object> g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Map<String, Object> f1256h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String f1257i;
    long j;
    int k;
    String l;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a implements Runnable {
        int a = 0;
        boolean b;

        public a(boolean z) {
            this.b = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            HashMap map = new HashMap();
            int i2 = this.a;
            this.a = i2 + 1;
            map.put(c.c("triggered_count"), Integer.valueOf(i2));
            map.put(c.c("trigger_count"), Integer.valueOf(i2));
            TimeCpt timeCpt = TimeCpt.this;
            timeCpt.b(timeCpt.a("919003", (Map<String, Object>) map));
            if (this.b) {
                TimeCpt timeCpt2 = TimeCpt.this;
                Handler handler = (Handler) timeCpt2.g.get(timeCpt2.f1257i);
                if (handler != null) {
                    handler.postDelayed(this, TimeCpt.this.j);
                }
            }
        }
    }

    @Override // com.mbridge.msdk.config.component.base.d
    public boolean a(Map<?, ?> map) {
        if (map != null && !map.isEmpty()) {
            Object obj = map.get(c.c("16"));
            if (obj instanceof Map) {
                Object obj2 = ((Map) obj).get(c.c("110"));
                if (obj2 instanceof String) {
                    return this.f1257i.equals(String.valueOf(obj2));
                }
            }
        }
        return false;
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void b(Map<String, Object> map) {
        this.f = "919001";
        if (map == null || map.isEmpty()) {
            return;
        }
        Object obj = map.get(c.c("110"));
        if (obj != null) {
            this.f1257i = String.valueOf(obj);
        }
        Object obj2 = map.get(c.c("152"));
        if (obj2 != null) {
            String strValueOf = String.valueOf(obj2);
            if (!TextUtils.isEmpty(strValueOf)) {
                this.j = ((long) Integer.parseInt(strValueOf)) * 1000;
            }
        }
        Object obj3 = map.get(c.c("153"));
        if (obj3 != null) {
            String strValueOf2 = String.valueOf(obj3);
            if (!TextUtils.isEmpty(strValueOf2)) {
                this.k = Integer.parseInt(strValueOf2);
            }
        }
        Object obj4 = map.get(c.c(StatisticData.ERROR_CODE_NOT_FOUND));
        if (obj4 != null) {
            this.l = String.valueOf(obj4);
        }
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public void c(Map<String, Object> map) {
        super.c(map);
    }

    @Override // com.mbridge.msdk.config.component.base.a
    public List<b> d() {
        Handler handler;
        Runnable aVar;
        ArrayList arrayList = new ArrayList(super.d());
        if (this.g.containsKey(this.f1257i)) {
            handler = (Handler) this.g.get(this.f1257i);
        } else {
            handler = new Handler(Looper.getMainLooper());
            this.g.put(this.f1257i, handler);
        }
        if (this.f1256h.containsKey(this.f1257i)) {
            aVar = (Runnable) this.f1256h.get(this.f1257i);
        } else {
            aVar = new a(this.k == 1);
            this.f1256h.put(this.f1257i, aVar);
        }
        if (handler != null && aVar != null) {
            if (c.c("310").equals(this.l) || c.c("335").equals(this.l)) {
                handler.postDelayed(aVar, this.j);
            } else if (c.c("311").equals(this.l)) {
                handler.removeCallbacks(aVar);
                this.g.remove(this.f1257i);
            } else if (c.c("316").equals(this.l)) {
                handler.removeCallbacks(aVar);
            }
        }
        arrayList.addAll(a(b("919002", null)));
        return arrayList;
    }
}
