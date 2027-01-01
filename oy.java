package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class oy extends AbstractSet {
    public final /* synthetic */ int a;
    public final /* synthetic */ Map b;

    public /* synthetic */ oy(Map map, int i2) {
        this.a = i2;
        this.b = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(Object obj) {
        int i2 = this.a;
        Map map = this.b;
        switch (i2) {
            case 3:
                Map.Entry entry = (Map.Entry) obj;
                if (contains(entry)) {
                    return false;
                }
                ((sn9) map).put((Comparable) entry.getKey(), entry.getValue());
                return true;
            case 4:
                Map.Entry entry2 = (Map.Entry) obj;
                if (contains(entry2)) {
                    return false;
                }
                ((tn9) map).put((Comparable) entry2.getKey(), entry2.getValue());
                return true;
            case 5:
                Map.Entry entry3 = (Map.Entry) obj;
                if (contains(entry3)) {
                    return false;
                }
                ((un9) map).put((Comparable) entry3.getKey(), entry3.getValue());
                return true;
            default:
                return super.add(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        int i2 = this.a;
        Map map = this.b;
        switch (i2) {
            case 2:
                n12 n12Var = (n12) map;
                a81 a81Var = n12Var.b;
                Iterator it = a81Var.c.iterator();
                while (it.hasNext()) {
                    a81Var.a((String) it.next()).e(n12Var.a, null);
                }
                break;
            case 3:
                ((sn9) map).clear();
                break;
            case 4:
                ((tn9) map).clear();
                break;
            case 5:
                ((un9) map).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        int i2 = this.a;
        Map map = this.b;
        switch (i2) {
            case 3:
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = ((sn9) map).get(entry.getKey());
                Object value = entry.getValue();
                if (obj2 != value) {
                    return obj2 != null && obj2.equals(value);
                }
                return true;
            case 4:
                Map.Entry entry2 = (Map.Entry) obj;
                Object obj3 = ((tn9) map).get(entry2.getKey());
                Object value2 = entry2.getValue();
                if (obj3 != value2) {
                    return obj3 != null && obj3.equals(value2);
                }
                return true;
            case 5:
                Map.Entry entry3 = (Map.Entry) obj;
                Object obj4 = ((un9) map).get(entry3.getKey());
                Object value3 = entry3.getValue();
                if (obj4 != value3) {
                    return obj4 != null && obj4.equals(value3);
                }
                return true;
            default:
                return super.contains(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        switch (this.a) {
            case 2:
                n12 n12Var = (n12) this.b;
                a81 a81Var = n12Var.b;
                Iterator it = a81Var.c.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        return true;
                    }
                    yk3 yk3VarA = a81Var.a((String) it.next());
                    if (yk3.a(yk3VarA.b, n12Var.a) != null) {
                        return false;
                    }
                }
                break;
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        int i2 = this.a;
        Map map = this.b;
        switch (i2) {
            case 0:
                return new ny((ty) map);
            case 1:
                return new ry((uy) map);
            case 2:
                return new m12((n12) map);
            case 3:
                return new co9((sn9) map, 0);
            case 4:
                return new co9((tn9) map, 1);
            default:
                return new co9((un9) map, 2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int i2 = this.a;
        Map map = this.b;
        switch (i2) {
            case 3:
                Map.Entry entry = (Map.Entry) obj;
                if (!contains(entry)) {
                    return false;
                }
                ((sn9) map).remove(entry.getKey());
                return true;
            case 4:
                Map.Entry entry2 = (Map.Entry) obj;
                if (!contains(entry2)) {
                    return false;
                }
                ((tn9) map).remove(entry2.getKey());
                return true;
            case 5:
                Map.Entry entry3 = (Map.Entry) obj;
                if (!contains(entry3)) {
                    return false;
                }
                ((un9) map).remove(entry3.getKey());
                return true;
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i2 = this.a;
        Map map = this.b;
        switch (i2) {
            case 0:
                return ((ty) map).a;
            case 1:
                return ((uy) map).c;
            case 2:
                n12 n12Var = (n12) map;
                a81 a81Var = n12Var.b;
                Iterator it = a81Var.c.iterator();
                int i3 = 0;
                while (it.hasNext()) {
                    yk3 yk3VarA = a81Var.a((String) it.next());
                    if (yk3.a(yk3VarA.b, n12Var.a) != null) {
                        i3++;
                    }
                }
                return i3;
            case 3:
                return ((sn9) map).size();
            case 4:
                return ((tn9) map).size();
            default:
                return ((un9) map).size();
        }
    }
}
