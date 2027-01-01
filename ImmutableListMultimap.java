package com.google.common.collect;

import defpackage.ad1;
import defpackage.cva;
import defpackage.d94;
import defpackage.dv9;
import defpackage.ev4;
import defpackage.hv4;
import defpackage.mq6;
import defpackage.nv4;
import defpackage.ph6;
import defpackage.pu5;
import defpackage.qc1;
import defpackage.rc1;
import defpackage.rv;
import defpackage.sc1;
import defpackage.uc1;
import defpackage.vc1;
import defpackage.xc1;
import defpackage.xz8;
import defpackage.yu4;
import defpackage.zg0;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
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
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements pu5 {
    private static final long serialVersionUID = 0;
    private transient ImmutableListMultimap<V, K> inverse;

    public ImmutableListMultimap(ImmutableMap<K, ImmutableList<V>> immutableMap, int i2) {
        super(immutableMap, i2);
    }

    public static <K, V> hv4 builder() {
        return new hv4();
    }

    public static <K, V> hv4 builderWithExpectedKeys(int i2) {
        rv.k(i2, "expectedKeys");
        return new hv4(i2);
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(mq6 mq6Var) {
        if (mq6Var.isEmpty()) {
            return of();
        }
        if (mq6Var instanceof ImmutableListMultimap) {
            ImmutableListMultimap<K, V> immutableListMultimap = (ImmutableListMultimap) mq6Var;
            if (!immutableListMultimap.isPartialView()) {
                return immutableListMultimap;
            }
        }
        return fromMapEntries(mq6Var.asMap().entrySet(), null);
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> flatteningToImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        Collector collector = ad1.a;
        function.getClass();
        function2.getClass();
        vc1 vc1Var = new vc1(function, 0);
        vc1 vc1Var2 = new vc1(function2, 1);
        rv.k(8, "expectedKeys");
        int i2 = 4;
        return Collectors.collectingAndThen(Collector.of(new xc1(new y1(1).c(), 4), new uc1(vc1Var, vc1Var2, i2), new rc1(10), new Collector.Characteristics[0]), new sc1(i2));
    }

    public static <K, V> ImmutableListMultimap<K, V> fromMapBuilderEntries(Collection<? extends Map.Entry<K, yu4>> collection, Comparator<? super V> comparator) {
        ImmutableList immutableListAsImmutableList;
        if (collection.isEmpty()) {
            return of();
        }
        m0 m0Var = new m0(collection.size());
        int size = 0;
        for (Map.Entry<K, yu4> entry : collection) {
            K key = entry.getKey();
            ev4 ev4Var = (ev4) entry.getValue();
            if (comparator == null) {
                immutableListAsImmutableList = ev4Var.b();
            } else {
                ev4Var.c = true;
                Arrays.sort(ev4Var.a, 0, ev4Var.b, comparator);
                immutableListAsImmutableList = ImmutableList.asImmutableList(ev4Var.a, ev4Var.b);
            }
            m0Var.f(key, immutableListAsImmutableList);
            size += immutableListAsImmutableList.size();
        }
        return new ImmutableListMultimap<>(m0Var.a(true), size);
    }

    public static <K, V> ImmutableListMultimap<K, V> fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        m0 m0Var = new m0(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            ImmutableList immutableListCopyOf = comparator == null ? ImmutableList.copyOf((Collection) value) : ImmutableList.sortedCopyOf(comparator, value);
            if (!immutableListCopyOf.isEmpty()) {
                m0Var.f(key, immutableListCopyOf);
                size = immutableListCopyOf.size() + size;
            }
        }
        return new ImmutableListMultimap<>(m0Var.a(true), size);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImmutableListMultimap<V, K> invert() {
        hv4 hv4VarBuilder = builder();
        cva it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            hv4VarBuilder.g(entry.getValue(), entry.getKey());
        }
        ImmutableListMultimap<V, K> immutableListMultimapF = hv4VarBuilder.f();
        immutableListMultimapF.inverse = this;
        return immutableListMultimapF;
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        hv4 hv4VarBuilder = builder();
        hv4VarBuilder.g(k, v);
        hv4VarBuilder.g(k2, v2);
        hv4VarBuilder.g(k3, v3);
        hv4VarBuilder.g(k4, v4);
        hv4VarBuilder.g(k5, v5);
        return hv4VarBuilder.f();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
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
            ev4 ev4VarBuilder = ImmutableList.builder();
            for (int i6 = 0; i6 < i5; i6++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                ev4VarBuilder.d(object2);
            }
            m0VarBuilder.f(object, ev4VarBuilder.b());
            i3 += i5;
        }
        try {
            nv4.a.j(this, m0VarBuilder.c());
            ph6 ph6Var = nv4.b;
            ph6Var.getClass();
            try {
                ((Field) ph6Var.b).set(this, Integer.valueOf(i3));
            } catch (IllegalAccessException e) {
                zg0.o(e);
            }
        } catch (IllegalArgumentException e2) {
            throw ((InvalidObjectException) new InvalidObjectException(e2.getMessage()).initCause(e2));
        }
    }

    public static <T, K, V> Collector<T, ?, ImmutableListMultimap<K, V>> toImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Collector collector = ad1.a;
        xz8.o(function, "keyFunction");
        xz8.o(function2, "valueFunction");
        return Collector.of(new qc1(6), new uc1(function, function2, 2), new rc1(8), new sc1(11), new Collector.Characteristics[0]);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        d94.b0(this, objectOutputStream);
    }

    @Override // com.google.common.collect.ImmutableMultimap, defpackage.mq6
    public ImmutableList<V> get(K k) {
        ImmutableList<V> immutableList = (ImmutableList) this.map.get(k);
        return immutableList == null ? ImmutableList.of() : immutableList;
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public ImmutableListMultimap<V, K> inverse() {
        ImmutableListMultimap<V, K> immutableListMultimap = this.inverse;
        if (immutableListMultimap != null) {
            return immutableListMultimap;
        }
        ImmutableListMultimap<V, K> immutableListMultimapInvert = invert();
        this.inverse = immutableListMultimapInvert;
        return immutableListMultimapInvert;
    }

    @Override // com.google.common.collect.ImmutableMultimap, defpackage.mq6
    @Deprecated
    public final ImmutableList<V> removeAll(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap
    @Deprecated
    /* JADX INFO: renamed from: replaceValues */
    public final ImmutableList<V> mo446replaceValues(K k, Iterable<? extends V> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v) {
        hv4 hv4VarBuilder = builder();
        hv4VarBuilder.g(k, v);
        return hv4VarBuilder.f();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2) {
        hv4 hv4VarBuilder = builder();
        hv4VarBuilder.g(k, v);
        hv4VarBuilder.g(k2, v2);
        return hv4VarBuilder.f();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3) {
        hv4 hv4VarBuilder = builder();
        hv4VarBuilder.g(k, v);
        hv4VarBuilder.g(k2, v2);
        hv4VarBuilder.g(k3, v3);
        return hv4VarBuilder.f();
    }

    public static <K, V> ImmutableListMultimap<K, V> of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        hv4 hv4VarBuilder = builder();
        hv4VarBuilder.g(k, v);
        hv4VarBuilder.g(k2, v2);
        hv4VarBuilder.g(k3, v3);
        hv4VarBuilder.g(k4, v4);
        return hv4VarBuilder.f();
    }

    public static <K, V> ImmutableListMultimap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        hv4 hv4Var = new hv4();
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            hv4Var.e(it.next());
        }
        return hv4Var.f();
    }

    public static <K, V> ImmutableListMultimap<K, V> of() {
        return EmptyImmutableListMultimap.INSTANCE;
    }
}
