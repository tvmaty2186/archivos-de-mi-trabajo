package defpackage;

import com.google.common.collect.ImmutableSortedSet;
import com.google.common.collect.w0;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class wv4 extends w0 {
    public final Comparator f;

    public wv4(Comparator comparator) {
        super(4);
        comparator.getClass();
        this.f = comparator;
    }

    @Override // com.google.common.collect.w0, defpackage.yu4
    public final yu4 a(Object obj) {
        super.a(obj);
        return this;
    }

    @Override // com.google.common.collect.w0
    /* JADX INFO: renamed from: h */
    public final w0 a(Object obj) {
        super.a(obj);
        return this;
    }

    @Override // com.google.common.collect.w0
    public final w0 i(Object[] objArr) {
        throw null;
    }

    @Override // com.google.common.collect.w0
    public final w0 j(Iterable iterable) {
        throw null;
    }

    @Override // com.google.common.collect.w0
    public final w0 k(Iterator it) {
        throw null;
    }

    @Override // com.google.common.collect.w0
    public final w0 m(w0 w0Var) {
        super.m(w0Var);
        return this;
    }

    public final void n(Object... objArr) {
        super.i(objArr);
    }

    public final void o(Object obj) {
        super.a(obj);
    }

    public final void p(Iterator it) {
        super.k(it);
    }

    @Override // com.google.common.collect.w0
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final ImmutableSortedSet b() {
        ImmutableSortedSet immutableSortedSetConstruct = ImmutableSortedSet.construct(this.f, this.b, this.a);
        this.b = immutableSortedSetConstruct.size();
        this.c = true;
        return immutableSortedSetConstruct;
    }

    public final void r(wv4 wv4Var) {
        super.m(wv4Var);
    }
}
