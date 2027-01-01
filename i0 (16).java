package com.google.common.collect;

import defpackage.hya;
import defpackage.l8c;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class i0 extends k0 {
    @Override // com.google.common.collect.k0
    public final Object b(int i2) {
        return new g0(this.a, i2, 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            HashBiMap hashBiMap = this.a;
            int iFindEntryByValue = hashBiMap.findEntryByValue(key);
            if (iFindEntryByValue != -1 && hya.y(hashBiMap.keys[iFindEntryByValue], value)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        int iW = l8c.w(key);
        HashBiMap hashBiMap = this.a;
        int iFindEntryByValue = hashBiMap.findEntryByValue(key, iW);
        if (iFindEntryByValue == -1 || !hya.y(hashBiMap.keys[iFindEntryByValue], value)) {
            return false;
        }
        hashBiMap.removeEntryValueHashKnown(iFindEntryByValue, iW);
        return true;
    }
}
