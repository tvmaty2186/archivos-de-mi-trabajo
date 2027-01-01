package com.tapjoy;

import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class TJMemoryDataStorage {
    public static TJMemoryDataStorage b;
    public final WeakHashMap a = new WeakHashMap();

    public static TJMemoryDataStorage getInstance() {
        if (b == null) {
            synchronized (TJMemoryDataStorage.class) {
                try {
                    if (b == null) {
                        b = new TJMemoryDataStorage();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public Object get(String str) {
        return this.a.get(str);
    }

    public void put(String str, Object obj) {
        this.a.put(str, obj);
    }

    public Object remove(String str) {
        return this.a.remove(str);
    }
}
