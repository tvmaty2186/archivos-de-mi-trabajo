package com.moloco.sdk.internal.publisher.nativead.ui;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r;
import defpackage.al1;
import defpackage.bm6;
import defpackage.hw6;
import defpackage.u44;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j implements u44 {
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b a;
    public final /* synthetic */ d b;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ r d;

    public j(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar, d dVar, Function0 function0, r rVar) {
        this.a = bVar;
        this.b = dVar;
        this.c = function0;
        this.d = rVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        bm6 bm6Var = (bm6) obj;
        al1 al1Var = (al1) obj2;
        int iIntValue = ((Number) obj3).intValue();
        bm6Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((androidx.compose.runtime.d) al1Var).e(bm6Var) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18) {
            androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
            if (dVar.x()) {
                dVar.J();
            } else {
                this.a.b(hw6.S(al1Var, 1035844210, new i(this.b, this.c, bm6Var, this.d)), al1Var, 6);
            }
        } else {
            this.a.b(hw6.S(al1Var, 1035844210, new i(this.b, this.c, bm6Var, this.d)), al1Var, 6);
        }
        return Unit.a;
    }
}
