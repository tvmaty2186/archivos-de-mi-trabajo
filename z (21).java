package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class z implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ n b;

    public /* synthetic */ z(n nVar, int i2) {
        this.a = i2;
        this.b = nVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        n nVar = this.b;
        switch (i2) {
            case 0:
                return nVar.t.b;
            case 1:
                return nVar.t.c;
            case 2:
                C c = nVar.t.a;
                if (c != null) {
                    return c.getCreativeType();
                }
                return null;
            default:
                C c2 = nVar.t.a;
                if (c2 != null) {
                    return c2.getCreativeType();
                }
                return null;
        }
    }
}
