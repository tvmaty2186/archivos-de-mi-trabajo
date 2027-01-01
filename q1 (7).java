package com.google.common.collect;

import defpackage.o66;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class q1 implements j1 {
    public static final q1 a = new q1();

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i2) {
        return new MapMakerInternalMap.WeakKeyDummyValueSegment(mapMakerInternalMap, i2);
    }

    @Override // com.google.common.collect.j1
    public final /* bridge */ /* synthetic */ void b(MapMakerInternalMap.Segment segment, o66 o66Var, Object obj) {
    }

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.WEAK;
    }

    @Override // com.google.common.collect.j1
    public final o66 d(MapMakerInternalMap.Segment segment, Object obj, int i2, o66 o66Var) {
        MapMakerInternalMap.WeakKeyDummyValueSegment weakKeyDummyValueSegment = (MapMakerInternalMap.WeakKeyDummyValueSegment) segment;
        s1 s1Var = (s1) o66Var;
        return s1Var == null ? new s1(weakKeyDummyValueSegment.queueForKeys, obj, i2) : new r1(weakKeyDummyValueSegment.queueForKeys, obj, i2, s1Var);
    }

    @Override // com.google.common.collect.j1
    public final o66 e(MapMakerInternalMap.Segment segment, o66 o66Var, o66 o66Var2) {
        MapMakerInternalMap.WeakKeyDummyValueSegment weakKeyDummyValueSegment = (MapMakerInternalMap.WeakKeyDummyValueSegment) segment;
        s1 s1Var = (s1) o66Var;
        s1 s1Var2 = (s1) o66Var2;
        T t = s1Var.get();
        if (t == 0) {
            return null;
        }
        int i2 = s1Var.a;
        return s1Var2 == null ? new s1(weakKeyDummyValueSegment.queueForKeys, t, i2) : new r1(weakKeyDummyValueSegment.queueForKeys, t, i2, s1Var2);
    }

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Strength f() {
        return MapMakerInternalMap.Strength.STRONG;
    }
}
