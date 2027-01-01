package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import defpackage.al1;
import defpackage.m19;
import defpackage.u44;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n0 implements u44 {
    public final /* synthetic */ String a;
    public final /* synthetic */ long b;

    public n0(String str, long j) {
        this.a = str;
        this.b = j;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0029  */
    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        al1 al1Var = (al1) obj2;
        int iIntValue = ((Number) obj3).intValue();
        ((m19) obj).getClass();
        if ((iIntValue & 17) == 16) {
            androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
            if (dVar.x()) {
                dVar.J();
            } else {
                androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
                dVar2.O(-1632146269);
                dVar2.p(false);
                androidx.compose.material.i.b(this.a, null, this.b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, null, null, dVar2, 0, 3072, 57338);
            }
        } else {
            androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var;
            dVar3.O(-1632146269);
            dVar3.p(false);
            androidx.compose.material.i.b(this.a, null, this.b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, null, null, dVar3, 0, 3072, 57338);
        }
        return Unit.a;
    }
}
