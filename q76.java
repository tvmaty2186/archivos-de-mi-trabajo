package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class q76 extends n76 {
    public final Map a;
    public final gz6 b;

    public q76(Map map, gz6 gz6Var) {
        map.getClass();
        this.a = map;
        this.b = gz6Var;
    }

    @Override // defpackage.n76
    public final Iterator a() {
        Iterator it = this.a.entrySet().iterator();
        gz6 gz6Var = this.b;
        gz6Var.getClass();
        return new ah5(it, new iy4(gz6Var));
    }

    @Override // defpackage.n76, java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return this.a.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map map = this.a;
        Object obj2 = map.get(obj);
        if (obj2 != null || map.containsKey(obj)) {
            return ((t57) this.b.b).apply(obj2);
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.a.keySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map map = this.a;
        if (!map.containsKey(obj)) {
            return null;
        }
        return ((t57) this.b.b).apply(map.remove(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.a.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new e3(this);
    }
}
