package com.google.common.collect;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends m0 {
    @Override // com.google.common.collect.m0
    public final ImmutableMap b() {
        throw new UnsupportedOperationException("Not supported for bimaps");
    }

    @Override // com.google.common.collect.m0
    public final m0 d(m0 m0Var) {
        super.d(m0Var);
        return this;
    }

    @Override // com.google.common.collect.m0
    public final m0 f(Object obj, Object obj2) {
        super.f(obj, obj2);
        return this;
    }

    @Override // com.google.common.collect.m0
    public final m0 g(Iterable iterable) {
        super.g(iterable);
        return this;
    }

    @Override // com.google.common.collect.m0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final ImmutableBiMap c() {
        return this.b == 0 ? ImmutableBiMap.of() : new RegularImmutableBiMap(this.a, this.b);
    }

    public final void j(l0 l0Var) {
        super.d(l0Var);
    }

    public final void k(Object obj, Object obj2) {
        super.f(obj, obj2);
    }

    public final void l(Iterable iterable) {
        super.g(iterable);
    }
}
