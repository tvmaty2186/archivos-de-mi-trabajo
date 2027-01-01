package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import defpackage.as6;
import defpackage.ir3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ as6 b;

    public /* synthetic */ n(as6 as6Var, int i2) {
        this.a = i2;
        this.b = as6Var;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.a) {
            case 0:
                ((f0) this.b).j(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                break;
            default:
                ((f0) this.b).j(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                break;
        }
        return Unit.a;
    }
}
