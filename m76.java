package defpackage;

import com.google.common.collect.a2;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m76 extends ag9 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m76(int i2) {
        super(0);
        this.b = i2;
    }

    public abstract Map b();

    public abstract xq6 c();

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.b) {
            case 0:
                b().clear();
                break;
            case 1:
                c().clear();
                break;
            default:
                c().clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        switch (this.b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object objQ = qhc.Q(key, b());
                    if (hya.y(objQ, entry.getValue()) && (objQ != null || b().containsKey(key))) {
                        return true;
                    }
                }
                return false;
            case 1:
                return c().contains(obj);
            default:
                if (obj instanceof wq6) {
                    wq6 wq6Var = (wq6) obj;
                    if (wq6Var.getCount() > 0 && c().count(wq6Var.getElement()) == wq6Var.getCount()) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        switch (this.b) {
            case 1:
                return c().containsAll(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        switch (this.b) {
            case 0:
                return b().isEmpty();
            case 1:
                return c().isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        switch (this.b) {
            case 0:
                if (contains(obj) && (obj instanceof Map.Entry)) {
                    return b().keySet().remove(((Map.Entry) obj).getKey());
                }
                return false;
            case 1:
                return c().remove(obj, Integer.MAX_VALUE) > 0;
            default:
                if (!(obj instanceof wq6)) {
                    return false;
                }
                wq6 wq6Var = (wq6) obj;
                Object element = wq6Var.getElement();
                int count = wq6Var.getCount();
                if (count != 0) {
                    return c().setCount(element, count, 0);
                }
                return false;
        }
    }

    @Override // defpackage.ag9, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        switch (this.b) {
            case 0:
                try {
                    collection.getClass();
                    return a2.j(this, collection);
                } catch (UnsupportedOperationException unused) {
                    return a2.k(this, collection.iterator());
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // defpackage.ag9, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        switch (this.b) {
            case 0:
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet(qhc.n(collection.size()));
                    for (Object obj : collection) {
                        if (contains(obj) && (obj instanceof Map.Entry)) {
                            hashSet.add(((Map.Entry) obj).getKey());
                        }
                    }
                    return b().keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        switch (this.b) {
            case 0:
                return b().size();
            default:
                return c().entrySet().size();
        }
    }
}
