package com.google.common.collect;

import defpackage.o66;
import defpackage.r66;
import defpackage.w66;
import defpackage.x66;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class o1 implements j1 {
    public static final o1 a = new o1();

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i2) {
        return new MapMakerInternalMap.StrongKeyWeakValueSegment(mapMakerInternalMap, i2);
    }

    @Override // com.google.common.collect.j1
    public final void b(MapMakerInternalMap.Segment segment, o66 o66Var, Object obj) {
        p1 p1Var = (p1) o66Var;
        w66 w66Var = p1Var.c;
        p1Var.c = new x66(((MapMakerInternalMap.StrongKeyWeakValueSegment) segment).queueForValues, obj, p1Var);
        w66Var.clear();
    }

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    @Override // com.google.common.collect.j1
    public final o66 d(MapMakerInternalMap.Segment segment, Object obj, int i2, o66 o66Var) {
        p1 p1Var = (p1) o66Var;
        return p1Var == null ? new p1(obj, i2) : new r66(obj, i2, p1Var);
    }

    @Override // com.google.common.collect.j1
    public final o66 e(MapMakerInternalMap.Segment segment, o66 o66Var, o66 o66Var2) {
        MapMakerInternalMap.StrongKeyWeakValueSegment strongKeyWeakValueSegment = (MapMakerInternalMap.StrongKeyWeakValueSegment) segment;
        p1 p1Var = (p1) o66Var;
        p1 p1Var2 = (p1) o66Var2;
        if (MapMakerInternalMap.Segment.isCollected(p1Var)) {
            return null;
        }
        Object obj = p1Var.a;
        int i2 = p1Var.b;
        p1 p1Var3 = p1Var2 == null ? new p1(obj, i2) : new r66(obj, i2, p1Var2);
        p1Var3.c = p1Var.c.b(strongKeyWeakValueSegment.queueForValues, p1Var3);
        return p1Var3;
    }

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Strength f() {
        return MapMakerInternalMap.Strength.WEAK;
    }
}
