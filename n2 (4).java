package com.google.common.collect;

import defpackage.n76;
import defpackage.qhc;
import defpackage.qr1;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class n2 extends n76 {
    public final Object a;
    public Map b;
    public final /* synthetic */ StandardTable c;

    public n2(StandardTable standardTable, Object obj) {
        this.c = standardTable;
        obj.getClass();
        this.a = obj;
    }

    @Override // defpackage.n76
    public final Iterator a() {
        d();
        Map map = this.b;
        return map == null ? Iterators$EmptyModifiableIterator.INSTANCE : new qr1(this, map.entrySet().iterator(), 2);
    }

    public Map b() {
        return (Map) this.c.backingMap.get(this.a);
    }

    public void c() {
        d();
        Map map = this.b;
        if (map == null || !map.isEmpty()) {
            return;
        }
        this.c.backingMap.remove(this.a);
        this.b = null;
    }

    @Override // defpackage.n76, java.util.AbstractMap, java.util.Map
    public final void clear() {
        d();
        Map map = this.b;
        if (map != null) {
            map.clear();
        }
        c();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map map;
        d();
        return (obj == null || (map = this.b) == null || !qhc.P(obj, map)) ? false : true;
    }

    public final void d() {
        Map map = this.b;
        if (map == null || (map.isEmpty() && this.c.backingMap.containsKey(this.a))) {
            this.b = b();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map map;
        d();
        if (obj == null || (map = this.b) == null) {
            return null;
        }
        return qhc.Q(obj, map);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        Map map = this.b;
        return (map == null || map.isEmpty()) ? this.c.put(this.a, obj, obj2) : this.b.put(obj, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        d();
        Map map = this.b;
        Object objRemove = null;
        if (map == null) {
            return null;
        }
        try {
            objRemove = map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
        }
        c();
        return objRemove;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        d();
        Map map = this.b;
        if (map == null) {
            return 0;
        }
        return map.size();
    }
}
