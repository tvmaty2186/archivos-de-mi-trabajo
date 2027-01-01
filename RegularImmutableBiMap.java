package com.google.common.collect;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class RegularImmutableBiMap<K, V> extends ImmutableBiMap<K, V> {
    static final RegularImmutableBiMap<Object, Object> EMPTY = new RegularImmutableBiMap<>();
    public final transient Object a;
    final transient Object[] alternatingKeysAndValues;
    public final transient int b;
    public final transient int c;
    public final transient RegularImmutableBiMap d;

    public RegularImmutableBiMap(Object[] objArr, int i2) {
        this.alternatingKeysAndValues = objArr;
        this.c = i2;
        this.b = 0;
        int iChooseTableSize = i2 >= 2 ? ImmutableSet.chooseTableSize(i2) : 0;
        this.a = RegularImmutableMap.createHashTableOrThrow(objArr, i2, iChooseTableSize, 0);
        this.d = new RegularImmutableBiMap(RegularImmutableMap.createHashTableOrThrow(objArr, i2, iChooseTableSize, 1), objArr, i2, this);
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet<Map.Entry<K, V>> createEntrySet() {
        return new RegularImmutableMap.EntrySet(this, this.alternatingKeysAndValues, this.b, this.c);
    }

    @Override // com.google.common.collect.ImmutableMap
    public ImmutableSet<K> createKeySet() {
        return new RegularImmutableMap.KeySet(this, new RegularImmutableMap.KeysOrValuesAsList(this.alternatingKeysAndValues, this.b, this.c));
    }

    @Override // com.google.common.collect.ImmutableMap, java.util.Map
    public V get(Object obj) {
        V v = (V) RegularImmutableMap.get(this.a, this.alternatingKeysAndValues, this.c, this.b, obj);
        if (v == null) {
            return null;
        }
        return v;
    }

    @Override // com.google.common.collect.ImmutableMap
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.Map
    public int size() {
        return this.c;
    }

    @Override // com.google.common.collect.ImmutableBiMap, com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.ImmutableBiMap, defpackage.rj0
    public ImmutableBiMap<V, K> inverse() {
        return this.d;
    }

    private RegularImmutableBiMap() {
        this.a = null;
        this.alternatingKeysAndValues = new Object[0];
        this.b = 0;
        this.c = 0;
        this.d = this;
    }

    public RegularImmutableBiMap(Object obj, Object[] objArr, int i2, RegularImmutableBiMap regularImmutableBiMap) {
        this.a = obj;
        this.alternatingKeysAndValues = objArr;
        this.b = 1;
        this.c = i2;
        this.d = regularImmutableBiMap;
    }
}
