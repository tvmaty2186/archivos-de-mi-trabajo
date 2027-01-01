package com.google.common.collect;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class CompactLinkedHashMap<K, V> extends CompactHashMap<K, V> {
    private final boolean accessOrder;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient int f1084h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient int f1085i;
    transient long[] links;

    public CompactLinkedHashMap(int i2, boolean z) {
        super(i2);
        this.accessOrder = z;
    }

    public static <K, V> CompactLinkedHashMap<K, V> create() {
        return new CompactLinkedHashMap<>();
    }

    public static <K, V> CompactLinkedHashMap<K, V> createWithExpectedSize(int i2) {
        return new CompactLinkedHashMap<>(i2);
    }

    @Override // com.google.common.collect.CompactHashMap
    public void accessEntry(int i2) {
        if (this.accessOrder) {
            m(((int) (l()[i2] >>> 32)) - 1, getSuccessor(i2));
            m(this.f1085i, i2);
            m(i2, -2);
            incrementModCount();
        }
    }

    @Override // com.google.common.collect.CompactHashMap
    public int adjustAfterRemove(int i2, int i3) {
        return i2 >= size() ? i3 : i2;
    }

    @Override // com.google.common.collect.CompactHashMap
    public int allocArrays() {
        int iAllocArrays = super.allocArrays();
        this.links = new long[iAllocArrays];
        return iAllocArrays;
    }

    @Override // com.google.common.collect.CompactHashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        this.f1084h = -2;
        this.f1085i = -2;
        long[] jArr = this.links;
        if (jArr != null) {
            Arrays.fill(jArr, 0, size(), 0L);
        }
        super.clear();
    }

    @Override // com.google.common.collect.CompactHashMap
    public Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> mapConvertToHashFloodingResistantImplementation = super.convertToHashFloodingResistantImplementation();
        this.links = null;
        return mapConvertToHashFloodingResistantImplementation;
    }

    @Override // com.google.common.collect.CompactHashMap
    public Map<K, V> createHashFloodingResistantDelegate(int i2) {
        return new LinkedHashMap(i2, 1.0f, this.accessOrder);
    }

    @Override // com.google.common.collect.CompactHashMap
    public int firstEntryIndex() {
        return this.f1084h;
    }

    @Override // com.google.common.collect.CompactHashMap
    public int getSuccessor(int i2) {
        return ((int) l()[i2]) - 1;
    }

    @Override // com.google.common.collect.CompactHashMap
    public void init(int i2) {
        super.init(i2);
        this.f1084h = -2;
        this.f1085i = -2;
    }

    @Override // com.google.common.collect.CompactHashMap
    public void insertEntry(int i2, K k, V v, int i3, int i4) {
        super.insertEntry(i2, k, v, i3, i4);
        m(this.f1085i, i2);
        m(i2, -2);
    }

    public final long[] l() {
        long[] jArr = this.links;
        Objects.requireNonNull(jArr);
        return jArr;
    }

    public final void m(int i2, int i3) {
        if (i2 == -2) {
            this.f1084h = i3;
        } else {
            l()[i2] = (l()[i2] & (-4294967296L)) | (((long) (i3 + 1)) & 4294967295L);
        }
        if (i3 == -2) {
            this.f1085i = i2;
        } else {
            l()[i3] = (4294967295L & l()[i3]) | (((long) (i2 + 1)) << 32);
        }
    }

    @Override // com.google.common.collect.CompactHashMap
    public void moveLastEntry(int i2, int i3) {
        int size = size() - 1;
        super.moveLastEntry(i2, i3);
        m(((int) (l()[i2] >>> 32)) - 1, getSuccessor(i2));
        if (i2 < size) {
            m(((int) (l()[size] >>> 32)) - 1, i2);
            m(i2, getSuccessor(size));
        }
        l()[size] = 0;
    }

    @Override // com.google.common.collect.CompactHashMap
    public void resizeEntries(int i2) {
        super.resizeEntries(i2);
        this.links = Arrays.copyOf(l(), i2);
    }

    public CompactLinkedHashMap(int i2) {
        this(i2, false);
    }

    public CompactLinkedHashMap() {
        this(3);
    }
}
