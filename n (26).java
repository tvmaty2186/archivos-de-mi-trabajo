package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import defpackage.av9;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class n implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ av9 b;

    public /* synthetic */ n(av9 av9Var, int i2) {
        this.a = i2;
        this.b = av9Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        av9 av9Var = this.b;
        switch (i2) {
            case 0:
                return Integer.valueOf(e.b.a(av9Var));
            default:
                return w.a.a(av9Var);
        }
    }
}
