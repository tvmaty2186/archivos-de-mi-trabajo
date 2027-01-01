package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class uy extends hl9 implements Map {
    public oy d;
    public qy e;
    public sy f;

    @Override // java.util.Map
    public final Set entrySet() {
        oy oyVar = this.d;
        if (oyVar != null) {
            return oyVar;
        }
        oy oyVar2 = new oy(this, 1);
        this.d = oyVar2;
        return oyVar2;
    }

    @Override // java.util.Map
    public final Set keySet() {
        qy qyVar = this.e;
        if (qyVar != null) {
            return qyVar;
        }
        qy qyVar2 = new qy(this);
        this.e = qyVar2;
        return qyVar2;
    }

    public final boolean l(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!super.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final boolean m(Collection collection) {
        int i2 = this.c;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            super.remove(it.next());
        }
        return i2 != this.c;
    }

    public final boolean n(Collection collection) {
        int i2 = this.c;
        for (int i3 = i2 - 1; i3 >= 0; i3--) {
            if (!collection.contains(f(i3))) {
                i(i3);
            }
        }
        return i2 != this.c;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        sy syVar = this.f;
        if (syVar != null) {
            return syVar;
        }
        sy syVar2 = new sy(this);
        this.f = syVar2;
        return syVar2;
    }
}
