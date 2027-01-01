package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import defpackage.pu7;
import defpackage.sf3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ sf3 b;
    public final /* synthetic */ pu7 c;

    public /* synthetic */ a(sf3 sf3Var, pu7 pu7Var, int i2) {
        this.a = i2;
        this.b = sf3Var;
        this.c = pu7Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        pu7 pu7Var = this.c;
        sf3 sf3Var = this.b;
        switch (i2) {
            case 0:
                sf3Var.D((b) pu7Var);
                break;
            default:
                sf3Var.D((g) pu7Var);
                break;
        }
        return Unit.a;
    }
}
