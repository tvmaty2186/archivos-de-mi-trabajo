package com.google.common.collect;

import defpackage.dy3;
import defpackage.hya;
import defpackage.xz8;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends dy3 {
    public final Map.Entry a;
    public final /* synthetic */ AbstractBiMap b;

    public b(AbstractBiMap abstractBiMap, Map.Entry entry) {
        this.b = abstractBiMap;
        this.a = entry;
    }

    @Override // defpackage.ey3
    public final Object delegate() {
        return this.a;
    }

    @Override // defpackage.dy3
    public final Map.Entry i() {
        return this.a;
    }

    @Override // defpackage.dy3, java.util.Map.Entry
    public final Object setValue(Object obj) {
        AbstractBiMap abstractBiMap = this.b;
        abstractBiMap.checkValue(obj);
        xz8.s("entry no longer in map", abstractBiMap.entrySet().contains(this));
        if (hya.y(obj, getValue())) {
            return obj;
        }
        xz8.k(!abstractBiMap.containsValue(obj), "value already present: %s", obj);
        Object value = this.a.setValue(obj);
        xz8.s("entry no longer in map", hya.y(obj, abstractBiMap.get(getKey())));
        AbstractBiMap.access$500(abstractBiMap, getKey(), true, value, obj);
        return value;
    }
}
