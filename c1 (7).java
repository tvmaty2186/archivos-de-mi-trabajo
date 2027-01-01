package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c;
import defpackage.a54;
import defpackage.al1;
import defpackage.ck6;
import defpackage.hw6;
import defpackage.kj;
import defpackage.pr0;
import defpackage.qhc;
import defpackage.wi7;
import defpackage.yk7;
import defpackage.zg9;
import defpackage.zk1;
import defpackage.zl6;
import defpackage.zr6;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class c1 implements a54 {
    public final /* synthetic */ kj a;
    public final /* synthetic */ wi7 b;
    public final /* synthetic */ androidx.compose.ui.graphics.painter.a c;
    public final /* synthetic */ androidx.compose.ui.graphics.painter.a d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ zg9 f1834h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f1835i;

    public c1(kj kjVar, wi7 wi7Var, androidx.compose.ui.graphics.painter.a aVar, androidx.compose.ui.graphics.painter.a aVar2, long j, long j2, long j3, zg9 zg9Var, long j4) {
        this.a = kjVar;
        this.b = wi7Var;
        this.c = aVar;
        this.d = aVar2;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.f1834h = zg9Var;
        this.f1835i = j4;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    @Override // defpackage.a54
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        int i2;
        androidx.compose.runtime.d dVar;
        Object objF;
        pr0 pr0Var = (pr0) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Function2 function2 = (Function2) obj4;
        Function1 function1 = (Function1) obj5;
        al1 al1Var = (al1) obj6;
        int iIntValue = ((Number) obj7).intValue();
        pr0Var.getClass();
        function2.getClass();
        function1.getClass();
        if ((iIntValue & 6) == 0) {
            i2 = (((androidx.compose.runtime.d) al1Var).e(pr0Var) ? 4 : 2) | iIntValue;
        } else {
            i2 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).f(zBooleanValue) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).f(zBooleanValue2) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).e(function2) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        }
        if ((iIntValue & 24576) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).e(function1) ? 16384 : 8192;
        }
        if ((74899 & i2) == 74898) {
            androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
            if (dVar2.x()) {
                dVar2.J();
            } else {
                dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(-1304207447);
                objF = dVar.F();
                if (objF == zk1.a) {
                    a$a$c$a a_a_c_a = a$a$c$a.MUTE;
                    a_a_c_a.getClass();
                    objF = androidx.compose.runtime.e.f(new c(a_a_c_a, new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f(0.0f, 0.0f), new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.g(0.0f, 0.0f)), ck6.e);
                    dVar.V(objF);
                }
                dVar.p(false);
                androidx.compose.animation.b.b(zBooleanValue, yk7.P(qhc.w(pr0.a(zl6.a, this.a)), this.b), null, null, null, hw6.S(dVar, -2071462974, new b1(zBooleanValue2, this.c, this.d, (zr6) objF, function2, function1, zBooleanValue, this.e, this.f, this.g, this.f1834h, this.f1835i)), dVar, ((i2 >> 3) & 14) | 196608, 28);
            }
        } else {
            dVar = (androidx.compose.runtime.d) al1Var;
            dVar.O(-1304207447);
            objF = dVar.F();
            if (objF == zk1.a) {
                a$a$c$a a_a_c_a2 = a$a$c$a.MUTE;
                a_a_c_a2.getClass();
                objF = androidx.compose.runtime.e.f(new c(a_a_c_a2, new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f(0.0f, 0.0f), new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.g(0.0f, 0.0f)), ck6.e);
                dVar.V(objF);
            }
            dVar.p(false);
            androidx.compose.animation.b.b(zBooleanValue, yk7.P(qhc.w(pr0.a(zl6.a, this.a)), this.b), null, null, null, hw6.S(dVar, -2071462974, new b1(zBooleanValue2, this.c, this.d, (zr6) objF, function2, function1, zBooleanValue, this.e, this.f, this.g, this.f1834h, this.f1835i)), dVar, ((i2 >> 3) & 14) | 196608, 28);
        }
        return Unit.a;
    }
}
