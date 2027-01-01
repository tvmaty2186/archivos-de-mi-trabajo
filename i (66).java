package com.moloco.sdk.internal.publisher.nativead.ui;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.i0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.j0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k0;
import com.newleaf.app.android.victor.R;
import defpackage.al1;
import defpackage.bm6;
import defpackage.hw6;
import defpackage.in7;
import defpackage.kd1;
import defpackage.mk3;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i implements Function2 {
    public final /* synthetic */ d a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ bm6 c;
    public final /* synthetic */ r d;

    public i(d dVar, Function0 function0, bm6 bm6Var, r rVar) {
        this.a = dVar;
        this.b = function0;
        this.c = bm6Var;
        this.d = rVar;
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
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVar = this.a.a;
                long j = kd1.b;
                Function0 function0 = this.b;
                i0 i0Var = new i0(function0, function0, function0);
                androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
                dVar2.O(-1062465295);
                androidx.compose.runtime.internal.a aVarD = h1.d(0L, 0L, 0L, mk3.f3646h, null, kd1.d, in7.B0(dVar2, R.drawable.moloco_twotone_volume_off_24), in7.B0(dVar2, R.drawable.moloco_twotone_volume_up_24), dVar2, 559);
                dVar2.p(false);
                androidx.compose.runtime.internal.a aVar2 = l.a;
                int i2 = k0.a;
                dVar2.O(718660168);
                androidx.compose.runtime.internal.a aVarS = hw6.S(dVar2, 1901828083, new j0(aVar2));
                dVar2.p(false);
                h1.p(aVar, this.c, j, aVarD, null, null, null, null, i0Var, null, null, aVarS, this.d, false, al1Var, 818110848, 9280);
            }
        } else {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVar3 = this.a.a;
            long j2 = kd1.b;
            Function0 function1 = this.b;
            i0 i0Var2 = new i0(function1, function1, function1);
            androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var;
            dVar3.O(-1062465295);
            androidx.compose.runtime.internal.a aVarD2 = h1.d(0L, 0L, 0L, mk3.f3646h, null, kd1.d, in7.B0(dVar3, R.drawable.moloco_twotone_volume_off_24), in7.B0(dVar3, R.drawable.moloco_twotone_volume_up_24), dVar3, 559);
            dVar3.p(false);
            androidx.compose.runtime.internal.a aVar4 = l.a;
            int i3 = k0.a;
            dVar3.O(718660168);
            androidx.compose.runtime.internal.a aVarS2 = hw6.S(dVar3, 1901828083, new j0(aVar4));
            dVar3.p(false);
            h1.p(aVar3, this.c, j2, aVarD2, null, null, null, null, i0Var2, null, null, aVarS2, this.d, false, al1Var, 818110848, 9280);
        }
        return Unit.a;
    }
}
