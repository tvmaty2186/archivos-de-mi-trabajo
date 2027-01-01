package defpackage;

import com.google.common.collect.BoundType;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bq9 extends m76 implements NavigableSet, SortedSet {
    public final aq9 c;

    public bq9(aq9 aq9Var) {
        super(1);
        this.c = aq9Var;
    }

    @Override // defpackage.m76
    public final xq6 c() {
        return this.c;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return ju1.a(this.c.tailMultiset(obj, BoundType.CLOSED).firstEntry());
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.c.comparator();
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return ((bq9) descendingSet()).iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return new bq9(this.c.descendingMultiset());
    }

    @Override // java.util.SortedSet
    public final Object first() {
        wq6 wq6VarFirstEntry = this.c.firstEntry();
        if (wq6VarFirstEntry != null) {
            return wq6VarFirstEntry.getElement();
        }
        gha.e();
        return null;
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return ju1.a(this.c.headMultiset(obj, BoundType.CLOSED).lastEntry());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        return new bq9(this.c.headMultiset(obj, BoundType.forBoolean(z)));
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return ju1.a(this.c.tailMultiset(obj, BoundType.OPEN).firstEntry());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public final Iterator iterator() {
        return new d3(this.c.entrySet().iterator(), 3);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        wq6 wq6VarLastEntry = this.c.lastEntry();
        if (wq6VarLastEntry != null) {
            return wq6VarLastEntry.getElement();
        }
        gha.e();
        return null;
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return ju1.a(this.c.headMultiset(obj, BoundType.OPEN).lastEntry());
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        return ju1.a(this.c.pollFirstEntry());
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        return ju1.a(this.c.pollLastEntry());
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return new bq9(this.c.subMultiset(obj, BoundType.forBoolean(z), obj2, BoundType.forBoolean(z2)));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        return new bq9(this.c.tailMultiset(obj, BoundType.forBoolean(z)));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return this.c.headMultiset(obj, BoundType.OPEN).elementSet();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return this.c.tailMultiset(obj, BoundType.CLOSED).elementSet();
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return this.c.subMultiset(obj, BoundType.CLOSED, obj2, BoundType.OPEN).elementSet();
    }
}
