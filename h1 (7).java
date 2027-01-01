package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import androidx.compose.ui.layout.c;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.protobuf.GeneratedMessageLite;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.moloco.sdk.w6;
import com.moloco.sdk.x6;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.newleaf.app.android.victor.R;
import defpackage.a54;
import defpackage.abc;
import defpackage.al1;
import defpackage.as6;
import defpackage.aw9;
import defpackage.b46;
import defpackage.bm6;
import defpackage.bxb;
import defpackage.ck6;
import defpackage.d94;
import defpackage.de1;
import defpackage.dpa;
import defpackage.ds5;
import defpackage.ee1;
import defpackage.gr3;
import defpackage.gz9;
import defpackage.h03;
import defpackage.h44;
import defpackage.h98;
import defpackage.hw6;
import defpackage.hya;
import defpackage.i28;
import defpackage.i44;
import defpackage.in7;
import defpackage.j05;
import defpackage.j2b;
import defpackage.j7b;
import defpackage.js1;
import defpackage.kd1;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.la6;
import defpackage.lb0;
import defpackage.le1;
import defpackage.lu0;
import defpackage.m55;
import defpackage.mk3;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pr0;
import defpackage.qr5;
import defpackage.sa2;
import defpackage.t3b;
import defpackage.to8;
import defpackage.u44;
import defpackage.uj0;
import defpackage.v09;
import defpackage.v10;
import defpackage.vc7;
import defpackage.w09;
import defpackage.w34;
import defpackage.wp1;
import defpackage.ws1;
import defpackage.xe2;
import defpackage.xi7;
import defpackage.xk1;
import defpackage.xx;
import defpackage.y44;
import defpackage.ye7;
import defpackage.yg4;
import defpackage.yk7;
import defpackage.yz0;
import defpackage.z44;
import defpackage.z8a;
import defpackage.zk1;
import defpackage.zl6;
import defpackage.zr6;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class h1 {
    public static float a(int i2) {
        return i2 / Resources.getSystem().getDisplayMetrics().density;
    }

    public static final int b(int i2) {
        return (int) (i2 * Resources.getSystem().getDisplayMetrics().density);
    }

    public static final ImageView c(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r rVar) {
        context.getClass();
        rVar.getClass();
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        float f = context.getResources().getDisplayMetrics().density;
        imageView.setLayoutParams(new ViewGroup.LayoutParams((int) (rVar.b * f), (int) (rVar.c * f)));
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.r.a(imageView, rVar.a);
        return imageView;
    }

    public static final androidx.compose.runtime.internal.a d(long j, long j2, long j3, uj0 uj0Var, xi7 xi7Var, long j4, androidx.compose.ui.graphics.painter.a aVar, androidx.compose.ui.graphics.painter.a aVar2, al1 al1Var, int i2) {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(447650301);
        long j5 = (i2 & 1) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.b : j;
        long j6 = (i2 & 2) != 0 ? j5 : j2;
        v09 v09Var = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.d;
        long j7 = (i2 & 8) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.c : j3;
        uj0 uj0Var2 = (i2 & 16) != 0 ? mk3.f3646h : uj0Var;
        xi7 xi7Var2 = (i2 & 32) != 0 ? new xi7(4.0f, 4.0f, 4.0f, 4.0f) : xi7Var;
        long jB = (i2 & 64) != 0 ? ((de1) dVar.j(androidx.compose.material.b.a)).b() : j4;
        androidx.compose.runtime.internal.a aVarS = hw6.S(dVar, -545982054, new c1(uj0Var2, xi7Var2, (i2 & 128) != 0 ? in7.B0(dVar, R.drawable.ic_round_volume_off_24) : aVar, (i2 & 256) != 0 ? in7.B0(dVar, R.drawable.ic_round_volume_up_24) : aVar2, jB, j5, j6, v09Var, j7));
        dVar.p(false);
        return aVarS;
    }

    public static final androidx.compose.runtime.internal.a e(uj0 uj0Var, xi7 xi7Var, long j, al1 al1Var, int i2) {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(716005120);
        if ((i2 & 1) != 0) {
            uj0Var = mk3.o;
        }
        if ((i2 & 2) != 0) {
            xi7Var = new xi7(0.0f, 0.0f, 0.0f, 0.0f);
        }
        if ((i2 & 4) != 0) {
            j = ((de1) dVar.j(androidx.compose.material.b.a)).b();
        }
        androidx.compose.runtime.internal.a aVarS = hw6.S(dVar, 1967084142, new e1(uj0Var, xi7Var, j));
        dVar.p(false);
        return aVarS;
    }

    public static final x6 f(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f fVar) {
        fVar.getClass();
        w6 w6VarD = x6.d();
        w6VarD.a(fVar.a);
        w6VarD.b(fVar.b);
        GeneratedMessageLite generatedMessageLiteBuild = w6VarD.build();
        generatedMessageLiteBuild.getClass();
        return (x6) generatedMessageLiteBuild;
    }

    public static final com.moloco.sdk.acm.d g(com.moloco.sdk.acm.d dVar, Function0 function0) {
        String strJ = j(function0);
        if (strJ != null) {
            dVar.a(com.moloco.sdk.internal.client_metrics_data.d.CreativeType.c(), strJ);
        }
        return dVar;
    }

    public static final k h(Context context, gr3 gr3Var) {
        context.getClass();
        gr3Var.getClass();
        return new k(context, gr3Var, 8388691, context.getResources().getDimensionPixelSize(R.dimen.moloco_default_ad_button_padding));
    }

    public static w0 i(qr5 qr5Var, u44 u44Var, u44 u44Var2, com.moloco.sdk.internal.publisher.nativead.ui.k kVar, Function2 function2, v0 v0Var, i0 i0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar, boolean z, com.moloco.sdk.internal.publisher.nativead.ui.e.c cVar, int i2) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar2;
        qr5 qr5Var2 = (i2 & 1) != 0 ? null : qr5Var;
        com.moloco.sdk.internal.publisher.nativead.ui.k kVar2 = (i2 & 16) != 0 ? null : kVar;
        if ((i2 & 256) != 0) {
            Lazy lazy = com.moloco.sdk.service_locator.h.a;
            rVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r();
        } else {
            rVar2 = rVar;
        }
        return new w0(qr5Var2, u44Var, u44Var2, kVar2, function2, v0Var, i0Var, rVar2, (i2 & 512) != 0 ? true : z, com.moloco.sdk.service_locator.h.a(), (i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? new com.moloco.sdk.service_locator.i(19) : cVar);
    }

    public static final String j(Function0 function0) {
        String strName;
        if (function0 == null) {
            return null;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j jVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j) function0.invoke();
        if (jVar != null && (strName = jVar.name()) != null) {
            String lowerCase = strName.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (lowerCase != null) {
                return lowerCase;
            }
        }
        String lowerCase2 = "UNKNOWN".toLowerCase(Locale.ROOT);
        lowerCase2.getClass();
        return lowerCase2;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:129:0x0427  */
    /* JADX WARN: Code duplicated, block: B:131:0x042e  */
    /* JADX WARN: Code duplicated, block: B:137:0x0491  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void k(final long j, final long j2, final bm6 bm6Var, float f, final float f2, final Function0 function0, final String str, ds5 ds5Var, final int i2, final int i3, al1 al1Var, final int i4) {
        int i5;
        ds5 ds5Var2;
        float f3;
        int i6;
        Object aVar;
        androidx.compose.runtime.d dVar;
        int i7;
        boolean z;
        androidx.compose.runtime.d dVar2;
        ck6 ck6Var;
        boolean z2;
        boolean zE;
        Object objF;
        boolean zD;
        Object obj;
        final float f4;
        boolean z3;
        final float f5;
        final ds5 ds5Var3;
        ck6 ck6Var2 = ck6.e;
        function0.getClass();
        str.getClass();
        androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var;
        dVar3.P(1415937460);
        if ((i4 & 6) == 0) {
            i5 = (dVar3.d(j) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= dVar3.d(j2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= dVar3.e(bm6Var) ? 256 : 128;
        }
        int i8 = i5 | 3072;
        if ((i4 & 24576) == 0) {
            i8 |= dVar3.b(f2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i8 |= dVar3.e(function0) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i8 |= dVar3.e(str) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i4) == 0) {
            i8 |= 4194304;
        }
        if ((100663296 & i4) == 0) {
            i8 |= dVar3.c(i2) ? 67108864 : 33554432;
        }
        if ((805306368 & i4) == 0) {
            i8 |= dVar3.c(i3) ? 536870912 : 268435456;
        }
        if ((306783379 & i8) == 306783378 && dVar3.x()) {
            dVar3.J();
            f5 = f;
            dVar2 = dVar3;
            ds5Var3 = ds5Var;
        } else {
            dVar3.L();
            if ((i4 & 1) == 0 || dVar3.w()) {
                ds5Var2 = (ds5) dVar3.j(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
                f3 = 5.0f;
                i6 = i8 & (-29360129);
            } else {
                dVar3.J();
                f3 = f;
                i6 = i8 & (-29360129);
                ds5Var2 = ds5Var;
            }
            dVar3.q();
            dVar3.O(-1077278555);
            Object objF2 = dVar3.F();
            float f6 = f3;
            ck6 ck6Var3 = zk1.a;
            if (objF2 == ck6Var3) {
                objF2 = androidx.compose.runtime.e.f(new j05(0L), ck6Var2);
                dVar3.V(objF2);
            }
            final zr6 zr6Var = (zr6) objF2;
            dVar3.p(false);
            dVar3.O(-1077276327);
            boolean zE2 = dVar3.e(ds5Var2);
            Object objF3 = dVar3.F();
            if (zE2 || objF3 == ck6Var3) {
                objF3 = androidx.compose.runtime.e.f(Boolean.TRUE, ck6Var2);
                dVar3.V(objF3);
            }
            zr6 zr6Var2 = (zr6) objF3;
            dVar3.p(false);
            Object[] objArr = new Object[0];
            dVar3.O(-1077272712);
            boolean zC = dVar3.c(i3);
            Object objF4 = dVar3.F();
            int i9 = 1;
            if (zC || objF4 == ck6Var3) {
                objF4 = new h98(i3, i9);
                dVar3.V(objF4);
            }
            dVar3.p(false);
            zr6 zr6Var3 = (zr6) androidx.compose.runtime.saveable.a.b(objArr, null, (Function0) objF4, dVar3, 0, 6);
            dVar3.O(-1077269958);
            Object objF5 = dVar3.F();
            if (objF5 == ck6Var3) {
                objF5 = lu0.a(c0.a(i3, i2));
                dVar3.V(objF5);
            }
            final androidx.compose.animation.core.a aVar2 = (androidx.compose.animation.core.a) objF5;
            dVar3.p(false);
            dpa dpaVar = new dpa(i3);
            dVar3.O(-1077264621);
            boolean zE3 = dVar3.e(zr6Var3) | dVar3.c(i3) | dVar3.c(i2) | dVar3.e(aVar2) | dVar3.e(function0);
            Object objF6 = dVar3.F();
            if (zE3 || objF6 == ck6Var3) {
                dVar = dVar3;
                i7 = i3;
                aVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b.a(i7, i2, aVar2, function0, zr6Var3, null);
                dVar.V(aVar);
            } else {
                aVar = objF6;
                dVar = dVar3;
                i7 = i3;
            }
            dVar.p(false);
            hya.c(dVar, dpaVar, (Function2) aVar);
            Boolean bool = (Boolean) zr6Var2.getValue();
            bool.getClass();
            dVar.O(-1077230899);
            boolean zE4 = dVar.e(zr6Var2) | dVar.e(aVar2);
            Object objF7 = dVar.F();
            if (zE4 || objF7 == ck6Var3) {
                objF7 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b.C0349b(aVar2, zr6Var2, null);
                dVar.V(objF7);
            }
            dVar.p(false);
            hya.c(dVar, bool, (Function2) objF7);
            dVar.O(-1077226486);
            boolean zE5 = dVar.e(zr6Var2) | dVar.e(aVar2) | dVar.e(ds5Var2);
            Object objF8 = dVar.F();
            if (zE5 || objF8 == ck6Var3) {
                z = false;
                objF8 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.b(ds5Var2, aVar2, zr6Var2, null == true ? 1 : 0);
                dVar.V(objF8);
            } else {
                z = false;
            }
            dVar.p(z);
            hya.b(ds5Var2, (Function1) objF8, dVar);
            xx xxVarB = androidx.compose.foundation.layout.a.b();
            dVar.O(693286680);
            la6 la6VarA = androidx.compose.foundation.layout.l.a(xxVarB, dVar);
            dVar.O(-1323940314);
            aw9 aw9Var = androidx.compose.ui.platform.h.e;
            xe2 xe2Var = (xe2) dVar.j(aw9Var);
            aw9 aw9Var2 = androidx.compose.ui.platform.h.k;
            LayoutDirection layoutDirection = (LayoutDirection) dVar.j(aw9Var2);
            aw9 aw9Var3 = androidx.compose.ui.platform.h.o;
            j7b j7bVar = (j7b) dVar.j(aw9Var3);
            xk1.Y8.getClass();
            Function0 function1 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA = c.a(bm6Var);
            dVar.Q();
            ds5 ds5Var4 = ds5Var2;
            if (dVar.O) {
                dVar.k(function1);
            } else {
                dVar.Y();
            }
            dVar.x = false;
            Function2 function2 = androidx.compose.ui.node.a.e;
            d94.O(dVar, la6VarA, function2);
            Function2 function3 = androidx.compose.ui.node.a.d;
            d94.O(dVar, xe2Var, function3);
            Function2 function4 = androidx.compose.ui.node.a.f;
            d94.O(dVar, layoutDirection, function4);
            Function2 function5 = androidx.compose.ui.node.a.g;
            aVarA.invoke(js1.e(dVar, j7bVar, function5, dVar), dVar, 0);
            dVar.O(2058660585);
            dVar.O(-678309503);
            String strU = kotlin.text.d.u(str, "[SECONDS_LEFT]", Long.toString(((long) i7) & 4294967295L, 10), false);
            long j3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.a;
            dVar.O(-447505287);
            boolean zE6 = dVar.e("custom_countdown_timer_text");
            Object objF9 = dVar.F();
            if (zE6 || objF9 == ck6Var3) {
                objF9 = new com.moloco.sdk.acm.http.b(14);
                dVar.V(objF9);
            }
            dVar.p(false);
            zl6 zl6Var = zl6.a;
            int i10 = ((i6 << 3) & 896) | 3072;
            androidx.compose.runtime.d dVar4 = dVar;
            androidx.compose.material.i.b(strU, androidx.compose.ui.semantics.b.b(zl6Var, false, (Function1) objF9), j2, j3, null, null, null, 0L, null, new z8a(5), 0L, 0, false, 2, null, null, dVar4, i10, 3072, 56816);
            dVar2 = dVar4;
            uj0 uj0Var = mk3.l;
            bm6 bm6VarQ = yk7.Q(androidx.compose.foundation.layout.m.c(zl6Var, f2), 2.0f);
            dVar2.O(-447492116);
            boolean zE7 = dVar2.e(zr6Var);
            Object objF10 = dVar2.F();
            if (zE7) {
                ck6Var = ck6Var3;
            } else {
                ck6Var = ck6Var3;
                if (objF10 != ck6Var) {
                    z2 = false;
                }
                Function1 function6 = (Function1) objF10;
                dVar2.p(z2);
                bm6VarQ.getClass();
                function6.getClass();
                bm6 bm6VarF = lb0.f(bm6VarQ.w(new ye7(function6, androidx.compose.ui.platform.i.a)), kd1.a(kd1.d, 0.9f), w09.a);
                dVar2.O(-447486932);
                zE = dVar2.e("custom_timer_container");
                objF = dVar2.F();
                if (zE || objF == ck6Var) {
                    objF = new com.moloco.sdk.acm.http.b(15);
                    dVar2.V(objF);
                }
                dVar2.p(false);
                bm6 bm6VarB = androidx.compose.ui.semantics.b.b(bm6VarF, false, (Function1) objF);
                dVar2.O(733328855);
                la6 la6VarC = androidx.compose.foundation.layout.d.c(uj0Var, false, dVar2);
                dVar2.O(-1323940314);
                xe2 xe2Var2 = (xe2) dVar2.j(aw9Var);
                LayoutDirection layoutDirection2 = (LayoutDirection) dVar2.j(aw9Var2);
                j7b j7bVar2 = (j7b) dVar2.j(aw9Var3);
                androidx.compose.runtime.internal.a aVarA2 = c.a(bm6VarB);
                dVar2.Q();
                if (dVar2.O) {
                    dVar2.k(function1);
                } else {
                    dVar2.Y();
                }
                dVar2.x = false;
                d94.O(dVar2, la6VarC, function2);
                d94.O(dVar2, xe2Var2, function3);
                d94.O(dVar2, layoutDirection2, function4);
                aVarA2.invoke(js1.e(dVar2, j7bVar2, function5, dVar2), dVar2, 0);
                dVar2.O(2058660585);
                dVar2.O(-2137368960);
                androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.m.b;
                zl6Var.w(fVar);
                dVar2.O(-1178257690);
                zD = dVar2.d(j) | dVar2.e(zr6Var) | dVar2.b(f6) | dVar2.e(aVar2) | dVar2.d(j2);
                Object objF11 = dVar2.F();
                if (!zD || objF11 == ck6Var) {
                    f4 = f6;
                    z3 = true;
                    obj = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            h03 h03Var = (h03) obj2;
                            h03Var.getClass();
                            zr6 zr6Var4 = zr6Var;
                            long jB = bxb.b((int) (((j05) zr6Var4.getValue()).a >> 32), (int) (((j05) zr6Var4.getValue()).a & 4294967295L));
                            float f7 = f4;
                            h03.p(h03Var, j, 360.0f, 360.0f, jB, new gz9(1, 0, h03Var.G(f7), 0.0f, 26));
                            androidx.compose.animation.core.a aVar3 = aVar2;
                            if (((Number) aVar3.d()).floatValue() > 0.0f) {
                                float fFloatValue = ((Number) aVar3.d()).floatValue();
                                h03.p(h03Var, j2, 270.0f, (fFloatValue >= 0.0f ? fFloatValue : 0.0f) * (-360.0f), bxb.b((int) (((j05) zr6Var4.getValue()).a >> 32), (int) (((j05) zr6Var4.getValue()).a & 4294967295L)), new gz9(1, 0, h03Var.G(f7), 0.0f, 26));
                            }
                            return Unit.a;
                        }
                    };
                    dVar2.V(obj);
                } else {
                    obj = objF11;
                    f4 = f6;
                    z3 = true;
                }
                dVar2.p(false);
                androidx.compose.foundation.a.a(fVar, (Function1) obj, dVar2, 6);
                yz0.m(dVar2, false, false, z3, false);
                yz0.m(dVar2, false, false, false, z3);
                dVar2.p(false);
                dVar2.p(false);
                f5 = f4;
                ds5Var3 = ds5Var4;
            }
            z2 = false;
            objF10 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c(zr6Var, null == true ? 1 : 0);
            dVar2.V(objF10);
            Function1 function7 = (Function1) objF10;
            dVar2.p(z2);
            bm6VarQ.getClass();
            function7.getClass();
            bm6 bm6VarF2 = lb0.f(bm6VarQ.w(new ye7(function7, androidx.compose.ui.platform.i.a)), kd1.a(kd1.d, 0.9f), w09.a);
            dVar2.O(-447486932);
            zE = dVar2.e("custom_timer_container");
            objF = dVar2.F();
            if (zE) {
                objF = new com.moloco.sdk.acm.http.b(15);
                dVar2.V(objF);
            } else {
                objF = new com.moloco.sdk.acm.http.b(15);
                dVar2.V(objF);
            }
            dVar2.p(false);
            bm6 bm6VarB2 = androidx.compose.ui.semantics.b.b(bm6VarF2, false, (Function1) objF);
            dVar2.O(733328855);
            la6 la6VarC2 = androidx.compose.foundation.layout.d.c(uj0Var, false, dVar2);
            dVar2.O(-1323940314);
            xe2 xe2Var3 = (xe2) dVar2.j(aw9Var);
            LayoutDirection layoutDirection3 = (LayoutDirection) dVar2.j(aw9Var2);
            j7b j7bVar3 = (j7b) dVar2.j(aw9Var3);
            androidx.compose.runtime.internal.a aVarA3 = c.a(bm6VarB2);
            dVar2.Q();
            if (dVar2.O) {
                dVar2.k(function1);
            } else {
                dVar2.Y();
            }
            dVar2.x = false;
            d94.O(dVar2, la6VarC2, function2);
            d94.O(dVar2, xe2Var3, function3);
            d94.O(dVar2, layoutDirection3, function4);
            aVarA3.invoke(js1.e(dVar2, j7bVar3, function5, dVar2), dVar2, 0);
            dVar2.O(2058660585);
            dVar2.O(-2137368960);
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.m.b;
            zl6Var.w(fVar2);
            dVar2.O(-1178257690);
            zD = dVar2.d(j) | dVar2.e(zr6Var) | dVar2.b(f6) | dVar2.e(aVar2) | dVar2.d(j2);
            Object objF12 = dVar2.F();
            if (zD) {
                f4 = f6;
                z3 = true;
                obj = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        h03 h03Var = (h03) obj2;
                        h03Var.getClass();
                        zr6 zr6Var4 = zr6Var;
                        long jB = bxb.b((int) (((j05) zr6Var4.getValue()).a >> 32), (int) (((j05) zr6Var4.getValue()).a & 4294967295L));
                        float f7 = f4;
                        h03.p(h03Var, j, 360.0f, 360.0f, jB, new gz9(1, 0, h03Var.G(f7), 0.0f, 26));
                        androidx.compose.animation.core.a aVar3 = aVar2;
                        if (((Number) aVar3.d()).floatValue() > 0.0f) {
                            float fFloatValue = ((Number) aVar3.d()).floatValue();
                            h03.p(h03Var, j2, 270.0f, (fFloatValue >= 0.0f ? fFloatValue : 0.0f) * (-360.0f), bxb.b((int) (((j05) zr6Var4.getValue()).a >> 32), (int) (((j05) zr6Var4.getValue()).a & 4294967295L)), new gz9(1, 0, h03Var.G(f7), 0.0f, 26));
                        }
                        return Unit.a;
                    }
                };
                dVar2.V(obj);
            } else {
                f4 = f6;
                z3 = true;
                obj = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        h03 h03Var = (h03) obj2;
                        h03Var.getClass();
                        zr6 zr6Var4 = zr6Var;
                        long jB = bxb.b((int) (((j05) zr6Var4.getValue()).a >> 32), (int) (((j05) zr6Var4.getValue()).a & 4294967295L));
                        float f7 = f4;
                        h03.p(h03Var, j, 360.0f, 360.0f, jB, new gz9(1, 0, h03Var.G(f7), 0.0f, 26));
                        androidx.compose.animation.core.a aVar3 = aVar2;
                        if (((Number) aVar3.d()).floatValue() > 0.0f) {
                            float fFloatValue = ((Number) aVar3.d()).floatValue();
                            h03.p(h03Var, j2, 270.0f, (fFloatValue >= 0.0f ? fFloatValue : 0.0f) * (-360.0f), bxb.b((int) (((j05) zr6Var4.getValue()).a >> 32), (int) (((j05) zr6Var4.getValue()).a & 4294967295L)), new gz9(1, 0, h03Var.G(f7), 0.0f, 26));
                        }
                        return Unit.a;
                    }
                };
                dVar2.V(obj);
            }
            dVar2.p(false);
            androidx.compose.foundation.a.a(fVar2, (Function1) obj, dVar2, 6);
            yz0.m(dVar2, false, false, z3, false);
            yz0.m(dVar2, false, false, false, z3);
            dVar2.p(false);
            dVar2.p(false);
            f5 = f4;
            ds5Var3 = ds5Var4;
        }
        to8 to8VarR = dVar2.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int i11 = i4 | 1;
                    h1.k(j, j2, bm6Var, f5, f2, function0, str, ds5Var3, i2, i3, (al1) obj2, i11);
                    return Unit.a;
                }
            };
        }
    }

    public static final void l(bm6 bm6Var, final a$a$c$a a_a_c_a, final Function1 function1, final androidx.compose.runtime.internal.a aVar, al1 al1Var, final int i2, final int i3) {
        int i4;
        a_a_c_a.getClass();
        function1.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-1040306081);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (dVar.e(bm6Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= dVar.e(a_a_c_a) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= dVar.e(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= dVar.e(aVar) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        }
        if ((i4 & 1171) == 1170 && dVar.x()) {
            dVar.J();
        } else {
            if (i5 != 0) {
                bm6Var = zl6.a;
            }
            dVar.O(-334646762);
            Object objF = dVar.F();
            ck6 ck6Var = zk1.a;
            if (objF == ck6Var) {
                objF = androidx.compose.runtime.e.f(new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c(a_a_c_a, new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f(0.0f, 0.0f), new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.g(0.0f, 0.0f)), ck6.e);
                dVar.V(objF);
            }
            zr6 zr6Var = (zr6) objF;
            dVar.p(false);
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) zr6Var.getValue();
            dVar.O(-334642210);
            boolean zE = dVar.e(zr6Var) | dVar.e(function1);
            Object objF2 = dVar.F();
            if (zE || objF2 == ck6Var) {
                objF2 = new t3b(10, function1, zr6Var);
                dVar.V(objF2);
            }
            Function1 function2 = (Function1) objF2;
            dVar.p(false);
            bm6Var.getClass();
            cVar.getClass();
            function2.getClass();
            aVar.invoke(w34.B(bm6Var, new t3b(11, cVar, function2)), dVar, Integer.valueOf((i4 >> 6) & 112));
        }
        final bm6 bm6Var2 = bm6Var;
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    h1.l(bm6Var2, a_a_c_a, function1, aVar, (al1) obj, i2 | 1, i3);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v38 */
    public static final void m(final Activity activity, final WebView webView, final int i2, final Function1 function1, final Function0 function0, final h44 h44Var, final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v vVar, final Function0 function2, al1 al1Var, final int i3) {
        as6 as6Var;
        ?? r4;
        Object obj;
        androidx.compose.runtime.d dVar;
        webView.getClass();
        function1.getClass();
        function0.getClass();
        h44Var.getClass();
        function2.getClass();
        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
        dVar2.P(-204806360);
        int i4 = i3 | (dVar2.e(activity) ? 4 : 2) | (dVar2.e(webView) ? 32 : 16) | (dVar2.c(i2) ? 256 : 128) | (dVar2.e(function1) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024) | (dVar2.e(function0) ? 16384 : 8192) | (dVar2.e(h44Var) ? 131072 : 65536) | (dVar2.e(vVar) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288);
        if ((4793491 & i4) == 4793490 && dVar2.x()) {
            dVar2.J();
            dVar = dVar2;
        } else {
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.m.b;
            zl6.a.w(fVar);
            bm6 bm6VarF = lb0.f(fVar, kd1.b, sa2.f4106h);
            dVar2.O(733328855);
            la6 la6VarC = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
            dVar2.O(-1323940314);
            xe2 xe2Var = (xe2) dVar2.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection = (LayoutDirection) dVar2.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar = (j7b) dVar2.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            Function0 function3 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA = c.a(bm6VarF);
            dVar2.Q();
            if (dVar2.O) {
                dVar2.k(function3);
            } else {
                dVar2.Y();
            }
            dVar2.x = false;
            d94.O(dVar2, la6VarC, androidx.compose.ui.node.a.e);
            d94.O(dVar2, xe2Var, androidx.compose.ui.node.a.d);
            d94.O(dVar2, layoutDirection, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA, js1.e(dVar2, j7bVar, androidx.compose.ui.node.a.g, dVar2), dVar2, 2058660585);
            dVar2.O(-2137368960);
            dVar2.O(1609987203);
            boolean zC = dVar2.c(i2);
            Object objF = dVar2.F();
            Object obj2 = zk1.a;
            Object obj3 = objF;
            if (zC || objF == obj2) {
                Object objD = abc.d(Boolean.valueOf(i2 == 0));
                dVar2.V(objD);
                obj3 = objD;
            }
            as6 as6Var2 = (as6) obj3;
            dVar2.p(false);
            dVar2.O(1609994792);
            boolean zE = dVar2.e(h44Var) | dVar2.e(webView) | dVar2.c(i2) | dVar2.e(as6Var2) | dVar2.e(function1) | dVar2.e(function0) | dVar2.e(function2) | dVar2.e(vVar);
            Object objF2 = dVar2.F();
            if (zE || objF2 == obj2) {
                Object cVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.c(h44Var, webView, i2, as6Var2, function1, function2, vVar, function0);
                as6Var = as6Var2;
                dVar2.V(cVar);
                objF2 = cVar;
            } else {
                as6Var = as6Var2;
            }
            dVar2.p(false);
            androidx.compose.runtime.d dVar3 = dVar2;
            androidx.compose.ui.viewinterop.b.a((Function1) objF2, null, null, dVar3, 0, 6);
            dVar3.O(1610008760);
            boolean zE2 = dVar3.e(as6Var) | dVar3.e(function0);
            Object objF3 = dVar3.F();
            if (zE2 || objF3 == obj2) {
                r4 = 0;
                Object dVar4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.d(as6Var, function0, false ? 1 : 0);
                dVar3.V(dVar4);
                obj = dVar4;
            } else {
                r4 = 0;
                obj = objF3;
            }
            dVar3.p(r4);
            androidx.activity.compose.a.a(r4, (Function0) obj, dVar3, r4, 1);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.m(activity, dVar3, i4 & 14);
            dVar3.p(r4);
            dVar3.p(r4);
            dVar3.p(true);
            dVar3.p(r4);
            dVar3.p(r4);
            dVar = dVar3;
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2(activity, webView, i2, function1, function0, h44Var, vVar, function2, i3) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.e
                public final /* synthetic */ Activity a;
                public final /* synthetic */ WebView b;
                public final /* synthetic */ int c;
                public final /* synthetic */ Function1 d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ h44 f;
                public final /* synthetic */ v g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ Function0 f1884h;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    h1.m(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f1884h, (al1) obj4, 12582913);
                    return Unit.a;
                }
            };
        }
    }

    public static final void n(final Activity activity, final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m mVar, final WebView webView, final int i2, final Function1 function1, Function0 function0, final h44 h44Var, final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v vVar, final i44 i44Var, final androidx.compose.runtime.internal.a aVar, final Function0 function2, al1 al1Var, final int i3) {
        Function0 function3;
        androidx.compose.runtime.d dVar;
        webView.getClass();
        function1.getClass();
        function0.getClass();
        h44Var.getClass();
        function2.getClass();
        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
        dVar2.P(772404782);
        int i4 = i3 | (dVar2.e(activity) ? 4 : 2) | (dVar2.e(mVar) ? 32 : 16) | (dVar2.e(webView) ? 256 : 128) | (dVar2.c(i2) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024) | (dVar2.e(function0) ? 131072 : 65536) | (dVar2.e(h44Var) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288) | (dVar2.e(vVar) ? 8388608 : 4194304) | (dVar2.e(i44Var) ? 67108864 : 33554432) | (dVar2.e(aVar) ? 536870912 : 268435456);
        if ((306783379 & i4) == 306783378 && dVar2.x()) {
            dVar2.J();
            dVar = dVar2;
            function3 = function0;
        } else {
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.m.b;
            zl6.a.w(fVar);
            bm6 bm6VarA = androidx.compose.ui.platform.l.a(lb0.f(fVar, kd1.b, sa2.f4106h), "MraidAdContainerScreen");
            dVar2.O(733328855);
            la6 la6VarC = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
            dVar2.O(-1323940314);
            xe2 xe2Var = (xe2) dVar2.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection = (LayoutDirection) dVar2.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar = (j7b) dVar2.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            Function0 function4 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA = c.a(bm6VarA);
            dVar2.Q();
            if (dVar2.O) {
                dVar2.k(function4);
            } else {
                dVar2.Y();
            }
            dVar2.x = false;
            d94.O(dVar2, la6VarC, androidx.compose.ui.node.a.e);
            d94.O(dVar2, xe2Var, androidx.compose.ui.node.a.d);
            d94.O(dVar2, layoutDirection, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA, js1.e(dVar2, j7bVar, androidx.compose.ui.node.a.g, dVar2), dVar2, 2058660585);
            dVar2.O(-2137368960);
            dVar2.O(1204620122);
            boolean zC = dVar2.c(i2);
            Object objF = dVar2.F();
            ck6 ck6Var = zk1.a;
            int i5 = 1;
            if (zC || objF == ck6Var) {
                objF = abc.d(Boolean.valueOf(i2 == 0));
                dVar2.V(objF);
            }
            as6 as6Var = (as6) objF;
            dVar2.p(false);
            zr6 zr6VarB = androidx.compose.runtime.e.b(mVar.e, dVar2, 0);
            function3 = function0;
            dVar = dVar2;
            androidx.compose.animation.b.d((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s) zr6VarB.getValue(), null, null, hw6.S(dVar2, -448887432, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.h(h44Var, webView, i2, as6Var, function1, vVar, function3, function2)), dVar, 3072, 6);
            com.facebook.appevents.m.i(mVar, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s) zr6VarB.getValue(), aVar, i44Var, null, dVar, (i4 & 112) | 6 | ((i4 >> 18) & 7168) | ((i4 >> 12) & 57344), 16);
            dVar.O(1204685583);
            boolean zE = dVar.e(as6Var) | dVar.e(function3);
            Object objF2 = dVar.F();
            if (zE || objF2 == ck6Var) {
                objF2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.d(as6Var, function3, i5);
                dVar.V(objF2);
            }
            dVar.p(false);
            androidx.activity.compose.a.a(false, (Function0) objF2, dVar, 0, 1);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.m(activity, dVar, i4 & 14);
            dVar.p(false);
            dVar.p(false);
            dVar.p(true);
            dVar.p(false);
            dVar.p(false);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            final Function0 function5 = function3;
            to8VarR.d = new Function2(activity, mVar, webView, i2, function1, function5, h44Var, vVar, i44Var, aVar, function2, i3) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.f
                public final /* synthetic */ Activity a;
                public final /* synthetic */ m b;
                public final /* synthetic */ WebView c;
                public final /* synthetic */ int d;
                public final /* synthetic */ Function1 e;
                public final /* synthetic */ Function0 f;
                public final /* synthetic */ h44 g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ v f1885h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ i44 f1886i;
                public final /* synthetic */ androidx.compose.runtime.internal.a j;
                public final /* synthetic */ Function0 k;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    h1.n(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f1885h, this.f1886i, this.j, this.k, (al1) obj, 24577);
                    return Unit.a;
                }
            };
        }
    }

    public static final void o(final WebView webView, final int i2, final zr6 zr6Var, Function1 function1, final Function0 function0, final Function0 function2, bm6 bm6Var, final long j, final i44 i44Var, final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v vVar, float f, final boolean z, final gr3 gr3Var, al1 al1Var, final int i3) {
        bm6 bm6Var2;
        final Function1 function3;
        final bm6 bm6Var3;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-1361070397);
        int i4 = i3 | (dVar.e(webView) ? 4 : 2) | (dVar.c(i2) ? 32 : 16) | (dVar.e(function1) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024) | (dVar.e(function0) ? 16384 : 8192) | (dVar.e(function2) ? 131072 : 65536) | 1572864 | (dVar.d(j) ? 8388608 : 4194304) | (dVar.e(i44Var) ? 67108864 : 33554432) | (dVar.e(vVar) ? 536870912 : 268435456);
        int i5 = (dVar.b(f) ? 4 : 2) | (dVar.f(z) ? 32 : 16) | (dVar.e(gr3Var) ? 256 : 128);
        if ((i4 & 306783379) == 306783378 && (i5 & 147) == 146 && dVar.x()) {
            dVar.J();
            function3 = function1;
            bm6Var3 = bm6Var;
            f = f;
        } else {
            dVar.L();
            int i6 = i3 & 1;
            zl6 zl6Var = zl6.a;
            if (i6 == 0 || dVar.w()) {
                bm6Var2 = zl6Var;
            } else {
                dVar.J();
                bm6Var2 = bm6Var;
            }
            dVar.q();
            bm6 bm6VarF = lb0.f(androidx.compose.foundation.layout.m.a(bm6Var2), j, sa2.f4106h);
            dVar.O(733328855);
            la6 la6VarC = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar);
            dVar.O(-1323940314);
            xe2 xe2Var = (xe2) dVar.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection = (LayoutDirection) dVar.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar = (j7b) dVar.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            Function0 function4 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA = c.a(bm6VarF);
            dVar.Q();
            if (dVar.O) {
                dVar.k(function4);
            } else {
                dVar.Y();
            }
            dVar.x = false;
            d94.O(dVar, la6VarC, androidx.compose.ui.node.a.e);
            d94.O(dVar, xe2Var, androidx.compose.ui.node.a.d);
            d94.O(dVar, layoutDirection, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA, js1.e(dVar, j7bVar, androidx.compose.ui.node.a.g, dVar), dVar, 2058660585);
            dVar.O(-2137368960);
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.m.b;
            zl6Var.w(fVar);
            c0.k(webView, fVar, vVar, dVar, (i4 & 14) | 48 | ((i4 >> 21) & 896));
            dVar.O(-1422935541);
            ck6 ck6Var = zk1.a;
            if (i44Var == null) {
                function3 = function1;
            } else {
                dVar.O(1485624565);
                boolean zC = dVar.c(i2);
                Object objF = dVar.F();
                if (zC || objF == ck6Var) {
                    objF = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u(new dpa(i2 < 0 ? 0 : i2));
                    dVar.V(objF);
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u uVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u) objF;
                dVar.p(false);
                boolean zBooleanValue = ((Boolean) zr6Var.getValue()).booleanValue();
                dVar.O(1485637484);
                boolean zE = dVar.e(zr6Var) | dVar.e(function2);
                Object objF2 = dVar.F();
                if (zE || objF2 == ck6Var) {
                    objF2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d(3, zr6Var, function2);
                    dVar.V(objF2);
                }
                dVar.p(false);
                int i7 = i5 << 21;
                com.facebook.appevents.i.j(uVar, zBooleanValue, (Function0) objF2, function0, function1, i44Var, z, gr3Var, dVar, ((i4 << 3) & 458752) | 390 | ((i4 << 9) & 3670016) | (234881024 & i7) | (i7 & 1879048192));
                function3 = function1;
                Unit unit = Unit.a;
            }
            dVar.p(false);
            bm6 bm6VarQ = yk7.Q(pr0.a(zl6Var, mk3.n), f);
            dVar.O(-1806921710);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0 p0VarA = com.moloco.sdk.service_locator.h.a();
            dVar.O(-763794906);
            boolean zE2 = dVar.e(p0VarA) | dVar.e("https://cdn-f.adsmoloco.com/moloco-cdn/advertising-policy.html");
            Object objF3 = dVar.F();
            if (zE2 || objF3 == ck6Var) {
                objF3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.d(p0VarA, 1);
                dVar.V(objF3);
            }
            dVar.p(false);
            androidx.compose.runtime.internal.a aVarS = hw6.S(dVar, -652534615, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.g(bm6VarQ, (Function1) objF3));
            dVar.p(false);
            aVarS.invoke(pr0.a, function3, dVar, Integer.valueOf(((i4 >> 6) & 112) | 6));
            yz0.m(dVar, false, false, true, false);
            dVar.p(false);
            bm6Var3 = bm6Var2;
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            final float f2 = f;
            to8VarR.d = new Function2(webView, i2, zr6Var, function3, function0, function2, bm6Var3, j, i44Var, vVar, f2, z, gr3Var, i3) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.g
                public final /* synthetic */ WebView a;
                public final /* synthetic */ int b;
                public final /* synthetic */ zr6 c;
                public final /* synthetic */ Function1 d;
                public final /* synthetic */ Function0 e;
                public final /* synthetic */ Function0 f;
                public final /* synthetic */ bm6 g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ long f1887h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ i44 f1888i;
                public final /* synthetic */ v j;
                public final /* synthetic */ float k;
                public final /* synthetic */ boolean l;
                public final /* synthetic */ gr3 m;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    h1.o(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f1887h, this.f1888i, this.j, this.k, this.l, this.m, (al1) obj, 385);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:128:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:136:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:140:0x030d  */
    /* JADX WARN: Code duplicated, block: B:143:0x033c  */
    /* JADX WARN: Code duplicated, block: B:147:0x036a  */
    public static final void p(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t tVar, bm6 bm6Var, final long j, final a54 a54Var, final i44 i44Var, final i44 i44Var2, i44 i44Var3, final a54 a54Var2, final i0 i0Var, final y44 y44Var, z44 z44Var, final a54 a54Var3, final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q qVar, boolean z, al1 al1Var, final int i2, final int i3) {
        bm6 bm6Var2;
        int i4;
        i44 i44Var4;
        int i5;
        i44 i44Var5;
        int i6;
        z44 z44VarC;
        i44 i44Var6;
        int i7;
        bm6 bm6Var3;
        Function0 function0;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m mVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t tVar2;
        androidx.compose.runtime.d dVar;
        Object obj;
        boolean zE;
        Object objF;
        boolean zE2;
        Object objF2;
        Object obj2;
        final bm6 bm6Var4;
        final i44 i44Var7;
        final boolean z2;
        final z44 z44Var2;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0 p0VarA;
        boolean zE3;
        Object objF3;
        boolean zE4;
        Object objF4;
        tVar.getClass();
        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
        dVar2.P(1488753766);
        int i8 = (dVar2.e(tVar) ? 4 : 2) | i2;
        int i9 = i3 & 2;
        if (i9 != 0) {
            i4 = i8 | 48;
            bm6Var2 = bm6Var;
        } else {
            bm6Var2 = bm6Var;
            i4 = i8 | (dVar2.e(bm6Var2) ? 32 : 16);
        }
        if ((i2 & 384) == 0) {
            i4 |= dVar2.d(j) ? 256 : 128;
        }
        int i10 = i4 | (dVar2.e(a54Var) ? 2048 : 1024);
        if ((i2 & 24576) == 0) {
            i10 |= dVar2.e(i44Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i44Var4 = i44Var2;
            i10 |= dVar2.e(i44Var4) ? 131072 : 65536;
        } else {
            i44Var4 = i44Var2;
        }
        int i11 = i10 | (((i3 & 64) == 0 && dVar2.e(i44Var3)) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288);
        if ((i2 & 12582912) == 0) {
            i11 |= dVar2.e(a54Var2) ? 8388608 : 4194304;
        }
        int i12 = i11 | (dVar2.e(i0Var) ? 67108864 : 33554432);
        if ((i2 & 805306368) == 0) {
            i12 |= dVar2.e(y44Var) ? 536870912 : 268435456;
        }
        int i13 = (((i3 & 1024) == 0 && dVar2.e(z44Var)) ? (char) 4 : (char) 2) | (dVar2.e(a54Var3) ? ' ' : (char) 16) | (dVar2.e(qVar) ? (char) 256 : (char) 128);
        int i14 = i12;
        int i15 = i3 & 8192;
        if (i15 != 0) {
            i5 = i13 | 3072;
        } else {
            i5 = i13 | (dVar2.f(z) ? (char) 2048 : (char) 1024);
        }
        if ((i14 & 306783379) == 306783378 && (i5 & 1171) == 1170 && dVar2.x()) {
            dVar2.J();
            tVar2 = tVar;
            i44Var7 = i44Var3;
            z44Var2 = z44Var;
            bm6Var4 = bm6Var2;
            dVar = dVar2;
            z2 = z;
        } else {
            dVar2.L();
            int i16 = i2 & 1;
            zl6 zl6Var = zl6.a;
            if (i16 == 0 || dVar2.w()) {
                if (i9 != 0) {
                    bm6Var2 = zl6Var;
                }
                if ((i3 & 64) != 0) {
                    i6 = i14 & (-3670017);
                    i44Var5 = i44Var4;
                } else {
                    i44Var5 = i44Var3;
                    i6 = i14;
                }
                z44VarC = (i3 & 1024) != 0 ? c0.c(null, null, dVar2, 3) : z44Var;
                if (i15 != 0) {
                    i44Var6 = i44Var5;
                    i7 = i6;
                    bm6Var3 = bm6Var2;
                    z = true;
                } else {
                    i44Var6 = i44Var5;
                    i7 = i6;
                }
                dVar2.q();
                bm6 bm6VarF = lb0.f(androidx.compose.foundation.layout.m.a(bm6Var3), j, sa2.f4106h);
                dVar2.O(733328855);
                la6 la6VarC = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
                dVar2.O(-1323940314);
                xe2 xe2Var = (xe2) dVar2.j(androidx.compose.ui.platform.h.e);
                LayoutDirection layoutDirection = (LayoutDirection) dVar2.j(androidx.compose.ui.platform.h.k);
                j7b j7bVar = (j7b) dVar2.j(androidx.compose.ui.platform.h.o);
                xk1.Y8.getClass();
                function0 = androidx.compose.ui.node.a.b;
                z44 z44Var3 = z44VarC;
                androidx.compose.runtime.internal.a aVarA = c.a(bm6VarF);
                dVar2.Q();
                if (dVar2.O) {
                    dVar2.k(function0);
                } else {
                    dVar2.Y();
                }
                dVar2.x = false;
                d94.O(dVar2, la6VarC, androidx.compose.ui.node.a.e);
                d94.O(dVar2, xe2Var, androidx.compose.ui.node.a.d);
                d94.O(dVar2, layoutDirection, androidx.compose.ui.node.a.f);
                v10.q(0, aVarA, js1.e(dVar2, j7bVar, androidx.compose.ui.node.a.g, dVar2), dVar2, 2058660585);
                dVar2.O(-2137368960);
                mVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) tVar;
                zr6 zr6VarB = androidx.compose.runtime.e.b(mVar.e, dVar2, 0);
                bm6 bm6Var5 = bm6Var3;
                androidx.compose.animation.b.d((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s) zr6VarB.getValue(), null, null, hw6.S(dVar2, 1218472412, new x0(i0Var, a54Var, y44Var, z44Var3, a54Var3, qVar, tVar)), dVar2, 3072, 6);
                i44 i44Var8 = i44Var6;
                com.facebook.appevents.m.i(tVar, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s) zr6VarB.getValue(), i44Var4, i44Var, i44Var8, dVar2, ((i7 << 3) & 112) | 6 | ((i7 >> 6) & 7168) | (i7 & 57344) | ((i7 >> 3) & 458752), 0);
                tVar2 = tVar;
                dVar = dVar2;
                dVar.O(-1443689911);
                ck6 ck6Var = zk1.a;
                obj = pr0.a;
                if (a54Var2 == null) {
                    obj2 = 6;
                } else {
                    Object obj3 = (Boolean) androidx.compose.runtime.e.b(mVar.f, dVar, 0).getValue();
                    obj3.getClass();
                    Object obj4 = mVar.e;
                    dVar.O(1864349683);
                    zE = dVar.e(tVar2);
                    objF = dVar.F();
                    if (zE || objF == ck6Var) {
                        objF = new x.b(tVar2);
                        dVar.V(objF);
                    }
                    Object obj5 = (KFunction) objF;
                    dVar.p(false);
                    dVar.O(1864351176);
                    zE2 = dVar.e(tVar2);
                    objF2 = dVar.F();
                    if (zE2 || objF2 == ck6Var) {
                        objF2 = new x.c(tVar2);
                        dVar.V(objF2);
                    }
                    dVar.p(false);
                    a54Var2.invoke(obj, obj3, obj4, obj5, (KFunction) objF2, dVar, 6);
                    dVar = dVar;
                    obj2 = 6;
                    Unit unit = Unit.a;
                }
                dVar.p(false);
                dVar.O(-1443680835);
                if (z) {
                    bm6 bm6VarQ = yk7.Q(pr0.a(zl6Var, mk3.n), 12.0f);
                    dVar.O(-1665380566);
                    p0VarA = com.moloco.sdk.service_locator.h.a();
                    dVar.O(-819746185);
                    zE3 = dVar.e(p0VarA) | dVar.e("https://cdn-f.adsmoloco.com/moloco-cdn/advertising-policy.html");
                    objF3 = dVar.F();
                    if (zE3 || objF3 == ck6Var) {
                        objF3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.d(p0VarA, 0);
                        dVar.V(objF3);
                    }
                    dVar.p(false);
                    androidx.compose.runtime.internal.a aVarS = hw6.S(dVar, 781429248, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.f(bm6VarQ, (Function1) objF3));
                    dVar.p(false);
                    dVar.O(-1443674828);
                    zE4 = dVar.e(tVar2);
                    objF4 = dVar.F();
                    if (zE4 || objF4 == ck6Var) {
                        objF4 = new x.d(tVar2);
                        dVar.V(objF4);
                    }
                    dVar.p(false);
                    aVarS.invoke(obj, (KFunction) objF4, mVar.e, dVar, obj2);
                }
                yz0.m(dVar, false, false, false, true);
                dVar.p(false);
                dVar.p(false);
                bm6Var4 = bm6Var5;
                i44Var7 = i44Var8;
                z2 = z;
                z44Var2 = z44Var3;
            } else {
                dVar2.J();
                i44Var6 = i44Var3;
                z44VarC = z44Var;
                i7 = (i3 & 64) != 0 ? i14 & (-3670017) : i14;
            }
            bm6Var3 = bm6Var2;
            dVar2.q();
            bm6 bm6VarF2 = lb0.f(androidx.compose.foundation.layout.m.a(bm6Var3), j, sa2.f4106h);
            dVar2.O(733328855);
            la6 la6VarC2 = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar2);
            dVar2.O(-1323940314);
            xe2 xe2Var2 = (xe2) dVar2.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection2 = (LayoutDirection) dVar2.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar2 = (j7b) dVar2.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            function0 = androidx.compose.ui.node.a.b;
            z44 z44Var4 = z44VarC;
            androidx.compose.runtime.internal.a aVarA2 = c.a(bm6VarF2);
            dVar2.Q();
            if (dVar2.O) {
                dVar2.k(function0);
            } else {
                dVar2.Y();
            }
            dVar2.x = false;
            d94.O(dVar2, la6VarC2, androidx.compose.ui.node.a.e);
            d94.O(dVar2, xe2Var2, androidx.compose.ui.node.a.d);
            d94.O(dVar2, layoutDirection2, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA2, js1.e(dVar2, j7bVar2, androidx.compose.ui.node.a.g, dVar2), dVar2, 2058660585);
            dVar2.O(-2137368960);
            mVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) tVar;
            zr6 zr6VarB2 = androidx.compose.runtime.e.b(mVar.e, dVar2, 0);
            bm6 bm6Var6 = bm6Var3;
            androidx.compose.animation.b.d((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s) zr6VarB2.getValue(), null, null, hw6.S(dVar2, 1218472412, new x0(i0Var, a54Var, y44Var, z44Var4, a54Var3, qVar, tVar)), dVar2, 3072, 6);
            i44 i44Var9 = i44Var6;
            com.facebook.appevents.m.i(tVar, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s) zr6VarB2.getValue(), i44Var4, i44Var, i44Var9, dVar2, ((i7 << 3) & 112) | 6 | ((i7 >> 6) & 7168) | (i7 & 57344) | ((i7 >> 3) & 458752), 0);
            tVar2 = tVar;
            dVar = dVar2;
            dVar.O(-1443689911);
            ck6 ck6Var2 = zk1.a;
            obj = pr0.a;
            if (a54Var2 == null) {
                obj2 = 6;
            } else {
                Object obj6 = (Boolean) androidx.compose.runtime.e.b(mVar.f, dVar, 0).getValue();
                obj6.getClass();
                Object obj7 = mVar.e;
                dVar.O(1864349683);
                zE = dVar.e(tVar2);
                objF = dVar.F();
                if (zE) {
                    objF = new x.b(tVar2);
                    dVar.V(objF);
                } else {
                    objF = new x.b(tVar2);
                    dVar.V(objF);
                }
                Object obj8 = (KFunction) objF;
                dVar.p(false);
                dVar.O(1864351176);
                zE2 = dVar.e(tVar2);
                objF2 = dVar.F();
                if (zE2) {
                    objF2 = new x.c(tVar2);
                    dVar.V(objF2);
                } else {
                    objF2 = new x.c(tVar2);
                    dVar.V(objF2);
                }
                dVar.p(false);
                a54Var2.invoke(obj, obj6, obj7, obj8, (KFunction) objF2, dVar, 6);
                dVar = dVar;
                obj2 = 6;
                Unit unit2 = Unit.a;
            }
            dVar.p(false);
            dVar.O(-1443680835);
            if (z) {
                bm6 bm6VarQ2 = yk7.Q(pr0.a(zl6Var, mk3.n), 12.0f);
                dVar.O(-1665380566);
                p0VarA = com.moloco.sdk.service_locator.h.a();
                dVar.O(-819746185);
                zE3 = dVar.e(p0VarA) | dVar.e("https://cdn-f.adsmoloco.com/moloco-cdn/advertising-policy.html");
                objF3 = dVar.F();
                if (zE3) {
                    objF3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.d(p0VarA, 0);
                    dVar.V(objF3);
                } else {
                    objF3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.d(p0VarA, 0);
                    dVar.V(objF3);
                }
                dVar.p(false);
                androidx.compose.runtime.internal.a aVarS2 = hw6.S(dVar, 781429248, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.f(bm6VarQ2, (Function1) objF3));
                dVar.p(false);
                dVar.O(-1443674828);
                zE4 = dVar.e(tVar2);
                objF4 = dVar.F();
                if (zE4) {
                    objF4 = new x.d(tVar2);
                    dVar.V(objF4);
                } else {
                    objF4 = new x.d(tVar2);
                    dVar.V(objF4);
                }
                dVar.p(false);
                aVarS2.invoke(obj, (KFunction) objF4, mVar.e, dVar, obj2);
            }
            yz0.m(dVar, false, false, false, true);
            dVar.p(false);
            dVar.p(false);
            bm6Var4 = bm6Var6;
            i44Var7 = i44Var9;
            z2 = z;
            z44Var2 = z44Var4;
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t tVar3 = tVar2;
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj9, Object obj10) {
                    ((Integer) obj10).getClass();
                    int i17 = i2 | 1;
                    h1.p(tVar3, bm6Var4, j, a54Var, i44Var, i44Var2, i44Var7, a54Var2, i0Var, y44Var, z44Var2, a54Var3, qVar, z2, (al1) obj9, i17, i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void q(final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r rVar, final bm6 bm6Var, al1 al1Var, final int i2, final int i3) {
        int i4;
        rVar.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(1666152349);
        if ((i2 & 6) == 0) {
            i4 = (dVar.e(rVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i5 = i3 & 2;
        if (i5 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= dVar.e(bm6Var) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && dVar.x()) {
            dVar.J();
        } else {
            if (i5 != 0) {
                bm6Var = zl6.a;
            }
            String str = rVar.a;
            float f = rVar.b;
            float f2 = rVar.c;
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.m.a;
            bm6Var.getClass();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.r.b(str, wp1.b, bm6Var.w(new androidx.compose.foundation.layout.n(f, f2, f, f2, true, androidx.compose.ui.platform.i.a)), dVar, 48);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a

                /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.CompanionKt$Companion$1$1", f = "Companion.kt", i = {}, l = {44}, m = "invokeSuspend", n = {}, s = {})
                public final class C0356a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
                    public int a;
                    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j b;

                    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.CompanionKt$Companion$1$1$1", f = "Companion.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    public static final class C0357a extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
                        public int a;
                        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j b;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C0357a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j jVar, Continuation<? super C0357a> continuation) {
                            super(2, continuation);
                            this.b = jVar;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                            return ((C0357a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new C0357a(this.b, continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            m55.getCOROUTINE_SUSPENDED();
                            if (this.a != 0) {
                                j2b.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            kotlin.b.b(obj);
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g gVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g) this.b;
                            com.facebook.react.d dVar = gVar.j;
                            ArrayList arrayList = (ArrayList) dVar.c;
                            if (arrayList != null) {
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.p.g((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.s) dVar.e, arrayList, null, 14);
                                dVar.c = null;
                            }
                            gVar.a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.c.a);
                            return Unit.a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0356a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j jVar, Continuation<? super C0356a> continuation) {
                        super(2, continuation);
                        this.b = jVar;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                        return ((C0356a) create(ws1Var, continuation)).invokeSuspend(Unit.a);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0356a(this.b, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                        int i2 = this.a;
                        if (i2 == 0) {
                            kotlin.b.b(obj);
                            pa2 pa2Var = ow2.a;
                            yg4 yg4Var = b46.a;
                            C0357a c0357a = new C0357a(this.b, null);
                            this.a = 1;
                            if (ki1.S(yg4Var, c0357a, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i2 != 1) {
                                j2b.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            kotlin.b.b(obj);
                        }
                        return Unit.a;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int i6 = i2 | 1;
                    h1.q(rVar, bm6Var, (al1) obj, i6, i3);
                    return Unit.a;
                }

                /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.CompanionKt$Companion$3$1", f = "Companion.kt", i = {}, l = {62}, m = "invokeSuspend", n = {}, s = {})
                public final class b extends SuspendLambda implements Function2<i28, Continuation<? super Unit>, Object> {
                    public int a;
                    public /* synthetic */ Object b;
                    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j jVar, Continuation<? super b> continuation) {
                        super(2, continuation);
                        this.c = jVar;
                    }

                    public static final Unit a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j jVar, vc7 vc7Var, vc7 vc7Var2) {
                        long j = vc7Var.a;
                        com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f fVar = new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f(((int) vc7.b(j)) / Resources.getSystem().getDisplayMetrics().density, ((int) vc7.c(j)) / Resources.getSystem().getDisplayMetrics().density);
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g gVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g) jVar;
                        gVar.getClass();
                        gVar.f1829i = fVar;
                        return Unit.a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        b bVar = new b(this.c, continuation);
                        bVar.b = obj;
                        return bVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                        int i2 = this.a;
                        if (i2 == 0) {
                            kotlin.b.b(obj);
                            i28 i28Var = (i28) this.b;
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b bVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b(this.c, 3);
                            this.a = 1;
                            if (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.f(i28Var, bVar, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i2 != 1) {
                                j2b.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            kotlin.b.b(obj);
                        }
                        return Unit.a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(i28 i28Var, Continuation<? super Unit> continuation) {
                        return ((b) create(i28Var, continuation)).invokeSuspend(Unit.a);
                    }
                }

                /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.CompanionKt$Companion$4$1", f = "Companion.kt", i = {}, l = {71}, m = "invokeSuspend", n = {}, s = {})
                public final class c extends SuspendLambda implements Function2<i28, Continuation<? super Unit>, Object> {
                    public int a;
                    public /* synthetic */ Object b;
                    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j c;
                    public final /* synthetic */ Function0<Unit> d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j jVar, Function0<Unit> function0, Continuation<? super c> continuation) {
                        super(2, continuation);
                        this.c = jVar;
                        this.d = function0;
                    }

                    public static final Unit a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.j jVar, Function0 function0, vc7 vc7Var, vc7 vc7Var2) {
                        long j = vc7Var.a;
                        com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f fVar = new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f(h1.a((int) vc7.b(j)), h1.a((int) vc7.c(j)));
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g gVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g) jVar;
                        gVar.getClass();
                        gVar.f1829i = fVar;
                        if (function0 != null) {
                            function0.invoke();
                        } else {
                            long j2 = vc7Var.a;
                            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g) jVar).d(new com.moloco.sdk.xenoss.sdkdevkit.android.core.services.f(h1.a((int) vc7.b(j2)), h1.a((int) vc7.c(j2))));
                        }
                        return Unit.a;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        c cVar = new c(this.c, this.d, continuation);
                        cVar.b = obj;
                        return cVar;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                        int i2 = this.a;
                        if (i2 == 0) {
                            kotlin.b.b(obj);
                            i28 i28Var = (i28) this.b;
                            ee1 ee1Var = new ee1(22, this.c, this.d);
                            this.a = 1;
                            if (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.f(i28Var, ee1Var, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i2 != 1) {
                                j2b.h("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            kotlin.b.b(obj);
                        }
                        return Unit.a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(i28 i28Var, Continuation<? super Unit> continuation) {
                        return ((c) create(i28Var, continuation)).invokeSuspend(Unit.a);
                    }
                }
            };
        }
    }

    public static final void r(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s sVar, Function0 function0, Function0 function1, bm6 bm6Var, al1 al1Var, int i2) {
        sVar.getClass();
        function0.getClass();
        function1.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-1900222419);
        if ((((dVar.e(sVar) ? 4 : 2) | i2 | (dVar.e(function0) ? 32 : 16) | (dVar.e(function1) ? 256 : 128) | 3072) & 1171) == 1170 && dVar.x()) {
            dVar.J();
        } else {
            Unit unit = Unit.a;
            dVar.O(1568428746);
            boolean zE = dVar.e(function0);
            Object objF = dVar.F();
            if (zE || objF == zk1.a) {
                objF = new t.a(function0, null);
                dVar.V(objF);
            }
            dVar.p(false);
            hya.c(dVar, unit, (Function2) objF);
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.m.a;
            androidx.compose.foundation.layout.n nVar = new androidx.compose.foundation.layout.n(Float.NaN, Float.NaN, 48.0f, 48.0f, true, androidx.compose.ui.platform.i.a);
            if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.q) {
                dVar.O(1376897229);
                com.facebook.appevents.m.k((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.q) sVar, nVar, dVar, 0);
                dVar.p(false);
            } else if (!(sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r)) {
                dVar.O(1568435090);
                dVar.p(false);
                l2c.g();
                return;
            } else {
                dVar.O(1377073185);
                q((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r) sVar, androidx.compose.foundation.a.f(nVar, null, function1, 7), dVar, 0, 0);
                dVar.p(false);
            }
            bm6Var = zl6.a;
        }
        bm6 bm6Var2 = bm6Var;
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new le1(sVar, function0, function1, bm6Var2, i2, 8);
        }
    }

    public static final w s(Context context, gr3 gr3Var, gr3 gr3Var2) {
        context.getClass();
        gr3Var.getClass();
        gr3Var2.getClass();
        return new w(context, gr3Var, gr3Var2, com.moloco.sdk.internal.publisher.w.a(context), 81, 0);
    }

    public static com.facebook.datasource.k t(Exception exc) {
        com.facebook.datasource.k kVar = new com.facebook.datasource.k();
        exc.getClass();
        kVar.h(exc, null);
        return kVar;
    }

    public static final long u(float f, float f2) {
        return ((long) Float.floatToRawIntBits(f2)) | (((long) Float.floatToRawIntBits(f)) << 32);
    }
}
