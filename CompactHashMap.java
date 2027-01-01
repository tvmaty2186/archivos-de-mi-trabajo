package com.google.common.collect;

import defpackage.dv9;
import defpackage.hya;
import defpackage.l8c;
import defpackage.qhc;
import defpackage.xz8;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;
    public static final Object g = new Object();
    public transient Object a;
    public transient int b;
    public transient int c;
    public transient Set d;
    public transient Set e;
    transient int[] entries;
    public transient Collection f;
    transient Object[] keys;
    transient Object[] values;

    public CompactHashMap() {
        init(3);
    }

    public static Object access$100(CompactHashMap compactHashMap, int i2) {
        return compactHashMap.i()[i2];
    }

    public static /* synthetic */ int access$1210(CompactHashMap compactHashMap) {
        int i2 = compactHashMap.c;
        compactHashMap.c = i2 - 1;
        return i2;
    }

    public static void access$1300(CompactHashMap compactHashMap, int i2, Object obj) {
        compactHashMap.j()[i2] = obj;
    }

    public static Object access$600(CompactHashMap compactHashMap, int i2) {
        return compactHashMap.j()[i2];
    }

    public static Object access$800(CompactHashMap compactHashMap) {
        Object obj = compactHashMap.a;
        Objects.requireNonNull(obj);
        return obj;
    }

    public static <K, V> CompactHashMap<K, V> create() {
        return new CompactHashMap<>();
    }

    public static <K, V> CompactHashMap<K, V> createWithExpectedSize(int i2) {
        return new CompactHashMap<>(i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i2 = objectInputStream.readInt();
        if (i2 < 0) {
            throw new InvalidObjectException(dv9.h("Invalid size: ", i2));
        }
        init(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Map.Entry<K, V>> itEntrySetIterator = entrySetIterator();
        while (itEntrySetIterator.hasNext()) {
            Map.Entry<K, V> next = itEntrySetIterator.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    public int adjustAfterRemove(int i2, int i3) {
        return i2 - 1;
    }

    public int allocArrays() {
        xz8.s("Arrays already allocated", needsAllocArrays());
        int i2 = this.b;
        int iY = qhc.Y(i2);
        this.a = qhc.u(iY);
        this.b = qhc.H(this.b, 32 - Integer.numberOfLeadingZeros(iY - 1), 31);
        this.entries = new int[i2];
        this.keys = new Object[i2];
        this.values = new Object[i2];
        return i2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            this.b = com.google.common.primitives.a.c(size(), 3);
            mapDelegateOrNull.clear();
            this.a = null;
            this.c = 0;
            return;
        }
        Arrays.fill(i(), 0, this.c, (Object) null);
        Arrays.fill(j(), 0, this.c, (Object) null);
        Object obj = this.a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(h(), 0, this.c, 0);
        this.c = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsKey(obj);
        }
        return e(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsValue(obj);
        }
        for (int i2 = 0; i2 < this.c; i2++) {
            if (hya.y(obj, j()[i2])) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map<K, V> convertToHashFloodingResistantImplementation() {
        Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(d() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            mapCreateHashFloodingResistantDelegate.put(i()[iFirstEntryIndex], j()[iFirstEntryIndex]);
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.a = mapCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.keys = null;
        this.values = null;
        incrementModCount();
        return mapCreateHashFloodingResistantDelegate;
    }

    public Set<Map.Entry<K, V>> createEntrySet() {
        return new a0(this, 0);
    }

    public Map<K, V> createHashFloodingResistantDelegate(int i2) {
        return new LinkedHashMap(i2, 1.0f);
    }

    public Set<K> createKeySet() {
        return new a0(this, 1);
    }

    public Collection<V> createValues() {
        return new b0(this, 0);
    }

    public final int d() {
        return (1 << (this.b & 31)) - 1;
    }

    public Map<K, V> delegateOrNull() {
        Object obj = this.a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final int e(Object obj) {
        if (needsAllocArrays()) {
            return -1;
        }
        int iW = l8c.w(obj);
        int iD = d();
        Object obj2 = this.a;
        Objects.requireNonNull(obj2);
        int iW2 = qhc.W(iW & iD, obj2);
        if (iW2 == 0) {
            return -1;
        }
        int i2 = ~iD;
        int i3 = iW & i2;
        do {
            int i4 = iW2 - 1;
            int i5 = h()[i4];
            if ((i5 & i2) == i3 && hya.y(obj, i()[i4])) {
                return i4;
            }
            iW2 = i5 & iD;
        } while (iW2 != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.e;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setCreateEntrySet = createEntrySet();
        this.e = setCreateEntrySet;
        return setCreateEntrySet;
    }

    public Iterator<Map.Entry<K, V>> entrySetIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.entrySet().iterator() : new z(this, 1);
    }

    public final Object f(Object obj) {
        boolean zNeedsAllocArrays = needsAllocArrays();
        Object obj2 = g;
        if (zNeedsAllocArrays) {
            return obj2;
        }
        int iD = d();
        Object obj3 = this.a;
        Objects.requireNonNull(obj3);
        int iO = qhc.O(obj, null, iD, obj3, h(), i(), null);
        if (iO == -1) {
            return obj2;
        }
        Object obj4 = j()[iO];
        moveLastEntry(iO, iD);
        this.c--;
        incrementModCount();
        return obj4;
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.get(obj);
        }
        int iE = e(obj);
        if (iE == -1) {
            return null;
        }
        accessEntry(iE);
        return (V) j()[iE];
    }

    public int getSuccessor(int i2) {
        int i3 = i2 + 1;
        if (i3 < this.c) {
            return i3;
        }
        return -1;
    }

    public final int[] h() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    public final Object[] i() {
        Object[] objArr = this.keys;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public void incrementModCount() {
        this.b += 32;
    }

    public void init(int i2) {
        xz8.j(i2 >= 0, "Expected size must be >= 0");
        this.b = com.google.common.primitives.a.c(i2, 1);
    }

    public void insertEntry(int i2, K k, V v, int i3, int i4) {
        h()[i2] = qhc.H(i3, 0, i4);
        i()[i2] = k;
        j()[i2] = v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    public final Object[] j() {
        Object[] objArr = this.values;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int k(int i2, int i3, int i4, int i5) {
        Object objU = qhc.u(i3);
        int i6 = i3 - 1;
        if (i5 != 0) {
            qhc.X(i4 & i6, i5 + 1, objU);
        }
        Object obj = this.a;
        Objects.requireNonNull(obj);
        int[] iArrH = h();
        for (int i7 = 0; i7 <= i2; i7++) {
            int iW = qhc.W(i7, obj);
            while (iW != 0) {
                int i8 = iW - 1;
                int i9 = iArrH[i8];
                int i10 = ((~i2) & i9) | i7;
                int i11 = i10 & i6;
                int iW2 = qhc.W(i11, objU);
                qhc.X(i11, iW, objU);
                iArrH[i8] = qhc.H(i10, iW2, i6);
                iW = i9 & i2;
            }
        }
        this.a = objU;
        this.b = qhc.H(this.b, 32 - Integer.numberOfLeadingZeros(i6), 31);
        return i6;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.d;
        if (set != null) {
            return set;
        }
        Set<K> setCreateKeySet = createKeySet();
        this.d = setCreateKeySet;
        return setCreateKeySet;
    }

    public Iterator<K> keySetIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.keySet().iterator() : new z(this, 0);
    }

    public void moveLastEntry(int i2, int i3) {
        Object obj = this.a;
        Objects.requireNonNull(obj);
        int[] iArrH = h();
        Object[] objArrI = i();
        Object[] objArrJ = j();
        int size = size();
        int i4 = size - 1;
        if (i2 >= i4) {
            objArrI[i2] = null;
            objArrJ[i2] = null;
            iArrH[i2] = 0;
            return;
        }
        Object obj2 = objArrI[i4];
        objArrI[i2] = obj2;
        objArrJ[i2] = objArrJ[i4];
        objArrI[i4] = null;
        objArrJ[i4] = null;
        iArrH[i2] = iArrH[i4];
        iArrH[i4] = 0;
        int iW = l8c.w(obj2) & i3;
        int iW2 = qhc.W(iW, obj);
        if (iW2 == size) {
            qhc.X(iW, i2 + 1, obj);
            return;
        }
        while (true) {
            int i5 = iW2 - 1;
            int i6 = iArrH[i5];
            int i7 = i6 & i3;
            if (i7 == size) {
                iArrH[i5] = qhc.H(i6, i2 + 1, i3);
                return;
            }
            iW2 = i7;
        }
    }

    public boolean needsAllocArrays() {
        return this.a == null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        int i2;
        int iK;
        int length;
        int iMin;
        K k2 = k;
        V v2 = v;
        if (needsAllocArrays()) {
            allocArrays();
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.put(k2, v2);
        }
        int[] iArrH = h();
        Object[] objArrI = i();
        Object[] objArrJ = j();
        int i3 = this.c;
        int i4 = i3 + 1;
        int iW = l8c.w(k2);
        int iD = d();
        int i5 = iW & iD;
        Object obj = this.a;
        Objects.requireNonNull(obj);
        int iW2 = qhc.W(i5, obj);
        int i6 = 1;
        if (iW2 == 0) {
            if (i4 > iD) {
                iK = k(iD, qhc.J(iD), iW, i3);
                i2 = 1;
            } else {
                Object obj2 = this.a;
                Objects.requireNonNull(obj2);
                qhc.X(i5, i4, obj2);
                i2 = 1;
            }
            length = h().length;
            if (i4 > length) {
                int i7 = i2;
                iMin = Math.min(1073741823, (Math.max(i7, length >>> 1) + length) | i7);
                if (iMin != length) {
                    resizeEntries(iMin);
                }
            }
            insertEntry(i3, k2, v2, iW, iK);
            this.c = i4;
            incrementModCount();
            return null;
        }
        int i8 = ~iD;
        int i9 = iW & i8;
        int i10 = 0;
        while (true) {
            int i11 = iW2 - i6;
            int i12 = iArrH[i11];
            i2 = i6;
            if ((i12 & i8) == i9 && hya.y(k2, objArrI[i11])) {
                V v3 = (V) objArrJ[i11];
                objArrJ[i11] = v2;
                accessEntry(i11);
                return v3;
            }
            int i13 = i12 & iD;
            i10++;
            if (i13 == 0) {
                if (i10 < 9) {
                    if (i4 <= iD) {
                        iArrH[i11] = qhc.H(i12, i4, iD);
                        break;
                    }
                    iD = k(iD, qhc.J(iD), iW, i3);
                    break;
                }
                return convertToHashFloodingResistantImplementation().put(k2, v2);
            }
            k2 = k;
            v2 = v;
            iW2 = i13;
            i6 = i2;
        }
        iK = iD;
        length = h().length;
        if (i4 > length) {
            int i14 = i2;
            iMin = Math.min(1073741823, (Math.max(i14, length >>> 1) + length) | i14);
            if (iMin != length) {
                resizeEntries(iMin);
            }
        }
        insertEntry(i3, k2, v2, iW, iK);
        this.c = i4;
        incrementModCount();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.remove(obj);
        }
        V v = (V) f(obj);
        if (v == g) {
            return null;
        }
        return v;
    }

    public void resizeEntries(int i2) {
        this.entries = Arrays.copyOf(h(), i2);
        this.keys = Arrays.copyOf(i(), i2);
        this.values = Arrays.copyOf(j(), i2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.size() : this.c;
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            Map<K, V> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
            mapCreateHashFloodingResistantDelegate.putAll(mapDelegateOrNull);
            this.a = mapCreateHashFloodingResistantDelegate;
            return;
        }
        int i2 = this.c;
        if (i2 < h().length) {
            resizeEntries(i2);
        }
        int iY = qhc.Y(i2);
        int iD = d();
        if (iY < iD) {
            k(iD, iY, 0, 0);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<V> values() {
        Collection<V> collection = this.f;
        if (collection != null) {
            return collection;
        }
        Collection<V> collectionCreateValues = createValues();
        this.f = collectionCreateValues;
        return collectionCreateValues;
    }

    public Iterator<V> valuesIterator() {
        Map<K, V> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.values().iterator() : new z(this, 2);
    }

    public CompactHashMap(int i2) {
        init(i2);
    }

    public void accessEntry(int i2) {
    }
}
