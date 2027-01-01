package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import defpackage.al1;
import defpackage.aw9;
import defpackage.de1;
import defpackage.in7;
import defpackage.kd1;
import defpackage.to8;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class d {
    public static final de1 a;
    public static final de1 b;

    static {
        long j = a.a;
        long j2 = kd1.d;
        aw9 aw9Var = androidx.compose.material.b.a;
        long jC = in7.c(4279374354L);
        long jC2 = in7.c(4279374354L);
        long jC3 = in7.c(4291782265L);
        long j3 = kd1.b;
        a = new de1(j, j, j2, j2, jC, jC2, jC3, j3, j3, j2, j2, j3, false);
        b = androidx.compose.material.b.c(j, j, j2, 4088);
    }

    public static final void a(final boolean z, androidx.compose.runtime.internal.a aVar, al1 al1Var, final int i2) {
        final androidx.compose.runtime.internal.a aVar2;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(156854067);
        if (((i2 | 2) & 19) == 18 && dVar.x()) {
            dVar.J();
            aVar2 = aVar;
        } else {
            dVar.L();
            if ((i2 & 1) == 0 || dVar.w()) {
                z = (((Configuration) dVar.j(AndroidCompositionLocals_androidKt.a)).uiMode & 48) == 32;
            } else {
                dVar.J();
            }
            dVar.q();
            aVar2 = aVar;
            androidx.compose.material.a.b(z ? a : b, e.a, b.a, aVar2, dVar, 3504, 0);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2(z, aVar2, i2) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.c
                public final /* synthetic */ boolean a;
                public final /* synthetic */ androidx.compose.runtime.internal.a b;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    d.a(this.a, this.b, (al1) obj, 49);
                    return Unit.a;
                }
            };
        }
    }
}
