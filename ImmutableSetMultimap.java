package com.google.common.collect;

import defpackage.ad1;
import defpackage.cva;
import defpackage.d94;
import defpackage.dv9;
import defpackage.mq6;
import defpackage.nv4;
import defpackage.ph6;
import defpackage.qc1;
import defpackage.rc1;
import defpackage.rv;
import defpackage.sc1;
import defpackage.tv;
import defpackage.tv4;
import defpackage.uc1;
import defpackage.uv4;
import defpackage.vc1;
import defpackage.vf9;
import defpackage.wv4;
import defpackage.xz8;
import defpackage.y02;
import defpackage.yu4;
import defpackage.zg0;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class ImmutableSetMultimap<K, V> extends ImmutableMultimap<K, V> implements vf9 {
    private static final long serialVersionUID = 0;
    private final transient ImmutableSet<V> emptySet;
    private transient ImmutableSet<Map.Entry<K, V>> entries;
    private transient ImmutableSetMultimap<V, K> inverse;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {
        public final transient ImmutableSetMultimap a;

        public EntrySet(ImmutableSetMultimap<K, V> immutableSetMultimap) {
            this.a = immutableSetMultimap;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return this.a.containsEntry(entry.getKey(), entry.getValue());
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return false;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public cva iterator() {
            return this.a.entryIterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.a.size();
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public ImmutableSetMultimap(ImmutableMap<K, ImmutableSet<V>> immutableMap, int i2, Comparator<? super V> comparator) {
        super(immutableMap, i2);
        this.emptySet = emptySet(comparator);
    }

    public static <K, V> tv4 builder() {
        return new tv4();
    }

    public static <K, V> tv4 builderWithExpectedKeys(int i2) {
        rv.k(i2, "expectedKeys");
        return new tv4(i2);
    }

    private static <K, V> ImmutableSetMultimap<K, V> copyOf(mq6 mq6Var, Comparator<? super V> comparator) {
        mq6Var.getClass();
        if (mq6Var.isEmpty() && comparator == null) {
            return of();
        }
        if (mq6Var instanceof ImmutableSetMultimap) {
            ImmutableSetMultimap<K, V> immutableSetMultimap = (ImmutableSetMultimap) mq6Var;
            if (!immutableSetMultimap.isPartialView()) {
                return immutableSetMultimap;
            }
        }
        return fromMapEntries(mq6Var.asMap().entrySet(), comparator);
    }

    private static <V> ImmutableSet<V> emptySet(Comparator<? super V> comparator) {
        return comparator == null ? ImmutableSet.of() : ImmutableSortedSet.emptySet(comparator);
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> flatteningToImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        Collector collector = ad1.a;
        function.getClass();
        function2.getClass();
        vc1 vc1Var = new vc1(function, 2);
        vc1 vc1Var2 = new vc1(function2, 3);
        rv.k(8, "expectedKeys");
        new y1(1);
        rv.k(2, "expectedValuesPerKey");
        return Collectors.collectingAndThen(Collector.of(new y(), new uc1(vc1Var, vc1Var2, 4), new rc1(10), new Collector.Characteristics[0]), new sc1(6));
    }

    public static <K, V> ImmutableSetMultimap<K, V> fromMapBuilderEntries(Collection<? extends Map.Entry<K, yu4>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        m0 m0Var = new m0(collection.size());
        int size = 0;
        for (Map.Entry<K, yu4> entry : collection) {
            K key = entry.getKey();
            ImmutableSet immutableSetValueSet = valueSet(comparator, ((w0) entry.getValue()).b());
            if (!immutableSetValueSet.isEmpty()) {
                m0Var.f(key, immutableSetValueSet);
                size = immutableSetValueSet.size() + size;
            }
        }
        return new ImmutableSetMultimap<>(m0Var.a(true), size, comparator);
    }

    public static <K, V> ImmutableSetMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        m0 m0Var = new m0(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            ImmutableSet immutableSetValueSet = valueSet(comparator, entry.getValue());
            if (!immutableSetValueSet.isEmpty()) {
                m0Var.f(key, immutableSetValueSet);
                size = immutableSetValueSet.size() + size;
            }
        }
        return new ImmutableSetMultimap<>(m0Var.a(true), size, comparator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImmutableSetMultimap<V, K> invert() {
        tv4 tv4VarBuilder = builder();
        cva it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            tv4VarBuilder.g(entry.getValue(), entry.getKey());
        }
        ImmutableSetMultimap<V, K> immutableSetMultimapF = tv4VarBuilder.f();
        immutableSetMultimapF.inverse = this;
        return immutableSetMultimapF;
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        tv4 tv4VarBuilder = builder();
        tv4VarBuilder.g(k, v);
        tv4VarBuilder.g(k2, v2);
        tv4VarBuilder.g(k3, v3);
        tv4VarBuilder.g(k4, v4);
        tv4VarBuilder.g(k5, v5);
        return tv4VarBuilder.f();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i2 = objectInputStream.readInt();
        if (i2 < 0) {
            throw new InvalidObjectException(dv9.h("Invalid key count ", i2));
        }
        m0 m0VarBuilder = ImmutableMap.builder();
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            int i5 = objectInputStream.readInt();
            if (i5 <= 0) {
                throw new InvalidObjectException(dv9.h("Invalid value count ", i5));
            }
            w0 w0VarValuesBuilder = valuesBuilder(comparator);
            for (int i6 = 0; i6 < i5; i6++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                w0VarValuesBuilder.a(object2);
            }
            ImmutableSet immutableSetB = w0VarValuesBuilder.b();
            if (immutableSetB.size() != i5) {
                throw new InvalidObjectException(y02.m(object, "Duplicate key-value pairs exist for key "));
            }
            m0VarBuilder.f(object, immutableSetB);
            i3 += i5;
        }
        try {
            nv4.a.j(this, m0VarBuilder.c());
            ph6 ph6Var = nv4.b;
            ph6Var.getClass();
            try {
                ((Field) ph6Var.b).set(this, Integer.valueOf(i3));
                uv4.a.j(this, emptySet(comparator));
            } catch (IllegalAccessException e) {
                zg0.o(e);
            }
        } catch (IllegalArgumentException e2) {
            throw ((InvalidObjectException) new InvalidObjectException(e2.getMessage()).initCause(e2));
        }
    }

    public static <T, K, V> Collector<T, ?, ImmutableSetMultimap<K, V>> toImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Collector collector = ad1.a;
        xz8.o(function, "keyFunction");
        xz8.o(function2, "valueFunction");
        return Collector.of(new qc1(7), new uc1(function, function2, 3), new rc1(9), new sc1(12), new Collector.Characteristics[0]);
    }

    private static <V> ImmutableSet<V> valueSet(Comparator<? super V> comparator, Collection<? extends V> collection) {
        return comparator == null ? ImmutableSet.copyOf((Collection) collection) : ImmutableSortedSet.copyOf((Comparator) comparator, (Collection) collection);
    }

    private static <V> w0 valuesBuilder(Comparator<? super V> comparator) {
        return comparator == null ? new w0(4) : new wv4(comparator);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        d94.b0(this, objectOutputStream);
    }

    @Override // com.google.common.collect.ImmutableMultimap, defpackage.w1, defpackage.mq6
    public ImmutableSet<Map.Entry<K, V>> entries() {
        ImmutableSet<Map.Entry<K, V>> immutableSet = this.entries;
        if (immutableSet != null) {
            return immutableSet;
        }
        EntrySet entrySet = new EntrySet(this);
        this.entries = entrySet;
        return entrySet;
    }

    @Override // com.google.common.collect.ImmutableMultimap, defpackage.mq6
    public ImmutableSet<V> get(K k) {
        return (ImmutableSet) tv.n((ImmutableSet) this.map.get(k), this.emptySet);
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableSetMultimap<V, K> inverse() {
        ImmutableSetMultimap<V, K> immutableSetMultimap = this.inverse;
        if (immutableSetMultimap != null) {
            return immutableSetMultimap;
        }
        ImmutableSetMultimap<V, K> immutableSetMultimapInvert = invert();
        this.inverse = immutableSetMultimapInvert;
        return immutableSetMultimapInvert;
    }

    @Override // com.google.common.collect.ImmutableMultimap, defpackage.mq6
    @Deprecated
    public final ImmutableSet<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap
    @Deprecated
    /* JADX INFO: renamed from: replaceValues, reason: merged with bridge method [inline-methods] */
    public final ImmutableSet<V> mo446replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public Comparator<? super V> valueComparator() {
        ImmutableSet<V> immutableSet = this.emptySet;
        if (immutableSet instanceof ImmutableSortedSet) {
            return ((ImmutableSortedSet) immutableSet).comparator();
        }
        return null;
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v) {
        tv4 tv4VarBuilder = builder();
        tv4VarBuilder.g(k, v);
        return tv4VarBuilder.f();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2) {
        tv4 tv4VarBuilder = builder();
        tv4VarBuilder.g(k, v);
        tv4VarBuilder.g(k2, v2);
        return tv4VarBuilder.f();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        tv4 tv4VarBuilder = builder();
        tv4VarBuilder.g(k, v);
        tv4VarBuilder.g(k2, v2);
        tv4VarBuilder.g(k3, v3);
        return tv4VarBuilder.f();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        tv4 tv4VarBuilder = builder();
        tv4VarBuilder.g(k, v);
        tv4VarBuilder.g(k2, v2);
        tv4VarBuilder.g(k3, v3);
        tv4VarBuilder.g(k4, v4);
        return tv4VarBuilder.f();
    }

    public static <K, V> ImmutableSetMultimap<K, V> of() {
        return EmptyImmutableSetMultimap.INSTANCE;
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        tv4 tv4Var = new tv4();
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            tv4Var.e(it.next());
        }
        return tv4Var.f();
    }

    public static <K, V> ImmutableSetMultimap<K, V> copyOf(mq6 mq6Var) {
        return copyOf(mq6Var, null);
    }
}
