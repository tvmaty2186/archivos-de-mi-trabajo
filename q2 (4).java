package com.google.common.collect;

import defpackage.gha;
import defpackage.wq6;
import defpackage.xz8;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class q2 implements Iterator {
    public final /* synthetic */ int a;
    public r2 b;
    public wq6 c;
    public final /* synthetic */ TreeMultiset d;

    public q2(TreeMultiset treeMultiset, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.d = treeMultiset;
                this.b = treeMultiset.lastNode();
                this.c = null;
                break;
            default:
                this.d = treeMultiset;
                this.b = treeMultiset.firstNode();
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.a;
        TreeMultiset treeMultiset = this.d;
        switch (i2) {
            case 0:
                if (this.b != null) {
                    if (!treeMultiset.range.tooHigh(this.b.a)) {
                        return true;
                    }
                    this.b = null;
                }
                return false;
            default:
                if (this.b != null) {
                    if (!treeMultiset.range.tooLow(this.b.a)) {
                        return true;
                    }
                    this.b = null;
                }
                return false;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.a;
        TreeMultiset treeMultiset = this.d;
        switch (i2) {
            case 0:
                if (!hasNext()) {
                    gha.e();
                    return null;
                }
                r2 r2Var = this.b;
                Objects.requireNonNull(r2Var);
                wq6 wq6VarWrapEntry = treeMultiset.wrapEntry(r2Var);
                this.c = wq6VarWrapEntry;
                r2 r2Var2 = this.b.f1091i;
                Objects.requireNonNull(r2Var2);
                if (r2Var2 == treeMultiset.header) {
                    this.b = null;
                } else {
                    r2 r2Var3 = this.b.f1091i;
                    Objects.requireNonNull(r2Var3);
                    this.b = r2Var3;
                }
                return wq6VarWrapEntry;
            default:
                if (!hasNext()) {
                    gha.e();
                    return null;
                }
                Objects.requireNonNull(this.b);
                wq6 wq6VarWrapEntry2 = treeMultiset.wrapEntry(this.b);
                this.c = wq6VarWrapEntry2;
                r2 r2Var4 = this.b.f1090h;
                Objects.requireNonNull(r2Var4);
                if (r2Var4 == treeMultiset.header) {
                    this.b = null;
                } else {
                    r2 r2Var5 = this.b.f1090h;
                    Objects.requireNonNull(r2Var5);
                    this.b = r2Var5;
                }
                return wq6VarWrapEntry2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i2 = this.a;
        TreeMultiset treeMultiset = this.d;
        switch (i2) {
            case 0:
                xz8.s("no calls to next() since the last call to remove()", this.c != null);
                treeMultiset.setCount(this.c.getElement(), 0);
                this.c = null;
                break;
            default:
                xz8.s("no calls to next() since the last call to remove()", this.c != null);
                treeMultiset.setCount(this.c.getElement(), 0);
                this.c = null;
                break;
        }
    }
}
