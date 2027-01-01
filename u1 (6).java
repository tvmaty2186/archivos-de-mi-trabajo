package com.google.common.collect;

import defpackage.o66;
import defpackage.u66;
import defpackage.w66;
import defpackage.x66;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class u1 implements j1 {
    public static final u1 a = new u1();

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i2) {
        return new MapMakerInternalMap.WeakKeyWeakValueSegment(mapMakerInternalMap, i2);
    }

    @Override // com.google.common.collect.j1
    public final void b(MapMakerInternalMap.Segment segment, o66 o66Var, Object obj) {
        v1 v1Var = (v1) o66Var;
        w66 w66Var = v1Var.b;
        v1Var.b = new x66(((MapMakerInternalMap.WeakKeyWeakValueSegment) segment).queueForValues, obj, v1Var);
        w66Var.clear();
    }

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.WEAK;
    }

    @Override // com.google.common.collect.j1
    public final o66 d(MapMakerInternalMap.Segment segment, Object obj, int i2, o66 o66Var) {
        MapMakerInternalMap.WeakKeyWeakValueSegment weakKeyWeakValueSegment = (MapMakerInternalMap.WeakKeyWeakValueSegment) segment;
        v1 v1Var = (v1) o66Var;
        return v1Var == null ? new v1(weakKeyWeakValueSegment.queueForKeys, obj, i2) : new u66(weakKeyWeakValueSegment.queueForKeys, obj, i2, v1Var);
    }

    @Override // com.google.common.collect.j1
    public final o66 e(MapMakerInternalMap.Segment segment, o66 o66Var, o66 o66Var2) {
        MapMakerInternalMap.WeakKeyWeakValueSegment weakKeyWeakValueSegment = (MapMakerInternalMap.WeakKeyWeakValueSegment) segment;
        v1 v1Var = (v1) o66Var;
        v1 v1Var2 = (v1) o66Var2;
        T t = v1Var.get();
        if (t == 0 || MapMakerInternalMap.Segment.isCollected(v1Var)) {
            return null;
        }
        int i2 = v1Var.a;
        v1 v1Var3 = v1Var2 == null ? new v1(weakKeyWeakValueSegment.queueForKeys, t, i2) : new u66(weakKeyWeakValueSegment.queueForKeys, t, i2, v1Var2);
        v1Var3.b = v1Var.b.b(weakKeyWeakValueSegment.queueForValues, v1Var3);
        return v1Var3;
    }

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Strength f() {
        return MapMakerInternalMap.Strength.WEAK;
    }
}
