package com.explorestack.protobuf;

import defpackage.a66;
import defpackage.b66;
import defpackage.cp;
import defpackage.h9c;
import defpackage.qr1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class d4 {
    public volatile boolean a;
    public volatile MapField$StorageMode b;
    public b66 c;
    public ArrayList d;
    public final h9c e;

    public d4(h9c h9cVar, MapField$StorageMode mapField$StorageMode, Map map) {
        this.e = h9cVar;
        this.a = true;
        this.b = mapField$StorageMode;
        this.c = new b66(this, map);
        this.d = null;
    }

    public static d4 e(b4 b4Var) {
        return new d4(b4Var, MapField$StorageMode.MAP, Collections.EMPTY_MAP);
    }

    public static d4 l(b4 b4Var) {
        return new d4(b4Var, MapField$StorageMode.MAP, new LinkedHashMap());
    }

    public final void a() {
        this.c = new b66(this, new LinkedHashMap());
        this.b = MapField$StorageMode.MAP;
    }

    public final b66 b(ArrayList arrayList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            this.e.getClass();
            b4 b4Var = (b4) ((Message) obj);
            linkedHashMap.put(b4Var.a, b4Var.b);
        }
        return new b66(this, linkedHashMap);
    }

    public final ArrayList c(b66 b66Var) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((a66) b66Var.entrySet()).iterator();
        while (true) {
            Iterator it2 = ((qr1) it).b;
            if (!it2.hasNext()) {
                return arrayList;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            y3 y3VarD = ((b4) this.e.b).newBuilderForType();
            y3VarD.b = key;
            y3VarD.d = true;
            y3VarD.c = value;
            y3VarD.e = true;
            arrayList.add(new b4(y3VarD.a, key, value));
        }
    }

    public final d4 d() {
        return new d4(this.e, MapField$StorageMode.MAP, MapFieldLite.copy(h()));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d4) {
            return MapFieldLite.equals(h(), ((d4) obj).h());
        }
        return false;
    }

    public final void f() {
        if (this.a) {
            return;
        }
        cp.g();
    }

    public final List g() {
        MapField$StorageMode mapField$StorageMode = this.b;
        MapField$StorageMode mapField$StorageMode2 = MapField$StorageMode.MAP;
        if (mapField$StorageMode == mapField$StorageMode2) {
            synchronized (this) {
                try {
                    if (this.b == mapField$StorageMode2) {
                        this.d = c(this.c);
                        this.b = MapField$StorageMode.BOTH;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableList(this.d);
    }

    public final Map h() {
        MapField$StorageMode mapField$StorageMode = this.b;
        MapField$StorageMode mapField$StorageMode2 = MapField$StorageMode.LIST;
        if (mapField$StorageMode == mapField$StorageMode2) {
            synchronized (this) {
                try {
                    if (this.b == mapField$StorageMode2) {
                        this.c = b(this.d);
                        this.b = MapField$StorageMode.BOTH;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableMap(this.c);
    }

    public final int hashCode() {
        return MapFieldLite.calculateHashCodeForMap(h());
    }

    public final List i() {
        MapField$StorageMode mapField$StorageMode = this.b;
        MapField$StorageMode mapField$StorageMode2 = MapField$StorageMode.LIST;
        if (mapField$StorageMode != mapField$StorageMode2) {
            if (this.b == MapField$StorageMode.MAP) {
                this.d = c(this.c);
            }
            this.c = null;
            this.b = mapField$StorageMode2;
        }
        return this.d;
    }

    public final b66 j() {
        MapField$StorageMode mapField$StorageMode = this.b;
        MapField$StorageMode mapField$StorageMode2 = MapField$StorageMode.MAP;
        if (mapField$StorageMode != mapField$StorageMode2) {
            if (this.b == MapField$StorageMode.LIST) {
                this.c = b(this.d);
            }
            this.d = null;
            this.b = mapField$StorageMode2;
        }
        return this.c;
    }

    public final void k(d4 d4Var) {
        j().putAll(MapFieldLite.copy(d4Var.h()));
    }

    public d4(b4 b4Var, MapField$StorageMode mapField$StorageMode, Map map) {
        this(new h9c(b4Var, 27), mapField$StorageMode, map);
    }
}
