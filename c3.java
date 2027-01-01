package defpackage;

import com.google.common.collect.BoundType;
import com.google.common.collect.a2;
import com.google.common.collect.c2;
import com.google.common.collect.x;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class c3 extends tx3 implements aq9, xq6 {
    public transient c2 a;
    public transient bq9 b;
    public transient y1 c;
    public final /* synthetic */ x d;

    public c3(x xVar) {
        this.d = xVar;
    }

    @Override // defpackage.xq6
    public final int add(Object obj, int i2) {
        return this.d.add(obj, i2);
    }

    @Override // defpackage.aq9, defpackage.yp9
    public final Comparator comparator() {
        c2 c2Var = this.a;
        if (c2Var != null) {
            return c2Var;
        }
        c2 c2VarReverse = c2.from(this.d.comparator()).reverse();
        this.a = c2VarReverse;
        return c2VarReverse;
    }

    @Override // defpackage.xq6
    public final int count(Object obj) {
        return this.d.count(obj);
    }

    @Override // defpackage.ey3
    public final Object delegate() {
        return this.d;
    }

    @Override // defpackage.aq9
    public final aq9 descendingMultiset() {
        return this.d;
    }

    @Override // defpackage.xq6
    public final NavigableSet elementSet() {
        bq9 bq9Var = this.b;
        if (bq9Var != null) {
            return bq9Var;
        }
        bq9 bq9Var2 = new bq9(this);
        this.b = bq9Var2;
        return bq9Var2;
    }

    @Override // defpackage.aq9, defpackage.xq6
    public final Set entrySet() {
        y1 y1Var = this.c;
        if (y1Var != null) {
            return y1Var;
        }
        y1 y1Var2 = new y1(this, 1);
        this.c = y1Var2;
        return y1Var2;
    }

    @Override // java.util.Collection, defpackage.xq6
    public final boolean equals(Object obj) {
        return obj == this || this.d.equals(obj);
    }

    @Override // defpackage.aq9
    public final wq6 firstEntry() {
        return this.d.lastEntry();
    }

    @Override // java.util.Collection, defpackage.xq6
    public final int hashCode() {
        return this.d.hashCode();
    }

    @Override // defpackage.aq9
    public final aq9 headMultiset(Object obj, BoundType boundType) {
        return this.d.tailMultiset(obj, boundType).descendingMultiset();
    }

    @Override // defpackage.tx3, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.d.descendingIterator();
    }

    @Override // defpackage.aq9
    public final wq6 lastEntry() {
        return this.d.firstEntry();
    }

    @Override // defpackage.aq9
    public final wq6 pollFirstEntry() {
        return this.d.pollLastEntry();
    }

    @Override // defpackage.aq9
    public final wq6 pollLastEntry() {
        return this.d.pollFirstEntry();
    }

    @Override // defpackage.xq6
    public final int remove(Object obj, int i2) {
        return this.d.remove(obj, i2);
    }

    @Override // defpackage.xq6
    public final boolean setCount(Object obj, int i2, int i3) {
        return this.d.setCount(obj, i2, 0);
    }

    @Override // defpackage.tx3
    public final boolean standardAddAll(Collection collection) {
        return a2.a(this, collection);
    }

    @Override // defpackage.tx3
    public final void standardClear() {
        te6.S(((y1) entrySet()).iterator());
    }

    @Override // defpackage.tx3
    public final boolean standardContains(Object obj) {
        return count(obj) > 0;
    }

    @Override // defpackage.tx3
    public final boolean standardRemove(Object obj) {
        return remove(obj, 1) > 0;
    }

    @Override // defpackage.tx3
    public final boolean standardRemoveAll(Collection collection) {
        if (collection instanceof xq6) {
            collection = ((xq6) collection).elementSet();
        }
        return ((ag9) elementSet()).removeAll(collection);
    }

    @Override // defpackage.tx3
    public final boolean standardRetainAll(Collection collection) {
        collection.getClass();
        if (collection instanceof xq6) {
            collection = ((xq6) collection).elementSet();
        }
        return ((ag9) elementSet()).retainAll(collection);
    }

    @Override // defpackage.tx3
    public final String standardToString() {
        return entrySet().toString();
    }

    @Override // defpackage.aq9
    public final aq9 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        return this.d.subMultiset(obj2, boundType2, obj, boundType).descendingMultiset();
    }

    @Override // defpackage.aq9
    public final aq9 tailMultiset(Object obj, BoundType boundType) {
        return this.d.headMultiset(obj, boundType).descendingMultiset();
    }

    @Override // defpackage.tx3, java.util.Collection
    public final Object[] toArray() {
        return standardToArray();
    }

    @Override // defpackage.ey3
    public final String toString() {
        return entrySet().toString();
    }

    @Override // defpackage.tx3, defpackage.ey3
    public final Collection delegate() {
        return this.d;
    }

    @Override // defpackage.tx3, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return standardToArray(objArr);
    }

    @Override // defpackage.xq6
    public final int setCount(Object obj, int i2) {
        return this.d.setCount(obj, i2);
    }
}
