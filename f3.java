package defpackage;

import com.google.common.collect.a0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class f3 implements p6a {
    private transient Set<o6a> cellSet;
    private transient Collection<Object> values;

    public abstract Iterator cellIterator();

    @Override // defpackage.p6a
    public Set cellSet() {
        Set<o6a> set = this.cellSet;
        if (set != null) {
            return set;
        }
        Set<o6a> setCreateCellSet = createCellSet();
        this.cellSet = setCreateCellSet;
        return setCreateCellSet;
    }

    public abstract void clear();

    public abstract boolean containsValue(Object obj);

    public Set<o6a> createCellSet() {
        return new a0(this, 2);
    }

    public Collection<Object> createValues() {
        return new e3(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p6a) {
            return cellSet().equals(((p6a) obj).cellSet());
        }
        return false;
    }

    public int hashCode() {
        return cellSet().hashCode();
    }

    public void putAll(p6a p6aVar) {
        for (o6a o6aVar : p6aVar.cellSet()) {
            put(o6aVar.getRowKey(), o6aVar.getColumnKey(), o6aVar.getValue());
        }
    }

    public String toString() {
        return rowMap().toString();
    }

    public Collection values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.values = collectionCreateValues;
        return collectionCreateValues;
    }

    public Iterator<Object> valuesIterator() {
        return new d3(cellSet().iterator(), 0);
    }
}
