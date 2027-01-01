package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import defpackage.ir3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ l b;

    public /* synthetic */ k(l lVar, int i2) {
        this.a = i2;
        this.b = lVar;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        int i2 = this.a;
        l lVar = this.b;
        switch (i2) {
            case 0:
                lVar.c();
                break;
            case 1:
                lVar.b();
                break;
            case 2:
                lVar.b();
                break;
            default:
                com.moloco.sdk.internal.publisher.h0 h0Var = lVar.a;
                com.moloco.sdk.internal.publisher.f fVar = h0Var.a.u;
                if (fVar != null) {
                    fVar.invoke();
                }
                com.moloco.sdk.internal.publisher.a aVar = h0Var.b;
                if (aVar != null) {
                    aVar.a();
                }
                break;
        }
        return Unit.a;
    }
}
