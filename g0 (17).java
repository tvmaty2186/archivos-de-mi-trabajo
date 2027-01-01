package com.google.common.collect;

import defpackage.hya;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends defpackage.s1 {
    public final /* synthetic */ int a;
    public final AbstractMap b;
    public final Object c;
    public int d;

    public g0(HashBiMap hashBiMap, int i2, int i3) {
        this.a = i3;
        switch (i3) {
            case 1:
                this.b = hashBiMap;
                this.c = hashBiMap.values[i2];
                this.d = i2;
                break;
            default:
                this.b = hashBiMap;
                this.c = hashBiMap.keys[i2];
                this.d = i2;
                break;
        }
    }

    public void d() {
        HashBiMap hashBiMap = (HashBiMap) this.b;
        int i2 = this.d;
        Object obj = this.c;
        if (i2 == -1 || i2 > hashBiMap.size || !hya.y(hashBiMap.keys[i2], obj)) {
            this.d = hashBiMap.findEntryByKey(obj);
        }
    }

    public void g() {
        HashBiMap hashBiMap = (HashBiMap) this.b;
        int i2 = this.d;
        Object obj = this.c;
        if (i2 == -1 || i2 > hashBiMap.size || !hya.y(obj, hashBiMap.values[i2])) {
            this.d = hashBiMap.findEntryByValue(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.c;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        int i2 = this.a;
        AbstractMap abstractMap = this.b;
        switch (i2) {
            case 0:
                d();
                int i3 = this.d;
                if (i3 == -1) {
                    return null;
                }
                return ((HashBiMap) abstractMap).values[i3];
            case 1:
                g();
                int i4 = this.d;
                if (i4 == -1) {
                    return null;
                }
                return ((HashBiMap) abstractMap).keys[i4];
            default:
                CompactHashMap compactHashMap = (CompactHashMap) abstractMap;
                Map mapDelegateOrNull = compactHashMap.delegateOrNull();
                if (mapDelegateOrNull != null) {
                    return mapDelegateOrNull.get(this.c);
                }
                h();
                int i5 = this.d;
                if (i5 == -1) {
                    return null;
                }
                return CompactHashMap.access$600(compactHashMap, i5);
        }
    }

    public void h() {
        CompactHashMap compactHashMap = (CompactHashMap) this.b;
        int i2 = this.d;
        Object obj = this.c;
        if (i2 == -1 || i2 >= compactHashMap.size() || !hya.y(obj, CompactHashMap.access$100(compactHashMap, this.d))) {
            this.d = compactHashMap.e(obj);
        }
    }

    @Override // defpackage.s1, java.util.Map.Entry
    public final Object setValue(Object obj) {
        int i2 = this.a;
        AbstractMap abstractMap = this.b;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                d();
                int i3 = this.d;
                HashBiMap hashBiMap = (HashBiMap) abstractMap;
                if (i3 == -1) {
                    hashBiMap.put(obj2, obj);
                    return null;
                }
                Object obj3 = hashBiMap.values[i3];
                if (hya.y(obj3, obj)) {
                    return obj;
                }
                hashBiMap.replaceValueInEntry(this.d, obj, false);
                return obj3;
            case 1:
                g();
                int i4 = this.d;
                HashBiMap hashBiMap2 = (HashBiMap) abstractMap;
                if (i4 == -1) {
                    hashBiMap2.putInverse(obj2, obj, false);
                    return null;
                }
                Object obj4 = hashBiMap2.keys[i4];
                if (hya.y(obj4, obj)) {
                    return obj;
                }
                hashBiMap2.replaceKeyInEntry(this.d, obj, false);
                return obj4;
            default:
                CompactHashMap compactHashMap = (CompactHashMap) abstractMap;
                Map mapDelegateOrNull = compactHashMap.delegateOrNull();
                if (mapDelegateOrNull != null) {
                    return mapDelegateOrNull.put(obj2, obj);
                }
                h();
                int i5 = this.d;
                if (i5 == -1) {
                    compactHashMap.put(obj2, obj);
                    return null;
                }
                Object objAccess$600 = CompactHashMap.access$600(compactHashMap, i5);
                CompactHashMap.access$1300(compactHashMap, this.d, obj);
                return objAccess$600;
        }
    }

    public g0(CompactHashMap compactHashMap, int i2) {
        this.a = 2;
        this.b = compactHashMap;
        this.c = CompactHashMap.access$100(compactHashMap, i2);
        this.d = i2;
    }
}
