package com.moloco.sdk.internal;

import defpackage.ir3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d0 implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ s b;

    public /* synthetic */ d0(s sVar, int i2) {
        this.a = i2;
        this.b = sVar;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        int i2 = this.a;
        s sVar = this.b;
        switch (i2) {
            case 0:
                sVar.a = ((Boolean) obj).booleanValue();
                s.b(sVar);
                break;
            default:
                sVar.b = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s) obj;
                s.b(sVar);
                break;
        }
        return Unit.a;
    }
}
