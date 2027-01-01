package com.google.common.collect;

import defpackage.rv;
import defpackage.yu4;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class y0 extends s0 {
    public final Comparator c;
    public Object[] d;
    public int[] e;
    public int f;
    public boolean g;

    public y0(Comparator comparator) {
        this.b = false;
        this.a = null;
        comparator.getClass();
        this.c = comparator;
        this.d = new Object[4];
        this.e = new int[4];
    }

    @Override // com.google.common.collect.s0, defpackage.yu4
    public final yu4 a(Object obj) {
        h(1, obj);
        return this;
    }

    @Override // com.google.common.collect.s0
    /* JADX INFO: renamed from: d */
    public final s0 a(Object obj) {
        h(1, obj);
        return this;
    }

    @Override // com.google.common.collect.s0
    public final s0 e(Object[] objArr) {
        for (Object obj : objArr) {
            h(1, obj);
        }
        return this;
    }

    @Override // com.google.common.collect.s0
    public final /* bridge */ /* synthetic */ s0 f(int i2, Object obj) {
        h(i2, obj);
        return this;
    }

    public final void h(int i2, Object obj) {
        obj.getClass();
        rv.k(i2, "occurrences");
        if (i2 == 0) {
            return;
        }
        int i3 = this.f;
        Object[] objArr = this.d;
        if (i3 == objArr.length) {
            j(true);
        } else if (this.g) {
            this.d = Arrays.copyOf(objArr, objArr.length);
        }
        this.g = false;
        Object[] objArr2 = this.d;
        int i4 = this.f;
        objArr2[i4] = obj;
        this.e[i4] = i2;
        this.f = i4 + 1;
    }

    @Override // com.google.common.collect.s0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public final ImmutableSortedMultiset b() {
        int i2;
        j(false);
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i2 = this.f;
            if (i3 >= i2) {
                break;
            }
            int[] iArr = this.e;
            int i5 = iArr[i3];
            if (i5 > 0) {
                Object[] objArr = this.d;
                objArr[i4] = objArr[i3];
                iArr[i4] = i5;
                i4++;
            }
            i3++;
        }
        Arrays.fill(this.d, i4, i2, (Object) null);
        Arrays.fill(this.e, i4, this.f, 0);
        this.f = i4;
        Comparator comparator = this.c;
        if (i4 == 0) {
            return ImmutableSortedMultiset.emptyMultiset(comparator);
        }
        RegularImmutableSortedSet regularImmutableSortedSet = (RegularImmutableSortedSet) ImmutableSortedSet.construct(comparator, i4, this.d);
        long[] jArr = new long[this.f + 1];
        int i6 = 0;
        while (i6 < this.f) {
            int i7 = i6 + 1;
            jArr[i7] = jArr[i6] + ((long) this.e[i6]);
            i6 = i7;
        }
        this.g = true;
        return new RegularImmutableSortedMultiset(regularImmutableSortedSet, jArr, 0, this.f);
    }

    public final void j(boolean z) {
        int i2 = this.f;
        if (i2 == 0) {
            return;
        }
        Object[] objArrCopyOf = Arrays.copyOf(this.d, i2);
        Comparator comparator = this.c;
        Arrays.sort(objArrCopyOf, comparator);
        int i3 = 1;
        for (int i4 = 1; i4 < objArrCopyOf.length; i4++) {
            if (comparator.compare(objArrCopyOf[i3 - 1], objArrCopyOf[i4]) < 0) {
                objArrCopyOf[i3] = objArrCopyOf[i4];
                i3++;
            }
        }
        Arrays.fill(objArrCopyOf, i3, this.f, (Object) null);
        if (z) {
            int i5 = i3 * 4;
            int i6 = this.f;
            if (i5 > i6 * 3) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, com.google.common.primitives.a.e(((long) i6) + ((long) ((i6 / 2) + 1))));
            }
        }
        int[] iArr = new int[objArrCopyOf.length];
        for (int i7 = 0; i7 < this.f; i7++) {
            int iBinarySearch = Arrays.binarySearch(objArrCopyOf, 0, i3, this.d[i7], comparator);
            int i8 = this.e[i7];
            if (i8 >= 0) {
                iArr[iBinarySearch] = iArr[iBinarySearch] + i8;
            } else {
                iArr[iBinarySearch] = ~i8;
            }
        }
        this.d = objArrCopyOf;
        this.e = iArr;
        this.f = i3;
    }
}
