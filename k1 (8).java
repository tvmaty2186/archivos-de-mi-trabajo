package com.google.common.collect;

import defpackage.o66;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class k1 implements j1 {
    public static final k1 a = new k1();

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i2) {
        return new MapMakerInternalMap.StrongKeyDummyValueSegment(mapMakerInternalMap, i2);
    }

    @Override // com.google.common.collect.j1
    public final /* bridge */ /* synthetic */ void b(MapMakerInternalMap.Segment segment, o66 o66Var, Object obj) {
    }

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    @Override // com.google.common.collect.j1
    public final o66 d(MapMakerInternalMap.Segment segment, Object obj, int i2, o66 o66Var) {
        m1 m1Var = (m1) o66Var;
        return m1Var == null ? new m1(obj, i2) : new l1(obj, i2, m1Var);
    }

    @Override // com.google.common.collect.j1
    public final o66 e(MapMakerInternalMap.Segment segment, o66 o66Var, o66 o66Var2) {
        m1 m1Var = (m1) o66Var;
        m1 m1Var2 = (m1) o66Var2;
        Object obj = m1Var.a;
        int i2 = m1Var.b;
        return m1Var2 == null ? new m1(obj, i2) : new l1(obj, i2, m1Var2);
    }

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Strength f() {
        return MapMakerInternalMap.Strength.STRONG;
    }
}
