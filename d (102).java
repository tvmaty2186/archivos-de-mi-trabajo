package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ p0 b;

    public /* synthetic */ d(p0 p0Var, int i2) {
        this.a = i2;
        this.b = p0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        p0 p0Var = this.b;
        String str = (String) obj;
        switch (i2) {
            case 0:
                str.getClass();
                p0Var.a("https://cdn-f.adsmoloco.com/moloco-cdn/advertising-policy.html");
                break;
            default:
                str.getClass();
                p0Var.a("https://cdn-f.adsmoloco.com/moloco-cdn/advertising-policy.html");
                break;
        }
        return Unit.a;
    }
}
