package com.google.common.collect;

import defpackage.gha;
import defpackage.rv;
import defpackage.yu4;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class x0 extends m0 {
    public transient Object[] d;
    public transient Object[] e;
    public final Comparator f;

    public x0(Comparator comparator) {
        super(4);
        comparator.getClass();
        this.f = comparator;
        this.d = new Object[4];
        this.e = new Object[4];
    }

    @Override // com.google.common.collect.m0
    public final ImmutableMap b() {
        throw new UnsupportedOperationException("ImmutableSortedMap.Builder does not yet implement buildKeepingLast()");
    }

    @Override // com.google.common.collect.m0
    public final m0 f(Object obj, Object obj2) {
        int i2 = this.b + 1;
        Object[] objArr = this.d;
        if (i2 > objArr.length) {
            int iC = yu4.c(objArr.length, i2);
            this.d = Arrays.copyOf(this.d, iC);
            this.e = Arrays.copyOf(this.e, iC);
        }
        rv.j(obj, obj2);
        Object[] objArr2 = this.d;
        int i3 = this.b;
        objArr2[i3] = obj;
        this.e[i3] = obj2;
        this.b = i3 + 1;
        return this;
    }

    @Override // com.google.common.collect.m0
    public final m0 g(Iterable iterable) {
        super.g(iterable);
        return this;
    }

    @Override // com.google.common.collect.m0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final ImmutableSortedMap c() {
        int i2 = this.b;
        Comparator comparator = this.f;
        if (i2 == 0) {
            return ImmutableSortedMap.emptyMap(comparator);
        }
        Object[] objArr = this.d;
        if (i2 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = this.e[0];
            Objects.requireNonNull(obj2);
            return ImmutableSortedMap.of(comparator, obj, obj2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, i2);
        Arrays.sort(objArrCopyOf, comparator);
        Object[] objArr2 = new Object[this.b];
        for (int i3 = 0; i3 < this.b; i3++) {
            if (i3 > 0) {
                int i4 = i3 - 1;
                if (comparator.compare(objArrCopyOf[i4], objArrCopyOf[i3]) == 0) {
                    StringBuilder sb = new StringBuilder("keys required to be distinct but compared as equal: ");
                    sb.append(objArrCopyOf[i4]);
                    gha.p(sb, " and ", objArrCopyOf[i3]);
                    return null;
                }
            }
            Object obj3 = this.d[i3];
            Objects.requireNonNull(obj3);
            int iBinarySearch = Arrays.binarySearch(objArrCopyOf, obj3, comparator);
            Object obj4 = this.e[i3];
            Objects.requireNonNull(obj4);
            objArr2[iBinarySearch] = obj4;
        }
        return new ImmutableSortedMap(new RegularImmutableSortedSet(ImmutableList.asImmutableList(objArrCopyOf), comparator), ImmutableList.asImmutableList(objArr2));
    }
}
