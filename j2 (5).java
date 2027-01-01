package com.google.common.collect;

import defpackage.k48;
import defpackage.r76;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class j2 extends r76 {
    public final Object d;
    public final /* synthetic */ StandardTable e;

    public j2(StandardTable standardTable, Object obj) {
        this.e = standardTable;
        obj.getClass();
        this.d = obj;
    }

    @Override // defpackage.r76
    public final Set a() {
        return new h2(this);
    }

    @Override // defpackage.r76
    public final Set b() {
        return new k(this);
    }

    @Override // defpackage.r76
    public final Collection c() {
        return new i2(this, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.e.contains(obj, this.d);
    }

    public final boolean d(k48 k48Var) {
        Iterator it = this.e.backingMap.entrySet().iterator();
        boolean z = false;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Map map = (Map) entry.getValue();
            Object obj = this.d;
            Object obj2 = map.get(obj);
            if (obj2 != null && k48Var.apply(new ImmutableEntry(entry.getKey(), obj2))) {
                map.remove(obj);
                if (map.isEmpty()) {
                    it.remove();
                }
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        return this.e.get(obj, this.d);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        return this.e.put(obj, this.d, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        return this.e.remove(obj, this.d);
    }
}
