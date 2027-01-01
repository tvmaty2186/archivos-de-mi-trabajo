package com.google.common.collect;

import defpackage.hya;
import defpackage.l8c;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends k0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ HashBiMap c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h0(HashBiMap hashBiMap, int i2) {
        super(hashBiMap);
        this.b = i2;
        this.c = hashBiMap;
    }

    @Override // com.google.common.collect.k0
    public final Object b(int i2) {
        int i3 = this.b;
        HashBiMap hashBiMap = this.c;
        switch (i3) {
            case 0:
                return new g0(hashBiMap, i2, 0);
            case 1:
                return hashBiMap.keys[i2];
            default:
                return hashBiMap.values[i2];
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i2 = this.b;
        HashBiMap hashBiMap = this.c;
        switch (i2) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    int iFindEntryByKey = hashBiMap.findEntryByKey(key);
                    if (iFindEntryByKey != -1 && hya.y(value, hashBiMap.values[iFindEntryByKey])) {
                        return true;
                    }
                }
                return false;
            case 1:
                return hashBiMap.containsKey(obj);
            default:
                return hashBiMap.containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i2 = this.b;
        HashBiMap hashBiMap = this.c;
        switch (i2) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                int iW = l8c.w(key);
                int iFindEntryByKey = hashBiMap.findEntryByKey(key, iW);
                if (iFindEntryByKey == -1 || !hya.y(value, hashBiMap.values[iFindEntryByKey])) {
                    return false;
                }
                hashBiMap.removeEntryKeyHashKnown(iFindEntryByKey, iW);
                return true;
            case 1:
                int iW2 = l8c.w(obj);
                int iFindEntryByKey2 = hashBiMap.findEntryByKey(obj, iW2);
                if (iFindEntryByKey2 == -1) {
                    return false;
                }
                hashBiMap.removeEntryKeyHashKnown(iFindEntryByKey2, iW2);
                return true;
            default:
                int iW3 = l8c.w(obj);
                int iFindEntryByValue = hashBiMap.findEntryByValue(obj, iW3);
                if (iFindEntryByValue == -1) {
                    return false;
                }
                hashBiMap.removeEntryValueHashKnown(iFindEntryByValue, iW3);
                return true;
        }
    }
}
