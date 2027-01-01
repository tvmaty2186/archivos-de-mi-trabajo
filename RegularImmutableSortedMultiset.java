package com.google.common.collect;

import defpackage.wq6;
import defpackage.xz8;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class RegularImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {
    public final transient long[] a;
    public final transient int b;
    public final transient int c;
    final transient RegularImmutableSortedSet<E> elementSet;
    public static final long[] d = {0};
    static final ImmutableSortedMultiset<?> NATURAL_EMPTY_MULTISET = new RegularImmutableSortedMultiset(c2.natural());

    public RegularImmutableSortedMultiset(Comparator<? super E> comparator) {
        this.elementSet = ImmutableSortedSet.emptySet(comparator);
        this.a = d;
        this.b = 0;
        this.c = 0;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, defpackage.xq6
    public int count(Object obj) {
        int iIndexOf = this.elementSet.indexOf(obj);
        if (iIndexOf < 0) {
            return 0;
        }
        int i2 = this.b + iIndexOf;
        long[] jArr = this.a;
        return (int) (jArr[i2 + 1] - jArr[i2]);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, defpackage.aq9
    public wq6 firstEntry() {
        if (isEmpty()) {
            return null;
        }
        return getEntry(0);
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public wq6 getEntry(int i2) {
        E e = this.elementSet.asList().get(i2);
        int i3 = this.b + i2;
        long[] jArr = this.a;
        return new Multisets$ImmutableEntry(e, (int) (jArr[i3 + 1] - jArr[i3]));
    }

    public ImmutableSortedMultiset<E> getSubMultiset(int i2, int i3) {
        int i4 = this.c;
        xz8.q(i2, i3, i4);
        if (i2 == i3) {
            return ImmutableSortedMultiset.emptyMultiset(comparator());
        }
        if (i2 == 0 && i3 == i4) {
            return this;
        }
        return new RegularImmutableSortedMultiset(this.elementSet.getSubSet(i2, i3), this.a, this.b + i2, i3 - i2);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, defpackage.aq9
    public ImmutableSortedMultiset<E> headMultiset(E e, BoundType boundType) {
        RegularImmutableSortedSet<E> regularImmutableSortedSet = this.elementSet;
        boundType.getClass();
        return getSubMultiset(0, regularImmutableSortedSet.headIndex(e, boundType == BoundType.CLOSED));
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        if (this.b <= 0) {
            if (this.c >= this.a.length - 1) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, defpackage.aq9
    public wq6 lastEntry() {
        if (isEmpty()) {
            return null;
        }
        return getEntry(this.c - 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        int i2 = this.c;
        int i3 = this.b;
        long[] jArr = this.a;
        return com.google.common.primitives.a.e(jArr[i2 + i3] - jArr[i3]);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, defpackage.aq9
    public ImmutableSortedMultiset<E> tailMultiset(E e, BoundType boundType) {
        RegularImmutableSortedSet<E> regularImmutableSortedSet = this.elementSet;
        boundType.getClass();
        return getSubMultiset(regularImmutableSortedSet.tailIndex(e, boundType == BoundType.CLOSED), this.c);
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.ImmutableSortedMultiset, com.google.common.collect.ImmutableMultiset, defpackage.xq6
    public ImmutableSortedSet<E> elementSet() {
        return this.elementSet;
    }

    public RegularImmutableSortedMultiset(RegularImmutableSortedSet<E> regularImmutableSortedSet, long[] jArr, int i2, int i3) {
        this.elementSet = regularImmutableSortedSet;
        this.a = jArr;
        this.b = i2;
        this.c = i3;
    }
}
