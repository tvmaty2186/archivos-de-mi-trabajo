package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import defpackage.ir3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h0 implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ n b;

    public /* synthetic */ h0(n nVar, int i2) {
        this.a = i2;
        this.b = nVar;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.a) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                n nVar = this.b;
                com.facebook.appevents.m.h(nVar, zBooleanValue, nVar.e, nVar.f, null);
                break;
            default:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                n nVar2 = this.b;
                nVar2.j = zBooleanValue2;
                nVar2.n.setImageResource(zBooleanValue2 ? nVar2.c : nVar2.d);
                break;
        }
        return Unit.a;
    }
}
