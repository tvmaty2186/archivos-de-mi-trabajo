package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import defpackage.al1;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i0 implements Function2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;

    public i0(String str, long j, long j2) {
        this.a = str;
        this.b = j;
        this.c = j2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0022  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        al1 al1Var = (al1) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
            if (dVar.x()) {
                dVar.J();
            } else {
                androidx.compose.material.i.b(this.a, new androidx.compose.foundation.layout.h(androidx.compose.ui.platform.i.a), this.b, this.c, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, al1Var, 48, 0, 65520);
            }
        } else {
            androidx.compose.material.i.b(this.a, new androidx.compose.foundation.layout.h(androidx.compose.ui.platform.i.a), this.b, this.c, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, al1Var, 48, 0, 65520);
        }
        return Unit.a;
    }
}
