package com.moloco.sdk.internal;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.compose.ui.platform.ComposeView;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.moloco.sdk.internal.ortb.model.H;
import com.moloco.sdk.internal.ortb.model.a1;
import com.moloco.sdk.internal.ortb.model.g1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.f1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v;
import com.newleaf.app.android.victor.R;
import defpackage.as6;
import defpackage.cba;
import defpackage.dpa;
import defpackage.ee1;
import defpackage.gr3;
import defpackage.h44;
import defpackage.in7;
import defpackage.ju1;
import defpackage.kd1;
import defpackage.l2c;
import defpackage.m96;
import defpackage.mk3;
import defpackage.og1;
import defpackage.pq1;
import defpackage.u44;
import defpackage.uj0;
import defpackage.yk7;
import defpackage.yz2;
import java.io.IOException;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class r {
    public static final Lazy a = kotlin.a.b(new com.facebook.imageformat.d(6));
    public static final long b;
    public static final long c;
    public static final long d;

    static {
        int i2 = kd1.j;
        b = kd1.d;
        c = k0.a;
        d = yk7.b(30.0f, 30.0f);
    }

    public static final uj0 a(com.moloco.sdk.internal.ortb.model.w wVar, H h2) {
        uj0 uj0Var = mk3.f3646h;
        wVar.getClass();
        h2.getClass();
        H h3 = H.Top;
        if (h2 == h3 && (wVar == com.moloco.sdk.internal.ortb.model.w.Start || wVar == com.moloco.sdk.internal.ortb.model.w.Left)) {
            return uj0Var;
        }
        if (h2 == h3 && wVar == com.moloco.sdk.internal.ortb.model.w.Center) {
            return mk3.f3647i;
        }
        if (h2 == h3 && (wVar == com.moloco.sdk.internal.ortb.model.w.End || wVar == com.moloco.sdk.internal.ortb.model.w.Right)) {
            return mk3.j;
        }
        H h4 = H.Center;
        if (h2 == h4 && (wVar == com.moloco.sdk.internal.ortb.model.w.Start || wVar == com.moloco.sdk.internal.ortb.model.w.Left)) {
            return mk3.k;
        }
        if (h2 == h4 && wVar == com.moloco.sdk.internal.ortb.model.w.Center) {
            return mk3.l;
        }
        if (h2 == h4 && (wVar == com.moloco.sdk.internal.ortb.model.w.End || wVar == com.moloco.sdk.internal.ortb.model.w.Right)) {
            return mk3.m;
        }
        H h5 = H.Bottom;
        if (h2 == h5 && (wVar == com.moloco.sdk.internal.ortb.model.w.Start || wVar == com.moloco.sdk.internal.ortb.model.w.Left)) {
            return mk3.n;
        }
        if (h2 == h5 && wVar == com.moloco.sdk.internal.ortb.model.w.Center) {
            return mk3.o;
        }
        return (h2 == h5 && (wVar == com.moloco.sdk.internal.ortb.model.w.End || wVar == com.moloco.sdk.internal.ortb.model.w.Right)) ? mk3.p : uj0Var;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b] */
    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.k b(com.moloco.sdk.internal.ortb.model.d dVar, boolean z) {
        a1 a1Var;
        dpa dpaVar;
        com.moloco.sdk.internal.ortb.model.m mVar = dVar.b;
        int i2 = mVar.a;
        com.moloco.sdk.internal.ortb.model.o0 o0Var = dVar.f1635i;
        com.moloco.sdk.internal.ortb.model.i0 i0Var = dVar.j;
        int i3 = 0;
        final Function2 nVar = o0Var == null ? new n(z, mVar, i0Var) : new m(mVar, i3, dVar.m, i0Var);
        final long j = kd1.b;
        ?? r2 = new h44() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b
            @Override // defpackage.h44
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
                Context context = (Context) obj;
                WebView webView = (WebView) obj2;
                as6 as6Var = (as6) obj4;
                Function1 function1 = (Function1) obj5;
                Function0 function0 = (Function0) obj6;
                Function0 function2 = (Function0) obj7;
                boolean zBooleanValue = ((Boolean) obj10).booleanValue();
                context.getClass();
                webView.getClass();
                as6Var.getClass();
                function1.getClass();
                function0.getClass();
                function2.getClass();
                ComposeView composeView = new ComposeView(context, null, 6, 0);
                composeView.setId(R.id.moloco_fullscreen_ad_view_id);
                composeView.setContent(new androidx.compose.runtime.internal.a(553564605, true, new i(webView, as6Var, ((Integer) obj3).intValue(), function1, function0, function2, j, nVar, (v) obj8, (yz2) obj9, zBooleanValue, 1)));
                return composeView;
            }
        };
        if (o0Var != null && (a1Var = o0Var.e) != null && (dpaVar = a1Var.a) != null) {
            i3 = dpaVar.a;
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.k(i2, r2, i3, new n(z, mVar, (com.moloco.sdk.internal.ortb.model.i0) null), dVar.k, dVar.l);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n c(com.moloco.sdk.internal.ortb.model.d dVar) {
        dVar.getClass();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.k kVarB = b(dVar, false);
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n(e(dVar, false, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l()), kVarB, kVarB);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.x d(long j, long j2, long j3, g1 g1Var, androidx.compose.runtime.d dVar) throws XmlPullParserException, IOException {
        long jB;
        dVar.O(129538364);
        dVar.O(-1579260747);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.x xVarE = null;
        String lowerCase = null;
        if (g1Var != null) {
            String str = g1Var.c;
            if (str != null) {
                lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            }
            boolean z = !Intrinsics.b(lowerCase, TtmlNode.RIGHT);
            Boolean bool = g1Var.b;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
            String str2 = g1Var.a;
            if (str2 == null) {
                str2 = "play store";
            }
            String str3 = str2;
            kd1 kd1Var = g1Var.d;
            long j4 = kd1Var != null ? kd1Var.a : j3;
            kd1 kd1Var2 = g1Var.e;
            long j5 = kd1Var2 != null ? kd1Var2.a : j2;
            Integer num = g1Var.f;
            long jA = num != null ? ju1.A(num.intValue()) : cba.c;
            Integer num2 = g1Var.g;
            if (num2 != null) {
                float fIntValue = num2.intValue();
                jB = yk7.b(fIntValue, fIntValue);
            } else {
                jB = j;
            }
            dVar.O(1328580925);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.w wVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.w(str3, in7.B0(dVar, R.drawable.double_arrow_24), str3, jB, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.e, j5, z, zBooleanValue, j4, jA);
            dVar.p(false);
            xVarE = wVar;
        }
        dVar.p(false);
        if (xVarE == null) {
            xVarE = com.moloco.sdk.internal.publisher.w.e(in7.B0(dVar, 2131232235), j, j2, dVar, 4);
        }
        dVar.p(false);
        return xVarE;
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u e(com.moloco.sdk.internal.ortb.model.d dVar, boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l lVar) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.i0 i0Var;
        a1 a1Var;
        dpa dpaVar;
        boolean z2 = dVar.d.a;
        com.moloco.sdk.internal.ortb.model.m mVar = dVar.a;
        Boolean bool = mVar == null ? null : Boolean.TRUE;
        int i2 = 0;
        int i3 = mVar != null ? mVar.a : 0;
        com.moloco.sdk.internal.ortb.model.u uVar = dVar.g;
        int i4 = 1;
        boolean z3 = uVar != null && uVar.a && uVar.b;
        boolean z4 = uVar != null && uVar.a;
        com.moloco.sdk.internal.ortb.model.m mVar2 = dVar.b;
        int i5 = mVar2.a;
        com.moloco.sdk.internal.ortb.model.o0 o0Var = dVar.f1635i;
        int i6 = (o0Var == null || (a1Var = o0Var.e) == null || (dpaVar = a1Var.a) == null) ? 0 : dpaVar.a;
        Function2 pVar = new p(dVar, i2);
        Function2 nVar = new n(z, mVar2, dVar.j);
        Function2 pVar2 = new p(dVar, i4);
        p pVar3 = new p(dVar, 2);
        Function2 qVar = new q(dVar, z);
        if (dVar.f) {
            Lazy lazy = b0.a;
            i0Var = null;
        } else {
            i0Var = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.i0) b0.a.getValue();
        }
        Function2 pVar4 = new p(dVar, 3);
        int i7 = i3;
        Function2 pVar5 = new p(dVar, 4);
        boolean z5 = !z;
        final long j = kd1.b;
        if ((1537 & 2) != 0) {
            pVar = f1.b;
        }
        final Function2 function2 = pVar;
        if ((1537 & 4) != 0) {
            nVar = f1.c;
        }
        final Function2 function3 = nVar;
        if ((1537 & 8) != 0) {
            pVar2 = f1.d;
        }
        final Function2 function4 = pVar2;
        final Function2 function5 = (1537 & 16) != 0 ? function4 : pVar3;
        if ((1537 & 32) != 0) {
            qVar = f1.e;
        }
        final Function2 function6 = qVar;
        final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.i0 i0Var2 = (1537 & 64) != 0 ? null : i0Var;
        if ((1537 & 128) != 0) {
            pVar4 = f1.f;
        }
        final Function2 function7 = pVar4;
        if ((1537 & 256) != 0) {
            pVar5 = f1.g;
        }
        final Function2 function8 = pVar5;
        final f1 f1Var = f1.f1839h;
        Lazy lazy2 = com.moloco.sdk.service_locator.h.a;
        final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r rVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r();
        final boolean z6 = (1537 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? true : z5;
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u(z2, bool, i7, i5, i6, z3, z4, new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.t0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Context context = (Context) obj;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t tVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t) obj2;
                context.getClass();
                tVar.getClass();
                ComposeView composeView = new ComposeView(context, null, 6, 0);
                composeView.setId(R.id.moloco_fullscreen_ad_view_id);
                composeView.setContent(new androidx.compose.runtime.internal.a(-1482604196, true, new g1(tVar, j, function2, function3, function4, function5, function6, i0Var2, function7, function8, f1Var, rVar, z6, 1)));
                return composeView;
            }
        }, dVar.k, dVar.l, lVar);
    }

    public static final int f(com.moloco.sdk.internal.ortb.model.w wVar, H h2) {
        int i2;
        int i3;
        wVar.getClass();
        h2.getClass();
        int i4 = l.a[wVar.ordinal()];
        if (i4 == 1 || i4 == 2) {
            i2 = 8388611;
        } else if (i4 == 3) {
            i2 = 1;
        } else {
            if (i4 != 4 && i4 != 5) {
                l2c.g();
                return 0;
            }
            i2 = 8388613;
        }
        int i5 = l.b[h2.ordinal()];
        if (i5 == 1) {
            i3 = 48;
        } else if (i5 == 2) {
            i3 = 16;
        } else {
            if (i5 != 3) {
                l2c.g();
                return 0;
            }
            i3 = 80;
        }
        return i2 | i3;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n g(com.moloco.sdk.internal.ortb.model.d dVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l lVar) {
        Integer num;
        boolean z;
        boolean z2;
        boolean z3;
        com.moloco.sdk.internal.ortb.model.o0 o0Var;
        int i2;
        a1 a1Var;
        dpa dpaVar;
        dVar.getClass();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.k kVarB = b(dVar, true);
        com.moloco.sdk.internal.ortb.model.b bVar = dVar.d;
        final com.moloco.sdk.internal.ortb.model.f fVar = dVar.c;
        final com.moloco.sdk.internal.ortb.model.o oVar = dVar.f1634h;
        final boolean z4 = dVar.f;
        final int iI0 = in7.I0(bVar.e);
        kd1 kd1Var = bVar.g;
        final Integer numValueOf = kd1Var != null ? Integer.valueOf(in7.I0(kd1Var.a)) : null;
        final int iF = f(bVar.c, bVar.d);
        final int i3 = bVar.b;
        dpa dpaVar2 = bVar.f;
        final Integer numValueOf2 = dpaVar2 != null ? Integer.valueOf(dpaVar2.a) : null;
        final Integer numValueOf3 = fVar != null ? Integer.valueOf(in7.I0(fVar.d)) : null;
        final Integer numValueOf4 = fVar != null ? Integer.valueOf(f(fVar.b, fVar.c)) : null;
        Integer numValueOf5 = fVar != null ? Integer.valueOf(fVar.a) : null;
        Integer numValueOf6 = oVar != null ? Integer.valueOf(f(oVar.b, oVar.c)) : null;
        Integer numValueOf7 = oVar != null ? Integer.valueOf(oVar.a) : null;
        boolean z5 = bVar.a;
        final Integer num2 = numValueOf6;
        com.moloco.sdk.internal.ortb.model.m mVar = dVar.a;
        Boolean bool = mVar == null ? null : Boolean.TRUE;
        int i4 = mVar != null ? mVar.a : 0;
        com.moloco.sdk.internal.ortb.model.u uVar = dVar.g;
        if (uVar != null) {
            num = numValueOf7;
            z = true;
            if (uVar.a && uVar.b) {
                z2 = true;
            }
            if (uVar == null && uVar.a == z) {
                z3 = z;
            } else {
                z3 = false;
            }
            int i5 = dVar.b.a;
            o0Var = dVar.f1635i;
            if (o0Var != null || (a1Var = o0Var.e) == null || (dpaVar = a1Var.a) == null) {
                i2 = 0;
            } else {
                i2 = dpaVar.a;
            }
            final Integer num3 = numValueOf5;
            final Integer num4 = num;
            return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u(z5, bool, i4, i5, i2, z2, z3, new Function2() { // from class: com.moloco.sdk.internal.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.i0 i0Var;
                    Context context = (Context) obj;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t tVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t) obj2;
                    context.getClass();
                    tVar.getClass();
                    float f = context.getResources().getDisplayMetrics().density;
                    final int i6 = (int) (i3 * f);
                    Integer num5 = numValueOf2;
                    final int iIntValue = num5 != null ? (int) (num5.intValue() * f) : context.getResources().getDimensionPixelSize(R.dimen.moloco_banner_mute_button_size);
                    final int i7 = iI0;
                    final int i8 = iF;
                    final Integer num6 = numValueOf;
                    u44 u44Var = new u44() { // from class: com.moloco.sdk.internal.k
                        @Override // defpackage.u44
                        public final Object invoke(Object obj3, Object obj4, Object obj5) {
                            Context context2 = (Context) obj3;
                            gr3 gr3Var = (gr3) obj4;
                            gr3 gr3Var2 = (gr3) obj5;
                            context2.getClass();
                            gr3Var.getClass();
                            gr3Var2.getClass();
                            int i9 = iIntValue;
                            int iC = m96.c(i9 * 0.6f);
                            Integer num7 = num6;
                            return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n(context2, gr3Var, gr3Var2, i7, R.drawable.moloco_volume_off, R.drawable.moloco_volume_on, i9, iC, i8, i6, num7 != null ? num7.intValue() : pq1.getColor(context2, R.color.moloco_button_background));
                        }
                    };
                    u44 og1Var = fVar != null ? new og1(numValueOf3, 1, numValueOf4, num3) : d.j.a;
                    Function2 ee1Var = oVar != null ? new ee1(19, num2, num4) : d.k.a;
                    if (z4) {
                        Lazy lazy = b0.a;
                        i0Var = null;
                    } else {
                        i0Var = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.i0) b0.a.getValue();
                    }
                    return (View) h1.i(null, u44Var, og1Var, null, ee1Var, null, i0Var, null, false, null, 3345).invoke(context, tVar);
                }
            }, dVar.k, dVar.l, lVar), kVarB, kVarB);
        }
        num = numValueOf7;
        z = true;
        z2 = false;
        if (uVar == null) {
            z3 = false;
        } else {
            z3 = false;
        }
        int i6 = dVar.b.a;
        o0Var = dVar.f1635i;
        if (o0Var != null) {
            i2 = 0;
        } else {
            i2 = 0;
        }
        final Integer num5 = numValueOf5;
        final Integer num6 = num;
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.n(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.u(z5, bool, i4, i6, i2, z2, z3, new Function2() { // from class: com.moloco.sdk.internal.j
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.i0 i0Var;
                Context context = (Context) obj;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t tVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t) obj2;
                context.getClass();
                tVar.getClass();
                float f = context.getResources().getDisplayMetrics().density;
                final int i7 = (int) (i3 * f);
                Integer num7 = numValueOf2;
                final int iIntValue = num7 != null ? (int) (num7.intValue() * f) : context.getResources().getDimensionPixelSize(R.dimen.moloco_banner_mute_button_size);
                final int i8 = iI0;
                final int i9 = iF;
                final Integer num8 = numValueOf;
                u44 u44Var = new u44() { // from class: com.moloco.sdk.internal.k
                    @Override // defpackage.u44
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        Context context2 = (Context) obj3;
                        gr3 gr3Var = (gr3) obj4;
                        gr3 gr3Var2 = (gr3) obj5;
                        context2.getClass();
                        gr3Var.getClass();
                        gr3Var2.getClass();
                        int i10 = iIntValue;
                        int iC = m96.c(i10 * 0.6f);
                        Integer num9 = num8;
                        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.n(context2, gr3Var, gr3Var2, i8, R.drawable.moloco_volume_off, R.drawable.moloco_volume_on, i10, iC, i9, i7, num9 != null ? num9.intValue() : pq1.getColor(context2, R.color.moloco_button_background));
                    }
                };
                u44 og1Var = fVar != null ? new og1(numValueOf3, 1, numValueOf4, num5) : d.j.a;
                Function2 ee1Var = oVar != null ? new ee1(19, num2, num6) : d.k.a;
                if (z4) {
                    Lazy lazy = b0.a;
                    i0Var = null;
                } else {
                    i0Var = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.i0) b0.a.getValue();
                }
                return (View) h1.i(null, u44Var, og1Var, null, ee1Var, null, i0Var, null, false, null, 3345).invoke(context, tVar);
            }
        }, dVar.k, dVar.l, lVar), kVarB, kVarB);
    }
}
