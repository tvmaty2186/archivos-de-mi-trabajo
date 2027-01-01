package androidx.databinding;

import defpackage.cc7;
import defpackage.cu5;
import defpackage.dc7;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class ObservableArrayList<T> extends ArrayList<T> implements dc7 {
    private transient cu5 mListeners = new cu5();

    private void notifyAdd(int i2, int i3) {
        cu5 cu5Var = this.mListeners;
        if (cu5Var != null) {
            cu5Var.j(this, 2, cu5.i(i2, 0, i3));
        }
    }

    private void notifyRemove(int i2, int i3) {
        cu5 cu5Var = this.mListeners;
        if (cu5Var != null) {
            cu5Var.j(this, 4, cu5.i(i2, 0, i3));
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(T t) {
        super.add(t);
        notifyAdd(size() - 1, 1);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends T> collection) {
        int size = size();
        boolean zAddAll = super.addAll(collection);
        if (zAddAll) {
            notifyAdd(size, size() - size);
        }
        return zAddAll;
    }

    @Override // defpackage.dc7
    public void addOnListChangedCallback(cc7 cc7Var) {
        if (this.mListeners == null) {
            this.mListeners = new cu5();
        }
        this.mListeners.a(cc7Var);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int size = size();
        super.clear();
        if (size != 0) {
            notifyRemove(0, size);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // defpackage.dc7
    public void removeOnListChangedCallback(cc7 cc7Var) {
        cu5 cu5Var = this.mListeners;
        if (cu5Var != null) {
            cu5Var.f(cc7Var);
        }
    }

    @Override // java.util.ArrayList, java.util.AbstractList
    public void removeRange(int i2, int i3) {
        super.removeRange(i2, i3);
        notifyRemove(i2, i3 - i2);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T set(int i2, T t) {
        T t2 = (T) super.set(i2, t);
        cu5 cu5Var = this.mListeners;
        if (cu5Var != null) {
            cu5Var.j(this, 1, cu5.i(i2, 0, 1));
        }
        return t2;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i2, T t) {
        super.add(i2, t);
        notifyAdd(i2, 1);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public T remove(int i2) {
        T t = (T) super.remove(i2);
        notifyRemove(i2, 1);
        return t;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public boolean addAll(int i2, Collection<? extends T> collection) {
        boolean zAddAll = super.addAll(i2, collection);
        if (zAddAll) {
            notifyAdd(i2, collection.size());
        }
        return zAddAll;
    }
}
