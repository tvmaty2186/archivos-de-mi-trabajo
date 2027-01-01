package com.google.common.collect;

import defpackage.aq9;
import defpackage.d3;
import defpackage.d94;
import defpackage.hka;
import defpackage.ika;
import defpackage.jka;
import defpackage.l2c;
import defpackage.l55;
import defpackage.rv;
import defpackage.te6;
import defpackage.wq6;
import defpackage.xz8;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class TreeMultiset<E> extends x implements Serializable {
    private static final long serialVersionUID = 1;
    private final transient r2 header;
    private final transient GeneralRange<E> range;
    private final transient jka rootReference;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum Aggregate {
        SIZE { // from class: com.google.common.collect.TreeMultiset.Aggregate.1
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public int nodeAggregate(r2 r2Var) {
                return r2Var.b;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public long treeAggregate(r2 r2Var) {
                if (r2Var == null) {
                    return 0L;
                }
                return r2Var.d;
            }
        },
        DISTINCT { // from class: com.google.common.collect.TreeMultiset.Aggregate.2
            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public int nodeAggregate(r2 r2Var) {
                return 1;
            }

            @Override // com.google.common.collect.TreeMultiset.Aggregate
            public long treeAggregate(r2 r2Var) {
                if (r2Var == null) {
                    return 0L;
                }
                return r2Var.c;
            }
        };

        Aggregate(hka hkaVar) {
        }

        public abstract int nodeAggregate(r2 r2Var);

        public abstract long treeAggregate(r2 r2Var);
    }

    public TreeMultiset(Comparator<? super E> comparator) {
        super(comparator);
        this.range = GeneralRange.all(comparator);
        r2 r2Var = new r2();
        this.header = r2Var;
        successor(r2Var, r2Var);
        this.rootReference = new jka();
    }

    private long aggregateAboveRange(Aggregate aggregate, r2 r2Var) {
        long jTreeAggregate;
        long jAggregateAboveRange;
        if (r2Var == null) {
            return 0L;
        }
        int iCompare = comparator().compare(this.range.getUpperEndpoint(), r2Var.a);
        if (iCompare > 0) {
            return aggregateAboveRange(aggregate, r2Var.g);
        }
        if (iCompare == 0) {
            int i2 = ika.a[this.range.getUpperBoundType().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    return aggregate.treeAggregate(r2Var.g);
                }
                l2c.o();
                return 0L;
            }
            jTreeAggregate = aggregate.nodeAggregate(r2Var);
            jAggregateAboveRange = aggregate.treeAggregate(r2Var.g);
        } else {
            jTreeAggregate = aggregate.treeAggregate(r2Var.g) + ((long) aggregate.nodeAggregate(r2Var));
            jAggregateAboveRange = aggregateAboveRange(aggregate, r2Var.f);
        }
        return jTreeAggregate + jAggregateAboveRange;
    }

    private long aggregateBelowRange(Aggregate aggregate, r2 r2Var) {
        long jTreeAggregate;
        long jAggregateBelowRange;
        if (r2Var == null) {
            return 0L;
        }
        int iCompare = comparator().compare(this.range.getLowerEndpoint(), r2Var.a);
        if (iCompare < 0) {
            return aggregateBelowRange(aggregate, r2Var.f);
        }
        if (iCompare == 0) {
            int i2 = ika.a[this.range.getLowerBoundType().ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    return aggregate.treeAggregate(r2Var.f);
                }
                l2c.o();
                return 0L;
            }
            jTreeAggregate = aggregate.nodeAggregate(r2Var);
            jAggregateBelowRange = aggregate.treeAggregate(r2Var.f);
        } else {
            jTreeAggregate = aggregate.treeAggregate(r2Var.f) + ((long) aggregate.nodeAggregate(r2Var));
            jAggregateBelowRange = aggregateBelowRange(aggregate, r2Var.g);
        }
        return jTreeAggregate + jAggregateBelowRange;
    }

    private long aggregateForEntries(Aggregate aggregate) {
        r2 r2Var = (r2) this.rootReference.a;
        long jTreeAggregate = aggregate.treeAggregate(r2Var);
        if (this.range.hasLowerBound()) {
            jTreeAggregate -= aggregateBelowRange(aggregate, r2Var);
        }
        return this.range.hasUpperBound() ? jTreeAggregate - aggregateAboveRange(aggregate, r2Var) : jTreeAggregate;
    }

    public static <E> TreeMultiset<E> create(Comparator<? super E> comparator) {
        return comparator == null ? new TreeMultiset<>(c2.natural()) : new TreeMultiset<>(comparator);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public r2 firstNode() {
        r2 r2VarE;
        r2 r2Var = (r2) this.rootReference.a;
        if (r2Var == null) {
            return null;
        }
        if (this.range.hasLowerBound()) {
            E lowerEndpoint = this.range.getLowerEndpoint();
            r2VarE = r2Var.e(comparator(), lowerEndpoint);
            if (r2VarE == null) {
                return null;
            }
            if (this.range.getLowerBoundType() == BoundType.OPEN && comparator().compare(lowerEndpoint, r2VarE.a) == 0) {
                r2VarE = r2VarE.f1091i;
                Objects.requireNonNull(r2VarE);
            }
        } else {
            r2VarE = this.header.f1091i;
            Objects.requireNonNull(r2VarE);
        }
        if (r2VarE == this.header || !this.range.contains((E) r2VarE.a)) {
            return null;
        }
        return r2VarE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public r2 lastNode() {
        r2 r2VarH;
        r2 r2Var = (r2) this.rootReference.a;
        if (r2Var == null) {
            return null;
        }
        if (this.range.hasUpperBound()) {
            E upperEndpoint = this.range.getUpperEndpoint();
            r2VarH = r2Var.h(comparator(), upperEndpoint);
            if (r2VarH == null) {
                return null;
            }
            if (this.range.getUpperBoundType() == BoundType.OPEN && comparator().compare(upperEndpoint, r2VarH.a) == 0) {
                r2VarH = r2VarH.f1090h;
                Objects.requireNonNull(r2VarH);
            }
        } else {
            r2VarH = this.header.f1090h;
            Objects.requireNonNull(r2VarH);
        }
        if (r2VarH == this.header || !this.range.contains((E) r2VarH.a)) {
            return null;
        }
        return r2VarH;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Object object = objectInputStream.readObject();
        Objects.requireNonNull(object);
        Comparator comparator = (Comparator) object;
        d94.s(x.class, "comparator").j(this, comparator);
        d94.s(TreeMultiset.class, "range").j(this, GeneralRange.all(comparator));
        d94.s(TreeMultiset.class, "rootReference").j(this, new jka());
        r2 r2Var = new r2();
        d94.s(TreeMultiset.class, "header").j(this, r2Var);
        successor(r2Var, r2Var);
        d94.L(this, objectInputStream, objectInputStream.readInt());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(r2 r2Var, r2 r2Var2, r2 r2Var3) {
        successor(r2Var, r2Var2);
        successor(r2Var2, r2Var3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public wq6 wrapEntry(r2 r2Var) {
        return new hka(this, r2Var);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(elementSet().comparator());
        d94.c0(this, objectOutputStream);
    }

    @Override // defpackage.z1, defpackage.xq6
    public int add(E e, int i2) {
        rv.k(i2, "occurrences");
        if (i2 == 0) {
            return count(e);
        }
        xz8.i(this.range.contains(e));
        r2 r2Var = (r2) this.rootReference.a;
        if (r2Var != null) {
            int[] iArr = new int[1];
            this.rootReference.a(r2Var, r2Var.a(comparator(), e, i2, iArr));
            return iArr[0];
        }
        comparator().compare(e, e);
        r2 r2Var2 = new r2(e, i2);
        r2 r2Var3 = this.header;
        successor(r2Var3, r2Var2, r2Var3);
        this.rootReference.a(r2Var, r2Var2);
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        if (this.range.hasLowerBound() || this.range.hasUpperBound()) {
            te6.S(entryIterator());
            return;
        }
        r2 r2Var = this.header.f1091i;
        Objects.requireNonNull(r2Var);
        while (true) {
            r2 r2Var2 = this.header;
            if (r2Var == r2Var2) {
                successor(r2Var2, r2Var2);
                this.rootReference.a = null;
                return;
            }
            r2 r2Var3 = r2Var.f1091i;
            Objects.requireNonNull(r2Var3);
            r2Var.b = 0;
            r2Var.f = null;
            r2Var.g = null;
            r2Var.f1090h = null;
            r2Var.f1091i = null;
            r2Var = r2Var3;
        }
    }

    @Override // defpackage.aq9, defpackage.yp9
    public Comparator comparator() {
        return this.comparator;
    }

    @Override // defpackage.z1, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean contains(Object obj) {
        return super.contains(obj);
    }

    @Override // defpackage.xq6
    public int count(Object obj) {
        try {
            r2 r2Var = (r2) this.rootReference.a;
            if (this.range.contains(obj) && r2Var != null) {
                return r2Var.f(comparator(), obj);
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // com.google.common.collect.x
    public Iterator<wq6> descendingEntryIterator() {
        return new q2(this, 1);
    }

    @Override // com.google.common.collect.x, defpackage.aq9
    public /* bridge */ /* synthetic */ aq9 descendingMultiset() {
        return super.descendingMultiset();
    }

    @Override // defpackage.z1
    public int distinctElements() {
        return com.google.common.primitives.a.e(aggregateForEntries(Aggregate.DISTINCT));
    }

    @Override // defpackage.z1
    public Iterator<E> elementIterator() {
        return new d3(entryIterator(), 3);
    }

    @Override // com.google.common.collect.x, defpackage.z1, defpackage.xq6
    public /* bridge */ /* synthetic */ NavigableSet elementSet() {
        return super.elementSet();
    }

    @Override // defpackage.z1
    public Iterator<wq6> entryIterator() {
        return new q2(this, 0);
    }

    @Override // defpackage.z1, defpackage.xq6
    public /* bridge */ /* synthetic */ Set entrySet() {
        return super.entrySet();
    }

    @Override // defpackage.aq9
    public wq6 firstEntry() {
        Iterator<wq6> itEntryIterator = entryIterator();
        if (itEntryIterator.hasNext()) {
            return itEntryIterator.next();
        }
        return null;
    }

    @Override // defpackage.aq9
    public aq9 headMultiset(E e, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.upTo(comparator(), e, boundType)), this.header);
    }

    @Override // defpackage.z1, java.util.AbstractCollection, java.util.Collection
    public /* bridge */ /* synthetic */ boolean isEmpty() {
        return super.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<E> iterator() {
        return a2.i(this);
    }

    @Override // defpackage.aq9
    public wq6 lastEntry() {
        Iterator<wq6> itDescendingEntryIterator = descendingEntryIterator();
        if (itDescendingEntryIterator.hasNext()) {
            return itDescendingEntryIterator.next();
        }
        return null;
    }

    @Override // defpackage.aq9
    public wq6 pollFirstEntry() {
        Iterator<wq6> itEntryIterator = entryIterator();
        if (!itEntryIterator.hasNext()) {
            return null;
        }
        wq6 next = itEntryIterator.next();
        Multisets$ImmutableEntry multisets$ImmutableEntry = new Multisets$ImmutableEntry(next.getElement(), next.getCount());
        itEntryIterator.remove();
        return multisets$ImmutableEntry;
    }

    @Override // defpackage.aq9
    public wq6 pollLastEntry() {
        Iterator<wq6> itDescendingEntryIterator = descendingEntryIterator();
        if (!itDescendingEntryIterator.hasNext()) {
            return null;
        }
        wq6 next = itDescendingEntryIterator.next();
        Multisets$ImmutableEntry multisets$ImmutableEntry = new Multisets$ImmutableEntry(next.getElement(), next.getCount());
        itDescendingEntryIterator.remove();
        return multisets$ImmutableEntry;
    }

    @Override // defpackage.xq6
    public int remove(Object obj, int i2) {
        rv.k(i2, "occurrences");
        if (i2 == 0) {
            return count(obj);
        }
        r2 r2Var = (r2) this.rootReference.a;
        int[] iArr = new int[1];
        try {
            if (this.range.contains(obj) && r2Var != null) {
                this.rootReference.a(r2Var, r2Var.l(comparator(), obj, i2, iArr));
                return iArr[0];
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return 0;
    }

    @Override // defpackage.z1, defpackage.xq6
    public boolean setCount(E e, int i2, int i3) {
        rv.k(i3, "newCount");
        rv.k(i2, "oldCount");
        xz8.i(this.range.contains(e));
        r2 r2Var = (r2) this.rootReference.a;
        if (r2Var != null) {
            int[] iArr = new int[1];
            this.rootReference.a(r2Var, r2Var.q(comparator(), e, i2, i3, iArr));
            return iArr[0] == i2;
        }
        if (i2 == 0) {
            if (i3 > 0) {
                add(e, i3);
                return true;
            }
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return com.google.common.primitives.a.e(aggregateForEntries(Aggregate.SIZE));
    }

    @Override // defpackage.aq9
    public aq9 subMultiset(Object obj, BoundType boundType, Object obj2, BoundType boundType2) {
        boundType.getClass();
        boundType2.getClass();
        return tailMultiset(obj, boundType).headMultiset(obj2, boundType2);
    }

    @Override // defpackage.aq9
    public aq9 tailMultiset(E e, BoundType boundType) {
        return new TreeMultiset(this.rootReference, this.range.intersect(GeneralRange.downTo(comparator(), e, boundType)), this.header);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T> void successor(r2 r2Var, r2 r2Var2) {
        r2Var.f1091i = r2Var2;
        r2Var2.f1090h = r2Var;
    }

    public static int distinctElements(r2 r2Var) {
        if (r2Var == null) {
            return 0;
        }
        return r2Var.c;
    }

    public static <E extends Comparable> TreeMultiset<E> create() {
        return new TreeMultiset<>(c2.natural());
    }

    public static <E extends Comparable> TreeMultiset<E> create(Iterable<? extends E> iterable) {
        TreeMultiset<E> treeMultisetCreate = create();
        l55.o(iterable, treeMultisetCreate);
        return treeMultisetCreate;
    }

    public TreeMultiset(jka jkaVar, GeneralRange<E> generalRange, r2 r2Var) {
        super(generalRange.comparator());
        this.rootReference = jkaVar;
        this.range = generalRange;
        this.header = r2Var;
    }

    @Override // defpackage.z1, defpackage.xq6
    public int setCount(E e, int i2) {
        rv.k(i2, "count");
        if (!this.range.contains(e)) {
            xz8.i(i2 == 0);
            return 0;
        }
        r2 r2Var = (r2) this.rootReference.a;
        if (r2Var == null) {
            if (i2 > 0) {
                add(e, i2);
            }
            return 0;
        }
        int[] iArr = new int[1];
        this.rootReference.a(r2Var, r2Var.r(comparator(), e, i2, iArr));
        return iArr[0];
    }
}
