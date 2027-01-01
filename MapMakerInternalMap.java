package com.google.common.collect;

import com.google.common.collect.MapMakerInternalMap.Segment;
import defpackage.k66;
import defpackage.l2c;
import defpackage.o66;
import defpackage.q66;
import defpackage.t66;
import defpackage.tv;
import defpackage.ux3;
import defpackage.v66;
import defpackage.w66;
import defpackage.x66;
import defpackage.xz8;
import defpackage.zg0;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class MapMakerInternalMap<K, V, E extends o66, S extends Segment<K, V, E, S>> extends AbstractMap<K, V> implements ConcurrentMap<K, V>, Serializable {
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_MAX = 16;
    static final int DRAIN_THRESHOLD = 63;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final w66 UNSET_WEAK_VALUE_REFERENCE = new k66();
    private static final long serialVersionUID = 5;
    final int concurrencyLevel;
    final transient j1 entryHelper;
    transient Set<Map.Entry<K, V>> entrySet;
    final com.google.common.base.c keyEquivalence;
    transient Set<K> keySet;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient Segment<K, V, E, S>[] segments;
    transient Collection<V> values;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class SerializationProxy<K, V> extends AbstractSerializationProxy<K, V> {
        private static final long serialVersionUID = 3;

        public SerializationProxy(Strength strength, Strength strength2, com.google.common.base.c cVar, com.google.common.base.c cVar2, int i2, ConcurrentMap<K, V> concurrentMap) {
            super(strength, strength2, cVar, cVar2, i2, concurrentMap);
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            this.delegate = readMapMaker(objectInputStream).c();
            readEntries(objectInputStream);
        }

        private Object readResolve() {
            return this.delegate;
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.defaultWriteObject();
            writeMapTo(objectOutputStream);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public enum Strength {
        STRONG { // from class: com.google.common.collect.MapMakerInternalMap.Strength.1
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public com.google.common.base.c defaultEquivalence() {
                return com.google.common.base.c.equals();
            }
        },
        WEAK { // from class: com.google.common.collect.MapMakerInternalMap.Strength.2
            @Override // com.google.common.collect.MapMakerInternalMap.Strength
            public com.google.common.base.c defaultEquivalence() {
                return com.google.common.base.c.identity();
            }
        };

        Strength(k66 k66Var) {
        }

        public abstract com.google.common.base.c defaultEquivalence();
    }

    public MapMakerInternalMap(g1 g1Var, j1 j1Var) {
        int i2 = g1Var.c;
        this.concurrencyLevel = Math.min(i2 == -1 ? 4 : i2, 65536);
        this.keyEquivalence = (com.google.common.base.c) tv.n(g1Var.f, g1Var.a().defaultEquivalence());
        this.entryHelper = j1Var;
        int i3 = g1Var.b;
        int iMin = Math.min(i3 == -1 ? 16 : i3, 1073741824);
        int i4 = 0;
        int i5 = 1;
        int i6 = 0;
        int i7 = 1;
        while (i7 < this.concurrencyLevel) {
            i6++;
            i7 <<= 1;
        }
        this.segmentShift = 32 - i6;
        this.segmentMask = i7 - 1;
        this.segments = newSegmentArray(i7);
        int i8 = iMin / i7;
        while (i5 < (i7 * i8 < iMin ? i8 + 1 : i8)) {
            i5 <<= 1;
        }
        while (true) {
            Segment<K, V, E, S>[] segmentArr = this.segments;
            if (i4 >= segmentArr.length) {
                return;
            }
            segmentArr[i4] = createSegment(i5);
            i4++;
        }
    }

    public static <K, V> MapMakerInternalMap<K, V, ? extends o66, ?> create(g1 g1Var) {
        Strength strengthA = g1Var.a();
        Strength strength = Strength.STRONG;
        if (strengthA == strength && g1Var.b() == strength) {
            return new MapMakerInternalMap<>(g1Var, n1.a);
        }
        if (g1Var.a() == strength && g1Var.b() == Strength.WEAK) {
            return new MapMakerInternalMap<>(g1Var, o1.a);
        }
        Strength strengthA2 = g1Var.a();
        Strength strength2 = Strength.WEAK;
        if (strengthA2 == strength2 && g1Var.b() == strength) {
            return new MapMakerInternalMap<>(g1Var, t1.a);
        }
        if (g1Var.a() == strength2 && g1Var.b() == strength2) {
            return new MapMakerInternalMap<>(g1Var, u1.a);
        }
        l2c.o();
        return null;
    }

    public static <K> MapMakerInternalMap<K, MapMaker$Dummy, ? extends o66, ?> createWithDummyValues(g1 g1Var) {
        Strength strengthA = g1Var.a();
        Strength strength = Strength.STRONG;
        if (strengthA == strength && g1Var.b() == strength) {
            return new MapMakerInternalMap<>(g1Var, k1.a);
        }
        Strength strengthA2 = g1Var.a();
        Strength strength2 = Strength.WEAK;
        if (strengthA2 == strength2 && g1Var.b() == strength) {
            return new MapMakerInternalMap<>(g1Var, q1.a);
        }
        if (g1Var.b() == strength2) {
            zg0.p("Map cannot have both weak and dummy values");
            return null;
        }
        l2c.o();
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    public static int rehash(int i2) {
        int i3 = i2 + ((i2 << 15) ^ (-12931));
        int i4 = i3 ^ (i3 >>> 10);
        int i5 = i4 + (i4 << 3);
        int i6 = i5 ^ (i5 >>> 6);
        int i7 = (i6 << 2) + (i6 << 14) + i6;
        return (i7 >>> 16) ^ i7;
    }

    public static <K, V, E extends o66> w66 unsetWeakValueReference() {
        return UNSET_WEAK_VALUE_REFERENCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (Segment<K, V, E, S> segment : this.segments) {
            segment.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).containsKey(obj, iHash);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        if (obj != null) {
            Segment<K, V, E, S>[] segmentArr = this.segments;
            long j = -1;
            int i2 = 0;
            while (i2 < 3) {
                long j2 = 0;
                for (Segment<K, V, E, S> segment : segmentArr) {
                    int i3 = segment.count;
                    AtomicReferenceArray<E> atomicReferenceArray = segment.table;
                    for (int i4 = 0; i4 < atomicReferenceArray.length(); i4++) {
                        for (E eB = atomicReferenceArray.get(i4); eB != null; eB = eB.b()) {
                            V liveValue = segment.getLiveValue(eB);
                            if (liveValue != null && valueEquivalence().equivalent(obj, liveValue)) {
                                return true;
                            }
                        }
                    }
                    j2 += (long) segment.modCount;
                }
                if (j2 == j) {
                    return false;
                }
                i2++;
                j = j2;
            }
        }
        return false;
    }

    public E copyEntry(E e, E e2) {
        return (E) segmentFor(e.c()).copyEntry(e, e2);
    }

    public Segment<K, V, E, S> createSegment(int i2) {
        return this.entryHelper.a(this, i2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        h1 h1Var = new h1(this, 0);
        this.entrySet = h1Var;
        return h1Var;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).get(obj, iHash);
    }

    public E getEntry(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return (E) segmentFor(iHash).getEntry(obj, iHash);
    }

    public V getLiveValue(E e) {
        if (e.getKey() == null) {
            return null;
        }
        return (V) e.getValue();
    }

    public int hash(Object obj) {
        return rehash(this.keyEquivalence.hash(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        Segment<K, V, E, S>[] segmentArr = this.segments;
        long j = 0;
        for (int i2 = 0; i2 < segmentArr.length; i2++) {
            if (segmentArr[i2].count != 0) {
                return false;
            }
            j += (long) segmentArr[i2].modCount;
        }
        if (j == 0) {
            return true;
        }
        for (int i3 = 0; i3 < segmentArr.length; i3++) {
            if (segmentArr[i3].count != 0) {
                return false;
            }
            j -= (long) segmentArr[i3].modCount;
        }
        return j == 0;
    }

    public boolean isLiveForTesting(o66 o66Var) {
        return segmentFor(o66Var.c()).getLiveValueForTesting(o66Var) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        h1 h1Var = new h1(this, 1);
        this.keySet = h1Var;
        return h1Var;
    }

    public Strength keyStrength() {
        return this.entryHelper.c();
    }

    public final Segment<K, V, E, S>[] newSegmentArray(int i2) {
        return new Segment[i2];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        k.getClass();
        v.getClass();
        int iHash = hash(k);
        return segmentFor(iHash).put(k, iHash, v, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V putIfAbsent(K k, V v) {
        k.getClass();
        v.getClass();
        int iHash = hash(k);
        return segmentFor(iHash).put(k, iHash, v, true);
    }

    public void reclaimKey(E e) {
        int iC = e.c();
        segmentFor(iC).reclaimKey(e, iC);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void reclaimValue(w66 w66Var) {
        o66 o66VarA = w66Var.a();
        int iC = o66VarA.c();
        segmentFor(iC).reclaimValue(o66VarA.getKey(), iC, w66Var);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(K k, V v, V v2) {
        k.getClass();
        v2.getClass();
        if (v == null) {
            return false;
        }
        int iHash = hash(k);
        return segmentFor(iHash).replace(k, iHash, v, v2);
    }

    public Segment<K, V, E, S> segmentFor(int i2) {
        return this.segments[this.segmentMask & (i2 >>> this.segmentShift)];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j = 0;
        for (Segment<K, V, E, S> segment : this.segments) {
            j += (long) segment.count;
        }
        return com.google.common.primitives.a.e(j);
    }

    public com.google.common.base.c valueEquivalence() {
        return this.entryHelper.f().defaultEquivalence();
    }

    public Strength valueStrength() {
        return this.entryHelper.f();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.values;
        if (collection != null) {
            return collection;
        }
        b0 b0Var = new b0(this, 1);
        this.values = b0Var;
        return b0Var;
    }

    public Object writeReplace() {
        return new SerializationProxy(this.entryHelper.c(), this.entryHelper.f(), this.keyEquivalence, this.entryHelper.f().defaultEquivalence(), this.concurrencyLevel, this);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class StrongKeyDummyValueSegment<K> extends Segment<K, MapMaker$Dummy, m1, StrongKeyDummyValueSegment<K>> {
        public StrongKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker$Dummy, m1, StrongKeyDummyValueSegment<K>> mapMakerInternalMap, int i2) {
            super(mapMakerInternalMap, i2);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public m1 castForTesting(o66 o66Var) {
            return (m1) o66Var;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyDummyValueSegment<K> self() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class StrongKeyStrongValueSegment<K, V> extends Segment<K, V, q66, StrongKeyStrongValueSegment<K, V>> {
        public StrongKeyStrongValueSegment(MapMakerInternalMap<K, V, q66, StrongKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i2) {
            super(mapMakerInternalMap, i2);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public q66 castForTesting(o66 o66Var) {
            return (q66) o66Var;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyStrongValueSegment<K, V> self() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class StrongKeyWeakValueSegment<K, V> extends Segment<K, V, p1, StrongKeyWeakValueSegment<K, V>> {
        private final ReferenceQueue<V> queueForValues;

        public StrongKeyWeakValueSegment(MapMakerInternalMap<K, V, p1, StrongKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i2) {
            super(mapMakerInternalMap, i2);
            this.queueForValues = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public w66 getWeakValueReferenceForTesting(o66 o66Var) {
            return castForTesting(o66Var).c;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public w66 newWeakValueReferenceForTesting(o66 o66Var, V v) {
            return new x66(this.queueForValues, v, castForTesting(o66Var));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(o66 o66Var, w66 w66Var) {
            p1 p1VarCastForTesting = castForTesting(o66Var);
            w66 w66Var2 = p1VarCastForTesting.c;
            p1VarCastForTesting.c = w66Var;
            w66Var2.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public p1 castForTesting(o66 o66Var) {
            return (p1) o66Var;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public StrongKeyWeakValueSegment<K, V> self() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class WeakKeyDummyValueSegment<K> extends Segment<K, MapMaker$Dummy, s1, WeakKeyDummyValueSegment<K>> {
        private final ReferenceQueue<K> queueForKeys;

        public WeakKeyDummyValueSegment(MapMakerInternalMap<K, MapMaker$Dummy, s1, WeakKeyDummyValueSegment<K>> mapMakerInternalMap, int i2) {
            super(mapMakerInternalMap, i2);
            this.queueForKeys = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public s1 castForTesting(o66 o66Var) {
            return (s1) o66Var;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyDummyValueSegment<K> self() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class WeakKeyStrongValueSegment<K, V> extends Segment<K, V, t66, WeakKeyStrongValueSegment<K, V>> {
        private final ReferenceQueue<K> queueForKeys;

        public WeakKeyStrongValueSegment(MapMakerInternalMap<K, V, t66, WeakKeyStrongValueSegment<K, V>> mapMakerInternalMap, int i2) {
            super(mapMakerInternalMap, i2);
            this.queueForKeys = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public t66 castForTesting(o66 o66Var) {
            return (t66) o66Var;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyStrongValueSegment<K, V> self() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class WeakKeyWeakValueSegment<K, V> extends Segment<K, V, v1, WeakKeyWeakValueSegment<K, V>> {
        private final ReferenceQueue<K> queueForKeys;
        private final ReferenceQueue<V> queueForValues;

        public WeakKeyWeakValueSegment(MapMakerInternalMap<K, V, v1, WeakKeyWeakValueSegment<K, V>> mapMakerInternalMap, int i2) {
            super(mapMakerInternalMap, i2);
            this.queueForKeys = new ReferenceQueue<>();
            this.queueForValues = new ReferenceQueue<>();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            return this.queueForKeys;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            return this.queueForValues;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public w66 getWeakValueReferenceForTesting(o66 o66Var) {
            return castForTesting(o66Var).b;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeClearReferenceQueues() {
            clearReferenceQueue(this.queueForKeys);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void maybeDrainReferenceQueues() {
            drainKeyReferenceQueue(this.queueForKeys);
            drainValueReferenceQueue(this.queueForValues);
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public w66 newWeakValueReferenceForTesting(o66 o66Var, V v) {
            return new x66(this.queueForValues, v, castForTesting(o66Var));
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public void setWeakValueReferenceForTesting(o66 o66Var, w66 w66Var) {
            v1 v1VarCastForTesting = castForTesting(o66Var);
            w66 w66Var2 = v1VarCastForTesting.b;
            v1VarCastForTesting.b = w66Var;
            w66Var2.clear();
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public v1 castForTesting(o66 o66Var) {
            return (v1) o66Var;
        }

        @Override // com.google.common.collect.MapMakerInternalMap.Segment
        public WeakKeyWeakValueSegment<K, V> self() {
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class AbstractSerializationProxy<K, V> extends ux3 implements Serializable {
        private static final long serialVersionUID = 3;
        final int concurrencyLevel;
        transient ConcurrentMap<K, V> delegate;
        final com.google.common.base.c keyEquivalence;
        final Strength keyStrength;
        final com.google.common.base.c valueEquivalence;
        final Strength valueStrength;

        public AbstractSerializationProxy(Strength strength, Strength strength2, com.google.common.base.c cVar, com.google.common.base.c cVar2, int i2, ConcurrentMap<K, V> concurrentMap) {
            this.keyStrength = strength;
            this.valueStrength = strength2;
            this.keyEquivalence = cVar;
            this.valueEquivalence = cVar2;
            this.concurrencyLevel = i2;
            this.delegate = concurrentMap;
        }

        public void readEntries(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            while (true) {
                Object object = objectInputStream.readObject();
                if (object == null) {
                    return;
                }
                this.delegate.put((K) object, (V) objectInputStream.readObject());
            }
        }

        public g1 readMapMaker(ObjectInputStream objectInputStream) throws IOException {
            int i2 = objectInputStream.readInt();
            g1 g1Var = new g1();
            xz8.i(i2 >= 0);
            g1Var.b = i2;
            g1Var.d(this.keyStrength);
            Strength strength = this.valueStrength;
            Strength strength2 = g1Var.e;
            xz8.u(strength2 == null, "Value strength was already set to %s", strength2);
            strength.getClass();
            g1Var.e = strength;
            if (strength != Strength.STRONG) {
                g1Var.a = true;
            }
            com.google.common.base.c cVar = this.keyEquivalence;
            com.google.common.base.c cVar2 = g1Var.f;
            xz8.u(cVar2 == null, "key equivalence was already set to %s", cVar2);
            cVar.getClass();
            g1Var.f = cVar;
            g1Var.a = true;
            int i3 = this.concurrencyLevel;
            int i4 = g1Var.c;
            xz8.r(i4, "concurrency level was already set to %s", i4 == -1);
            xz8.i(i3 > 0);
            g1Var.c = i3;
            return g1Var;
        }

        public void writeMapTo(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeInt(this.delegate.size());
            for (Map.Entry<K, V> entry : this.delegate.entrySet()) {
                objectOutputStream.writeObject(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            objectOutputStream.writeObject(null);
        }

        @Override // defpackage.cy3, defpackage.ey3
        public ConcurrentMap<K, V> delegate() {
            return this.delegate;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class Segment<K, V, E extends o66, S extends Segment<K, V, E, S>> extends ReentrantLock {
        volatile int count;
        final MapMakerInternalMap<K, V, E, S> map;
        int modCount;
        final AtomicInteger readCount = new AtomicInteger();
        volatile AtomicReferenceArray<E> table;
        int threshold;

        public Segment(MapMakerInternalMap<K, V, E, S> mapMakerInternalMap, int i2) {
            this.map = mapMakerInternalMap;
            initTable(newEntryArray(i2));
        }

        public static <K, V, E extends o66> boolean isCollected(E e) {
            return e.getValue() == null;
        }

        public abstract E castForTesting(o66 o66Var);

        public void clear() {
            if (this.count != 0) {
                lock();
                try {
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    for (int i2 = 0; i2 < atomicReferenceArray.length(); i2++) {
                        atomicReferenceArray.set(i2, null);
                    }
                    maybeClearReferenceQueues();
                    this.readCount.set(0);
                    this.modCount++;
                    this.count = 0;
                } finally {
                    unlock();
                }
            }
        }

        public <T> void clearReferenceQueue(ReferenceQueue<T> referenceQueue) {
            while (referenceQueue.poll() != null) {
            }
        }

        public boolean clearValueForTesting(K k, int i2, w66 w66Var) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i2;
                E e = atomicReferenceArray.get(length);
                for (o66 o66VarB = e; o66VarB != null; o66VarB = o66VarB.b()) {
                    Object key = o66VarB.getKey();
                    if (o66VarB.c() == i2 && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        if (((v66) o66VarB).a() != w66Var) {
                            return false;
                        }
                        atomicReferenceArray.set(length, (E) removeFromChain(e, o66VarB));
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public boolean containsKey(Object obj, int i2) {
            try {
                boolean z = false;
                if (this.count == 0) {
                    return false;
                }
                o66 liveEntry = getLiveEntry(obj, i2);
                if (liveEntry != null && liveEntry.getValue() != null) {
                    z = true;
                }
                return z;
            } finally {
                postReadCleanup();
            }
        }

        public boolean containsValue(Object obj) {
            try {
                if (this.count != 0) {
                    AtomicReferenceArray<E> atomicReferenceArray = this.table;
                    int length = atomicReferenceArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        for (E eB = atomicReferenceArray.get(i2); eB != null; eB = eB.b()) {
                            V liveValue = getLiveValue(eB);
                            if (liveValue != null && this.map.valueEquivalence().equivalent(obj, liveValue)) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            } finally {
                postReadCleanup();
            }
        }

        public E copyEntry(E e, E e2) {
            return (E) this.map.entryHelper.e(self(), e, e2);
        }

        public E copyForTesting(o66 o66Var, o66 o66Var2) {
            return (E) this.map.entryHelper.e(self(), castForTesting(o66Var), castForTesting(o66Var2));
        }

        public void drainKeyReferenceQueue(ReferenceQueue<K> referenceQueue) {
            int i2 = 0;
            do {
                Reference<? extends K> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.reclaimKey((o66) referencePoll);
                i2++;
            } while (i2 != 16);
        }

        public void drainValueReferenceQueue(ReferenceQueue<V> referenceQueue) {
            int i2 = 0;
            do {
                Reference<? extends V> referencePoll = referenceQueue.poll();
                if (referencePoll == null) {
                    return;
                }
                this.map.reclaimValue((w66) referencePoll);
                i2++;
            } while (i2 != 16);
        }

        public void expand() {
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = atomicReferenceArray.length();
            if (length >= 1073741824) {
                return;
            }
            int i2 = this.count;
            AtomicReferenceArray<E> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
            this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
            int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
            for (int i3 = 0; i3 < length; i3++) {
                E eB = atomicReferenceArray.get(i3);
                if (eB != null) {
                    o66 o66VarB = eB.b();
                    int iC = eB.c() & length2;
                    if (o66VarB == null) {
                        atomicReferenceArrayNewEntryArray.set(iC, eB);
                    } else {
                        o66 o66Var = eB;
                        while (o66VarB != null) {
                            int iC2 = o66VarB.c() & length2;
                            if (iC2 != iC) {
                                o66Var = o66VarB;
                                iC = iC2;
                            }
                            o66VarB = o66VarB.b();
                        }
                        atomicReferenceArrayNewEntryArray.set(iC, o66Var);
                        while (eB != o66Var) {
                            int iC3 = eB.c() & length2;
                            o66 o66VarCopyEntry = copyEntry(eB, (o66) atomicReferenceArrayNewEntryArray.get(iC3));
                            if (o66VarCopyEntry != null) {
                                atomicReferenceArrayNewEntryArray.set(iC3, o66VarCopyEntry);
                            } else {
                                i2--;
                            }
                            eB = eB.b();
                        }
                    }
                }
            }
            this.table = atomicReferenceArrayNewEntryArray;
            this.count = i2;
        }

        public V get(Object obj, int i2) {
            try {
                o66 liveEntry = getLiveEntry(obj, i2);
                if (liveEntry == null) {
                    return null;
                }
                V v = (V) liveEntry.getValue();
                if (v == null) {
                    tryDrainReferenceQueues();
                }
                return v;
            } finally {
                postReadCleanup();
            }
        }

        public E getEntry(Object obj, int i2) {
            if (this.count == 0) {
                return null;
            }
            for (E e = (E) getFirst(i2); e != null; e = (E) e.b()) {
                if (e.c() == i2) {
                    Object key = e.getKey();
                    if (key == null) {
                        tryDrainReferenceQueues();
                    } else if (this.map.keyEquivalence.equivalent(obj, key)) {
                        return e;
                    }
                }
            }
            return null;
        }

        public E getFirst(int i2) {
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            return atomicReferenceArray.get(i2 & (atomicReferenceArray.length() - 1));
        }

        public ReferenceQueue<K> getKeyReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public E getLiveEntry(Object obj, int i2) {
            return (E) getEntry(obj, i2);
        }

        public V getLiveValue(E e) {
            if (e.getKey() == null) {
                tryDrainReferenceQueues();
                return null;
            }
            V v = (V) e.getValue();
            if (v != null) {
                return v;
            }
            tryDrainReferenceQueues();
            return null;
        }

        public V getLiveValueForTesting(o66 o66Var) {
            return getLiveValue(castForTesting(o66Var));
        }

        public ReferenceQueue<V> getValueReferenceQueueForTesting() {
            throw new AssertionError();
        }

        public w66 getWeakValueReferenceForTesting(o66 o66Var) {
            throw new AssertionError();
        }

        public void initTable(AtomicReferenceArray<E> atomicReferenceArray) {
            this.threshold = (atomicReferenceArray.length() * 3) / 4;
            this.table = atomicReferenceArray;
        }

        public AtomicReferenceArray<E> newEntryArray(int i2) {
            return new AtomicReferenceArray<>(i2);
        }

        public E newEntryForTesting(K k, int i2, o66 o66Var) {
            return (E) this.map.entryHelper.d(self(), k, i2, castForTesting(o66Var));
        }

        public w66 newWeakValueReferenceForTesting(o66 o66Var, V v) {
            throw new AssertionError();
        }

        public void postReadCleanup() {
            if ((this.readCount.incrementAndGet() & 63) == 0) {
                runCleanup();
            }
        }

        public void preWriteCleanup() {
            runLockedCleanup();
        }

        public V put(K k, int i2, V v, boolean z) {
            lock();
            try {
                preWriteCleanup();
                int i3 = this.count + 1;
                if (i3 > this.threshold) {
                    expand();
                    i3 = this.count + 1;
                }
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i2;
                E e = atomicReferenceArray.get(length);
                for (o66 o66VarB = e; o66VarB != null; o66VarB = o66VarB.b()) {
                    Object key = o66VarB.getKey();
                    if (o66VarB.c() == i2 && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        V v2 = (V) o66VarB.getValue();
                        if (v2 == null) {
                            this.modCount++;
                            setValue(o66VarB, v);
                            this.count = this.count;
                            return null;
                        }
                        if (z) {
                            return v2;
                        }
                        this.modCount++;
                        setValue(o66VarB, v);
                        return v2;
                    }
                }
                this.modCount++;
                o66 o66VarD = this.map.entryHelper.d(self(), k, i2, e);
                setValue(o66VarD, v);
                atomicReferenceArray.set(length, (E) o66VarD);
                this.count = i3;
                return null;
            } finally {
                unlock();
            }
        }

        public boolean reclaimKey(E e, int i2) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = i2 & (atomicReferenceArray.length() - 1);
                E e2 = atomicReferenceArray.get(length);
                for (o66 o66VarB = e2; o66VarB != null; o66VarB = o66VarB.b()) {
                    if (o66VarB == e) {
                        this.modCount++;
                        o66 o66VarRemoveFromChain = removeFromChain(e2, o66VarB);
                        int i3 = this.count - 1;
                        atomicReferenceArray.set(length, (E) o66VarRemoveFromChain);
                        this.count = i3;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public boolean reclaimValue(K k, int i2, w66 w66Var) {
            lock();
            try {
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i2;
                E e = atomicReferenceArray.get(length);
                for (o66 o66VarB = e; o66VarB != null; o66VarB = o66VarB.b()) {
                    Object key = o66VarB.getKey();
                    if (o66VarB.c() == i2 && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        if (((v66) o66VarB).a() != w66Var) {
                            return false;
                        }
                        this.modCount++;
                        o66 o66VarRemoveFromChain = removeFromChain(e, o66VarB);
                        int i3 = this.count - 1;
                        atomicReferenceArray.set(length, (E) o66VarRemoveFromChain);
                        this.count = i3;
                        return true;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public boolean remove(Object obj, int i2, Object obj2) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i2;
                E e = atomicReferenceArray.get(length);
                o66 o66VarB = e;
                while (true) {
                    boolean z = false;
                    if (o66VarB == null) {
                        return false;
                    }
                    Object key = o66VarB.getKey();
                    if (o66VarB.c() == i2 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        if (this.map.valueEquivalence().equivalent(obj2, o66VarB.getValue())) {
                            z = true;
                        } else if (!isCollected(o66VarB)) {
                            return false;
                        }
                        this.modCount++;
                        o66 o66VarRemoveFromChain = removeFromChain(e, o66VarB);
                        int i3 = this.count - 1;
                        atomicReferenceArray.set(length, (E) o66VarRemoveFromChain);
                        this.count = i3;
                        return z;
                    }
                    o66VarB = o66VarB.b();
                }
            } finally {
                unlock();
            }
        }

        public boolean removeEntryForTesting(E e) {
            int iC = e.c();
            AtomicReferenceArray<E> atomicReferenceArray = this.table;
            int length = iC & (atomicReferenceArray.length() - 1);
            E e2 = atomicReferenceArray.get(length);
            for (o66 o66VarB = e2; o66VarB != null; o66VarB = o66VarB.b()) {
                if (o66VarB == e) {
                    this.modCount++;
                    o66 o66VarRemoveFromChain = removeFromChain(e2, o66VarB);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, (E) o66VarRemoveFromChain);
                    this.count = i2;
                    return true;
                }
            }
            return false;
        }

        public E removeFromChain(E e, E e2) {
            int i2 = this.count;
            E e3 = (E) e2.b();
            while (e != e2) {
                o66 o66VarCopyEntry = copyEntry(e, e3);
                if (o66VarCopyEntry != null) {
                    e3 = (E) o66VarCopyEntry;
                } else {
                    i2--;
                }
                e = (E) e.b();
            }
            this.count = i2;
            return e3;
        }

        public E removeFromChainForTesting(o66 o66Var, o66 o66Var2) {
            return (E) removeFromChain(castForTesting(o66Var), castForTesting(o66Var2));
        }

        public boolean removeTableEntryForTesting(o66 o66Var) {
            return removeEntryForTesting(castForTesting(o66Var));
        }

        public boolean replace(K k, int i2, V v, V v2) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i2;
                E e = atomicReferenceArray.get(length);
                for (o66 o66VarB = e; o66VarB != null; o66VarB = o66VarB.b()) {
                    Object key = o66VarB.getKey();
                    if (o66VarB.c() == i2 && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        Object value = o66VarB.getValue();
                        if (value != null) {
                            if (!this.map.valueEquivalence().equivalent(v, value)) {
                                return false;
                            }
                            this.modCount++;
                            setValue(o66VarB, v2);
                            return true;
                        }
                        if (isCollected(o66VarB)) {
                            this.modCount++;
                            o66 o66VarRemoveFromChain = removeFromChain(e, o66VarB);
                            int i3 = this.count - 1;
                            atomicReferenceArray.set(length, (E) o66VarRemoveFromChain);
                            this.count = i3;
                        }
                        return false;
                    }
                }
                return false;
            } finally {
                unlock();
            }
        }

        public void runCleanup() {
            runLockedCleanup();
        }

        public void runLockedCleanup() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                    this.readCount.set(0);
                } finally {
                    unlock();
                }
            }
        }

        public abstract S self();

        public void setTableEntryForTesting(int i2, o66 o66Var) {
            this.table.set(i2, (E) castForTesting(o66Var));
        }

        public void setValue(E e, V v) {
            this.map.entryHelper.b(self(), e, v);
        }

        public void setValueForTesting(o66 o66Var, V v) {
            this.map.entryHelper.b(self(), castForTesting(o66Var), v);
        }

        public void setWeakValueReferenceForTesting(o66 o66Var, w66 w66Var) {
            throw new AssertionError();
        }

        public void tryDrainReferenceQueues() {
            if (tryLock()) {
                try {
                    maybeDrainReferenceQueues();
                } finally {
                    unlock();
                }
            }
        }

        public void maybeClearReferenceQueues() {
        }

        public void maybeDrainReferenceQueues() {
        }

        public V remove(Object obj, int i2) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i2;
                E e = atomicReferenceArray.get(length);
                for (o66 o66VarB = e; o66VarB != null; o66VarB = o66VarB.b()) {
                    Object key = o66VarB.getKey();
                    if (o66VarB.c() == i2 && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                        V v = (V) o66VarB.getValue();
                        if (v == null && !isCollected(o66VarB)) {
                            return null;
                        }
                        this.modCount++;
                        o66 o66VarRemoveFromChain = removeFromChain(e, o66VarB);
                        int i3 = this.count - 1;
                        atomicReferenceArray.set(length, (E) o66VarRemoveFromChain);
                        this.count = i3;
                        return v;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }

        public V replace(K k, int i2, V v) {
            lock();
            try {
                preWriteCleanup();
                AtomicReferenceArray<E> atomicReferenceArray = this.table;
                int length = (atomicReferenceArray.length() - 1) & i2;
                E e = atomicReferenceArray.get(length);
                for (o66 o66VarB = e; o66VarB != null; o66VarB = o66VarB.b()) {
                    Object key = o66VarB.getKey();
                    if (o66VarB.c() == i2 && key != null && this.map.keyEquivalence.equivalent(k, key)) {
                        V v2 = (V) o66VarB.getValue();
                        if (v2 == null) {
                            if (isCollected(o66VarB)) {
                                this.modCount++;
                                o66 o66VarRemoveFromChain = removeFromChain(e, o66VarB);
                                int i3 = this.count - 1;
                                atomicReferenceArray.set(length, (E) o66VarRemoveFromChain);
                                this.count = i3;
                            }
                            return null;
                        }
                        this.modCount++;
                        setValue(o66VarB, v);
                        return v2;
                    }
                }
                return null;
            } finally {
                unlock();
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public V replace(K k, V v) {
        k.getClass();
        v.getClass();
        int iHash = hash(k);
        return segmentFor(iHash).replace(k, iHash, v);
    }
}
