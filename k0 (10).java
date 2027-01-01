package com.moloco.sdk.internal;

import androidx.compose.ui.unit.LayoutDirection;
import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.al1;
import defpackage.bm6;
import defpackage.d94;
import defpackage.in7;
import defpackage.j7b;
import defpackage.js1;
import defpackage.jx6;
import defpackage.la6;
import defpackage.lb0;
import defpackage.mz8;
import defpackage.pv3;
import defpackage.sa2;
import defpackage.to8;
import defpackage.uu3;
import defpackage.v09;
import defpackage.v10;
import defpackage.w09;
import defpackage.w34;
import defpackage.wp1;
import defpackage.xe2;
import defpackage.xk1;
import defpackage.yz0;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class k0 {
    public static final long a = in7.c(4278354171L);

    public static final void a(final bm6 bm6Var, final String str, final String str2, final long j, final long j2, final Function0 function0, al1 al1Var, final int i2) {
        int i3;
        androidx.compose.runtime.d dVar;
        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
        dVar2.P(2035340272);
        if ((i2 & 6) == 0) {
            i3 = (dVar2.e(bm6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= dVar2.e(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= dVar2.e(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= dVar2.d(j) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= dVar2.d(j2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= dVar2.e(function0) ? 131072 : 65536;
        }
        if ((74899 & i3) == 74898 && dVar2.x()) {
            dVar2.J();
            dVar = dVar2;
        } else {
            v09 v09VarA = w09.a(4.0f);
            bm6 bm6VarF = androidx.compose.foundation.a.f(androidx.compose.animation.b.e(lb0.f(jx6.i(androidx.compose.foundation.layout.m.f(bm6Var, 164.0f), v09VarA), j2, sa2.f4106h)), new mz8(0), function0, 1);
            dVar2.O(693286680);
            la6 la6VarA = androidx.compose.foundation.layout.l.a(androidx.compose.foundation.layout.a.c, dVar2);
            dVar2.O(-1323940314);
            xe2 xe2Var = (xe2) dVar2.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection = (LayoutDirection) dVar2.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar = (j7b) dVar2.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            int i4 = i3;
            Function0 function1 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(bm6VarF);
            dVar2.Q();
            if (dVar2.O) {
                dVar2.k(function1);
            } else {
                dVar2.Y();
            }
            dVar2.x = false;
            d94.O(dVar2, la6VarA, androidx.compose.ui.node.a.e);
            d94.O(dVar2, xe2Var, androidx.compose.ui.node.a.d);
            d94.O(dVar2, layoutDirection, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA, js1.e(dVar2, j7bVar, androidx.compose.ui.node.a.g, dVar2), dVar2, 2058660585);
            dVar2.O(-678309503);
            dVar2.O(-118836883);
            if (str != null) {
                w34.c(dVar2, androidx.compose.foundation.layout.m.e());
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.r.b(str, wp1.b, jx6.i(androidx.compose.foundation.layout.m.c(zl6.a, 36.0f), v09VarA), dVar2, ((i4 >> 3) & 14) | 48);
            }
            dVar2.p(false);
            androidx.compose.material.i.b(str2, new androidx.compose.foundation.layout.i(15.0f, 12.0f, 15.0f, 12.0f, androidx.compose.ui.platform.i.a), j, 0L, null, pv3.f, uu3.a, 0L, null, null, 0L, 0, false, 1, null, null, dVar2, ((i4 >> 6) & 14) | 196656 | ((i4 >> 3) & 896), 3072, 57240);
            dVar = dVar2;
            yz0.m(dVar, false, false, true, false);
            dVar.p(false);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.internal.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    k0.a(bm6Var, str, str2, j, j2, function0, (al1) obj, i2 | 1);
                    return Unit.a;
                }
            };
        }
    }
}
