package com.facebook.appevents;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import androidx.compose.ui.unit.LayoutDirection;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.AccessTokenSource;
import com.google.ads.mediation.moloco.MolocoMediationAdapter;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.ortb.model.i0;
import com.moloco.sdk.internal.scheduling.d$a;
import com.moloco.sdk.publisher.MolocoInitStatus;
import com.moloco.sdk.publisher.MolocoInitializationListener;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.v;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.w;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.x;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import com.newleaf.app.android.victor.R;
import defpackage.al1;
import defpackage.bm6;
import defpackage.ck6;
import defpackage.cv9;
import defpackage.d94;
import defpackage.de1;
import defpackage.dpa;
import defpackage.e05;
import defpackage.ee1;
import defpackage.ep2;
import defpackage.gr3;
import defpackage.hw6;
import defpackage.hya;
import defpackage.i44;
import defpackage.in7;
import defpackage.j7b;
import defpackage.js1;
import defpackage.ke1;
import defpackage.ki1;
import defpackage.kj;
import defpackage.l2c;
import defpackage.la6;
import defpackage.lu0;
import defpackage.mk3;
import defpackage.pr0;
import defpackage.rv;
import defpackage.st1;
import defpackage.to8;
import defpackage.uj0;
import defpackage.uq1;
import defpackage.v09;
import defpackage.v10;
import defpackage.vr9;
import defpackage.wi7;
import defpackage.wl;
import defpackage.x7c;
import defpackage.xe2;
import defpackage.xi7;
import defpackage.xk1;
import defpackage.yz0;
import defpackage.zk1;
import defpackage.zl6;
import defpackage.zr6;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.time.DurationUnit;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class i {
    public static final long a(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 76100) {
                if (iHashCode != 63085501) {
                    if (iHashCode == 347625656 && str.equals("LevelPlay")) {
                        return rv.p0(8, DurationUnit.SECONDS);
                    }
                } else if (str.equals(MolocoMediationAdapter.MEDIATION_PLATFORM_NAME)) {
                    return rv.p0(8, DurationUnit.SECONDS);
                }
            } else if (str.equals("MAX")) {
                return rv.p0(8, DurationUnit.SECONDS);
            }
        }
        return rv.p0(60, DurationUnit.SECONDS);
    }

    public static final Bitmap b(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    byte[] bArrDecode = Base64.decode(str, 0);
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                    if (bitmapDecodeByteArray != null) {
                        return bitmapDecodeByteArray;
                    }
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "BitmapCreationError", "BitmapFactory failed to decode the byte array", null, false, 12, null);
                    return bitmapDecodeByteArray;
                }
            } catch (Exception e) {
                MolocoLogger.error$default(MolocoLogger.INSTANCE, "BitmapCreationError", "Error creating bitmap from base64", e, false, 8, null);
                return null;
            }
        }
        MolocoLogger.debug$default(MolocoLogger.INSTANCE, "BitmapCreationError", "Base64 string is null or empty", false, 4, null);
        return null;
    }

    public static final androidx.compose.runtime.internal.a c(kj kjVar, wi7 wi7Var, long j, long j2, long j3, x xVar, a$a$c$a a_a_c_a, i0 i0Var, al1 al1Var) {
        kjVar.getClass();
        wi7Var.getClass();
        xVar.getClass();
        a_a_c_a.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(-398768076);
        androidx.compose.runtime.internal.a aVarS = hw6.S(dVar, -201776905, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.k(kjVar, wi7Var, a_a_c_a, xVar, j, j2, j3, i0Var));
        dVar.p(false);
        return aVarS;
    }

    public static final androidx.compose.runtime.internal.a d(uj0 uj0Var, xi7 xi7Var, long j, long j2, long j3, v vVar, i0 i0Var, al1 al1Var, int i2) {
        xi7 xi7Var2;
        androidx.compose.runtime.d dVar;
        v vVarE;
        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
        dVar2.O(-992573618);
        uj0 uj0Var2 = (i2 & 1) != 0 ? mk3.j : uj0Var;
        if ((i2 & 2) != 0) {
            v09 v09Var = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.d;
            xi7Var2 = new xi7(4.0f, 4.0f, 4.0f, 4.0f);
        } else {
            xi7Var2 = xi7Var;
        }
        long jB = (i2 & 4) != 0 ? ((de1) dVar2.j(androidx.compose.material.b.a)).b() : j;
        long j4 = (i2 & 8) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.b : j2;
        long j5 = (i2 & 16) != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.a : j3;
        if ((i2 & 32) != 0) {
            vVarE = e(null, 0L, 0L, dVar2, 15);
            dVar = dVar2;
        } else {
            dVar = dVar2;
            vVarE = vVar;
        }
        androidx.compose.runtime.internal.a aVarC = c(uj0Var2, xi7Var2, jB, j4, j5, vVarE, a$a$c$a.CLOSE, (i2 & 128) != 0 ? null : i0Var, dVar);
        dVar.p(false);
        return aVarC;
    }

    public static final v e(androidx.compose.ui.graphics.painter.a aVar, long j, long j2, al1 al1Var, int i2) throws XmlPullParserException, IOException {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(571957227);
        if ((i2 & 1) != 0) {
            aVar = in7.B0(dVar, R.drawable.ic_round_close_24);
        }
        androidx.compose.ui.graphics.painter.a aVar2 = aVar;
        if ((i2 & 2) != 0) {
            j = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.b;
        }
        long j3 = j;
        v09 v09Var = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.d;
        if ((i2 & 8) != 0) {
            j2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.c;
        }
        v vVar = new v(aVar2, "Close", j3, v09Var, j2);
        dVar.p(false);
        return vVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00a0 A[Catch: all -> 0x0126, TryCatch #1 {all -> 0x0126, blocks: (B:19:0x006d, B:20:0x009a, B:22:0x00a0, B:26:0x00b3, B:30:0x00c3, B:34:0x00dd, B:38:0x00e9, B:40:0x00f2, B:42:0x00fe, B:37:0x00e5, B:33:0x00d3, B:29:0x00bf, B:25:0x00ad), top: B:69:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:25:0x00ad A[Catch: all -> 0x0126, TryCatch #1 {all -> 0x0126, blocks: (B:19:0x006d, B:20:0x009a, B:22:0x00a0, B:26:0x00b3, B:30:0x00c3, B:34:0x00dd, B:38:0x00e9, B:40:0x00f2, B:42:0x00fe, B:37:0x00e5, B:33:0x00d3, B:29:0x00bf, B:25:0x00ad), top: B:69:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:29:0x00bf A[Catch: all -> 0x0126, TryCatch #1 {all -> 0x0126, blocks: (B:19:0x006d, B:20:0x009a, B:22:0x00a0, B:26:0x00b3, B:30:0x00c3, B:34:0x00dd, B:38:0x00e9, B:40:0x00f2, B:42:0x00fe, B:37:0x00e5, B:33:0x00d3, B:29:0x00bf, B:25:0x00ad), top: B:69:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d3 A[Catch: all -> 0x0126, TryCatch #1 {all -> 0x0126, blocks: (B:19:0x006d, B:20:0x009a, B:22:0x00a0, B:26:0x00b3, B:30:0x00c3, B:34:0x00dd, B:38:0x00e9, B:40:0x00f2, B:42:0x00fe, B:37:0x00e5, B:33:0x00d3, B:29:0x00bf, B:25:0x00ad), top: B:69:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e5 A[Catch: all -> 0x0126, TryCatch #1 {all -> 0x0126, blocks: (B:19:0x006d, B:20:0x009a, B:22:0x00a0, B:26:0x00b3, B:30:0x00c3, B:34:0x00dd, B:38:0x00e9, B:40:0x00f2, B:42:0x00fe, B:37:0x00e5, B:33:0x00d3, B:29:0x00bf, B:25:0x00ad), top: B:69:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00f2 A[Catch: all -> 0x0126, TryCatch #1 {all -> 0x0126, blocks: (B:19:0x006d, B:20:0x009a, B:22:0x00a0, B:26:0x00b3, B:30:0x00c3, B:34:0x00dd, B:38:0x00e9, B:40:0x00f2, B:42:0x00fe, B:37:0x00e5, B:33:0x00d3, B:29:0x00bf, B:25:0x00ad), top: B:69:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00fe A[Catch: all -> 0x0126, TRY_LEAVE, TryCatch #1 {all -> 0x0126, blocks: (B:19:0x006d, B:20:0x009a, B:22:0x00a0, B:26:0x00b3, B:30:0x00c3, B:34:0x00dd, B:38:0x00e9, B:40:0x00f2, B:42:0x00fe, B:37:0x00e5, B:33:0x00d3, B:29:0x00bf, B:25:0x00ad), top: B:69:0x006d }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0139  */
    /* JADX WARN: Code duplicated, block: B:56:0x0150 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:57:0x0151  */
    /* JADX WARN: Code duplicated, block: B:59:0x0164 A[LOOP:1: B:58:0x0162->B:59:0x0164, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x018b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x018b -> B:64:0x018c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object f(com.moloco.sdk.acm.db.f r28, kotlin.coroutines.Continuation r29) {
        /*
            Method dump skipped, instruction units count: 411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.i.f(com.moloco.sdk.acm.db.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void g(MolocoInitializationListener molocoInitializationListener, MolocoInitStatus molocoInitStatus) {
        molocoInitializationListener.getClass();
        molocoInitStatus.getClass();
        ki1.C(com.moloco.sdk.internal.scheduling.b.a, null, null, new d$a(new vr9(26, molocoInitializationListener, molocoInitStatus), null), 3);
    }

    public static final void h(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g gVar, Function0 function0, bm6 bm6Var, al1 al1Var, int i2) {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-1013674470);
        if ((((dVar.e(gVar) ? 4 : 2) | i2 | (dVar.e(function0) ? 32 : 16)) & 147) == 146 && dVar.x()) {
            dVar.J();
        } else {
            Unit unit = Unit.a;
            dVar.O(-1879727858);
            boolean zE = dVar.e(gVar);
            Object objF = dVar.F();
            ck6 ck6Var = zk1.a;
            if (zE || objF == ck6Var) {
                objF = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a.C0356a(gVar, null);
                dVar.V(objF);
            }
            dVar.p(false);
            hya.c(dVar, unit, (Function2) objF);
            dVar.O(-1879723537);
            boolean zE2 = dVar.e(gVar);
            Object objF2 = dVar.F();
            if (zE2 || objF2 == ck6Var) {
                objF2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.f(gVar, 1);
                dVar.V(objF2);
            }
            dVar.p(false);
            hya.b(unit, (Function1) objF2, dVar);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s sVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s) androidx.compose.runtime.e.b(gVar.p, dVar, 0).getValue();
            if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.q) {
                dVar.O(1858351850);
                dVar.O(-1879713188);
                boolean zE3 = dVar.e(gVar);
                Object objF3 = dVar.F();
                if (zE3 || objF3 == ck6Var) {
                    objF3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a.b(gVar, null);
                    dVar.V(objF3);
                }
                dVar.p(false);
                m.k((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.q) sVar, androidx.compose.ui.input.pointer.d.b(bm6Var, unit, (Function2) objF3), dVar, 0);
                dVar.p(false);
            } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r) {
                dVar.O(1858734483);
                dVar.O(-1879701076);
                boolean zE4 = dVar.e(gVar) | dVar.e(function0);
                Object objF4 = dVar.F();
                if (zE4 || objF4 == ck6Var) {
                    objF4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.a.c(gVar, function0, null);
                    dVar.V(objF4);
                }
                dVar.p(false);
                i((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r) sVar, androidx.compose.ui.input.pointer.d.b(bm6Var, unit, (Function2) objF4), dVar, 0);
                dVar.p(false);
            } else {
                if (sVar != null) {
                    dVar.O(-1879717243);
                    dVar.p(false);
                    l2c.g();
                    return;
                }
                dVar.O(1859162717);
                dVar.p(false);
            }
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new ke1(gVar, function0, bm6Var, i2);
        }
    }

    public static final void i(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r rVar, bm6 bm6Var, al1 al1Var, int i2) {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(2103037730);
        int i3 = (dVar.e(rVar) ? 4 : 2) | i2 | (dVar.e(bm6Var) ? 32 : 16);
        if ((i3 & 19) == 18 && dVar.x()) {
            dVar.J();
        } else {
            uj0 uj0Var = mk3.l;
            dVar.O(733328855);
            la6 la6VarC = androidx.compose.foundation.layout.d.c(uj0Var, false, dVar);
            dVar.O(-1323940314);
            xe2 xe2Var = (xe2) dVar.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection = (LayoutDirection) dVar.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar = (j7b) dVar.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            Function0 function0 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(bm6Var);
            dVar.Q();
            if (dVar.O) {
                dVar.k(function0);
            } else {
                dVar.Y();
            }
            dVar.x = false;
            d94.O(dVar, la6VarC, androidx.compose.ui.node.a.e);
            d94.O(dVar, xe2Var, androidx.compose.ui.node.a.d);
            d94.O(dVar, layoutDirection, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA, js1.e(dVar, j7bVar, androidx.compose.ui.node.a.g, dVar), dVar, 2058660585);
            dVar.O(-2137368960);
            h1.q(rVar, null, dVar, i3 & 14, 2);
            yz0.m(dVar, false, false, true, false);
            dVar.p(false);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new ee1(rVar, bm6Var, i2, 21);
        }
    }

    public static final void j(final u uVar, boolean z, final Function0 function0, final Function0 function1, final Function1 function2, final i44 i44Var, boolean z2, final gr3 gr3Var, al1 al1Var, final int i2) {
        int i3;
        boolean z3;
        i44 i44Var2;
        final boolean z4;
        androidx.compose.runtime.d dVar;
        uVar.getClass();
        Comparable comparable = uVar.a;
        function0.getClass();
        function1.getClass();
        function2.getClass();
        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
        dVar2.P(1211286303);
        int i4 = i2 & 6;
        pr0 pr0Var = pr0.a;
        if (i4 == 0) {
            i3 = (dVar2.e(pr0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= dVar2.e(uVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= dVar2.f(true) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            z3 = z;
            i3 |= dVar2.f(z3) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        } else {
            z3 = z;
        }
        if ((i2 & 24576) == 0) {
            i3 |= dVar2.e(function0) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= dVar2.e(function1) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= dVar2.e(function2) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i2) == 0) {
            i44Var2 = i44Var;
            i3 |= dVar2.e(i44Var2) ? 8388608 : 4194304;
        } else {
            i44Var2 = i44Var;
        }
        if ((100663296 & i2) == 0) {
            z4 = z2;
            i3 |= dVar2.f(z4) ? 67108864 : 33554432;
        } else {
            z4 = z2;
        }
        if ((805306368 & i2) == 0) {
            i3 |= dVar2.e(gr3Var) ? 536870912 : 268435456;
        }
        if ((306783379 & i3) == 306783378 && dVar2.x()) {
            dVar2.J();
            dVar = dVar2;
        } else {
            dVar2.O(773894976);
            dVar2.O(-492369756);
            Object objF = dVar2.F();
            ck6 ck6Var = zk1.a;
            if (objF == ck6Var) {
                androidx.compose.runtime.f fVar = new androidx.compose.runtime.f(hya.x(EmptyCoroutineContext.INSTANCE, dVar2));
                dVar2.V(fVar);
                objF = fVar;
            }
            dVar2.p(false);
            uq1 uq1Var = ((androidx.compose.runtime.f) objF).a;
            dVar2.p(false);
            dVar2.O(1117957914);
            boolean zE = dVar2.e(uVar) | dVar2.e(gr3Var);
            Object objF2 = dVar2.F();
            if (zE || objF2 == ck6Var) {
                objF2 = d0.a(((dpa) comparable).a, uq1Var, gr3Var);
                dVar2.V(objF2);
            }
            dVar2.p(false);
            zr6 zr6VarA = androidx.lifecycle.compose.a.a((cv9) objF2, dVar2, 0);
            zr6 zr6VarH = androidx.compose.runtime.e.h(function0, dVar2);
            Unit unit = Unit.a;
            dVar2.O(1117966956);
            boolean zE2 = dVar2.e(zr6VarA) | dVar2.e(zr6VarH);
            Object objF3 = dVar2.F();
            if (zE2 || objF3 == ck6Var) {
                objF3 = new w.a(zr6VarA, zr6VarH, null);
                dVar2.V(objF3);
            }
            dVar2.p(false);
            hya.c(dVar2, unit, (Function2) objF3);
            Boolean boolValueOf = Boolean.valueOf(z3);
            Boolean bool = Boolean.TRUE;
            Boolean boolValueOf2 = Boolean.valueOf(z4);
            dpa dpaVar = new dpa(((dpa) zr6VarA.getValue()).a);
            Function0 function3 = (Function0) zr6VarH.getValue();
            int i5 = i3 >> 6;
            dVar = dVar2;
            i44Var2.invoke(pr0Var, boolValueOf, bool, function1, function2, boolValueOf2, comparable, dpaVar, function3, dVar, Integer.valueOf((i3 & 14) | (i5 & 112) | (i3 & 896) | (i5 & 7168) | (i5 & 57344) | ((i3 >> 9) & 458752) | ((i3 << 6) & 1879048192)));
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            final boolean z5 = z3;
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    com.facebook.appevents.i.j(uVar, z5, function0, function1, function2, i44Var, z4, gr3Var, (al1) obj, i2 | 1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void k(final String str, final androidx.compose.runtime.internal.a aVar, al1 al1Var, final int i2) {
        final int i3;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(701452993);
        if ((((dVar.e(str) ? 4 : 2) | i2) & 19) == 18 && dVar.x()) {
            dVar.J();
            i3 = 1;
        } else {
            dVar.O(1831124775);
            boolean zE = dVar.e(str);
            Object objF = dVar.F();
            ck6 ck6Var = zk1.a;
            if (zE || objF == ck6Var) {
                Bitmap bitmapB = b(str);
                objF = bitmapB != null ? new wl(bitmapB) : null;
                dVar.V(objF);
            }
            wl wlVar = (wl) objF;
            final int i4 = 0;
            dVar.p(false);
            dVar.O(1831129055);
            if (wlVar == null) {
                aVar.invoke(dVar, 6);
                dVar.p(false);
                to8 to8VarR = dVar.r();
                if (to8VarR != null) {
                    to8VarR.d = new Function2(str, aVar, i2, i4) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d
                        public final /* synthetic */ int a;
                        public final /* synthetic */ String b;
                        public final /* synthetic */ androidx.compose.runtime.internal.a c;

                        {
                            this.a = i4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = this.a;
                            androidx.compose.runtime.internal.a aVar2 = this.c;
                            String str2 = this.b;
                            al1 al1Var2 = (al1) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    com.facebook.appevents.i.k(str2, aVar2, al1Var2, 49);
                                    break;
                                default:
                                    com.facebook.appevents.i.k(str2, aVar2, al1Var2, 49);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            dVar.p(false);
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.m.b;
            zl6 zl6Var = zl6.a;
            zl6Var.w(fVar);
            dVar.O(1831134328);
            boolean zE2 = dVar.e("Watermark Overlay");
            Object objF2 = dVar.F();
            if (zE2 || objF2 == ck6Var) {
                objF2 = new com.moloco.sdk.acm.http.b(5);
                dVar.V(objF2);
            }
            dVar.p(false);
            bm6 bm6VarB = androidx.compose.ui.semantics.b.b(fVar, false, (Function1) objF2);
            dVar.O(733328855);
            la6 la6VarC = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar);
            dVar.O(-1323940314);
            xe2 xe2Var = (xe2) dVar.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection = (LayoutDirection) dVar.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar = (j7b) dVar.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            Function0 function0 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(bm6VarB);
            dVar.Q();
            if (dVar.O) {
                dVar.k(function0);
            } else {
                dVar.Y();
            }
            dVar.x = false;
            d94.O(dVar, la6VarC, androidx.compose.ui.node.a.e);
            d94.O(dVar, xe2Var, androidx.compose.ui.node.a.d);
            d94.O(dVar, layoutDirection, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA, js1.e(dVar, j7bVar, androidx.compose.ui.node.a.g, dVar), dVar, 2058660585);
            dVar.O(-2137368960);
            aVar.invoke(dVar, 6);
            zl6Var.w(fVar);
            dVar.O(602585977);
            boolean zE3 = dVar.e(wlVar);
            Object objF3 = dVar.F();
            if (zE3 || objF3 == ck6Var) {
                objF3 = new com.moloco.sdk.acm.db.b(wlVar, 4);
                dVar.V(objF3);
            }
            dVar.p(false);
            androidx.compose.foundation.a.a(fVar, (Function1) objF3, dVar, 6);
            i3 = 1;
            yz0.m(dVar, false, false, true, false);
            dVar.p(false);
        }
        to8 to8VarR2 = dVar.r();
        if (to8VarR2 != null) {
            to8VarR2.d = new Function2(str, aVar, i2, i3) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.d
                public final /* synthetic */ int a;
                public final /* synthetic */ String b;
                public final /* synthetic */ androidx.compose.runtime.internal.a c;

                {
                    this.a = i3;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = this.a;
                    androidx.compose.runtime.internal.a aVar2 = this.c;
                    String str2 = this.b;
                    al1 al1Var2 = (al1) obj;
                    ((Integer) obj2).getClass();
                    switch (i5) {
                        case 0:
                            com.facebook.appevents.i.k(str2, aVar2, al1Var2, 49);
                            break;
                        default:
                            com.facebook.appevents.i.k(str2, aVar2, al1Var2, 49);
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }

    public static final void l(final boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar, bm6 bm6Var, final long j, al1 al1Var, final int i2) {
        bm6 bm6Var2;
        Object aVar;
        androidx.compose.animation.core.a aVar2;
        final bm6 bm6Var3;
        final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar2 = pVar;
        pVar2.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(632891183);
        if (((i2 | (dVar.f(z) ? 4 : 2) | (dVar.e(pVar2) ? 32 : 16) | 384 | (dVar.d(j) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024)) & 1171) == 1170 && dVar.x()) {
            dVar.J();
            bm6Var3 = bm6Var;
        } else {
            dVar.L();
            if ((i2 & 1) == 0 || dVar.w()) {
                bm6Var2 = zl6.a;
            } else {
                dVar.J();
                bm6Var2 = bm6Var;
            }
            dVar.q();
            Object[] objArr = new Object[0];
            dVar.O(-1652684781);
            Object objF = dVar.F();
            ck6 ck6Var = zk1.a;
            if (objF == ck6Var) {
                objF = new com.moloco.sdk.service_locator.i(18);
                dVar.V(objF);
            }
            dVar.p(false);
            zr6 zr6Var = (zr6) androidx.compose.runtime.saveable.a.b(objArr, null, (Function0) objF, dVar, 3072, 6);
            float fMax = Math.max(p(pVar2), ((Number) zr6Var.getValue()).floatValue());
            dVar.O(-1652680550);
            Object objF2 = dVar.F();
            if (objF2 == ck6Var) {
                objF2 = lu0.a(fMax);
                dVar.V(objF2);
            }
            androidx.compose.animation.core.a aVar3 = (androidx.compose.animation.core.a) objF2;
            dVar.p(false);
            zr6Var.setValue(Float.valueOf(((Number) aVar3.d()).floatValue()));
            Boolean boolValueOf = Boolean.valueOf(z);
            dVar.O(-1652675684);
            boolean zE = dVar.e(aVar3) | dVar.b(fMax) | dVar.f(z) | dVar.e(pVar2);
            Object objF3 = dVar.F();
            if (zE || objF3 == ck6Var) {
                aVar2 = aVar3;
                aVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.v.a(aVar2, fMax, z, pVar2, null);
                pVar2 = pVar2;
                dVar.V(aVar);
            } else {
                aVar2 = aVar3;
                aVar = objF3;
            }
            dVar.p(false);
            hya.e(pVar2, boolValueOf, (Function2) aVar, dVar);
            bm6 bm6VarB = androidx.compose.foundation.layout.m.b(bm6Var2, 4.0f);
            dVar.O(-1652659568);
            boolean zB = dVar.b(4.0f) | dVar.e(aVar2) | dVar.d(j);
            Object objF4 = dVar.F();
            if (zB || objF4 == ck6Var) {
                objF4 = new ep2(aVar2, j);
                dVar.V(objF4);
            }
            dVar.p(false);
            androidx.compose.foundation.layout.d.a(androidx.compose.ui.draw.a.a(bm6VarB, (Function1) objF4), dVar, 0);
            bm6Var3 = bm6Var2;
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2(z, pVar2, bm6Var3, j, i2) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.o0
                public final /* synthetic */ boolean a;
                public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p b;
                public final /* synthetic */ bm6 c;
                public final /* synthetic */ long d;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    com.facebook.appevents.i.l(this.a, this.b, this.c, this.d, (al1) obj, 1);
                    return Unit.a;
                }
            };
        }
    }

    public static final byte[] m(String str) {
        try {
            Charset charsetForName = Charset.forName("ASCII");
            charsetForName.getClass();
            byte[] bytes = str.getBytes(charsetForName);
            bytes.getClass();
            return bytes;
        } catch (UnsupportedEncodingException e) {
            x7c.o("ASCII not found!", e);
            return null;
        }
    }

    public static final int n(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar) {
        int i2;
        if (pVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l) {
            return 0;
        }
        if (pVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n nVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n) pVar;
            long j = nVar.b;
            if (j != 0 && (i2 = (int) (j - nVar.a)) >= 0) {
                return i2;
            }
        } else if (!(pVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.o) && !Intrinsics.b(pVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.m.a)) {
            l2c.g();
            return 0;
        }
        return 0;
    }

    public static final long o(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 76100) {
                if (iHashCode != 63085501) {
                    if (iHashCode == 347625656 && str.equals("LevelPlay")) {
                        return rv.p0(26, DurationUnit.SECONDS);
                    }
                } else if (str.equals(MolocoMediationAdapter.MEDIATION_PLATFORM_NAME)) {
                    return rv.p0(26, DurationUnit.SECONDS);
                }
            } else if (str.equals("MAX")) {
                return rv.p0(26, DurationUnit.SECONDS);
            }
        }
        return rv.p0(60, DurationUnit.SECONDS);
    }

    public static final float p(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar) {
        if (pVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l) {
            return 100.0f;
        }
        if (pVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n nVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n) pVar;
            long j = nVar.b;
            if (j != 0) {
                return (float) (nVar.a / j);
            }
        } else if (!(pVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.o) && !Intrinsics.b(pVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.m.a)) {
            l2c.g();
        }
        return 0.0f;
    }

    public static String q(Bundle bundle) {
        bundle.getClass();
        return bundle.getString("com.facebook.TokenCachingStrategy.ApplicationId");
    }

    public static Date r(Bundle bundle) {
        bundle.getClass();
        long j = bundle.getLong("com.facebook.TokenCachingStrategy.ExpirationDate", Long.MIN_VALUE);
        if (j == Long.MIN_VALUE) {
            return null;
        }
        return new Date(j);
    }

    public static Date s(Bundle bundle) {
        bundle.getClass();
        long j = bundle.getLong("com.facebook.TokenCachingStrategy.LastRefreshDate", Long.MIN_VALUE);
        if (j == Long.MIN_VALUE) {
            return null;
        }
        return new Date(j);
    }

    public static AccessTokenSource t(Bundle bundle) {
        bundle.getClass();
        if (bundle.containsKey("com.facebook.TokenCachingStrategy.AccessTokenSource")) {
            return (AccessTokenSource) bundle.getSerializable("com.facebook.TokenCachingStrategy.AccessTokenSource");
        }
        return bundle.getBoolean("com.facebook.TokenCachingStrategy.IsSSO") ? AccessTokenSource.FACEBOOK_APPLICATION_WEB : AccessTokenSource.WEB_VIEW;
    }

    public static String u(Bundle bundle) {
        bundle.getClass();
        return bundle.getString("com.facebook.TokenCachingStrategy.Token");
    }

    public static final boolean v(int i2, byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        if (bArr2.length + i2 <= bArr.length) {
            Iterable intRange = new IntRange(0, bArr2.length - 1, 1);
            if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
                e05 it = intRange.iterator();
                while (it.c) {
                    int iNextInt = it.nextInt();
                    if (bArr[i2 + iNextInt] != bArr2[iNextInt]) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final synchronized void w(com.facebook.h hVar) {
        s sVar;
        if (st1.a.contains(i.class)) {
            return;
        }
        try {
            hVar.getClass();
            PersistedEvents persistedEventsP = g.p();
            Iterator it = hVar.c().iterator();
            while (true) {
                if (!it.hasNext()) {
                    g.q(persistedEventsP);
                    return;
                }
                AccessTokenAppIdPair accessTokenAppIdPair = (AccessTokenAppIdPair) it.next();
                synchronized (hVar) {
                    accessTokenAppIdPair.getClass();
                    sVar = (s) ((HashMap) hVar.a).get(accessTokenAppIdPair);
                }
                if (sVar == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                persistedEventsP.addEvents(accessTokenAppIdPair, sVar.c());
            }
        } catch (Throwable th) {
            st1.a(i.class, th);
        }
    }

    public static final synchronized void x(AccessTokenAppIdPair accessTokenAppIdPair, s sVar) {
        if (st1.a.contains(i.class)) {
            return;
        }
        try {
            PersistedEvents persistedEventsP = g.p();
            persistedEventsP.addEvents(accessTokenAppIdPair, sVar.c());
            g.q(persistedEventsP);
        } catch (Throwable th) {
            st1.a(i.class, th);
        }
    }

    public static final boolean y(byte[] bArr, byte[] bArr2) {
        bArr.getClass();
        bArr2.getClass();
        return v(0, bArr, bArr2);
    }
}
