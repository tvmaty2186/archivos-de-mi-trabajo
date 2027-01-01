package com.facebook.appevents;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.os.Build;
import android.util.Base64;
import android.util.Patterns;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.unit.LayoutDirection;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.FacebookException;
import com.facebook.g0;
import com.facebook.login.CodeChallengeMethod;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.a0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.v;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import defpackage.a2c;
import defpackage.al1;
import defpackage.apa;
import defpackage.bm6;
import defpackage.ck6;
import defpackage.cv9;
import defpackage.d94;
import defpackage.dpa;
import defpackage.f94;
import defpackage.hw6;
import defpackage.hya;
import defpackage.i44;
import defpackage.j2b;
import defpackage.j7b;
import defpackage.jl5;
import defpackage.js1;
import defpackage.ju1;
import defpackage.ju4;
import defpackage.k03;
import defpackage.kd1;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.la6;
import defpackage.lr0;
import defpackage.m55;
import defpackage.m96;
import defpackage.mk3;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.pr0;
import defpackage.to8;
import defpackage.u82;
import defpackage.uj0;
import defpackage.v10;
import defpackage.w34;
import defpackage.xe2;
import defpackage.xk1;
import defpackage.yz0;
import defpackage.z44;
import defpackage.zk1;
import defpackage.zl6;
import defpackage.zr6;
import io.ktor.client.HttpClient;
import io.ktor.http.ContentType;
import io.ktor.http.HeadersBuilder;
import java.security.MessageDigest;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlin.text.Charsets;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m {
    public static final /* synthetic */ int a = 0;
    public static volatile Context b;

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d dVar) {
        dVar.getClass();
        switch (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.e.a[dVar.ordinal()]) {
            case 1:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_BANNER_WEBVIEW_CLIENT_UNRECOVERABLE_ERROR;
            case 2:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_BANNER_WEBVIEW_CLIENT_RENDER_PROCESS_GONE_ERROR;
            case 3:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_BANNER_WEBVIEW_LOAD_DATA_WITH_BASE_URL_ERROR;
            case 4:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_BANNER_WEBVIEW_PAGE_DIDNT_LOAD_ERROR;
            case 5:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_WEBVIEW_INTERNAL_TIMEOUT_ERROR;
            case 6:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_BANNER_WEBVIEW_CLIENT_UNRECOVERABLE_ERROR;
            case 7:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_BANNER_WEBVIEW_CLIENT_RENDER_PROCESS_GONE_ERROR;
            case 8:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_BANNER_WEBVIEW_LOAD_DATA_WITH_BASE_URL_ERROR;
            case 9:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_BANNER_WEBVIEW_PAGE_DIDNT_LOAD_ERROR;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                return dVar;
            default:
                l2c.g();
                return null;
        }
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.a.c b(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.q qVar) {
        context.getClass();
        qVar.getClass();
        LinkedHashMap linkedHashMap = v.a;
        Object obj = v.a.get(Integer.valueOf(qVar.a));
        if (!(obj instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d)) {
            obj = null;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d dVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d) obj;
        if (dVar == null) {
            return null;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.a.c cVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.a.c(context, dVar);
        dVar.setBackgroundColor(0);
        dVar.setVisibility(0);
        cVar.addView(dVar, new ViewGroup.LayoutParams(-1, -1));
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(HttpClient httpClient, String str, ContinuationImpl continuationImpl) throws Throwable {
        com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.a aVar;
        boolean zBooleanValue;
        if (continuationImpl instanceof com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.a) {
            aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.a) continuationImpl;
            int i2 = aVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aVar.b = i2 - Integer.MIN_VALUE;
            } else {
                aVar = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.a(continuationImpl);
            }
        } else {
            aVar = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.a(continuationImpl);
        }
        Object objS = aVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = aVar.b;
        try {
            if (i3 == 0) {
                kotlin.b.b(objS);
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.b bVar = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.b(httpClient, str, null);
                aVar.b = 1;
                objS = ki1.S(u82Var, bVar, aVar);
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(objS);
            }
            zBooleanValue = ((Boolean) objS).booleanValue();
        } catch (Exception unused) {
            zBooleanValue = false;
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object d(HttpClient httpClient, String str, byte[] bArr, ContentType contentType, String str2, ContinuationImpl continuationImpl) throws Throwable {
        com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.c cVar;
        boolean zBooleanValue;
        if (continuationImpl instanceof com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.c) {
            cVar = (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.c) continuationImpl;
            int i2 = cVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.b = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.c(continuationImpl);
            }
        } else {
            cVar = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.c(continuationImpl);
        }
        Object objS = cVar.a;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = cVar.b;
        try {
            if (i3 == 0) {
                kotlin.b.b(objS);
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.d dVar = new com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.e.d(httpClient, str, str2, bArr, contentType, null);
                cVar.b = 1;
                objS = ki1.S(u82Var, dVar, cVar);
                if (objS == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(objS);
            }
            zBooleanValue = ((Boolean) objS).booleanValue();
        } catch (Exception unused) {
            zBooleanValue = false;
        }
        return Boxing.boxBoolean(zBooleanValue);
    }

    public static final void e(final float f, final float f2, final long j, final long j2, final int i2, bm6 bm6Var, al1 al1Var, final int i3) {
        float f3;
        float f4 = f2;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-293854230);
        int i4 = i3 | (dVar.b(f) ? 4 : 2) | (dVar.b(f4) ? 256 : 128) | (dVar.d(j) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024) | (dVar.d(j2) ? 16384 : 8192) | (dVar.c(i2) ? 131072 : 65536) | 1572864;
        if ((599187 & i4) == 599186 && dVar.x()) {
            dVar.J();
        } else {
            int iFloor = (int) Math.floor(f);
            int iC = m96.c(10.0f * f) - (iFloor * 10);
            dVar.O(693286680);
            la6 la6VarA = androidx.compose.foundation.layout.l.a(androidx.compose.foundation.layout.a.a, dVar);
            dVar.O(-1323940314);
            xe2 xe2Var = (xe2) dVar.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection = (LayoutDirection) dVar.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar = (j7b) dVar.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            Function0 function0 = androidx.compose.ui.node.a.b;
            zl6 zl6Var = zl6.a;
            androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(zl6Var);
            dVar.Q();
            if (dVar.O) {
                dVar.k(function0);
            } else {
                dVar.Y();
            }
            dVar.x = false;
            d94.O(dVar, la6VarA, androidx.compose.ui.node.a.e);
            d94.O(dVar, xe2Var, androidx.compose.ui.node.a.d);
            d94.O(dVar, layoutDirection, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA, js1.e(dVar, j7bVar, androidx.compose.ui.node.a.g, dVar), dVar, 2058660585);
            dVar.O(-678309503);
            dVar.O(1767013527);
            int i5 = 1;
            while (true) {
                if (i5 <= iFloor) {
                    dVar.O(-1057077637);
                    androidx.compose.material.f.a(f94.s(), androidx.compose.foundation.layout.m.c(zl6Var, f4), j, dVar, (i4 & 7168) | 48);
                    dVar.p(false);
                    f3 = f4;
                } else if (i5 != iFloor + 1 || 1 > iC || iC >= 10) {
                    f3 = f4;
                    dVar.O(-1056438386);
                    androidx.compose.runtime.d dVar2 = dVar;
                    androidx.compose.material.f.a(f94.s(), androidx.compose.foundation.layout.m.c(zl6Var, f3), j2, dVar2, ((i4 >> 3) & 7168) | 48);
                    dVar = dVar2;
                    dVar.p(false);
                } else {
                    dVar.O(-1056685549);
                    f(f4, j, j2, dVar, (i4 >> 6) & 1022);
                    f3 = f4;
                    dVar.p(false);
                }
                if (i5 == 5) {
                    break;
                }
                i5++;
                f4 = f3;
            }
            dVar.p(false);
            w34.c(dVar, androidx.compose.foundation.layout.m.e());
            androidx.compose.runtime.d dVar3 = dVar;
            bm6Var = zl6Var;
            androidx.compose.material.i.b(String.valueOf(f), null, kd1.d, ju1.A(i2), null, null, null, 0L, null, null, 0L, 0, false, 1, null, null, dVar3, 384, 3072, 57330);
            dVar = dVar3;
            yz0.m(dVar, false, false, true, false);
            dVar.p(false);
        }
        final bm6 bm6Var2 = bm6Var;
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2(f, f2, j, j2, i2, bm6Var2, i3) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e0
                public final /* synthetic */ float a;
                public final /* synthetic */ float b;
                public final /* synthetic */ long c;
                public final /* synthetic */ long d;
                public final /* synthetic */ int e;
                public final /* synthetic */ bm6 f;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    com.facebook.appevents.m.e(this.a, this.b, this.c, this.d, this.e, this.f, (al1) obj, 49);
                    return Unit.a;
                }
            };
        }
    }

    public static final void f(final float f, final long j, final long j2, al1 al1Var, final int i2) {
        int i3;
        uj0 uj0Var = mk3.l;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-2016551008);
        if ((i2 & 6) == 0) {
            i3 = (dVar.b(f) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= dVar.d(j) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= dVar.d(j2) ? 256 : 128;
        }
        int i4 = i3;
        if ((i4 & 147) == 146 && dVar.x()) {
            dVar.J();
        } else {
            bm6 bm6VarC = androidx.compose.foundation.layout.m.c(zl6.a, f);
            dVar.O(733328855);
            la6 la6VarC = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar);
            dVar.O(-1323940314);
            xe2 xe2Var = (xe2) dVar.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection = (LayoutDirection) dVar.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar = (j7b) dVar.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            Function0 function0 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(bm6VarC);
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
            ju4 ju4VarS = f94.s();
            Function1 function1 = androidx.compose.ui.platform.i.a;
            androidx.compose.material.f.a(ju4VarS, new lr0(uj0Var, true, function1), j2, dVar, ((i4 << 3) & 7168) | 48);
            ju4 ju4VarS2 = f94.s();
            lr0 lr0Var = new lr0(uj0Var, true, function1);
            dVar.O(-1749569609);
            Object objF = dVar.F();
            if (objF == zk1.a) {
                objF = new com.moloco.sdk.acm.http.b(18);
                dVar.V(objF);
            }
            Function1 function2 = (Function1) objF;
            dVar.p(false);
            function2.getClass();
            androidx.compose.material.f.a(ju4VarS2, lr0Var.w(new k03(function2, function1)), j, dVar, ((i4 << 6) & 7168) | 48);
            yz0.m(dVar, false, false, true, false);
            dVar.p(false);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    com.facebook.appevents.m.f(f, j, j2, (al1) obj, i2 | 1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void g(final cv9 cv9Var, final Function0 function0, final Function1 function1, final i44 i44Var, final boolean z, al1 al1Var, final int i2) {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(706979519);
        Object obj = pr0.a;
        int i3 = i2 | (dVar.e(obj) ? 4 : 2) | (dVar.e(cv9Var) ? 32 : 16) | (dVar.e(function0) ? 256 : 128) | (dVar.e(function1) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024) | (dVar.e(i44Var) ? 16384 : 8192) | (dVar.f(z) ? 131072 : 65536);
        if ((74899 & i3) == 74898 && dVar.x()) {
            dVar.J();
        } else {
            zr6 zr6VarA = androidx.lifecycle.compose.a.a(cv9Var, dVar, (i3 >> 3) & 14);
            dVar.O(-2101080690);
            Object objF = dVar.F();
            Object obj2 = zk1.a;
            if (objF == obj2) {
                objF = androidx.compose.runtime.e.f(0, ck6.e);
                dVar.V(objF);
            }
            zr6 zr6Var = (zr6) objF;
            dVar.p(false);
            Unit unit = Unit.a;
            dVar.O(-2101078598);
            boolean zE = dVar.e(zr6VarA) | dVar.e(zr6Var);
            Object objF2 = dVar.F();
            if (zE || objF2 == obj2) {
                objF2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e.b(zr6VarA, zr6Var, null);
                dVar.V(objF2);
            }
            dVar.p(false);
            hya.c(dVar, unit, (Function2) objF2);
            int iIntValue = ((Number) zr6Var.getValue()).intValue();
            apa apaVar = dpa.b;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f fVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f) zr6VarA.getValue();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d dVar2 = fVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d ? (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.d) fVar : null;
            int i4 = dVar2 != null ? dVar2.a : 0;
            Object objValueOf = Boolean.valueOf(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f) zr6VarA.getValue()) instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.c);
            Object objValueOf2 = Boolean.valueOf(!(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.f) zr6VarA.getValue()) instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.e));
            Object objValueOf3 = Boolean.valueOf(z);
            Object dpaVar = new dpa(iIntValue);
            Object dpaVar2 = new dpa(i4);
            dVar.O(-2101047518);
            Object objF3 = dVar.F();
            if (objF3 == obj2) {
                objF3 = new com.moloco.sdk.service_locator.i(12);
                dVar.V(objF3);
            }
            dVar.p(false);
            int i5 = i3 << 3;
            i44Var.invoke(obj, objValueOf, objValueOf2, function0, function1, objValueOf3, dpaVar, dpaVar2, (Function0) objF3, dVar, Integer.valueOf((i5 & 7168) | (i3 & 14) | 100663296 | (57344 & i5) | (i3 & 458752) | ((i3 << 15) & 1879048192)));
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2(function0, function1, i44Var, z, i2) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.m
                public final /* synthetic */ Function0 b;
                public final /* synthetic */ Function1 c;
                public final /* synthetic */ i44 d;
                public final /* synthetic */ boolean e;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    com.facebook.appevents.m.g(this.a, this.b, this.c, this.d, this.e, (al1) obj3, 1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void h(View view, boolean z, long j, TimeInterpolator timeInterpolator, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d dVar) {
        view.getClass();
        timeInterpolator.getClass();
        view.animate().cancel();
        if (!z) {
            view.animate().alpha(0.0f).setDuration(j).setInterpolator(timeInterpolator).withEndAction(new a2c(11, view, dVar)).start();
        } else {
            view.setVisibility(0);
            view.animate().alpha(1.0f).setDuration(j).setInterpolator(timeInterpolator).withEndAction(new com.appsflyer.a(dVar, 9)).start();
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x010c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0119  */
    /* JADX WARN: Code duplicated, block: B:104:0x011d  */
    /* JADX WARN: Code duplicated, block: B:105:0x012a  */
    /* JADX WARN: Code duplicated, block: B:107:0x012e  */
    /* JADX WARN: Code duplicated, block: B:108:0x013b  */
    /* JADX WARN: Code duplicated, block: B:114:0x0159  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:99:0x00fe  */
    public static final void i(final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t tVar, final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s sVar, final i44 i44Var, final i44 i44Var2, i44 i44Var3, al1 al1Var, final int i2, final int i3) {
        int i4;
        i44 i44Var4;
        i44 i44Var5;
        Boolean boolValueOf;
        boolean z;
        boolean z2;
        final i44 i44Var6;
        androidx.compose.runtime.internal.a aVarS;
        tVar.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-449567267);
        if ((i2 & 6) == 0) {
            i4 = (dVar.e(pr0.a) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= dVar.e(tVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= dVar.e(sVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= dVar.e(i44Var) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= dVar.e(i44Var2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= ((i3 & 16) == 0 && dVar.e(i44Var3)) ? 131072 : 65536;
        }
        if ((i4 & 74899) == 74898 && dVar.x()) {
            dVar.J();
            i44Var6 = i44Var3;
        } else {
            dVar.L();
            if ((i2 & 1) == 0 || dVar.w()) {
                if ((i3 & 16) != 0) {
                    i44Var4 = i44Var;
                }
                dVar.q();
                i44Var5 = null;
                if (sVar != null) {
                    boolValueOf = Boolean.valueOf(sVar.a());
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.b(boolValueOf, Boolean.TRUE)) {
                    i44Var5 = i44Var2;
                } else if (Intrinsics.b(boolValueOf, Boolean.FALSE)) {
                    if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q) {
                        i44Var5 = i44Var;
                    } else {
                        if ((sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.o) && !(sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.p) && !(sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.r) && sVar != null) {
                            l2c.g();
                            return;
                        }
                        i44Var5 = i44Var4;
                    }
                } else if (boolValueOf != null) {
                    l2c.g();
                    return;
                }
                z = sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.o;
                if (z && !(sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.p) && (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (i44Var5 != null) {
                    aVarS = hw6.S(dVar, -880292845, new com.moloco.sdk.internal.n(tVar, i44Var5, z2));
                    if (z) {
                        dVar.O(-1024203648);
                        aVarS.invoke(dVar, 6);
                        dVar.p(false);
                    } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.p) {
                        dVar.O(-1024201856);
                        aVarS.invoke(dVar, 6);
                        dVar.p(false);
                    } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q) {
                        dVar.O(-1024199968);
                        aVarS.invoke(dVar, 6);
                        dVar.p(false);
                    } else {
                        dVar.O(-1685393183);
                        dVar.p(false);
                    }
                }
                i44Var6 = i44Var4;
            } else {
                dVar.J();
                int i5 = i3 & 16;
            }
            i44Var4 = i44Var3;
            dVar.q();
            i44Var5 = null;
            if (sVar != null) {
                boolValueOf = Boolean.valueOf(sVar.a());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.b(boolValueOf, Boolean.TRUE)) {
                i44Var5 = i44Var2;
            } else if (Intrinsics.b(boolValueOf, Boolean.FALSE)) {
                if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q) {
                    i44Var5 = i44Var;
                } else {
                    if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.o) {
                    }
                    i44Var5 = i44Var4;
                }
            } else if (boolValueOf != null) {
                l2c.g();
                return;
            }
            z = sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.o;
            if (z) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (i44Var5 != null) {
                aVarS = hw6.S(dVar, -880292845, new com.moloco.sdk.internal.n(tVar, i44Var5, z2));
                if (z) {
                    dVar.O(-1024203648);
                    aVarS.invoke(dVar, 6);
                    dVar.p(false);
                } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.p) {
                    dVar.O(-1024201856);
                    aVarS.invoke(dVar, 6);
                    dVar.p(false);
                } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q) {
                    dVar.O(-1024199968);
                    aVarS.invoke(dVar, 6);
                    dVar.p(false);
                } else {
                    dVar.O(-1685393183);
                    dVar.p(false);
                }
            }
            i44Var6 = i44Var4;
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    com.facebook.appevents.m.i(tVar, sVar, i44Var, i44Var2, i44Var6, (al1) obj, i2 | 1, i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void j(final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a aVar, final Function0 function0, final z44 z44Var, final bm6 bm6Var, al1 al1Var, final int i2) {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-595771397);
        int i3 = (dVar.e(aVar) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= dVar.e(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= dVar.e(z44Var) ? 256 : 128;
        }
        if ((i3 & 1171) == 1170 && dVar.x()) {
            dVar.J();
        } else {
            Unit unit = Unit.a;
            dVar.O(-602684476);
            boolean zE = dVar.e(aVar);
            Object objF = dVar.F();
            Object obj = zk1.a;
            if (zE || objF == obj) {
                objF = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.g.a(aVar, null);
                dVar.V(objF);
            }
            dVar.p(false);
            hya.c(dVar, unit, (Function2) objF);
            dVar.O(733328855);
            la6 la6VarC = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar);
            dVar.O(-1323940314);
            xe2 xe2Var = (xe2) dVar.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection = (LayoutDirection) dVar.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar = (j7b) dVar.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            Function0 function1 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(bm6Var);
            dVar.Q();
            if (dVar.O) {
                dVar.k(function1);
            } else {
                dVar.Y();
            }
            dVar.x = false;
            d94.O(dVar, la6VarC, androidx.compose.ui.node.a.e);
            d94.O(dVar, xe2Var, androidx.compose.ui.node.a.d);
            d94.O(dVar, layoutDirection, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA, js1.e(dVar, j7bVar, androidx.compose.ui.node.a.g, dVar), dVar, 2058660585);
            dVar.O(-2137368960);
            bm6 bm6VarA = androidx.compose.ui.platform.l.a(zl6.a, "DECContainer");
            dVar.O(491790676);
            boolean zE2 = dVar.e(function0) | dVar.e(aVar);
            Object objF2 = dVar.F();
            if (zE2 || objF2 == obj) {
                objF2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.g.b(function0, aVar, null);
                dVar.V(objF2);
            }
            dVar.p(false);
            bm6 bm6VarB = androidx.compose.ui.input.pointer.d.b(bm6VarA, unit, (Function2) objF2);
            String str = aVar.f1861h;
            dVar.O(491799591);
            Object objF3 = dVar.F();
            if (objF3 == obj) {
                objF3 = new com.moloco.sdk.service_locator.i(17);
                dVar.V(objF3);
            }
            dVar.p(false);
            a0.a(bm6VarB, str, (Function0) objF3, aVar.f1862i, dVar, 384);
            dVar.O(491803165);
            if (z44Var != null) {
                Object obj2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s) androidx.compose.runtime.e.b(aVar.j.f1876h, dVar, 0).getValue();
                dVar.O(1423888860);
                boolean zE3 = dVar.e(aVar);
                Object objF4 = dVar.F();
                if (zE3 || objF4 == obj) {
                    objF4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.g.c(aVar);
                    dVar.V(objF4);
                }
                Object obj3 = (KFunction) objF4;
                dVar.p(false);
                dVar.O(1423890616);
                boolean zE4 = dVar.e(aVar);
                Object objF5 = dVar.F();
                if (zE4 || objF5 == obj) {
                    objF5 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.g.d(aVar);
                    dVar.V(objF5);
                }
                dVar.p(false);
                z44Var.invoke(pr0.a, obj2, obj3, (KFunction) objF5, dVar, 6);
            }
            yz0.m(dVar, false, false, false, true);
            dVar.p(false);
            dVar.p(false);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    com.facebook.appevents.m.j(aVar, function0, z44Var, bm6Var, (al1) obj4, i2 | 1);
                    return Unit.a;
                }
            };
        }
    }

    public static final void k(final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.q qVar, final bm6 bm6Var, al1 al1Var, final int i2) {
        qVar.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-1230364815);
        int i3 = (dVar.e(qVar) ? 4 : 2) | i2 | (dVar.e(bm6Var) ? 32 : 16);
        if ((i3 & 19) == 18 && dVar.x()) {
            dVar.J();
        } else {
            dVar.O(-1944708127);
            Object objF = dVar.F();
            if (objF == zk1.a) {
                LinkedHashMap linkedHashMap = v.a;
                Object obj = v.a.get(Integer.valueOf(qVar.a));
                if (!(obj instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d)) {
                    obj = null;
                }
                objF = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d) obj;
                dVar.V(objF);
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d dVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d) objF;
            final int i4 = 0;
            dVar.p(false);
            if (dVar2 == null) {
                to8 to8VarR = dVar.r();
                if (to8VarR != null) {
                    to8VarR.d = new Function2(qVar, bm6Var, i2, i4) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.i1
                        public final /* synthetic */ int a;
                        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.q b;
                        public final /* synthetic */ bm6 c;

                        {
                            this.a = i4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            int i5 = this.a;
                            al1 al1Var2 = (al1) obj2;
                            ((Integer) obj3).getClass();
                            switch (i5) {
                                case 0:
                                    com.facebook.appevents.m.k(this.b, this.c, al1Var2, 1);
                                    break;
                                default:
                                    com.facebook.appevents.m.k(this.b, this.c, al1Var2, 1);
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    return;
                }
                return;
            }
            c0.k(dVar2, bm6Var, null, dVar, (i3 & 112) | 384);
        }
        to8 to8VarR2 = dVar.r();
        if (to8VarR2 != null) {
            final int i5 = 1;
            to8VarR2.d = new Function2(qVar, bm6Var, i2, i5) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.i1
                public final /* synthetic */ int a;
                public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.q b;
                public final /* synthetic */ bm6 c;

                {
                    this.a = i5;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    int i6 = this.a;
                    al1 al1Var2 = (al1) obj2;
                    ((Integer) obj3).getClass();
                    switch (i6) {
                        case 0:
                            com.facebook.appevents.m.k(this.b, this.c, al1Var2, 1);
                            break;
                        default:
                            com.facebook.appevents.m.k(this.b, this.c, al1Var2, 1);
                            break;
                    }
                    return Unit.a;
                }
            };
        }
    }

    public static final void l(HeadersBuilder headersBuilder, MediationInfo mediationInfo) {
        String str = Build.VERSION.RELEASE;
        headersBuilder.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("MolocoSDK/4.11.1;");
        if (mediationInfo != null) {
            sb.append("Mediator/" + mediationInfo.getName() + ';');
        }
        if (str != null) {
            sb.append("Android/" + str + ';');
        }
        headersBuilder.d("X-Moloco-User-Agent", sb.toString());
    }

    public static final boolean m(String str) {
        str.getClass();
        boolean zMatches = Patterns.WEB_URL.matcher(str).matches();
        if (!zMatches) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "HttpRequestClient", jl5.h("URL is invalid. ", str), null, false, 12, null);
        }
        return zMatches;
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d n(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d dVar) {
        dVar.getClass();
        switch (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.e.a[dVar.ordinal()]) {
            case 1:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_FULLSCREEN_WEBVIEW_CLIENT_UNRECOVERABLE_ERROR;
            case 2:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_FULLSCREEN_WEBVIEW_CLIENT_RENDER_PROCESS_GONE_ERROR;
            case 3:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_FULLSCREEN_WEBVIEW_LOAD_DATA_WITH_BASE_URL_ERROR;
            case 4:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_FULLSCREEN_WEBVIEW_PAGE_DIDNT_LOAD_ERROR;
            case 5:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_WEBVIEW_INTERNAL_TIMEOUT_ERROR;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return dVar;
            case 11:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_FULLSCREEN_WEBVIEW_CLIENT_UNRECOVERABLE_ERROR;
            case 12:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_FULLSCREEN_WEBVIEW_CLIENT_RENDER_PROCESS_GONE_ERROR;
            case 13:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_FULLSCREEN_WEBVIEW_LOAD_DATA_WITH_BASE_URL_ERROR;
            case 14:
                return com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d.MRAID_FULLSCREEN_WEBVIEW_PAGE_DIDNT_LOAD_ERROR;
            default:
                l2c.g();
                return null;
        }
    }

    public static final String o(String str, CodeChallengeMethod codeChallengeMethod) {
        str.getClass();
        codeChallengeMethod.getClass();
        if (!p(str)) {
            g0.f("Invalid Code Verifier.");
            return null;
        }
        if (codeChallengeMethod == CodeChallengeMethod.PLAIN) {
            return str;
        }
        try {
            byte[] bytes = str.getBytes(Charsets.b);
            bytes.getClass();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bytes, 0, bytes.length);
            String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
            strEncodeToString.getClass();
            return strEncodeToString;
        } catch (Exception e) {
            throw new FacebookException(e);
        }
    }

    public static final boolean p(String str) {
        if (str == null || str.length() == 0 || str.length() < 43 || str.length() > 128) {
            return false;
        }
        return new Regex("^[-._~A-Za-z0-9]+$").matches(str);
    }
}
