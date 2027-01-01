package com.google.common.collect;

import defpackage.l8c;
import defpackage.xu4;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class w0 extends xu4 {
    public Object[] d;
    public int e;

    public w0(int i2) {
        super(i2);
        this.d = new Object[ImmutableSet.chooseTableSize(i2)];
    }

    @Override // defpackage.yu4
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public w0 a(Object obj) {
        obj.getClass();
        if (this.d != null) {
            int iChooseTableSize = ImmutableSet.chooseTableSize(this.b);
            Object[] objArr = this.d;
            if (iChooseTableSize <= objArr.length) {
                int length = objArr.length - 1;
                int iHashCode = obj.hashCode();
                int iV = l8c.v(iHashCode);
                while (true) {
                    int i2 = iV & length;
                    Object[] objArr2 = this.d;
                    Object obj2 = objArr2[i2];
                    if (obj2 == null) {
                        objArr2[i2] = obj;
                        this.e += iHashCode;
                        d(obj);
                        return this;
                    }
                    if (obj2.equals(obj)) {
                        return this;
                    }
                    iV = i2 + 1;
                }
            }
        }
        this.d = null;
        d(obj);
        return this;
    }

    public w0 i(Object... objArr) {
        if (this.d == null) {
            e(objArr.length, objArr);
            return this;
        }
        for (Object obj : objArr) {
            a(obj);
        }
        return this;
    }

    public w0 j(Iterable iterable) {
        iterable.getClass();
        if (this.d == null) {
            f(iterable);
            return this;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
        return this;
    }

    public w0 k(Iterator it) {
        it.getClass();
        while (it.hasNext()) {
            a(it.next());
        }
        return this;
    }

    @Override // defpackage.yu4
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public ImmutableSet b() {
        ImmutableSet immutableSetConstruct;
        int i2 = this.b;
        if (i2 == 0) {
            return ImmutableSet.of();
        }
        if (i2 == 1) {
            Object obj = this.a[0];
            Objects.requireNonNull(obj);
            return ImmutableSet.of(obj);
        }
        if (this.d == null || ImmutableSet.chooseTableSize(i2) != this.d.length) {
            immutableSetConstruct = ImmutableSet.construct(this.b, this.a);
            this.b = immutableSetConstruct.size();
        } else {
            boolean zShouldTrim = ImmutableSet.shouldTrim(this.b, this.a.length);
            Object[] objArrCopyOf = this.a;
            if (zShouldTrim) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, this.b);
            }
            int i3 = this.e;
            Object[] objArr = this.d;
            immutableSetConstruct = new RegularImmutableSet(objArrCopyOf, i3, objArr, objArr.length - 1, this.b);
        }
        this.c = true;
        this.d = null;
        return immutableSetConstruct;
    }

    public w0 m(w0 w0Var) {
        if (this.d == null) {
            e(w0Var.b, w0Var.a);
            return this;
        }
        for (int i2 = 0; i2 < w0Var.b; i2++) {
            Object obj = w0Var.a[i2];
            Objects.requireNonNull(obj);
            a(obj);
        }
        return this;
    }

    public w0() {
        super(4);
    }
}
