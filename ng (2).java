package io.adjoe.core.net;

import io.adjoe.storage.Storage;
import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ng {
    public final rg a;
    public final b5 b;

    public ng(rg rgVar, b5 b5Var) {
        rgVar.getClass();
        b5Var.getClass();
        this.a = rgVar;
        this.b = b5Var;
    }

    public final void a() {
        rg rgVar = this.a;
        mg mgVar = new mg(this);
        rgVar.getClass();
        Map mapD = rgVar.b;
        if (mapD == null) {
            mapD = kotlin.collections.b.d();
        }
        HashMap map = new HashMap(mapD);
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            if (!((Boolean) mgVar.invoke(((Map.Entry) next).getValue())).booleanValue()) {
                it.remove();
            }
        }
        Storage.trySetObjectMap$default(rgVar.a, "viewedCampaigns", map, Time.class, false, 8, null);
        rgVar.b = map;
    }

    public final boolean a(String str) {
        str.getClass();
        a();
        rg rgVar = this.a;
        rgVar.getClass();
        str.getClass();
        Map map = rgVar.b;
        Time time = map != null ? (Time) map.get(str) : null;
        long minutes = time != null ? TimeKt.now().toMinutes() - time.toMinutes() : -1L;
        return minutes >= 0 && minutes < 30;
    }
}
