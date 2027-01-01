package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import defpackage.ir3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class s0 implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ w b;

    public /* synthetic */ s0(w wVar, int i2) {
        this.a = i2;
        this.b = wVar;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        int i2 = this.a;
        w wVar = this.b;
        switch (i2) {
            case 0:
                wVar.k = ((Boolean) obj).booleanValue();
                w.a(wVar);
                break;
            default:
                wVar.l = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) obj;
                w.a(wVar);
                break;
        }
        return Unit.a;
    }
}
