package com.moloco.sdk.internal.publisher;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f0 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ i0 b;

    public /* synthetic */ f0(i0 i0Var, int i2) {
        this.a = i2;
        this.b = i0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        i0 i0Var = this.b;
        switch (i2) {
            case 0:
                return i0Var.c();
            case 1:
                return w.g.a(i0Var);
            case 2:
                return w.g.b(i0Var);
            default:
                return w.g.c(i0Var);
        }
    }
}
