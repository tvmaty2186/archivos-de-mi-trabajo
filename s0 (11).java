package com.google.common.collect;

import defpackage.ob7;
import defpackage.xz8;
import defpackage.yu4;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class s0 extends yu4 {
    public ob7 a;
    public boolean b = false;

    public s0(int i2) {
        this.a = new ob7(i2, 0);
    }

    @Override // defpackage.yu4
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public s0 a(Object obj) {
        return f(1, obj);
    }

    public s0 e(Object... objArr) {
        for (Object obj : objArr) {
            a(obj);
        }
        return this;
    }

    public s0 f(int i2, Object obj) {
        Objects.requireNonNull(this.a);
        if (i2 == 0) {
            return this;
        }
        if (this.b) {
            ob7 ob7Var = this.a;
            ob7 ob7Var2 = new ob7();
            ob7Var2.g(ob7Var.c);
            for (int iC = ob7Var.c(); iC != -1; iC = ob7Var.j(iC)) {
                xz8.m(iC, ob7Var.c);
                ob7Var2.l(ob7Var.e(iC), ob7Var.a[iC]);
            }
            this.a = ob7Var2;
        }
        this.b = false;
        obj.getClass();
        ob7 ob7Var3 = this.a;
        ob7Var3.l(ob7Var3.d(obj) + i2, obj);
        return this;
    }

    @Override // defpackage.yu4
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ImmutableMultiset b() {
        Objects.requireNonNull(this.a);
        if (this.a.c == 0) {
            return ImmutableMultiset.of();
        }
        this.b = true;
        return new RegularImmutableMultiset(this.a);
    }
}
