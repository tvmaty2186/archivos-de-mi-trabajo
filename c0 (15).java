package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.LayoutDirection;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.facebook.appevents.OperationalDataEnum;
import com.facebook.appevents.ParameterClassification;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen.FullscreenWebviewActivity;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import defpackage.a54;
import defpackage.al1;
import defpackage.apa;
import defpackage.as6;
import defpackage.aw9;
import defpackage.b03;
import defpackage.bm6;
import defpackage.bx2;
import defpackage.ck6;
import defpackage.d94;
import defpackage.de1;
import defpackage.dpa;
import defpackage.e94;
import defpackage.fi9;
import defpackage.gr3;
import defpackage.hw6;
import defpackage.hya;
import defpackage.j7b;
import defpackage.js1;
import defpackage.jx6;
import defpackage.kd1;
import defpackage.kr6;
import defpackage.ks7;
import defpackage.kz8;
import defpackage.la6;
import defpackage.lb0;
import defpackage.lr6;
import defpackage.mk3;
import defpackage.mz8;
import defpackage.nu4;
import defpackage.oz;
import defpackage.pq1;
import defpackage.pr0;
import defpackage.q62;
import defpackage.r34;
import defpackage.rp9;
import defpackage.rq0;
import defpackage.sa2;
import defpackage.to8;
import defpackage.u44;
import defpackage.uj0;
import defpackage.v09;
import defpackage.v10;
import defpackage.xe2;
import defpackage.xi7;
import defpackage.xk1;
import defpackage.y44;
import defpackage.yk7;
import defpackage.yz0;
import defpackage.z44;
import defpackage.zg9;
import defpackage.zk1;
import defpackage.zl6;
import defpackage.zr6;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class c0 {
    public static final float a(int i2, int i3) {
        if (Integer.compare(Integer.MIN_VALUE ^ i3, -2147483647) <= 0) {
            return i2 == 0 ? 0.0f : 1.0f;
        }
        return (((float) ((((double) ((i2 >>> 31) << 30)) * 2.0d) + ((double) (i2 & Integer.MAX_VALUE)))) - 1.0f) / (((float) ((((double) ((i3 >>> 31) << 30)) * 2.0d) + ((double) (Integer.MAX_VALUE & i3)))) - 1.0f);
    }

    public static ImageView b(Context context, int i2, int i3, int i4, int i5, String str, Integer num, Function0 function0) {
        Drawable drawable;
        int color;
        context.getClass();
        int i6 = (i4 - i5) / 2;
        if (i6 < 0) {
            i6 = 0;
        }
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(i4, i4));
        if (num != null) {
            int iIntValue = num.intValue();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColor(iIntValue);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(1);
            gradientDrawable2.setColor(-1);
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.colorControlHighlight, typedValue, true) || (color = typedValue.data) == 0) {
                color = pq1.getColor(context, com.newleaf.app.android.victor.R.color.moloco_icon_button_ripple_fallback);
            }
            drawable = new RippleDrawable(ColorStateList.valueOf(color), gradientDrawable, gradientDrawable2);
        } else {
            drawable = pq1.getDrawable(context, com.newleaf.app.android.victor.R.drawable.moloco_icon_button_background);
        }
        imageView.setBackground(drawable);
        imageView.setPadding(i6, i6, i6, i6);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(i2);
        nu4.c(imageView, ColorStateList.valueOf(i3));
        imageView.setEnabled(true);
        imageView.setFocusable(true);
        imageView.setContentDescription(str);
        imageView.setOnClickListener(new com.moloco.sdk.internal.publisher.nativead.ui.h(1, function0));
        return imageView;
    }

    public static final androidx.compose.runtime.internal.a c(uj0 uj0Var, xi7 xi7Var, al1 al1Var, int i2) {
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(-1318345093);
        if ((i2 & 1) != 0) {
            uj0Var = mk3.n;
        }
        if ((i2 & 2) != 0) {
            v09 v09Var = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.d;
            xi7Var = new xi7(4.0f, 4.0f, 4.0f, 4.0f);
        }
        androidx.compose.runtime.internal.a aVarS = hw6.S(dVar, -903645392, new b0(uj0Var, xi7Var));
        dVar.p(false);
        return aVarS;
    }

    public static com.moloco.sdk.internal.publisher.b d(AdShowListener adShowListener, com.moloco.sdk.internal.services.p pVar, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar, Function0 function0, Function0 function1, AdFormatType adFormatType, com.moloco.sdk.acm.recorder.b bVar, Function0 function2, int i2) {
        com.moloco.sdk.internal.o0 o0Var = (com.moloco.sdk.internal.o0) com.moloco.sdk.internal.a.a.getValue();
        com.moloco.sdk.internal.t tVar = (com.moloco.sdk.internal.t) com.moloco.sdk.internal.u.a.getValue();
        com.facebook.d dVar = new com.facebook.d(bVar);
        Function0 function3 = (i2 & 1024) != 0 ? null : function2;
        pVar.getClass();
        iVar.getClass();
        o0Var.getClass();
        tVar.getClass();
        adFormatType.getClass();
        bVar.getClass();
        return new com.moloco.sdk.internal.publisher.b(adShowListener, pVar, iVar, function0, function1, o0Var, tVar, adFormatType, bVar, dVar, function3);
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m f(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.o0 o0Var, Context context, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar, boolean z, Boolean bool, int i2, int i3, int i4, boolean z2, boolean z3, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l lVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l lVar2) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.u uVar;
        aVar.getClass();
        o0Var.getClass();
        context.getClass();
        iVar.getClass();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.i iVar2 = aVar.a;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.w wVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.w(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f(iVar2, z, bool, i2, z2, z3, context, iVar, o0Var, lVar2, lVar));
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.b bVar = aVar.b;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.v vVar = null;
        if (bVar != null) {
            int i5 = i3 < 0 ? 0 : i3;
            apa apaVar = dpa.b;
            uVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.u(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g(bVar, i5, context, iVar, o0Var, z, lVar2));
        } else {
            uVar = null;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h0 h0Var = aVar.e;
        if (h0Var != null) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.h hVar = iVar2.g;
            int i6 = i4 < 0 ? 0 : i4;
            apa apaVar2 = dpa.b;
            vVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.v(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a(h0Var, hVar, i6, context, iVar, o0Var, lVar2));
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m(oz.v(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.y[]{wVar, uVar, vVar}), new com.moloco.sdk.internal.publisher.nativead.e(aVar.c, iVar2.f.n, aVar.d));
    }

    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b g(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.j jVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q qVar) {
        context.getClass();
        jVar.getClass();
        qVar.getClass();
        int i2 = 0;
        boolean z = Build.VERSION.SDK_INT >= 31;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f) jVar;
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b(context, fVar.u, fVar.g, fVar.f1870h, fVar.f, z ? new t(context, jVar, qVar, i2) : null, new v(jVar, i2), fVar.C);
    }

    public static void h() {
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        WeakReference weakReference = FullscreenWebviewActivity.y;
        MolocoLogger.info$default(molocoLogger, "FullscreenWebviewActivity", "Closing ad", null, false, 12, null);
        FullscreenWebviewActivity.y.clear();
        as6 as6Var = FullscreenWebviewActivity.B;
        if (as6Var != null) {
            ((kotlinx.coroutines.flow.f0) as6Var).k(null, Boolean.FALSE);
        }
        FullscreenWebviewActivity.B = null;
        FullscreenWebviewActivity fullscreenWebviewActivity = (FullscreenWebviewActivity) FullscreenWebviewActivity.z.get();
        if (fullscreenWebviewActivity != null && !fullscreenWebviewActivity.isFinishing() && !fullscreenWebviewActivity.isDestroyed()) {
            fullscreenWebviewActivity.finish();
        }
        FullscreenWebviewActivity.z.clear();
        FullscreenWebviewActivity.A.clear();
    }

    public static final void i(final bm6 bm6Var, final String str, final long j, final Function0 function0, al1 al1Var, final int i2) {
        int i3;
        Function0 function1;
        str.getClass();
        function0.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-1735772917);
        if ((i2 & 6) == 0) {
            i3 = (dVar.e(bm6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= dVar.e(null) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= dVar.e(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= dVar.d(j) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        }
        if ((i2 & 24576) == 0) {
            function1 = function0;
            i3 |= dVar.e(function1) ? 16384 : 8192;
        } else {
            function1 = function0;
        }
        if ((i3 & 9363) == 9362 && dVar.x()) {
            dVar.J();
        } else {
            dVar.L();
            if ((i2 & 1) != 0 && !dVar.w()) {
                dVar.J();
            }
            dVar.q();
            bm6 bm6VarE = androidx.compose.animation.b.e(androidx.compose.foundation.layout.m.f(androidx.compose.foundation.layout.m.b(bm6Var, 48.0f), 156.0f));
            xi7 xi7Var = new xi7(4.0f, 0.0f, 4.0f, 0.0f);
            androidx.compose.runtime.internal.a aVarS = hw6.S(dVar, 1553541117, new n0(str, j));
            int i4 = ((i3 >> 12) & 14) | 905969664;
            dVar.O(-1776134358);
            dVar.O(-492369756);
            Object objF = dVar.F();
            if (objF == zk1.a) {
                objF = new lr6();
                dVar.V(objF);
            }
            dVar.p(false);
            v09 v09Var = ((fi9) dVar.j(androidx.compose.material.h.a)).a;
            dVar.O(-2091313033);
            float f = e94.d;
            aw9 aw9Var = androidx.compose.material.b.a;
            rq0 rq0Var = new rq0(f, new rp9(kd1.a(((de1) dVar.j(aw9Var)).a(), 0.12f)));
            dVar.p(false);
            dVar.O(-2124406093);
            long jC = ((de1) dVar.j(aw9Var)).c();
            long jB = ((de1) dVar.j(aw9Var)).b();
            long jA = ((de1) dVar.j(aw9Var)).a();
            r34.r(dVar);
            q62 q62Var = new q62(jC, jB, jC, kd1.a(jA, 0.38f));
            dVar.p(false);
            androidx.compose.material.a.a(function1, bm6VarE, true, (kr6) objF, null, v09Var, rq0Var, q62Var, xi7Var, aVarS, dVar, i4 & 2147483646, 0);
            dVar.p(false);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    c0.i(bm6Var, str, j, function0, (al1) obj, i2 | 1);
                    return Unit.a;
                }
            };
        }
    }

    public static void j(Context context, kotlinx.coroutines.flow.f0 f0Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a aVar, com.moloco.sdk.acm.recorder.b bVar, kotlinx.coroutines.flow.f0 f0Var2) {
        f0Var.getClass();
        aVar.getClass();
        bVar.getClass();
        f0Var2.getClass();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        WeakReference weakReference = FullscreenWebviewActivity.y;
        MolocoLogger.info$default(molocoLogger, "FullscreenWebviewActivity", "Showing ad", null, false, 12, null);
        FullscreenWebviewActivity.y = new WeakReference(aVar);
        FullscreenWebviewActivity.B = f0Var;
        FullscreenWebviewActivity.C = f0Var2;
        FullscreenWebviewActivity.A = new WeakReference(bVar);
        Intent intent = new Intent(context, (Class<?>) FullscreenWebviewActivity.class);
        intent.setFlags(268435456);
        context.startActivity(intent);
    }

    public static final void k(final WebView webView, bm6 bm6Var, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.v vVar, al1 al1Var, int i2) {
        int i3;
        webView.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-1111633024);
        if ((i2 & 6) == 0) {
            i3 = (dVar.e(webView) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= dVar.e(bm6Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= dVar.e(vVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && dVar.x()) {
            dVar.J();
        } else {
            dVar.O(1539491972);
            dVar.O(1539459945);
            boolean zE = dVar.e(webView);
            Object objF = dVar.F();
            ck6 ck6Var = zk1.a;
            final int i4 = 0;
            if (zE || objF == ck6Var) {
                objF = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.a

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    /* JADX INFO: loaded from: classes3.dex */
                    public final class c extends FrameLayout {
                        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d a;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public c(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d dVar) {
                            super(context);
                            this.a = dVar;
                        }

                        @Override // android.view.ViewGroup, android.view.View
                        public final void onDetachedFromWindow() {
                            super.onDetachedFromWindow();
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d dVar = this.a;
                            ViewParent parent = dVar.getParent();
                            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                            if (viewGroup != null) {
                                viewGroup.removeView(dVar);
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i5 = i4;
                        WebView webView2 = webView;
                        switch (i5) {
                            case 0:
                                Context context = (Context) obj;
                                context.getClass();
                                FrameLayout frameLayout = new FrameLayout(context);
                                webView2.setBackgroundColor(0);
                                webView2.setVisibility(0);
                                frameLayout.addView(webView2, new ViewGroup.LayoutParams(-1, -1));
                                return frameLayout;
                            default:
                                ((bx2) obj).getClass();
                                return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h(webView2, 1);
                        }
                    }
                };
                dVar.V(objF);
            }
            dVar.p(false);
            androidx.compose.ui.viewinterop.b.a((Function1) objF, bm6Var, null, dVar, i3 & 112, 4);
            Unit unit = Unit.a;
            dVar.O(1539492737);
            final int i5 = 1;
            if (vVar != null) {
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b) vVar).b(hw6.S(dVar, 1018657295, new c(i5)), dVar, ((i3 >> 3) & 112) | 6);
            }
            dVar.p(false);
            dVar.p(false);
            dVar.O(1539499311);
            boolean zE2 = dVar.e(webView);
            Object objF2 = dVar.F();
            if (zE2 || objF2 == ck6Var) {
                objF2 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.a

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    /* JADX INFO: loaded from: classes3.dex */
                    public final class c extends FrameLayout {
                        public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d a;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public c(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d dVar) {
                            super(context);
                            this.a = dVar;
                        }

                        @Override // android.view.ViewGroup, android.view.View
                        public final void onDetachedFromWindow() {
                            super.onDetachedFromWindow();
                            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d dVar = this.a;
                            ViewParent parent = dVar.getParent();
                            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                            if (viewGroup != null) {
                                viewGroup.removeView(dVar);
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i6 = i5;
                        WebView webView2 = webView;
                        switch (i6) {
                            case 0:
                                Context context = (Context) obj;
                                context.getClass();
                                FrameLayout frameLayout = new FrameLayout(context);
                                webView2.setBackgroundColor(0);
                                webView2.setVisibility(0);
                                frameLayout.addView(webView2, new ViewGroup.LayoutParams(-1, -1));
                                return frameLayout;
                            default:
                                ((bx2) obj).getClass();
                                return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h(webView2, 1);
                        }
                    }
                };
                dVar.V(objF2);
            }
            dVar.p(false);
            hya.b(webView, (Function1) objF2, dVar);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.e(webView, bm6Var, vVar, i2, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0193  */
    /* JADX WARN: Code duplicated, block: B:111:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ff  */
    public static final void l(final androidx.compose.ui.graphics.painter.a aVar, final Function0 function0, bm6 bm6Var, boolean z, final String str, final long j, long j2, long j3, zg9 zg9Var, long j4, al1 al1Var, final int i2, final int i3) {
        bm6 bm6Var2;
        int i4;
        boolean z2;
        int i5;
        String str2;
        long j5;
        long j6;
        int i6;
        int i7;
        int i8;
        long j7;
        long j8;
        zg9 zg9Var2;
        long j9;
        long j10;
        Object objF;
        Function0 function1;
        androidx.compose.runtime.d dVar;
        final long j11;
        final boolean z3;
        final long j12;
        final long j13;
        final bm6 bm6Var3;
        final zg9 zg9Var3;
        aVar.getClass();
        function0.getClass();
        androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
        dVar2.P(-2002285559);
        int i9 = (dVar2.e(aVar) ? 4 : 2) | i2 | (dVar2.e(function0) ? 32 : 16);
        int i10 = i3 & 4;
        if (i10 != 0) {
            i4 = i9 | 384;
            bm6Var2 = bm6Var;
        } else {
            bm6Var2 = bm6Var;
            i4 = i9 | (dVar2.e(bm6Var2) ? 256 : 128);
        }
        int i11 = i3 & 8;
        if (i11 != 0) {
            i5 = i4 | 3072;
            z2 = z;
        } else {
            z2 = z;
            i5 = i4 | (dVar2.f(z2) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024);
        }
        if ((i2 & 24576) == 0) {
            str2 = str;
            i5 |= dVar2.e(str2) ? 16384 : 8192;
        } else {
            str2 = str;
        }
        if ((196608 & i2) == 0) {
            j5 = j;
            i5 |= dVar2.d(j5) ? 131072 : 65536;
        } else {
            j5 = j;
        }
        int i12 = i3 & 64;
        if (i12 != 0) {
            i6 = i5 | 1572864;
            j6 = j2;
        } else {
            j6 = j2;
            i6 = i5 | (dVar2.d(j6) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288);
        }
        int i13 = i6 | (((i3 & 128) == 0 && dVar2.d(j3)) ? 8388608 : 4194304);
        int i14 = i3 & 256;
        if (i14 != 0) {
            i7 = i13 | 100663296;
        } else {
            i7 = i13 | (dVar2.e(zg9Var) ? 67108864 : 33554432);
        }
        int i15 = i3 & 512;
        if (i15 != 0) {
            i8 = i7 | 805306368;
        } else {
            i8 = i7 | (dVar2.d(j4) ? 536870912 : 268435456);
        }
        if ((i8 & 306783379) == 306783378 && dVar2.x()) {
            dVar2.J();
            j11 = j3;
            zg9Var3 = zg9Var;
            dVar = dVar2;
            bm6Var3 = bm6Var2;
            z3 = z2;
            j12 = j6;
            j13 = j4;
        } else {
            dVar2.L();
            int i16 = i2 & 1;
            zl6 zl6Var = zl6.a;
            if (i16 == 0 || dVar2.w()) {
                if (i10 != 0) {
                    bm6Var2 = zl6Var;
                }
                if (i11 != 0) {
                    z2 = true;
                }
                j7 = i12 != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.b : j6;
                if ((i3 & 128) != 0) {
                    i8 &= -29360129;
                    j8 = j7;
                } else {
                    j8 = j3;
                }
                zg9 zg9Var4 = i14 != 0 ? com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.d : zg9Var;
                if (i15 != 0) {
                    zl6Var = zl6Var;
                    zg9Var2 = zg9Var4;
                    j10 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils.a.c;
                    j9 = j8;
                } else {
                    zg9Var2 = zg9Var4;
                    j9 = j8;
                }
                dVar2.q();
                bm6 bm6VarF = lb0.f(jx6.i(androidx.compose.foundation.layout.m.d(bm6Var2, j7), zg9Var2), j10, sa2.f4106h);
                ks7 ks7VarA = kz8.a(dVar2, 6, 6);
                dVar2.O(-1646968890);
                objF = dVar2.F();
                if (objF == zk1.a) {
                    objF = new lr6();
                    dVar2.V(objF);
                }
                dVar2.p(false);
                long j14 = j10;
                bm6 bm6VarD = androidx.compose.foundation.a.d(bm6VarF, (kr6) objF, ks7VarA, z2, str2, new mz8(0), function0);
                uj0 uj0Var = mk3.l;
                dVar2.O(733328855);
                la6 la6VarC = androidx.compose.foundation.layout.d.c(uj0Var, false, dVar2);
                dVar2.O(-1323940314);
                xe2 xe2Var = (xe2) dVar2.j(androidx.compose.ui.platform.h.e);
                LayoutDirection layoutDirection = (LayoutDirection) dVar2.j(androidx.compose.ui.platform.h.k);
                j7b j7bVar = (j7b) dVar2.j(androidx.compose.ui.platform.h.o);
                xk1.Y8.getClass();
                function1 = androidx.compose.ui.node.a.b;
                bm6 bm6Var4 = bm6Var2;
                androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(bm6VarD);
                dVar2.Q();
                zg9 zg9Var5 = zg9Var2;
                if (dVar2.O) {
                    dVar2.k(function1);
                } else {
                    dVar2.Y();
                }
                dVar2.x = false;
                d94.O(dVar2, la6VarC, androidx.compose.ui.node.a.e);
                d94.O(dVar2, xe2Var, androidx.compose.ui.node.a.d);
                d94.O(dVar2, layoutDirection, androidx.compose.ui.node.a.f);
                v10.q(0, aVarA, js1.e(dVar2, j7bVar, androidx.compose.ui.node.a.g, dVar2), dVar2, 2058660585);
                dVar2.O(-2137368960);
                androidx.compose.material.f.b(aVar, str, androidx.compose.foundation.layout.m.d(zl6Var, j9), j5, dVar2, (i8 & 14) | ((i8 >> 9) & 112) | ((i8 >> 6) & 7168), 0);
                dVar = dVar2;
                yz0.m(dVar, false, false, true, false);
                dVar.p(false);
                j11 = j9;
                z3 = z2;
                j12 = j7;
                j13 = j14;
                bm6Var3 = bm6Var4;
                zg9Var3 = zg9Var5;
            } else {
                dVar2.J();
                if ((i3 & 128) != 0) {
                    i8 &= -29360129;
                }
                j9 = j3;
                zg9Var2 = zg9Var;
                j7 = j6;
            }
            j10 = j4;
            dVar2.q();
            bm6 bm6VarF2 = lb0.f(jx6.i(androidx.compose.foundation.layout.m.d(bm6Var2, j7), zg9Var2), j10, sa2.f4106h);
            ks7 ks7VarA2 = kz8.a(dVar2, 6, 6);
            dVar2.O(-1646968890);
            objF = dVar2.F();
            if (objF == zk1.a) {
                objF = new lr6();
                dVar2.V(objF);
            }
            dVar2.p(false);
            long j15 = j10;
            bm6 bm6VarD2 = androidx.compose.foundation.a.d(bm6VarF2, (kr6) objF, ks7VarA2, z2, str2, new mz8(0), function0);
            uj0 uj0Var2 = mk3.l;
            dVar2.O(733328855);
            la6 la6VarC2 = androidx.compose.foundation.layout.d.c(uj0Var2, false, dVar2);
            dVar2.O(-1323940314);
            xe2 xe2Var2 = (xe2) dVar2.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection2 = (LayoutDirection) dVar2.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar2 = (j7b) dVar2.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            function1 = androidx.compose.ui.node.a.b;
            bm6 bm6Var5 = bm6Var2;
            androidx.compose.runtime.internal.a aVarA2 = androidx.compose.ui.layout.c.a(bm6VarD2);
            dVar2.Q();
            zg9 zg9Var6 = zg9Var2;
            if (dVar2.O) {
                dVar2.k(function1);
            } else {
                dVar2.Y();
            }
            dVar2.x = false;
            d94.O(dVar2, la6VarC2, androidx.compose.ui.node.a.e);
            d94.O(dVar2, xe2Var2, androidx.compose.ui.node.a.d);
            d94.O(dVar2, layoutDirection2, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA2, js1.e(dVar2, j7bVar2, androidx.compose.ui.node.a.g, dVar2), dVar2, 2058660585);
            dVar2.O(-2137368960);
            androidx.compose.material.f.b(aVar, str, androidx.compose.foundation.layout.m.d(zl6Var, j9), j5, dVar2, (i8 & 14) | ((i8 >> 9) & 112) | ((i8 >> 6) & 7168), 0);
            dVar = dVar2;
            yz0.m(dVar, false, false, true, false);
            dVar.p(false);
            j11 = j9;
            z3 = z2;
            j12 = j7;
            j13 = j15;
            bm6Var3 = bm6Var5;
            zg9Var3 = zg9Var6;
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int i17 = i2 | 1;
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0.l(aVar, function0, bm6Var3, z3, str, j, j12, j11, zg9Var3, j13, (al1) obj, i17, i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void n(final com.moloco.sdk.internal.ortb.model.i0 i0Var, final int i2, final int i3, final Function0 function0, al1 al1Var, final int i4) {
        int i5;
        boolean z;
        i0Var.getClass();
        function0.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.P(-1599911995);
        if ((i4 & 6) == 0) {
            i5 = (dVar.e(i0Var) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= dVar.c(i2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= dVar.c(i3) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= dVar.e(function0) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        }
        if ((i5 & 1171) == 1170 && dVar.x()) {
            dVar.J();
        } else {
            float f = i0Var.c;
            long jB = yk7.b(f, f);
            uj0 uj0VarA = com.moloco.sdk.internal.r.a(i0Var.e, i0Var.f);
            long j = i0Var.f1640h;
            long j2 = i0Var.g;
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.m.b;
            zl6 zl6Var = zl6.a;
            zl6Var.w(fVar);
            int i6 = i5;
            dVar.O(733328855);
            la6 la6VarC = androidx.compose.foundation.layout.d.c(uj0VarA, false, dVar);
            dVar.O(-1323940314);
            xe2 xe2Var = (xe2) dVar.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection = (LayoutDirection) dVar.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar = (j7b) dVar.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            Function0 function1 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(fVar);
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
            boolean z2 = i0Var.b;
            ck6 ck6Var = zk1.a;
            if (z2) {
                dVar.O(2067666933);
                dVar.O(-210384916);
                boolean zE = dVar.e("rewarded_countdown_timer");
                Object objF = dVar.F();
                if (zE || objF == ck6Var) {
                    objF = new com.moloco.sdk.acm.http.b(12);
                    dVar.V(objF);
                }
                dVar.p(false);
                int i7 = i6 << 18;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.k(j, j2, androidx.compose.ui.semantics.b.b(zl6Var, false, (Function1) objF), 0.0f, b03.b(jB), function0, null, i2, i3, dVar, ((i6 << 6) & 458752) | (29360128 & i7) | (234881024 & i7));
                z = false;
                dVar.p(false);
            } else {
                String str = i0Var.a;
                if (str == null || str.length() <= 0) {
                    z = false;
                    dVar.O(2069220715);
                    dVar.p(false);
                } else {
                    dVar.O(2068452876);
                    String str2 = i0Var.a;
                    dVar.O(-210357300);
                    boolean zE2 = dVar.e("rewarded_countdown_timer_custom");
                    Object objF2 = dVar.F();
                    if (zE2 || objF2 == ck6Var) {
                        objF2 = new com.moloco.sdk.acm.http.b(13);
                        dVar.V(objF2);
                    }
                    dVar.p(false);
                    int i8 = i6 << 21;
                    h1.k(j, j2, androidx.compose.ui.semantics.b.b(zl6Var, false, (Function1) objF2), 0.0f, b03.b(jB), function0, str2, null, i2, i3, dVar, (234881024 & i8) | (458752 & (i6 << 6)) | (1879048192 & i8));
                    z = false;
                    dVar.p(false);
                }
            }
            yz0.m(dVar, z, z, true, z);
            dVar.p(z);
        }
        to8 to8VarR = dVar.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    c0.n(i0Var, i2, i3, function0, (al1) obj, i4 | 1);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v37, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v38 */
    public static final void o(final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar, final Function0 function0, final bm6 bm6Var, final a54 a54Var, final y44 y44Var, final z44 z44Var, final a54 a54Var2, final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q qVar, final Function0 function1, al1 al1Var, final int i2) {
        Object obj;
        Object obj2;
        boolean z;
        boolean z2;
        Object obj3;
        Object obj4;
        int i3;
        Object obj5;
        androidx.compose.runtime.d dVar;
        Object obj6;
        ?? r13;
        Object obj7;
        Object obj8;
        androidx.compose.runtime.d dVar2;
        ck6 ck6Var = ck6.e;
        function1.getClass();
        androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var;
        dVar3.P(-1913678167);
        int i4 = i2 | (dVar3.e(fVar) ? 4 : 2) | (dVar3.e(function0) ? 32 : 16) | (dVar3.e(a54Var) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024) | (dVar3.e(y44Var) ? 16384 : 8192) | (dVar3.e(z44Var) ? 131072 : 65536) | (dVar3.e(a54Var2) ? ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288) | (dVar3.e(qVar) ? 8388608 : 4194304) | (dVar3.e(function1) ? 67108864 : 33554432);
        if ((38347923 & i4) == 38347922 && dVar3.x()) {
            dVar3.J();
            dVar2 = dVar3;
        } else {
            Unit unit = Unit.a;
            dVar3.O(1664880633);
            boolean zE = dVar3.e(fVar);
            Object objF = dVar3.F();
            Object obj9 = zk1.a;
            Object obj10 = objF;
            if (zE || objF == obj9) {
                Object aVar = new j.a(fVar, null);
                dVar3.V(aVar);
                obj10 = aVar;
            }
            dVar3.p(false);
            hya.c(dVar3, unit, (Function2) obj10);
            dVar3.O(733328855);
            la6 la6VarC = androidx.compose.foundation.layout.d.c(mk3.f3646h, false, dVar3);
            dVar3.O(-1323940314);
            xe2 xe2Var = (xe2) dVar3.j(androidx.compose.ui.platform.h.e);
            LayoutDirection layoutDirection = (LayoutDirection) dVar3.j(androidx.compose.ui.platform.h.k);
            j7b j7bVar = (j7b) dVar3.j(androidx.compose.ui.platform.h.o);
            xk1.Y8.getClass();
            Function0 function2 = androidx.compose.ui.node.a.b;
            androidx.compose.runtime.internal.a aVarA = androidx.compose.ui.layout.c.a(bm6Var);
            dVar3.Q();
            if (dVar3.O) {
                dVar3.k(function2);
            } else {
                dVar3.Y();
            }
            dVar3.x = false;
            d94.O(dVar3, la6VarC, androidx.compose.ui.node.a.e);
            d94.O(dVar3, xe2Var, androidx.compose.ui.node.a.d);
            d94.O(dVar3, layoutDirection, androidx.compose.ui.node.a.f);
            v10.q(0, aVarA, js1.e(dVar3, j7bVar, androidx.compose.ui.node.a.g, dVar3), dVar3, 2058660585);
            dVar3.O(-2137368960);
            zr6 zr6VarB = androidx.compose.runtime.e.b(fVar.p, dVar3, 0);
            zr6 zr6VarB2 = androidx.compose.runtime.e.b(fVar.n, dVar3, 0);
            dVar3.O(1087156611);
            Object objF2 = dVar3.F();
            Object obj11 = objF2;
            if (objF2 == obj9) {
                Object objF3 = androidx.compose.runtime.e.f(Boolean.FALSE, ck6Var);
                dVar3.V(objF3);
                obj11 = objF3;
            }
            final zr6 zr6Var = (zr6) obj11;
            dVar3.p(false);
            dVar3.O(1087159403);
            Object objF4 = dVar3.F();
            Object obj12 = objF4;
            if (objF4 == obj9) {
                Object objF5 = androidx.compose.runtime.e.f(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.m.a, ck6Var);
                dVar3.V(objF5);
                obj12 = objF5;
            }
            final zr6 zr6Var2 = (zr6) obj12;
            dVar3.p(false);
            dVar3.O(1087165392);
            Object objF6 = dVar3.F();
            Object obj13 = objF6;
            if (objF6 == obj9) {
                Object objF7 = androidx.compose.runtime.e.f(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u(Boolean.TRUE), ck6Var);
                dVar3.V(objF7);
                obj13 = objF7;
            }
            zr6 zr6Var3 = (zr6) obj13;
            dVar3.p(false);
            Context context = (Context) dVar3.j(AndroidCompositionLocals_androidKt.b);
            dVar3.O(1087181628);
            boolean zE2 = dVar3.e(fVar);
            Object objF8 = dVar3.F();
            if (zE2 || objF8 == obj9) {
                Object objG = fVar.e ? g(context, fVar, qVar) : null;
                dVar3.V(objG);
                objF8 = objG;
            }
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b bVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b) objF8;
            dVar3.p(false);
            dVar3.O(1087190324);
            if (bVar == null) {
                obj2 = obj9;
                z = false;
            } else {
                dVar3.O(1376203546);
                boolean zE3 = dVar3.e(bVar);
                Object objF9 = dVar3.F();
                if (zE3 || objF9 == obj9) {
                    obj = objF9;
                    Object bVar2 = new com.moloco.sdk.acm.db.b(bVar, 13);
                    dVar3.V(bVar2);
                    obj = bVar2;
                }
                dVar3.p(false);
                obj2 = obj9;
                androidx.compose.ui.viewinterop.b.a((Function1) obj, pr0.b(), null, dVar3, 0, 4);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u uVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u) zr6VarB.getValue();
                dVar3.O(1376207605);
                boolean zE4 = dVar3.e(bVar) | dVar3.e(zr6VarB);
                Object objF10 = dVar3.F();
                Object obj14 = objF10;
                if (zE4 || objF10 == obj2) {
                    Object bVar3 = new j.b(bVar, zr6VarB, null);
                    dVar3.V(bVar3);
                    obj14 = bVar3;
                }
                dVar3.p(false);
                hya.c(dVar3, uVar, (Function2) obj14);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u uVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u) zr6Var3.getValue();
                dVar3.O(1376210383);
                boolean zE5 = dVar3.e(zr6Var3) | dVar3.e(bVar);
                Object objF11 = dVar3.F();
                Object obj15 = objF11;
                if (zE5 || objF11 == obj2) {
                    Object cVar = new j.c(bVar, zr6Var3, null);
                    dVar3.V(cVar);
                    obj15 = cVar;
                }
                z = false;
                dVar3.p(false);
                hya.c(dVar3, uVar2, (Function2) obj15);
            }
            dVar3.p(z);
            String str = fVar.u;
            boolean z3 = fVar.t;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u uVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u) zr6Var3.getValue();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u uVar4 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.u) zr6VarB.getValue();
            boolean zBooleanValue = ((Boolean) zr6VarB2.getValue()).booleanValue();
            dVar3.O(1087210698);
            boolean zE6 = dVar3.e(fVar) | dVar3.e(zr6Var);
            Object objF12 = dVar3.F();
            if (zE6 || objF12 == obj2) {
                z2 = false;
                final boolean z4 = false ? 1 : 0;
                Object obj16 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.x

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    public final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c, Unit> {
                        public b(Object obj) {
                            super(1, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t.class, "onButtonRendered", "onButtonRendered(Lcom/moloco/sdk/xenoss/sdkdevkit/android/core/services/CustomUserEventBuilderService$UserInteraction$Button;)V", 0);
                        }

                        public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar) {
                            cVar.getClass();
                            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t) this.receiver)).k(cVar);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            a((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) obj);
                            return Unit.a;
                        }
                    }

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    public final /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {
                        public c(Object obj) {
                            super(0, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t.class, "onCTA", "onCTA()V", 0);
                        }

                        public final void a() {
                            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t) this.receiver)).d();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            a();
                            return Unit.a;
                        }
                    }

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    public final /* synthetic */ class d extends FunctionReferenceImpl implements Function1<com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c, Unit> {
                        public d(Object obj) {
                            super(1, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t.class, "onButtonRendered", "onButtonRendered(Lcom/moloco/sdk/xenoss/sdkdevkit/android/core/services/CustomUserEventBuilderService$UserInteraction$Button;)V", 0);
                        }

                        public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar) {
                            cVar.getClass();
                            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t) this.receiver)).k(cVar);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            a((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) obj);
                            return Unit.a;
                        }
                    }

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    public final /* synthetic */ class p extends FunctionReferenceImpl implements u44 {
                        public static final p a = new p();

                        public p() {
                            super(3, h1.class, "defaultMuteButtonView", "defaultMuteButtonView(Landroid/content/Context;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/compose/MuteButtonView;", 1);
                        }

                        @Override // defpackage.u44
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final n invoke(Context context, gr3 gr3Var, gr3 gr3Var2) {
                            context.getClass();
                            gr3Var.getClass();
                            gr3Var2.getClass();
                            return new n(context, gr3Var, gr3Var2, 2040);
                        }
                    }

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    public final /* synthetic */ class q extends FunctionReferenceImpl implements u44 {
                        public static final q a = new q();

                        public q() {
                            super(3, h1.class, "defaultProgressBarView", "defaultProgressBarView(Landroid/content/Context;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/compose/VastProgressBarView;", 1);
                        }

                        @Override // defpackage.u44
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final w invoke(Context context, gr3 gr3Var, gr3 gr3Var2) {
                            context.getClass();
                            gr3Var.getClass();
                            gr3Var2.getClass();
                            return h1.s(context, gr3Var, gr3Var2);
                        }
                    }

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    public final /* synthetic */ class r extends FunctionReferenceImpl implements Function2<Context, gr3, k> {
                        public static final r a = new r();

                        public r() {
                            super(2, h1.class, "defaultVastIconView", "defaultVastIconView(Landroid/content/Context;Lkotlinx/coroutines/flow/Flow;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/compose/LinearVastIconView;", 1);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final k invoke(Context context, gr3 gr3Var) {
                            context.getClass();
                            gr3Var.getClass();
                            return h1.h(context, gr3Var);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj17) {
                        int i5 = z4;
                        zr6 zr6Var4 = zr6Var;
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar2 = fVar;
                        switch (i5) {
                            case 0:
                                Boolean bool = (Boolean) obj17;
                                bool.booleanValue();
                                kotlinx.coroutines.flow.f0 f0Var = fVar2.B;
                                f0Var.getClass();
                                f0Var.k(null, bool);
                                zr6Var4.setValue(bool);
                                break;
                            default:
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) obj17;
                                pVar.getClass();
                                fVar2.d(pVar);
                                zr6Var4.setValue(pVar);
                                break;
                        }
                        return Unit.a;
                    }
                };
                dVar3.V(obj16);
                obj3 = obj16;
            } else {
                z2 = false;
                obj3 = objF12;
            }
            Function1 function3 = (Function1) obj3;
            dVar3.p(z2);
            dVar3.O(1087214606);
            boolean zE7 = dVar3.e(fVar);
            Object objF13 = dVar3.F();
            Object obj17 = objF13;
            if (zE7 || objF13 == obj2) {
                Object bVar4 = new com.moloco.sdk.acm.db.b(fVar, 14);
                dVar3.V(bVar4);
                obj17 = bVar4;
            }
            Function1 function4 = (Function1) obj17;
            dVar3.p(false);
            dVar3.O(1087222888);
            boolean zE8 = dVar3.e(fVar) | dVar3.e(zr6Var2);
            Object objF14 = dVar3.F();
            final int i5 = 1;
            Object obj18 = objF14;
            if (zE8 || objF14 == obj2) {
                Object obj19 = new Function1() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.x

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    public final /* synthetic */ class b extends FunctionReferenceImpl implements Function1<com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c, Unit> {
                        public b(Object obj) {
                            super(1, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t.class, "onButtonRendered", "onButtonRendered(Lcom/moloco/sdk/xenoss/sdkdevkit/android/core/services/CustomUserEventBuilderService$UserInteraction$Button;)V", 0);
                        }

                        public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar) {
                            cVar.getClass();
                            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t) this.receiver)).k(cVar);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            a((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) obj);
                            return Unit.a;
                        }
                    }

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    public final /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {
                        public c(Object obj) {
                            super(0, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t.class, "onCTA", "onCTA()V", 0);
                        }

                        public final void a() {
                            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t) this.receiver)).d();
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            a();
                            return Unit.a;
                        }
                    }

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    public final /* synthetic */ class d extends FunctionReferenceImpl implements Function1<com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c, Unit> {
                        public d(Object obj) {
                            super(1, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t.class, "onButtonRendered", "onButtonRendered(Lcom/moloco/sdk/xenoss/sdkdevkit/android/core/services/CustomUserEventBuilderService$UserInteraction$Button;)V", 0);
                        }

                        public final void a(com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c cVar) {
                            cVar.getClass();
                            ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t) this.receiver)).k(cVar);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            a((com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c) obj);
                            return Unit.a;
                        }
                    }

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    public final /* synthetic */ class p extends FunctionReferenceImpl implements u44 {
                        public static final p a = new p();

                        public p() {
                            super(3, h1.class, "defaultMuteButtonView", "defaultMuteButtonView(Landroid/content/Context;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/compose/MuteButtonView;", 1);
                        }

                        @Override // defpackage.u44
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final n invoke(Context context, gr3 gr3Var, gr3 gr3Var2) {
                            context.getClass();
                            gr3Var.getClass();
                            gr3Var2.getClass();
                            return new n(context, gr3Var, gr3Var2, 2040);
                        }
                    }

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    public final /* synthetic */ class q extends FunctionReferenceImpl implements u44 {
                        public static final q a = new q();

                        public q() {
                            super(3, h1.class, "defaultProgressBarView", "defaultProgressBarView(Landroid/content/Context;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/compose/VastProgressBarView;", 1);
                        }

                        @Override // defpackage.u44
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final w invoke(Context context, gr3 gr3Var, gr3 gr3Var2) {
                            context.getClass();
                            gr3Var.getClass();
                            gr3Var2.getClass();
                            return h1.s(context, gr3Var, gr3Var2);
                        }
                    }

                    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
                    public final /* synthetic */ class r extends FunctionReferenceImpl implements Function2<Context, gr3, k> {
                        public static final r a = new r();

                        public r() {
                            super(2, h1.class, "defaultVastIconView", "defaultVastIconView(Landroid/content/Context;Lkotlinx/coroutines/flow/Flow;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/compose/LinearVastIconView;", 1);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final k invoke(Context context, gr3 gr3Var) {
                            context.getClass();
                            gr3Var.getClass();
                            return h1.h(context, gr3Var);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj110) {
                        int i6 = i5;
                        zr6 zr6Var4 = zr6Var2;
                        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar2 = fVar;
                        switch (i6) {
                            case 0:
                                Boolean bool = (Boolean) obj110;
                                bool.booleanValue();
                                kotlinx.coroutines.flow.f0 f0Var = fVar2.B;
                                f0Var.getClass();
                                f0Var.k(null, bool);
                                zr6Var4.setValue(bool);
                                break;
                            default:
                                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) obj110;
                                pVar.getClass();
                                fVar2.d(pVar);
                                zr6Var4.setValue(pVar);
                                break;
                        }
                        return Unit.a;
                    }
                };
                dVar3.V(obj19);
                obj18 = obj19;
            }
            Function1 function5 = (Function1) obj18;
            dVar3.p(false);
            dVar3.O(1087226495);
            boolean zE9 = dVar3.e(fVar);
            Object objF15 = dVar3.F();
            Object obj20 = objF15;
            if (zE9 || objF15 == obj2) {
                Object fVar2 = new j.f(fVar);
                dVar3.V(fVar2);
                obj20 = fVar2;
            }
            dVar3.p(false);
            Function1 function6 = (Function1) ((KFunction) obj20);
            bm6 bm6VarB = pr0.b();
            dVar3.O(1087230676);
            boolean zE10 = dVar3.e(function0) | dVar3.e(fVar);
            Object objF16 = dVar3.F();
            if (zE10 || objF16 == obj2) {
                Object gVar = new j.g(function0, fVar, null);
                dVar3.V(gVar);
                obj4 = gVar;
            } else {
                obj4 = objF16;
            }
            dVar3.p(false);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.o(str, z3, uVar3, uVar4, zBooleanValue, function3, function4, qVar, function5, function6, androidx.compose.ui.input.pointer.d.b(bm6VarB, unit, (Function2) obj4), dVar3, i4 & 29360128);
            androidx.compose.runtime.d dVar4 = dVar3;
            dVar4.O(1087250070);
            boolean zE11 = dVar4.e(fVar);
            Object objF17 = dVar4.F();
            Object obj21 = objF17;
            if (zE11 || objF17 == obj2) {
                Object objC = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a.c(context, fVar);
                dVar4.V(objC);
                obj21 = objC;
            }
            Object obj22 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.b) obj21;
            dVar4.p(false);
            dVar4.O(1087253763);
            boolean zE12 = dVar4.e(obj22);
            Object objF18 = dVar4.F();
            Object obj23 = objF18;
            if (zE12 || objF18 == obj2) {
                Object bVar5 = new com.moloco.sdk.acm.db.b(obj22, 15);
                dVar4.V(bVar5);
                obj23 = bVar5;
            }
            dVar4.p(false);
            androidx.compose.ui.viewinterop.b.a((Function1) obj23, pr0.b(), null, dVar4, 0, 4);
            dVar4.O(1087257513);
            Object obj24 = pr0.a;
            if (a54Var2 == null) {
                i3 = 1;
                dVar = dVar4;
            } else {
                dVar4.O(1376269900);
                boolean zE13 = dVar4.e(zr6Var3);
                Object objF19 = dVar4.F();
                if (zE13 || objF19 == obj2) {
                    i3 = 1;
                    Object cVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.rewardedcountdowntimer.c(zr6Var3, i3);
                    dVar4.V(cVar2);
                    obj5 = cVar2;
                } else {
                    i3 = 1;
                    obj5 = objF19;
                }
                dVar4.p(false);
                Object obj25 = (Boolean) zr6Var.getValue();
                obj25.getClass();
                a54Var2.invoke(obj24, obj25, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) zr6Var2.getValue(), (Function1) obj5, function1, dVar4, Integer.valueOf(((i4 >> 12) & 57344) | 3078));
                dVar = dVar4;
            }
            dVar.p(false);
            boolean z5 = (((Boolean) zr6Var.getValue()).booleanValue() || !(((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) zr6Var2.getValue()) instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.l)) ? i3 : 0;
            dVar.O(1087276681);
            if (a54Var == null) {
                obj7 = 6;
                r13 = 0;
            } else {
                Object objValueOf = Boolean.valueOf(z5);
                Object obj26 = (Boolean) zr6VarB2.getValue();
                obj26.getClass();
                dVar.O(1376289336);
                boolean zE14 = dVar.e(fVar);
                Object objF20 = dVar.F();
                if (zE14 || objF20 == obj2) {
                    obj6 = objF20;
                    Object bVar6 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.b(fVar, 5);
                    dVar.V(bVar6);
                    obj6 = bVar6;
                }
                Object obj27 = (Function2) obj6;
                dVar.p(false);
                dVar.O(1376294755);
                boolean zE15 = dVar.e(fVar);
                Object objF21 = dVar.F();
                Object obj28 = objF21;
                if (zE15 || objF21 == obj2) {
                    Object hVar = new j.h(fVar);
                    dVar.V(hVar);
                    obj28 = hVar;
                }
                r13 = 0;
                dVar.p(false);
                a54Var.invoke(obj24, objValueOf, obj26, obj27, (KFunction) obj28, dVar, 6);
                obj7 = 6;
            }
            dVar.p(r13);
            dVar.O(1087285290);
            if (y44Var != null) {
                Object obj29 = (Boolean) zr6Var.getValue();
                obj29.getClass();
                y44Var.invoke(obj24, obj29, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) zr6Var2.getValue(), dVar, obj7);
            }
            dVar.p(r13);
            dVar.O(1087288082);
            if (z44Var != null) {
                Object obj30 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s) androidx.compose.runtime.e.b(fVar.A, dVar, r13).getValue();
                dVar.O(1376303953);
                boolean zE16 = dVar.e(fVar);
                Object objF22 = dVar.F();
                if (zE16 || objF22 == obj2) {
                    obj8 = objF22;
                    Object dVar5 = new j.d(fVar);
                    dVar.V(dVar5);
                    obj8 = dVar5;
                }
                Object obj31 = (KFunction) obj8;
                dVar.p(r13);
                dVar.O(1376305709);
                boolean zE17 = dVar.e(fVar);
                Object objF23 = dVar.F();
                Object obj32 = objF23;
                if (zE17 || objF23 == obj2) {
                    Object eVar = new j.e(fVar);
                    dVar.V(eVar);
                    obj32 = eVar;
                }
                dVar.p(r13);
                z44Var.invoke(obj24, obj30, obj31, (KFunction) obj32, dVar, obj7);
            }
            yz0.m(dVar, r13, r13, r13, i3);
            dVar.p(r13);
            dVar.p(r13);
            dVar2 = dVar;
        }
        to8 to8VarR = dVar2.r();
        if (to8VarR != null) {
            to8VarR.d = new Function2(function0, bm6Var, a54Var, y44Var, z44Var, a54Var2, qVar, function1, i2) { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.z
                public final /* synthetic */ Function0 b;
                public final /* synthetic */ bm6 c;
                public final /* synthetic */ a54 d;
                public final /* synthetic */ y44 e;
                public final /* synthetic */ z44 f;
                public final /* synthetic */ a54 g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q f1859h;

                /* JADX INFO: renamed from: i, reason: collision with root package name */
                public final /* synthetic */ Function0 f1860i;

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj33, Object obj34) {
                    ((Integer) obj34).getClass();
                    c0.o(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.f1859h, this.f1860i, (al1) obj33, 385);
                    return Unit.a;
                }
            };
        }
    }

    public static void p(OperationalDataEnum operationalDataEnum, String str, String str2, Bundle bundle, com.facebook.appevents.p pVar) {
        operationalDataEnum.getClass();
        str.getClass();
        str2.getClass();
        bundle.getClass();
        pVar.getClass();
        int i2 = com.facebook.appevents.o.$EnumSwitchMapping$0[s(operationalDataEnum, str).ordinal()];
        if (i2 == 1) {
            bundle.putCharSequence(str, str2);
            return;
        }
        if (i2 == 2) {
            pVar.a(operationalDataEnum, str, str2);
        } else {
            if (i2 != 3) {
                return;
            }
            pVar.a(operationalDataEnum, str, str2);
            bundle.putCharSequence(str, str2);
        }
    }

    public static Pair q(OperationalDataEnum operationalDataEnum, String str, String str2, Bundle bundle, com.facebook.appevents.p pVar) {
        operationalDataEnum.getClass();
        str.getClass();
        int i2 = com.facebook.appevents.o.$EnumSwitchMapping$0[s(operationalDataEnum, str).ordinal()];
        if (i2 == 1) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putCharSequence(str, str2);
        } else if (i2 == 2) {
            if (pVar == null) {
                pVar = new com.facebook.appevents.p();
            }
            pVar.a(operationalDataEnum, str, str2);
        } else if (i2 == 3) {
            if (pVar == null) {
                pVar = new com.facebook.appevents.p();
            }
            if (bundle == null) {
                bundle = new Bundle();
            }
            pVar.a(operationalDataEnum, str, str2);
            bundle.putCharSequence(str, str2);
        }
        return new Pair(bundle, pVar);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    public static Object r(OperationalDataEnum operationalDataEnum, String str, Bundle bundle, com.facebook.appevents.p pVar) {
        Object obj;
        Map map;
        operationalDataEnum.getClass();
        str.getClass();
        if (pVar != null) {
            LinkedHashMap linkedHashMap = pVar.a;
            if (linkedHashMap.containsKey(operationalDataEnum) && (map = (Map) linkedHashMap.get(operationalDataEnum)) != null) {
                obj = map.get(str);
            } else {
                obj = null;
            }
        } else {
            obj = null;
        }
        return obj == null ? bundle != null ? bundle.getCharSequence(str) : null : obj;
    }

    public static ParameterClassification s(OperationalDataEnum operationalDataEnum, String str) {
        operationalDataEnum.getClass();
        str.getClass();
        Map map = com.facebook.appevents.p.b;
        Pair pair = (Pair) map.get(operationalDataEnum);
        Set set = pair != null ? (Set) pair.getFirst() : null;
        Pair pair2 = (Pair) map.get(operationalDataEnum);
        Set set2 = pair2 != null ? (Set) pair2.getSecond() : null;
        if (set == null || !set.contains(str)) {
            return (set2 == null || !set2.contains(str)) ? ParameterClassification.CustomData : ParameterClassification.CustomAndOperationalData;
        }
        return ParameterClassification.OperationalData;
    }

    public static final boolean t(float f) {
        return Float.compare(f, Float.NaN) == 0;
    }
}
