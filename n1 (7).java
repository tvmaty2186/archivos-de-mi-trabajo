package com.google.common.collect;

import defpackage.o66;
import defpackage.p66;
import defpackage.q66;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class n1 implements j1 {
    public static final n1 a = new n1();

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Segment a(MapMakerInternalMap mapMakerInternalMap, int i2) {
        return new MapMakerInternalMap.StrongKeyStrongValueSegment(mapMakerInternalMap, i2);
    }

    @Override // com.google.common.collect.j1
    public final void b(MapMakerInternalMap.Segment segment, o66 o66Var, Object obj) {
        ((q66) o66Var).c = obj;
    }

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Strength c() {
        return MapMakerInternalMap.Strength.STRONG;
    }

    @Override // com.google.common.collect.j1
    public final o66 d(MapMakerInternalMap.Segment segment, Object obj, int i2, o66 o66Var) {
        q66 q66Var = (q66) o66Var;
        return q66Var == null ? new q66(obj, i2) : new p66(obj, i2, q66Var);
    }

    @Override // com.google.common.collect.j1
    public final o66 e(MapMakerInternalMap.Segment segment, o66 o66Var, o66 o66Var2) {
        q66 q66Var = (q66) o66Var;
        q66 q66Var2 = (q66) o66Var2;
        Object obj = q66Var.a;
        int i2 = q66Var.b;
        q66 q66Var3 = q66Var2 == null ? new q66(obj, i2) : new p66(obj, i2, q66Var2);
        q66Var3.c = q66Var.c;
        return q66Var3;
    }

    @Override // com.google.common.collect.j1
    public final MapMakerInternalMap.Strength f() {
        return MapMakerInternalMap.Strength.STRONG;
    }
}
