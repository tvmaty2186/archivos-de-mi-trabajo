package com.google.common.collect;

import defpackage.d94;
import defpackage.hya;
import defpackage.kd4;
import defpackage.l8c;
import defpackage.rj0;
import defpackage.rv;
import defpackage.xz8;
import defpackage.y02;
import defpackage.yu4;
import defpackage.zg0;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements rj0, Serializable {
    private static final int ABSENT = -1;
    private static final int ENDPOINT = -2;
    private transient Set<Map.Entry<K, V>> entrySet;
    private transient int firstInInsertionOrder;
    private transient int[] hashTableKToV;
    private transient int[] hashTableVToK;
    private transient rj0 inverse;
    private transient Set<K> keySet;
    transient K[] keys;
    private transient int lastInInsertionOrder;
    transient int modCount;
    private transient int[] nextInBucketKToV;
    private transient int[] nextInBucketVToK;
    private transient int[] nextInInsertionOrder;
    private transient int[] prevInInsertionOrder;
    transient int size;
    private transient Set<V> valueSet;
    transient V[] values;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Inverse<K, V> extends AbstractMap<V, K> implements rj0, Serializable {
        public transient i0 a;
        private final HashBiMap<K, V> forward;

        public Inverse(HashBiMap<K, V> hashBiMap) {
            this.forward = hashBiMap;
        }

        private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
            objectInputStream.defaultReadObject();
            ((HashBiMap) this.forward).inverse = this;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public void clear() {
            this.forward.clear();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsKey(Object obj) {
            return this.forward.containsValue(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean containsValue(Object obj) {
            return this.forward.containsKey(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<Map.Entry<V, K>> entrySet() {
            i0 i0Var = this.a;
            if (i0Var != null) {
                return i0Var;
            }
            i0 i0Var2 = new i0(this.forward);
            this.a = i0Var2;
            return i0Var2;
        }

        public K forcePut(V v, K k) {
            return this.forward.putInverse(v, k, true);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K get(Object obj) {
            return this.forward.getInverse(obj);
        }

        @Override // defpackage.rj0
        public rj0 inverse() {
            return this.forward;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<V> keySet() {
            return this.forward.values();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K put(V v, K k) {
            return this.forward.putInverse(v, k, false);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public K remove(Object obj) {
            return this.forward.removeInverse(obj);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int size() {
            return this.forward.size;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set<K> values() {
            return this.forward.keySet();
        }
    }

    private HashBiMap(int i2) {
        init(i2);
    }

    private int bucket(int i2) {
        return (this.hashTableKToV.length - 1) & i2;
    }

    public static <K, V> HashBiMap<K, V> create(Map<? extends K, ? extends V> map) {
        HashBiMap<K, V> hashBiMapCreate = create(map.size());
        hashBiMapCreate.putAll(map);
        return hashBiMapCreate;
    }

    private static int[] createFilledWithAbsent(int i2) {
        int[] iArr = new int[i2];
        Arrays.fill(iArr, -1);
        return iArr;
    }

    private void deleteFromTableKToV(int i2, int i3) {
        xz8.i(i2 != -1);
        int iBucket = bucket(i3);
        int[] iArr = this.hashTableKToV;
        int i4 = iArr[iBucket];
        int[] iArr2 = this.nextInBucketKToV;
        if (i4 == i2) {
            iArr[iBucket] = iArr2[i2];
            iArr2[i2] = -1;
            return;
        }
        int i5 = iArr2[i4];
        while (true) {
            int i6 = i4;
            i4 = i5;
            if (i4 == -1) {
                kd4.q(this.keys[i2], "Expected to find entry with key ");
                return;
            }
            int[] iArr3 = this.nextInBucketKToV;
            if (i4 == i2) {
                iArr3[i6] = iArr3[i2];
                iArr3[i2] = -1;
                return;
            }
            i5 = iArr3[i4];
        }
    }

    private void deleteFromTableVToK(int i2, int i3) {
        xz8.i(i2 != -1);
        int iBucket = bucket(i3);
        int[] iArr = this.hashTableVToK;
        int i4 = iArr[iBucket];
        int[] iArr2 = this.nextInBucketVToK;
        if (i4 == i2) {
            iArr[iBucket] = iArr2[i2];
            iArr2[i2] = -1;
            return;
        }
        int i5 = iArr2[i4];
        while (true) {
            int i6 = i4;
            i4 = i5;
            if (i4 == -1) {
                kd4.q(this.values[i2], "Expected to find entry with value ");
                return;
            }
            int[] iArr3 = this.nextInBucketVToK;
            if (i4 == i2) {
                iArr3[i6] = iArr3[i2];
                iArr3[i2] = -1;
                return;
            }
            i5 = iArr3[i4];
        }
    }

    private void ensureCapacity(int i2) {
        int[] iArr = this.nextInBucketKToV;
        if (iArr.length < i2) {
            int iC = yu4.c(iArr.length, i2);
            this.keys = (K[]) Arrays.copyOf(this.keys, iC);
            this.values = (V[]) Arrays.copyOf(this.values, iC);
            this.nextInBucketKToV = expandAndFillWithAbsent(this.nextInBucketKToV, iC);
            this.nextInBucketVToK = expandAndFillWithAbsent(this.nextInBucketVToK, iC);
            this.prevInInsertionOrder = expandAndFillWithAbsent(this.prevInInsertionOrder, iC);
            this.nextInInsertionOrder = expandAndFillWithAbsent(this.nextInInsertionOrder, iC);
        }
        if (this.hashTableKToV.length < i2) {
            int iC2 = l8c.c(i2, 1.0d);
            this.hashTableKToV = createFilledWithAbsent(iC2);
            this.hashTableVToK = createFilledWithAbsent(iC2);
            for (int i3 = 0; i3 < this.size; i3++) {
                int iBucket = bucket(l8c.w(this.keys[i3]));
                int[] iArr2 = this.nextInBucketKToV;
                int[] iArr3 = this.hashTableKToV;
                iArr2[i3] = iArr3[iBucket];
                iArr3[iBucket] = i3;
                int iBucket2 = bucket(l8c.w(this.values[i3]));
                int[] iArr4 = this.nextInBucketVToK;
                int[] iArr5 = this.hashTableVToK;
                iArr4[i3] = iArr5[iBucket2];
                iArr5[iBucket2] = i3;
            }
        }
    }

    private static int[] expandAndFillWithAbsent(int[] iArr, int i2) {
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, i2);
        Arrays.fill(iArrCopyOf, length, i2, -1);
        return iArrCopyOf;
    }

    private void insertIntoTableKToV(int i2, int i3) {
        xz8.i(i2 != -1);
        int iBucket = bucket(i3);
        int[] iArr = this.nextInBucketKToV;
        int[] iArr2 = this.hashTableKToV;
        iArr[i2] = iArr2[iBucket];
        iArr2[iBucket] = i2;
    }

    private void insertIntoTableVToK(int i2, int i3) {
        xz8.i(i2 != -1);
        int iBucket = bucket(i3);
        int[] iArr = this.nextInBucketVToK;
        int[] iArr2 = this.hashTableVToK;
        iArr[i2] = iArr2[iBucket];
        iArr2[iBucket] = i2;
    }

    private void moveEntryToIndex(int i2, int i3) {
        int i4;
        int[] iArr;
        int i5;
        int[] iArr2;
        if (i2 == i3) {
            return;
        }
        int i6 = this.prevInInsertionOrder[i2];
        int i7 = this.nextInInsertionOrder[i2];
        setSucceeds(i6, i3);
        setSucceeds(i3, i7);
        K[] kArr = this.keys;
        K k = kArr[i2];
        V[] vArr = this.values;
        V v = vArr[i2];
        kArr[i3] = k;
        vArr[i3] = v;
        int iBucket = bucket(l8c.w(k));
        int[] iArr3 = this.hashTableKToV;
        int i8 = iArr3[iBucket];
        if (i8 == i2) {
            iArr3[iBucket] = i3;
        } else {
            int i9 = this.nextInBucketKToV[i8];
            while (true) {
                i4 = i8;
                i8 = i9;
                iArr = this.nextInBucketKToV;
                if (i8 == i2) {
                    break;
                } else {
                    i9 = iArr[i8];
                }
            }
            iArr[i4] = i3;
        }
        int[] iArr4 = this.nextInBucketKToV;
        iArr4[i3] = iArr4[i2];
        iArr4[i2] = -1;
        int iBucket2 = bucket(l8c.w(v));
        int[] iArr5 = this.hashTableVToK;
        int i10 = iArr5[iBucket2];
        if (i10 == i2) {
            iArr5[iBucket2] = i3;
        } else {
            int i11 = this.nextInBucketVToK[i10];
            while (true) {
                i5 = i10;
                i10 = i11;
                iArr2 = this.nextInBucketVToK;
                if (i10 == i2) {
                    break;
                } else {
                    i11 = iArr2[i10];
                }
            }
            iArr2[i5] = i3;
        }
        int[] iArr6 = this.nextInBucketVToK;
        iArr6[i3] = iArr6[i2];
        iArr6[i2] = -1;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i2 = objectInputStream.readInt();
        init(16);
        d94.J(this, objectInputStream, i2);
    }

    private void removeEntry(int i2, int i3, int i4) {
        xz8.i(i2 != -1);
        deleteFromTableKToV(i2, i3);
        deleteFromTableVToK(i2, i4);
        setSucceeds(this.prevInInsertionOrder[i2], this.nextInInsertionOrder[i2]);
        moveEntryToIndex(this.size - 1, i2);
        K[] kArr = this.keys;
        int i5 = this.size;
        kArr[i5 - 1] = null;
        this.values[i5 - 1] = null;
        this.size = i5 - 1;
        this.modCount++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceKeyInEntry(int i2, K k, boolean z) {
        int i3;
        xz8.i(i2 != -1);
        int iW = l8c.w(k);
        int iFindEntryByKey = findEntryByKey(k, iW);
        int i4 = this.lastInInsertionOrder;
        if (iFindEntryByKey == -1) {
            i3 = -2;
        } else {
            if (!z) {
                zg0.p(y02.m(k, "Key already present in map: "));
                return;
            }
            i4 = this.prevInInsertionOrder[iFindEntryByKey];
            i3 = this.nextInInsertionOrder[iFindEntryByKey];
            removeEntryKeyHashKnown(iFindEntryByKey, iW);
            if (i2 == this.size) {
                i2 = iFindEntryByKey;
            }
        }
        if (i4 == i2) {
            i4 = this.prevInInsertionOrder[i2];
        } else if (i4 == this.size) {
            i4 = iFindEntryByKey;
        }
        if (i3 == i2) {
            iFindEntryByKey = this.nextInInsertionOrder[i2];
        } else if (i3 != this.size) {
            iFindEntryByKey = i3;
        }
        setSucceeds(this.prevInInsertionOrder[i2], this.nextInInsertionOrder[i2]);
        deleteFromTableKToV(i2, l8c.w(this.keys[i2]));
        this.keys[i2] = k;
        insertIntoTableKToV(i2, l8c.w(k));
        setSucceeds(i4, i2);
        setSucceeds(i2, iFindEntryByKey);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replaceValueInEntry(int i2, V v, boolean z) {
        xz8.i(i2 != -1);
        int iW = l8c.w(v);
        int iFindEntryByValue = findEntryByValue(v, iW);
        if (iFindEntryByValue != -1) {
            if (!z) {
                zg0.p(y02.m(v, "Value already present in map: "));
                return;
            } else {
                removeEntryValueHashKnown(iFindEntryByValue, iW);
                if (i2 == this.size) {
                    i2 = iFindEntryByValue;
                }
            }
        }
        deleteFromTableVToK(i2, l8c.w(this.values[i2]));
        this.values[i2] = v;
        insertIntoTableVToK(i2, iW);
    }

    private void setSucceeds(int i2, int i3) {
        if (i2 == -2) {
            this.firstInInsertionOrder = i3;
        } else {
            this.nextInInsertionOrder[i2] = i3;
        }
        if (i3 == -2) {
            this.lastInInsertionOrder = i2;
        } else {
            this.prevInInsertionOrder[i3] = i2;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        d94.a0(this, objectOutputStream);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Arrays.fill(this.keys, 0, this.size, (Object) null);
        Arrays.fill(this.values, 0, this.size, (Object) null);
        Arrays.fill(this.hashTableKToV, -1);
        Arrays.fill(this.hashTableVToK, -1);
        Arrays.fill(this.nextInBucketKToV, 0, this.size, -1);
        Arrays.fill(this.nextInBucketVToK, 0, this.size, -1);
        Arrays.fill(this.prevInInsertionOrder, 0, this.size, -1);
        Arrays.fill(this.nextInInsertionOrder, 0, this.size, -1);
        this.size = 0;
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.modCount++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return findEntryByKey(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        return findEntryByValue(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        h0 h0Var = new h0(this, 0);
        this.entrySet = h0Var;
        return h0Var;
    }

    public int findEntry(Object obj, int i2, int[] iArr, int[] iArr2, Object[] objArr) {
        int i3 = iArr[bucket(i2)];
        while (i3 != -1) {
            if (hya.y(objArr[i3], obj)) {
                return i3;
            }
            i3 = iArr2[i3];
        }
        return -1;
    }

    public int findEntryByKey(Object obj, int i2) {
        return findEntry(obj, i2, this.hashTableKToV, this.nextInBucketKToV, this.keys);
    }

    public int findEntryByValue(Object obj, int i2) {
        return findEntry(obj, i2, this.hashTableVToK, this.nextInBucketVToK, this.values);
    }

    public V forcePut(K k, V v) {
        return put(k, v, true);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        int iFindEntryByKey = findEntryByKey(obj);
        if (iFindEntryByKey == -1) {
            return null;
        }
        return this.values[iFindEntryByKey];
    }

    public K getInverse(Object obj) {
        int iFindEntryByValue = findEntryByValue(obj);
        if (iFindEntryByValue == -1) {
            return null;
        }
        return this.keys[iFindEntryByValue];
    }

    public void init(int i2) {
        rv.k(i2, "expectedSize");
        int iC = l8c.c(i2, 1.0d);
        this.size = 0;
        this.keys = (K[]) new Object[i2];
        this.values = (V[]) new Object[i2];
        this.hashTableKToV = createFilledWithAbsent(iC);
        this.hashTableVToK = createFilledWithAbsent(iC);
        this.nextInBucketKToV = createFilledWithAbsent(i2);
        this.nextInBucketVToK = createFilledWithAbsent(i2);
        this.firstInInsertionOrder = -2;
        this.lastInInsertionOrder = -2;
        this.prevInInsertionOrder = createFilledWithAbsent(i2);
        this.nextInInsertionOrder = createFilledWithAbsent(i2);
    }

    @Override // defpackage.rj0
    public rj0 inverse() {
        rj0 rj0Var = this.inverse;
        if (rj0Var != null) {
            return rj0Var;
        }
        Inverse inverse = new Inverse(this);
        this.inverse = inverse;
        return inverse;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.keySet;
        if (set != null) {
            return set;
        }
        h0 h0Var = new h0(this, 1);
        this.keySet = h0Var;
        return h0Var;
    }

    public V put(K k, V v, boolean z) {
        int iW = l8c.w(k);
        int iFindEntryByKey = findEntryByKey(k, iW);
        if (iFindEntryByKey != -1) {
            V v2 = this.values[iFindEntryByKey];
            if (hya.y(v2, v)) {
                return v;
            }
            replaceValueInEntry(iFindEntryByKey, v, z);
            return v2;
        }
        int iW2 = l8c.w(v);
        int iFindEntryByValue = findEntryByValue(v, iW2);
        if (!z) {
            xz8.k(iFindEntryByValue == -1, "Value already present: %s", v);
        } else if (iFindEntryByValue != -1) {
            removeEntryValueHashKnown(iFindEntryByValue, iW2);
        }
        ensureCapacity(this.size + 1);
        K[] kArr = this.keys;
        int i2 = this.size;
        kArr[i2] = k;
        this.values[i2] = v;
        insertIntoTableKToV(i2, iW);
        insertIntoTableVToK(this.size, iW2);
        setSucceeds(this.lastInInsertionOrder, this.size);
        setSucceeds(this.size, -2);
        this.size++;
        this.modCount++;
        return null;
    }

    public K putInverse(V v, K k, boolean z) {
        int iW = l8c.w(v);
        int iFindEntryByValue = findEntryByValue(v, iW);
        if (iFindEntryByValue != -1) {
            K k2 = this.keys[iFindEntryByValue];
            if (hya.y(k2, k)) {
                return k;
            }
            replaceKeyInEntry(iFindEntryByValue, k, z);
            return k2;
        }
        int i2 = this.lastInInsertionOrder;
        int iW2 = l8c.w(k);
        int iFindEntryByKey = findEntryByKey(k, iW2);
        if (!z) {
            xz8.k(iFindEntryByKey == -1, "Key already present: %s", k);
        } else if (iFindEntryByKey != -1) {
            i2 = this.prevInInsertionOrder[iFindEntryByKey];
            removeEntryKeyHashKnown(iFindEntryByKey, iW2);
        }
        ensureCapacity(this.size + 1);
        K[] kArr = this.keys;
        int i3 = this.size;
        kArr[i3] = k;
        this.values[i3] = v;
        insertIntoTableKToV(i3, iW2);
        insertIntoTableVToK(this.size, iW);
        int i4 = i2 == -2 ? this.firstInInsertionOrder : this.nextInInsertionOrder[i2];
        setSucceeds(i2, this.size);
        setSucceeds(this.size, i4);
        this.size++;
        this.modCount++;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        int iW = l8c.w(obj);
        int iFindEntryByKey = findEntryByKey(obj, iW);
        if (iFindEntryByKey == -1) {
            return null;
        }
        V v = this.values[iFindEntryByKey];
        removeEntryKeyHashKnown(iFindEntryByKey, iW);
        return v;
    }

    public void removeEntryKeyHashKnown(int i2, int i3) {
        removeEntry(i2, i3, l8c.w(this.values[i2]));
    }

    public void removeEntryValueHashKnown(int i2, int i3) {
        removeEntry(i2, l8c.w(this.keys[i2]), i3);
    }

    public K removeInverse(Object obj) {
        int iW = l8c.w(obj);
        int iFindEntryByValue = findEntryByValue(obj, iW);
        if (iFindEntryByValue == -1) {
            return null;
        }
        K k = this.keys[iFindEntryByValue];
        removeEntryValueHashKnown(iFindEntryByValue, iW);
        return k;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.size;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<V> values() {
        Set<V> set = this.valueSet;
        if (set != null) {
            return set;
        }
        h0 h0Var = new h0(this, 2);
        this.valueSet = h0Var;
        return h0Var;
    }

    public static <K, V> HashBiMap<K, V> create(int i2) {
        return new HashBiMap<>(i2);
    }

    public static <K, V> HashBiMap<K, V> create() {
        return create(16);
    }

    public int findEntryByKey(Object obj) {
        return findEntryByKey(obj, l8c.w(obj));
    }

    public int findEntryByValue(Object obj) {
        return findEntryByValue(obj, l8c.w(obj));
    }

    public void removeEntry(int i2) {
        removeEntryKeyHashKnown(i2, l8c.w(this.keys[i2]));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        return put(k, v, false);
    }
}
