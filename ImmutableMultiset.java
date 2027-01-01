package com.google.common.collect;

import defpackage.ad1;
import defpackage.cva;
import defpackage.ob7;
import defpackage.ov4;
import defpackage.pv4;
import defpackage.wq6;
import defpackage.xq6;
import defpackage.xz8;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ImmutableMultiset<E> extends ImmutableMultisetGwtSerializationDependencies<E> implements xq6 {
    private static final long serialVersionUID = 912559;
    private transient ImmutableList<E> asList;
    private transient ImmutableSet<wq6> entrySet;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class EntrySet extends IndexedImmutableSet<wq6> {
        private static final long serialVersionUID = 0;

        public EntrySet(pv4 pv4Var) {
        }

        private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof wq6) {
                wq6 wq6Var = (wq6) obj;
                if (wq6Var.getCount() > 0 && ImmutableMultiset.this.count(wq6Var.getElement()) == wq6Var.getCount()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        public wq6 get(int i2) {
            return ImmutableMultiset.this.getEntry(i2);
        }

        @Override // com.google.common.collect.ImmutableSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return ImmutableMultiset.this.hashCode();
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return ImmutableMultiset.this.isPartialView();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return ImmutableMultiset.this.elementSet().size();
        }

        @Override // com.google.common.collect.IndexedImmutableSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return new EntrySetSerializedForm(ImmutableMultiset.this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class EntrySetSerializedForm<E> implements Serializable {
        final ImmutableMultiset<E> multiset;

        public EntrySetSerializedForm(ImmutableMultiset<E> immutableMultiset) {
            this.multiset = immutableMultiset;
        }

        public Object readResolve() {
            return this.multiset.entrySet();
        }
    }

    public static <E> s0 builder() {
        return new s0(4);
    }

    private static <E> ImmutableMultiset<E> copyFromElements(E... eArr) {
        s0 s0Var = new s0(4);
        s0Var.e(eArr);
        return s0Var.b();
    }

    public static <E> ImmutableMultiset<E> copyFromEntries(Collection<? extends wq6> collection) {
        ob7 ob7Var = new ob7(collection.size(), 0);
        for (wq6 wq6Var : collection) {
            Object element = wq6Var.getElement();
            int count = wq6Var.getCount();
            if (count != 0) {
                element.getClass();
                ob7Var.l(ob7Var.d(element) + count, element);
            }
        }
        return ob7Var.c == 0 ? of() : new RegularImmutableMultiset(ob7Var);
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterable<? extends E> iterable) {
        if (iterable instanceof ImmutableMultiset) {
            ImmutableMultiset<E> immutableMultiset = (ImmutableMultiset) iterable;
            if (!immutableMultiset.isPartialView()) {
                return immutableMultiset;
            }
        }
        boolean z = iterable instanceof xq6;
        s0 s0Var = new s0(z ? ((xq6) iterable).elementSet().size() : 11);
        Objects.requireNonNull(s0Var.a);
        if (z) {
            xq6 xq6Var = (xq6) iterable;
            ob7 ob7Var = xq6Var instanceof RegularImmutableMultiset ? ((RegularImmutableMultiset) xq6Var).contents : xq6Var instanceof AbstractMapBasedMultiset ? ((AbstractMapBasedMultiset) xq6Var).backingMap : null;
            if (ob7Var != null) {
                ob7 ob7Var2 = s0Var.a;
                ob7Var2.b(Math.max(ob7Var2.c, ob7Var.c));
                for (int iC = ob7Var.c(); iC >= 0; iC = ob7Var.j(iC)) {
                    xz8.m(iC, ob7Var.c);
                    s0Var.f(ob7Var.e(iC), ob7Var.a[iC]);
                }
            } else {
                Set setEntrySet = xq6Var.entrySet();
                ob7 ob7Var3 = s0Var.a;
                ob7Var3.b(Math.max(ob7Var3.c, setEntrySet.size()));
                for (wq6 wq6Var : xq6Var.entrySet()) {
                    s0Var.f(wq6Var.getCount(), wq6Var.getElement());
                }
            }
        } else {
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                s0Var.a(it.next());
            }
        }
        return s0Var.b();
    }

    private ImmutableSet<wq6> createEntrySet() {
        return isEmpty() ? ImmutableSet.of() : new EntrySet(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$toImmutableMultiset$0(Object obj) {
        return 1;
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        s0 s0Var = new s0(4);
        s0Var.f(1, e);
        s0Var.f(1, e2);
        return s0Var.a(e3).a(e4).a(e5).a(e6).e(eArr).b();
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> Collector<E, ?, ImmutableMultiset<E>> toImmutableMultiset() {
        return ad1.b(Function.identity(), new ov4(0));
    }

    @Override // defpackage.xq6
    @Deprecated
    public final int add(E e, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public ImmutableList<E> asList() {
        ImmutableList<E> immutableList = this.asList;
        if (immutableList != null) {
            return immutableList;
        }
        ImmutableList<E> immutableListAsList = super.asList();
        this.asList = immutableListAsList;
        return immutableListAsList;
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return count(obj) > 0;
    }

    @Override // com.google.common.collect.ImmutableCollection
    public int copyIntoArray(Object[] objArr, int i2) {
        cva it = entrySet().iterator();
        while (it.hasNext()) {
            wq6 wq6Var = (wq6) it.next();
            Arrays.fill(objArr, i2, wq6Var.getCount() + i2, wq6Var.getElement());
            i2 += wq6Var.getCount();
        }
        return i2;
    }

    public abstract /* synthetic */ int count(Object obj);

    @Override // defpackage.xq6
    public abstract ImmutableSet<E> elementSet();

    @Override // defpackage.xq6
    public ImmutableSet<wq6> entrySet() {
        ImmutableSet<wq6> immutableSet = this.entrySet;
        if (immutableSet != null) {
            return immutableSet;
        }
        ImmutableSet<wq6> immutableSetCreateEntrySet = createEntrySet();
        this.entrySet = immutableSetCreateEntrySet;
        return immutableSetCreateEntrySet;
    }

    @Override // java.util.Collection, defpackage.xq6
    public boolean equals(Object obj) {
        return a2.d(this, obj);
    }

    public abstract wq6 getEntry(int i2);

    @Override // java.util.Collection, defpackage.xq6
    public int hashCode() {
        return a2.g(entrySet());
    }

    @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public cva iterator() {
        return new pv4(entrySet().iterator());
    }

    @Override // defpackage.xq6
    @Deprecated
    public final int remove(Object obj, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.xq6
    @Deprecated
    public final int setCount(E e, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.ImmutableCollection
    public abstract Object writeReplace();

    @Override // defpackage.xq6
    @Deprecated
    public final boolean setCount(E e, int i2, int i3) {
        throw new UnsupportedOperationException();
    }

    public static <T, E> Collector<T, ?, ImmutableMultiset<E>> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        return ad1.b(function, toIntFunction);
    }

    public static <E> ImmutableMultiset<E> of(E e) {
        return copyFromElements(e);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2) {
        return copyFromElements(e, e2);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3) {
        return copyFromElements(e, e2, e3);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4) {
        return copyFromElements(e, e2, e3, e4);
    }

    public static <E> ImmutableMultiset<E> of(E e, E e2, E e3, E e4, E e5) {
        return copyFromElements(e, e2, e3, e4, e5);
    }

    public static <E> ImmutableMultiset<E> of() {
        return RegularImmutableMultiset.EMPTY;
    }

    public static <E> ImmutableMultiset<E> copyOf(E[] eArr) {
        return copyFromElements(eArr);
    }

    public static <E> ImmutableMultiset<E> copyOf(Iterator<? extends E> it) {
        s0 s0Var = new s0(4);
        while (it.hasNext()) {
            s0Var.a(it.next());
        }
        return s0Var.b();
    }
}
