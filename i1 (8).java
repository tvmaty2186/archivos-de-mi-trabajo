package com.google.common.collect;

import defpackage.gha;
import defpackage.o66;
import defpackage.rv;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i1 implements Iterator {
    public int a;
    public int b = -1;
    public MapMakerInternalMap.Segment c;
    public AtomicReferenceArray d;
    public o66 e;
    public w1 f;
    public w1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ MapMakerInternalMap f1088h;

    public i1(MapMakerInternalMap mapMakerInternalMap) {
        this.f1088h = mapMakerInternalMap;
        this.a = mapMakerInternalMap.segments.length - 1;
        a();
    }

    public final void a() {
        this.f = null;
        if (d() || e()) {
            return;
        }
        while (true) {
            int i2 = this.a;
            if (i2 < 0) {
                return;
            }
            MapMakerInternalMap.Segment[] segmentArr = this.f1088h.segments;
            this.a = i2 - 1;
            MapMakerInternalMap.Segment segment = segmentArr[i2];
            this.c = segment;
            if (segment.count != 0) {
                AtomicReferenceArray<E> atomicReferenceArray = this.c.table;
                this.d = atomicReferenceArray;
                this.b = atomicReferenceArray.length() - 1;
                if (e()) {
                    return;
                }
            }
        }
    }

    public final boolean b(o66 o66Var) {
        MapMakerInternalMap.Segment segment;
        MapMakerInternalMap mapMakerInternalMap = this.f1088h;
        try {
            Object key = o66Var.getKey();
            Object liveValue = mapMakerInternalMap.getLiveValue(o66Var);
            if (liveValue == null) {
                return false;
            }
            this.f = new w1(mapMakerInternalMap, key, liveValue);
            return true;
        } finally {
            this.c.postReadCleanup();
        }
    }

    public final w1 c() {
        w1 w1Var = this.f;
        if (w1Var == null) {
            gha.e();
            return null;
        }
        this.g = w1Var;
        a();
        return this.g;
    }

    public final boolean d() {
        o66 o66Var = this.e;
        if (o66Var == null) {
            return false;
        }
        while (true) {
            this.e = o66Var.b();
            o66 o66Var2 = this.e;
            if (o66Var2 == null) {
                return false;
            }
            if (b(o66Var2)) {
                return true;
            }
            o66Var = this.e;
        }
    }

    public final boolean e() {
        while (true) {
            int i2 = this.b;
            if (i2 < 0) {
                return false;
            }
            AtomicReferenceArray atomicReferenceArray = this.d;
            this.b = i2 - 1;
            o66 o66Var = (o66) atomicReferenceArray.get(i2);
            this.e = o66Var;
            if (o66Var != null && (b(o66Var) || d())) {
                return true;
            }
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f != null;
    }

    @Override // java.util.Iterator
    public Object next() {
        return c();
    }

    @Override // java.util.Iterator
    public final void remove() {
        rv.o(this.g != null);
        this.f1088h.remove(this.g.a);
        this.g = null;
    }
}
