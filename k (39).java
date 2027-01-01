package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import defpackage.al1;
import defpackage.dpa;
import defpackage.hw6;
import defpackage.i44;
import defpackage.kj;
import defpackage.pr0;
import defpackage.qhc;
import defpackage.wi7;
import defpackage.yk7;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k implements i44 {
    public final /* synthetic */ kj a;
    public final /* synthetic */ wi7 b;
    public final /* synthetic */ a$a$c$a c;
    public final /* synthetic */ x d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.moloco.sdk.internal.ortb.model.i0 f1773h;

    public k(kj kjVar, wi7 wi7Var, a$a$c$a a_a_c_a, x xVar, long j, long j2, long j3, com.moloco.sdk.internal.ortb.model.i0 i0Var) {
        this.a = kjVar;
        this.b = wi7Var;
        this.c = a_a_c_a;
        this.d = xVar;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.f1773h = i0Var;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x0115  */
    @Override // defpackage.i44
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11) {
        int i2;
        pr0 pr0Var = (pr0) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
        Function0 function0 = (Function0) obj4;
        Function1 function1 = (Function1) obj5;
        boolean zBooleanValue3 = ((Boolean) obj6).booleanValue();
        int i3 = ((dpa) obj7).a;
        int i4 = ((dpa) obj8).a;
        Function0 function2 = (Function0) obj9;
        al1 al1Var = (al1) obj10;
        int iIntValue = ((Number) obj11).intValue();
        pr0Var.getClass();
        function0.getClass();
        function1.getClass();
        function2.getClass();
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
            i2 |= ((androidx.compose.runtime.d) al1Var).e(function0) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        }
        if ((iIntValue & 24576) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).e(function1) ? 16384 : 8192;
        }
        if ((iIntValue & 196608) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).f(zBooleanValue3) ? 131072 : 65536;
        }
        if ((1572864 & iIntValue) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).c(i3) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & iIntValue) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).c(i4) ? 8388608 : 4194304;
        }
        if ((iIntValue & 100663296) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).e(function2) ? 67108864 : 33554432;
        }
        if ((306783379 & i2) == 306783378) {
            androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
            if (dVar.x()) {
                dVar.J();
            } else {
                androidx.compose.animation.b.b(zBooleanValue2, yk7.P(qhc.w(pr0.a(zl6.a, this.a)), this.b), null, null, null, hw6.S(al1Var, 762064671, new j(this.c, function1, zBooleanValue, this.d, zBooleanValue3, i3, i4, function0, this.e, this.f, this.g, this.f1773h, function2)), al1Var, ((i2 >> 6) & 14) | 196608, 28);
            }
        } else {
            androidx.compose.animation.b.b(zBooleanValue2, yk7.P(qhc.w(pr0.a(zl6.a, this.a)), this.b), null, null, null, hw6.S(al1Var, 762064671, new j(this.c, function1, zBooleanValue, this.d, zBooleanValue3, i3, i4, function0, this.e, this.f, this.g, this.f1773h, function2)), al1Var, ((i2 >> 6) & 14) | 196608, 28);
        }
        return Unit.a;
    }
}
