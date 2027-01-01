package com.google.common.collect;

import defpackage.cva;
import defpackage.l8c;
import defpackage.lv4;
import defpackage.xz8;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class RegularImmutableMap<K, V> extends ImmutableMap<K, V> {
    static final ImmutableMap<Object, Object> EMPTY = new RegularImmutableMap(null, new Object[0], 0);
    private static final long serialVersionUID = 0;
    public final transient Object a;
    final transient Object[] alternatingKeysAndValues;
    public final transient int b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class EntrySet<K, V> extends ImmutableSet<Map.Entry<K, V>> {
        public final transient ImmutableMap a;
        public final transient Object[] b;
        public final transient int c;
        public final transient int d;

        public EntrySet(ImmutableMap<K, V> immutableMap, Object[] objArr, int i2, int i3) {
            this.a = immutableMap;
            this.b = objArr;
            this.c = i2;
            this.d = i3;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.a.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int copyIntoArray(Object[] objArr, int i2) {
            return asList().copyIntoArray(objArr, i2);
        }

        @Override // com.google.common.collect.ImmutableSet
        public ImmutableList<Map.Entry<K, V>> createAsList() {
            return new ImmutableList<Map.Entry<K, V>>() { // from class: com.google.common.collect.RegularImmutableMap.EntrySet.1
                @Override // java.util.List
                public Map.Entry<K, V> get(int i2) {
                    xz8.m(i2, EntrySet.this.d);
                    int i3 = i2 * 2;
                    Object obj = EntrySet.this.b[EntrySet.this.c + i3];
                    Objects.requireNonNull(obj);
                    Object obj2 = EntrySet.this.b[i3 + (EntrySet.this.c ^ 1)];
                    Objects.requireNonNull(obj2);
                    return new AbstractMap.SimpleImmutableEntry(obj, obj2);
                }

                @Override // com.google.common.collect.ImmutableCollection
                public boolean isPartialView() {
                    return true;
                }

                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return EntrySet.this.d;
                }

                @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
                public Object writeReplace() {
                    return super.writeReplace();
                }
            };
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public cva iterator() {
            return asList().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.d;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class KeySet<K> extends ImmutableSet<K> {
        public final transient ImmutableMap a;
        public final transient ImmutableList b;

        public KeySet(ImmutableMap<K, ?> immutableMap, ImmutableList<K> immutableList) {
            this.a = immutableMap;
            this.b = immutableList;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection
        public ImmutableList<K> asList() {
            return this.b;
        }

        @Override // com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.a.get(obj) != null;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public int copyIntoArray(Object[] objArr, int i2) {
            return asList().copyIntoArray(objArr, i2);
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // com.google.common.collect.ImmutableSet, com.google.common.collect.ImmutableCollection, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
        public cva iterator() {
            return asList().iterator();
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

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class KeysOrValuesAsList extends ImmutableList<Object> {
        public final transient Object[] a;
        public final transient int b;
        public final transient int c;

        public KeysOrValuesAsList(Object[] objArr, int i2, int i3) {
            this.a = objArr;
            this.b = i2;
            this.c = i3;
        }

        @Override // java.util.List
        public Object get(int i2) {
            xz8.m(i2, this.c);
            Object obj = this.a[(i2 * 2) + this.b];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // com.google.common.collect.ImmutableCollection
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.c;
        }

        @Override // com.google.common.collect.ImmutableList, com.google.common.collect.ImmutableCollection
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    public RegularImmutableMap(Object obj, Object[] objArr, int i2) {
        this.a = obj;
        this.alternatingKeysAndValues = objArr;
        this.b = i2;
    }

    public static Object a(Object[] objArr, int i2, int i3, int i4) {
        int i5;
        lv4 lv4Var = null;
        int i6 = 1;
        if (i2 == 1) {
            Objects.requireNonNull(objArr[i4]);
            Objects.requireNonNull(objArr[i4 ^ 1]);
            return null;
        }
        int i7 = i3 - 1;
        if (i3 <= 128) {
            byte[] bArr = new byte[i3];
            Arrays.fill(bArr, (byte) -1);
            int i8 = 0;
            for (int i9 = 0; i9 < i2; i9++) {
                int i10 = (i9 * 2) + i4;
                int i11 = (i8 * 2) + i4;
                Object obj = objArr[i10];
                Objects.requireNonNull(obj);
                Object obj2 = objArr[i10 ^ 1];
                Objects.requireNonNull(obj2);
                int iV = l8c.v(obj.hashCode());
                while (true) {
                    int i12 = iV & i7;
                    int i13 = bArr[i12] & 255;
                    if (i13 == 255) {
                        bArr[i12] = (byte) i11;
                        if (i8 < i9) {
                            objArr[i11] = obj;
                            objArr[i11 ^ 1] = obj2;
                        }
                        i8++;
                        break;
                    }
                    if (obj.equals(objArr[i13])) {
                        int i14 = i13 ^ 1;
                        Object obj3 = objArr[i14];
                        Objects.requireNonNull(obj3);
                        lv4Var = new lv4(obj, obj2, obj3);
                        objArr[i14] = obj2;
                        break;
                    }
                    iV = i12 + 1;
                }
            }
            return i8 == i2 ? bArr : new Object[]{bArr, Integer.valueOf(i8), lv4Var};
        }
        if (i3 <= 32768) {
            short[] sArr = new short[i3];
            Arrays.fill(sArr, (short) -1);
            int i15 = 0;
            for (int i16 = 0; i16 < i2; i16++) {
                int i17 = (i16 * 2) + i4;
                int i18 = (i15 * 2) + i4;
                Object obj4 = objArr[i17];
                Objects.requireNonNull(obj4);
                Object obj5 = objArr[i17 ^ 1];
                Objects.requireNonNull(obj5);
                int iV2 = l8c.v(obj4.hashCode());
                while (true) {
                    int i19 = iV2 & i7;
                    int i20 = sArr[i19] & 65535;
                    if (i20 == 65535) {
                        sArr[i19] = (short) i18;
                        if (i15 < i16) {
                            objArr[i18] = obj4;
                            objArr[i18 ^ 1] = obj5;
                        }
                        i15++;
                        break;
                    }
                    if (obj4.equals(objArr[i20])) {
                        int i21 = i20 ^ 1;
                        Object obj6 = objArr[i21];
                        Objects.requireNonNull(obj6);
                        lv4Var = new lv4(obj4, obj5, obj6);
                        objArr[i21] = obj5;
                        break;
                    }
                    iV2 = i19 + 1;
                }
            }
            return i15 == i2 ? sArr : new Object[]{sArr, Integer.valueOf(i15), lv4Var};
        }
        int[] iArr = new int[i3];
        Arrays.fill(iArr, -1);
        int i22 = 0;
        int i23 = 0;
        while (i22 < i2) {
            int i24 = (i22 * 2) + i4;
            int i25 = (i23 * 2) + i4;
            Object obj7 = objArr[i24];
            Objects.requireNonNull(obj7);
            Object obj8 = objArr[i24 ^ i6];
            Objects.requireNonNull(obj8);
            int iV3 = l8c.v(obj7.hashCode());
            while (true) {
                int i26 = iV3 & i7;
                int i27 = iArr[i26];
                if (i27 == -1) {
                    iArr[i26] = i25;
                    if (i23 < i22) {
                        objArr[i25] = obj7;
                        objArr[i25 ^ 1] = obj8;
                    }
                    i23++;
                    i5 = i6;
                    break;
                }
                i5 = i6;
                if (obj7.equals(objArr[i27])) {
                    int i28 = i27 ^ 1;
                    Object obj9 = objArr[i28];
                    Objects.requireNonNull(obj9);
                    lv4Var = new lv4(obj7, obj8, obj9);
                    objArr[i28] = obj8;
                    break;
                }
                iV3 = i26 + 1;
                i6 = i5;
            }
            i22++;
            i6 = i5;
        }
        int i29 = i6;
        if (i23 == i2) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i29] = Integer.valueOf(i23);
        objArr2[2] = lv4Var;
        return objArr2;
    }

    public static <K, V> RegularImmutableMap<K, V> create(int i2, Object[] objArr, m0 m0Var) {
        if (i2 == 0) {
            return (RegularImmutableMap) EMPTY;
        }
        if (i2 == 1) {
            Objects.requireNonNull(objArr[0]);
            Objects.requireNonNull(objArr[1]);
            return new RegularImmutableMap<>(null, objArr, 1);
        }
        xz8.p(i2, objArr.length >> 1);
        Object objA = a(objArr, i2, ImmutableSet.chooseTableSize(i2), 0);
        if (objA instanceof Object[]) {
            Object[] objArr2 = (Object[]) objA;
            lv4 lv4Var = (lv4) objArr2[2];
            if (m0Var == null) {
                throw lv4Var.a();
            }
            m0Var.c = lv4Var;
            Object obj = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objA = obj;
            i2 = iIntValue;
        }
        return new RegularImmutableMap<>(objA, objArr, i2);
    }

    public static Object createHashTableOrThrow(Object[] objArr, int i2, int i3, int i4) {
        Object objA = a(objArr, i2, i3, i4);
        if (objA instanceof Object[]) {
            throw ((lv4) ((Object[]) objA)[2]).a();
        }
        return objA;
    }

    public static Object get(Object obj, Object[] objArr, int i2, int i3, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i2 == 1) {
            Object obj3 = objArr[i3];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i3 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iV = l8c.v(obj2.hashCode());
            while (true) {
                int i4 = iV & length;
                int i5 = bArr[i4] & 255;
                if (i5 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i5])) {
                    return objArr[i5 ^ 1];
                }
                iV = i4 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iV2 = l8c.v(obj2.hashCode());
            while (true) {
                int i6 = iV2 & length2;
                int i7 = sArr[i6] & 65535;
                if (i7 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i7])) {
                    return objArr[i7 ^ 1];
                }
                iV2 = i6 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iV3 = l8c.v(obj2.hashCode());
            while (true) {
                int i8 = iV3 & length3;
                int i9 = iArr[i8];
                if (i9 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i9])) {
                    return objArr[i9 ^ 1];
                }
                iV3 = i8 + 1;
            }
        }
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return new EntrySet(this, this.alternatingKeysAndValues, 0, this.b);
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet<K> createKeySet() {
        return new KeySet(this, new KeysOrValuesAsList(this.alternatingKeysAndValues, 0, this.b));
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableCollection<V> createValues() {
        return new KeysOrValuesAsList(this.alternatingKeysAndValues, 1, this.b);
    }

    @Override // com.google.common.collect.ImmutableMap
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.b;
    }

    @Override // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return super.writeReplace();
    }

    public static <K, V> RegularImmutableMap<K, V> create(int i2, Object[] objArr) {
        return create(i2, objArr, null);
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public V get(Object obj) {
        V v = (V) get(this.a, this.alternatingKeysAndValues, this.b, 0, obj);
        if (v == null) {
            return null;
        }
        return v;
    }
}
