package com.google.common.collect;

import defpackage.q44;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l2 implements q44 {
    public final /* synthetic */ int a;
    public final /* synthetic */ k2 b;

    public /* synthetic */ l2(k2 k2Var, int i2) {
        this.a = i2;
        this.b = k2Var;
    }

    @Override // defpackage.q44
    public final Object apply(Object obj) {
        int i2 = this.a;
        k2 k2Var = this.b;
        switch (i2) {
            case 0:
                return ((m2) k2Var.d).d.column(obj);
            default:
                return ((o2) k2Var.d).d.row(obj);
        }
    }
}
