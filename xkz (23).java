package com.bytedance.adsdk.zb;

import defpackage.j2b;
import defpackage.x7c;
import defpackage.zg0;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class xkz<K, V> {
    private int dj;
    private int fby;
    private int lt;
    private int lud;
    private int sya;
    private int ul;
    private final LinkedHashMap<K, V> ycx;
    private int zb;

    public xkz(int i2) {
        if (i2 <= 0) {
            zg0.p("maxSize <= 0");
            throw null;
        }
        this.sya = i2;
        this.ycx = new LinkedHashMap<>(0, 0.75f, true);
    }

    private int sya(K k, V v) {
        int iZb = zb(k, v);
        if (iZb >= 0) {
            return iZb;
        }
        x7c.n("Negative size: ", k, "=", v);
        return 0;
    }

    public final synchronized String toString() {
        int i2;
        try {
            int i3 = this.ul;
            int i4 = this.fby + i3;
            i2 = i4 != 0 ? (i3 * 100) / i4 : 0;
            Locale locale = Locale.US;
        } catch (Throwable th) {
            throw th;
        }
        return "LruCache[maxSize=" + this.sya + ",hits=" + this.ul + ",misses=" + this.fby + ",hitRate=" + i2 + "%]";
    }

    public void ycx(int i2) {
        while (true) {
            synchronized (this) {
                try {
                    if (this.zb < 0 || (this.ycx.isEmpty() && this.zb != 0)) {
                        break;
                    }
                    if (this.zb > i2 && !this.ycx.isEmpty()) {
                        Map.Entry<K, V> next = this.ycx.entrySet().iterator().next();
                        K key = next.getKey();
                        V value = next.getValue();
                        this.ycx.remove(key);
                        this.zb -= sya(key, value);
                        this.lt++;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public int zb(K k, V v) {
        return 1;
    }

    public V zb(K k) {
        return null;
    }

    public final V ycx(K k, V v) {
        V vPut;
        if (k != null && v != null) {
            synchronized (this) {
                try {
                    this.dj++;
                    this.zb += sya(k, v);
                    vPut = this.ycx.put(k, v);
                    if (vPut != null) {
                        this.zb -= sya(k, vPut);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ycx(this.sya);
            return vPut;
        }
        j2b.o("key == null || value == null");
        return null;
    }

    public final V ycx(K k) {
        V vPut;
        if (k != null) {
            synchronized (this) {
                try {
                    V v = this.ycx.get(k);
                    if (v != null) {
                        this.ul++;
                        return v;
                    }
                    this.fby++;
                    V vZb = zb(k);
                    if (vZb == null) {
                        return null;
                    }
                    synchronized (this) {
                        try {
                            this.lud++;
                            vPut = this.ycx.put(k, vZb);
                            if (vPut != null) {
                                this.ycx.put(k, vPut);
                            } else {
                                this.zb += sya(k, vZb);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (vPut != null) {
                        return vPut;
                    }
                    ycx(this.sya);
                    return vZb;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        j2b.o("key == null");
        return null;
    }
}
