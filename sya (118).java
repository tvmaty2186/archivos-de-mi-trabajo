package com.bytedance.sdk.component.lud.zb.sya.ycx;

import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya<K, V> {
    private final LinkedHashMap<K, SoftReference<V>> ycx = new LinkedHashMap<>(0, 0.75f, true);
    private int zb;

    public sya(int i2) {
        this.zb = i2;
    }

    public final synchronized String toString() {
        return String.format("LruCache[maxCount=%d,size=%d]", Integer.valueOf(this.zb), Integer.valueOf(this.ycx.size()));
    }

    public synchronized void ycx(int i2) {
        int size = this.ycx.size() - i2;
        if (size > 0) {
            Iterator<Map.Entry<K, SoftReference<V>>> it = this.ycx.entrySet().iterator();
            for (int i3 = 0; i3 < size; i3++) {
                it.next();
                it.remove();
            }
        }
        if (i2 == 0) {
            return;
        }
        Iterator<Map.Entry<K, SoftReference<V>>> it2 = this.ycx.entrySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().getValue().get() == null) {
                it2.remove();
            }
        }
    }

    public synchronized void ycx(K k, V v) {
        if (this.zb <= 0) {
            return;
        }
        if (k == null || v == null) {
            return;
        }
        this.ycx.put(k, new SoftReference<>(v));
        int size = this.ycx.size();
        int i2 = this.zb;
        if (size > i2) {
            ycx((int) (((double) i2) * 0.7d));
        }
    }

    public synchronized V ycx(K k) {
        V v = null;
        if (k == null) {
            return null;
        }
        if (this.zb <= 0) {
            return null;
        }
        SoftReference<V> softReference = this.ycx.get(k);
        if (softReference != null) {
            v = softReference.get();
            if (v != null) {
                return v;
            }
            this.ycx.remove(k);
        }
        return v;
    }
}
