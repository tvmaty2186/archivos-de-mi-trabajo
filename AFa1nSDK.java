package com.appsflyer.internal;

import androidx.annotation.Nullable;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class AFa1nSDK extends HashMap<Integer, String> {
    private static AFa1nSDK getRevenue;
    private final Object getCurrencyIso4217Code = new Object();

    private AFa1nSDK() {
    }

    public static synchronized AFa1nSDK afErrorLog() {
        try {
            if (getRevenue == null) {
                getRevenue = new AFa1nSDK();
            }
        } catch (Throwable th) {
            throw th;
        }
        return getRevenue;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    @Nullable
    public String put(Integer num, String str) {
        String str2;
        synchronized (this.getCurrencyIso4217Code) {
            str2 = (String) super.put(num, str);
        }
        return str2;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public String remove(@Nullable Object obj) {
        String str;
        synchronized (this.getCurrencyIso4217Code) {
            str = (String) super.remove(obj);
        }
        return str;
    }

    @Override // java.util.HashMap, java.util.Map
    public boolean remove(@Nullable Object obj, @Nullable Object obj2) {
        boolean zRemove;
        synchronized (this.getCurrencyIso4217Code) {
            zRemove = super.remove(obj, obj2);
        }
        return zRemove;
    }
}
