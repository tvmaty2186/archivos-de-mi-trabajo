package com.google.common.collect;

import defpackage.o66;
import defpackage.s66;
import defpackage.t66;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class t1 implements j1 {
    public static final t1 a = new t1();

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i2) {
        return new MapMakerInternalMap.WeakKeyStrongValueSegment(mapMakerInternalMap, i2);
    }

    @Override // com.google.common.collect.j1
    public final void b(MapMakerInternalMap.Segment segment, o66 o66Var, Object obj) {
        ((t66) o66Var).b = obj;
    }

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.WEAK;
    }

    @Override // com.google.common.collect.j1
    public final o66 d(MapMakerInternalMap.Segment segment, Object obj, int i2, o66 o66Var) {
        MapMakerInternalMap.WeakKeyStrongValueSegment weakKeyStrongValueSegment = (MapMakerInternalMap.WeakKeyStrongValueSegment) segment;
        t66 t66Var = (t66) o66Var;
        return t66Var == null ? new t66(weakKeyStrongValueSegment.queueForKeys, obj, i2) : new s66(weakKeyStrongValueSegment.queueForKeys, obj, i2, t66Var);
    }

    @Override // com.google.common.collect.j1
    public final o66 e(MapMakerInternalMap.Segment segment, o66 o66Var, o66 o66Var2) {
        MapMakerInternalMap.WeakKeyStrongValueSegment weakKeyStrongValueSegment = (MapMakerInternalMap.WeakKeyStrongValueSegment) segment;
        t66 t66Var = (t66) o66Var;
        t66 t66Var2 = (t66) o66Var2;
        T t = t66Var.get();
        if (t == 0) {
            return null;
        }
        int i2 = t66Var.a;
        t66 t66Var3 = t66Var2 == null ? new t66(weakKeyStrongValueSegment.queueForKeys, t, i2) : new s66(weakKeyStrongValueSegment.queueForKeys, t, i2, t66Var2);
        t66Var3.b = t66Var.b;
        return t66Var3;
    }

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Strength f() {
        return MapMakerInternalMap.Strength.STRONG;
    }
}
