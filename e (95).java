package com.moloco.sdk.internal.publisher;

import defpackage.cv9;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ g b;

    public /* synthetic */ e(g gVar, int i2) {
        this.a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        cv9 cv9VarK;
        int i2 = this.a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                return (com.moloco.sdk.internal.ortb.model.i) gVar.a.f1666h.b;
            case 1:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q qVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.q) gVar.a.f1666h.a;
                if (qVar == null || (cv9VarK = qVar.k()) == null) {
                    return null;
                }
                return (Boolean) ((kotlinx.coroutines.flow.f0) cv9VarK).getValue();
            default:
                return gVar.a.c();
        }
    }
}
