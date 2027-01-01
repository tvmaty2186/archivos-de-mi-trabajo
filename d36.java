package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class d36 {
    private int createCount;
    private int evictionCount;
    private int hitCount;

    @NotNull
    private final by5 lock;

    @NotNull
    private final f36 map;
    private int maxSize;
    private int missCount;
    private int putCount;
    private int size;

    public d36(int i2) {
        this.maxSize = i2;
        if (i2 <= 0) {
            jx6.H("maxSize <= 0");
            throw null;
        }
        this.map = new f36();
        this.lock = new by5();
    }

    public final int a(Object obj, Object obj2) {
        int iSizeOf = sizeOf(obj, obj2);
        if (iSizeOf >= 0) {
            return iSizeOf;
        }
        jx6.I("Negative size: " + obj + '=' + obj2);
        throw null;
    }

    @Nullable
    public Object create(@NotNull Object obj) {
        obj.getClass();
        return null;
    }

    public final int createCount() {
        int i2;
        synchronized (this.lock) {
            i2 = this.createCount;
        }
        return i2;
    }

    public void entryRemoved(boolean z, @NotNull Object obj, @NotNull Object obj2, @Nullable Object obj3) {
        obj.getClass();
        obj2.getClass();
    }

    public final void evictAll() {
        trimToSize(-1);
    }

    public final int evictionCount() {
        int i2;
        synchronized (this.lock) {
            i2 = this.evictionCount;
        }
        return i2;
    }

    @Nullable
    public final Object get(@NotNull Object obj) {
        Object objPut;
        obj.getClass();
        synchronized (this.lock) {
            f36 f36Var = this.map;
            f36Var.getClass();
            Object obj2 = f36Var.a.get(obj);
            if (obj2 != null) {
                this.hitCount++;
                return obj2;
            }
            this.missCount++;
            Object objCreate = create(obj);
            if (objCreate == null) {
                return null;
            }
            synchronized (this.lock) {
                try {
                    this.createCount++;
                    f36 f36Var2 = this.map;
                    f36Var2.getClass();
                    objPut = f36Var2.a.put(obj, objCreate);
                    if (objPut != null) {
                        f36 f36Var3 = this.map;
                        f36Var3.getClass();
                        f36Var3.a.put(obj, objPut);
                    } else {
                        this.size += a(obj, objCreate);
                        Unit unit = Unit.a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objPut != null) {
                entryRemoved(false, obj, objCreate, objPut);
                return objPut;
            }
            trimToSize(this.maxSize);
            return objCreate;
        }
    }

    public final int hitCount() {
        int i2;
        synchronized (this.lock) {
            i2 = this.hitCount;
        }
        return i2;
    }

    public final int maxSize() {
        int i2;
        synchronized (this.lock) {
            i2 = this.maxSize;
        }
        return i2;
    }

    public final int missCount() {
        int i2;
        synchronized (this.lock) {
            i2 = this.missCount;
        }
        return i2;
    }

    @Nullable
    public final Object put(@NotNull Object obj, @NotNull Object obj2) {
        Object objPut;
        obj.getClass();
        obj2.getClass();
        synchronized (this.lock) {
            try {
                this.putCount++;
                this.size += a(obj, obj2);
                f36 f36Var = this.map;
                f36Var.getClass();
                objPut = f36Var.a.put(obj, obj2);
                if (objPut != null) {
                    this.size -= a(obj, objPut);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objPut != null) {
            entryRemoved(false, obj, objPut, obj2);
        }
        trimToSize(this.maxSize);
        return objPut;
    }

    public final int putCount() {
        int i2;
        synchronized (this.lock) {
            i2 = this.putCount;
        }
        return i2;
    }

    @Nullable
    public final Object remove(@NotNull Object obj) {
        Object objRemove;
        obj.getClass();
        synchronized (this.lock) {
            try {
                f36 f36Var = this.map;
                f36Var.getClass();
                objRemove = f36Var.a.remove(obj);
                if (objRemove != null) {
                    this.size -= a(obj, objRemove);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objRemove != null) {
            entryRemoved(false, obj, objRemove, null);
        }
        return objRemove;
    }

    public void resize(int i2) {
        if (i2 <= 0) {
            jx6.H("maxSize <= 0");
            throw null;
        }
        synchronized (this.lock) {
            this.maxSize = i2;
            Unit unit = Unit.a;
        }
        trimToSize(i2);
    }

    public final int size() {
        int i2;
        synchronized (this.lock) {
            i2 = this.size;
        }
        return i2;
    }

    public int sizeOf(@NotNull Object obj, @NotNull Object obj2) {
        obj.getClass();
        obj2.getClass();
        return 1;
    }

    @NotNull
    public final Map<Object, Object> snapshot() {
        LinkedHashMap linkedHashMap;
        synchronized (this.lock) {
            Set setEntrySet = this.map.a.entrySet();
            setEntrySet.getClass();
            linkedHashMap = new LinkedHashMap(setEntrySet.size());
            Set<Map.Entry> setEntrySet2 = this.map.a.entrySet();
            setEntrySet2.getClass();
            for (Map.Entry entry : setEntrySet2) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public String toString() {
        String str;
        synchronized (this.lock) {
            try {
                int i2 = this.hitCount;
                int i3 = this.missCount + i2;
                str = "LruCache[maxSize=" + this.maxSize + ",hits=" + this.hitCount + ",misses=" + this.missCount + ",hitRate=" + (i3 != 0 ? (i2 * 100) / i3 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    public void trimToSize(int i2) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.lock) {
                try {
                    if (this.size < 0 || (this.map.a.isEmpty() && this.size != 0)) {
                        break;
                    }
                    if (this.size > i2 && !this.map.a.isEmpty()) {
                        Set setEntrySet = this.map.a.entrySet();
                        setEntrySet.getClass();
                        Map.Entry entry = (Map.Entry) CollectionsKt.Q(setEntrySet);
                        if (entry == null) {
                            return;
                        }
                        key = entry.getKey();
                        value = entry.getValue();
                        f36 f36Var = this.map;
                        f36Var.getClass();
                        key.getClass();
                        f36Var.a.remove(key);
                        this.size -= a(key, value);
                        this.evictionCount++;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            entryRemoved(true, key, value, null);
        }
        jx6.I("LruCache.sizeOf() is reporting inconsistent results!");
        throw null;
    }
}
