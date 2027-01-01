package com.google.common.collect;

import defpackage.lr8;
import defpackage.nb7;
import defpackage.ob7;
import defpackage.wq6;
import defpackage.xq6;
import defpackage.xz8;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {
    static final RegularImmutableMultiset<Object> EMPTY;
    public final transient int a;
    public transient ImmutableSet b;
    final transient ob7 contents;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class ElementSet extends IndexedImmutableSet<E> {
        public ElementSet(lr8 lr8Var) {
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return RegularImmutableMultiset.this.contains(obj);
        }

        @Override // com.google.common.collect.IndexedImmutableSet
        public E get(int i2) {
            ob7 ob7Var = RegularImmutableMultiset.this.contents;
            xz8.m(i2, ob7Var.c);
            return (E) ob7Var.a[i2];
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return RegularImmutableMultiset.this.contents.c;
        }

        @Override // com.google.common.collect.IndexedImmutableSet, com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;
        final int[] counts;
        final Object[] elements;

        public SerializedForm(xq6 xq6Var) {
            int size = xq6Var.entrySet().size();
            this.elements = new Object[size];
            this.counts = new int[size];
            int i2 = 0;
            for (wq6 wq6Var : xq6Var.entrySet()) {
                this.elements[i2] = wq6Var.getElement();
                this.counts[i2] = wq6Var.getCount();
                i2++;
            }
        }

        public Object readResolve() {
            int i2 = 0;
            ob7 ob7Var = new ob7(this.elements.length, 0);
            while (true) {
                Object[] objArr = this.elements;
                if (i2 >= objArr.length) {
                    break;
                }
                Object obj = objArr[i2];
                int i3 = this.counts[i2];
                if (i3 != 0) {
                    obj.getClass();
                    ob7Var.l(ob7Var.d(obj) + i3, obj);
                }
                i2++;
            }
            return ob7Var.c == 0 ? ImmutableMultiset.of() : new RegularImmutableMultiset(ob7Var);
        }
    }

    static {
        ob7 ob7Var = new ob7();
        ob7Var.g(3);
        EMPTY = new RegularImmutableMultiset<>(ob7Var);
    }

    public RegularImmutableMultiset(ob7 ob7Var) {
        this.contents = ob7Var;
        long jE = 0;
        for (int i2 = 0; i2 < ob7Var.c; i2++) {
            jE += (long) ob7Var.e(i2);
        }
        this.a = com.google.common.primitives.a.e(jE);
    }

    @Override // com.google.common.collect.ImmutableMultiset, defpackage.xq6
    public int count(Object obj) {
        return this.contents.d(obj);
    }

    @Override // com.google.common.collect.ImmutableMultiset, defpackage.xq6
    public ImmutableSet<E> elementSet() {
        ImmutableSet<E> immutableSet = this.b;
        if (immutableSet != null) {
            return immutableSet;
        }
        ElementSet elementSet = new ElementSet(null);
        this.b = elementSet;
        return elementSet;
    }

    @Override // com.google.common.collect.ImmutableMultiset
    public wq6 getEntry(int i2) {
        ob7 ob7Var = this.contents;
        xz8.m(i2, ob7Var.c);
        return new nb7(ob7Var, i2);
    }

    @Override // com.google.common.collect.ImmutableCollection
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return this.a;
    }

    @Override // com.google.common.collect.ImmutableMultiset, com.google.common.collect.ImmutableCollection
    public Object writeReplace() {
        return new SerializedForm(this);
    }
}
