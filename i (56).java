package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import defpackage.al1;
import defpackage.m19;
import defpackage.u44;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i implements u44 {
    public final /* synthetic */ boolean a;

    public i(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0032  */
    /* JADX WARN: Code duplicated, block: B:6:0x0023  */
    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str;
        al1 al1Var = (al1) obj2;
        int iIntValue = ((Number) obj3).intValue();
        ((m19) obj).getClass();
        if ((iIntValue & 17) == 16) {
            androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
            if (dVar.x()) {
                dVar.J();
            } else {
                if (this.a) {
                    str = "Pause";
                } else {
                    str = "Play";
                }
                androidx.compose.material.i.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, al1Var, 0, 0, 65534);
            }
        } else {
            if (this.a) {
                str = "Pause";
            } else {
                str = "Play";
            }
            androidx.compose.material.i.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, null, null, al1Var, 0, 0, 65534);
        }
        return Unit.a;
    }
}
