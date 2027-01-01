package com.google.common.collect;

import defpackage.i93;
import defpackage.ofa;
import defpackage.tv;
import defpackage.xz8;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class g1 {
    public boolean a;
    public int b = -1;
    public int c = -1;
    public MapMakerInternalMap.Strength d;
    public MapMakerInternalMap.Strength e;
    public com.google.common.base.c f;

    public final MapMakerInternalMap.Strength a() {
        return (MapMakerInternalMap.Strength) tv.n(this.d, MapMakerInternalMap.Strength.STRONG);
    }

    public final MapMakerInternalMap.Strength b() {
        return (MapMakerInternalMap.Strength) tv.n(this.e, MapMakerInternalMap.Strength.STRONG);
    }

    public final ConcurrentMap c() {
        if (this.a) {
            return MapMakerInternalMap.create(this);
        }
        int i2 = this.b;
        if (i2 == -1) {
            i2 = 16;
        }
        int i3 = this.c;
        if (i3 == -1) {
            i3 = 4;
        }
        return new ConcurrentHashMap(i2, 0.75f, i3);
    }

    public final void d(MapMakerInternalMap.Strength strength) {
        MapMakerInternalMap.Strength strength2 = this.d;
        xz8.u(strength2 == null, "Key strength was already set to %s", strength2);
        strength.getClass();
        this.d = strength;
        if (strength != MapMakerInternalMap.Strength.STRONG) {
            this.a = true;
        }
    }

    public final void e() {
        d(MapMakerInternalMap.Strength.WEAK);
    }

    public final String toString() {
        i93 i93VarI0 = tv.i0(this);
        int i2 = this.b;
        if (i2 != -1) {
            i93VarI0.A("initialCapacity", String.valueOf(i2));
        }
        int i3 = this.c;
        if (i3 != -1) {
            i93VarI0.A("concurrencyLevel", String.valueOf(i3));
        }
        MapMakerInternalMap.Strength strength = this.d;
        if (strength != null) {
            i93VarI0.w(ofa.d0(strength.toString()), "keyStrength");
        }
        MapMakerInternalMap.Strength strength2 = this.e;
        if (strength2 != null) {
            i93VarI0.w(ofa.d0(strength2.toString()), "valueStrength");
        }
        if (this.f != null) {
            i93 i93Var = new i93(19);
            ((i93) i93VarI0.d).d = i93Var;
            i93VarI0.d = i93Var;
            i93Var.c = "keyEquivalence";
        }
        return i93VarI0.toString();
    }
}
