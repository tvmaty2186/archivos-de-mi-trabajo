package com.moloco.sdk.internal.publisher;

import defpackage.d33;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class y implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ n b;

    public /* synthetic */ y(n nVar, int i2) {
        this.a = i2;
        this.b = nVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        n nVar = this.b;
        switch (i2) {
            case 0:
                com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) obj;
                int i3 = n.z;
                cVar.getClass();
                nVar.u.a(cVar);
                return Unit.a;
            default:
                ((Long) obj).getClass();
                return new d33(nVar.f1669i.a());
        }
    }
}
