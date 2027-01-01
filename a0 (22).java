package com.moloco.sdk.internal.publisher;

import android.content.Context;
import android.graphics.Bitmap;
import android.transition.Fade;
import android.transition.TransitionManager;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.G;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.b.c;
import com.newleaf.app.android.victor.R;
import defpackage.av9;
import defpackage.b88;
import defpackage.dpa;
import defpackage.e88;
import defpackage.ir3;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.qr5;
import defpackage.uq1;
import defpackage.zr6;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a0 implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.m mVar;
        int i2;
        View lVar;
        uq1 uq1Var;
        int i3 = this.a;
        int i4 = 1;
        Object obj2 = this.b;
        switch (i3) {
            case 0:
                ((n) obj2).y.c();
                return Unit.a;
            case 1:
                Object objX = ((b88) ((e88) obj2)).f.x(new dpa(((dpa) obj).a), continuation);
                return objX == m55.getCOROUTINE_SUSPENDED() ? objX : Unit.a;
            case 2:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i adShowListener = ((G) obj2).getAdShowListener();
                if (adShowListener != null) {
                    adShowListener.c();
                }
                return Unit.a;
            case 3:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i iVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i) obj2;
                if (iVar != null) {
                    iVar.c();
                }
                return Unit.a;
            case 4:
                ((zr6) obj2).setValue(Integer.valueOf(((Number) obj).intValue()));
                return Unit.a;
            case 5:
                if (!((Boolean) obj).booleanValue() && (mVar = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.n) obj2).f1768h) != null) {
                    mVar.a = true;
                }
                return Unit.a;
            case 6:
                int i5 = ((dpa) obj).a;
                ((Function0) ((av9) obj2).getValue()).invoke();
                return Unit.a;
            case 7:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s sVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s) obj;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.b bVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.b) obj2;
                bVar.d = sVar;
                bVar.removeAllViews();
                if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.q) {
                    Context context = bVar.getContext();
                    context.getClass();
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.a.c cVarB = com.facebook.appevents.m.b(context, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.q) sVar);
                    if (cVarB != null) {
                        bVar.addView(cVarB, new FrameLayout.LayoutParams(-1, -1));
                    }
                } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r) {
                    Context context2 = bVar.getContext();
                    context2.getClass();
                    ImageView imageViewC = h1.c(context2, (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.r) sVar);
                    imageViewC.setLayoutParams(new FrameLayout.LayoutParams(imageViewC.getLayoutParams().width, imageViewC.getLayoutParams().height, 17));
                    bVar.addView(imageViewC);
                } else if (sVar != null) {
                    l2c.g();
                    return null;
                }
                return Unit.a;
            case 8:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s sVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s) obj;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k kVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k) obj2;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s sVar3 = kVar.e;
                DecelerateInterpolator decelerateInterpolator = kVar.g;
                if (Intrinsics.b(sVar2, sVar3)) {
                    return Unit.a;
                }
                kVar.e = sVar2;
                if (sVar2 == null) {
                    com.facebook.appevents.m.h(kVar, false, kVar.f, decelerateInterpolator, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.d(i4, kVar.getChildCount() > 0 ? kVar.getChildAt(0) : null, kVar));
                } else {
                    kVar.removeAllViews();
                    Context context3 = kVar.getContext();
                    context3.getClass();
                    kVar.addView(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.u(context3, sVar2, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.d0(kVar, 0), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.d0(kVar, i4)));
                    com.facebook.appevents.m.h(kVar, true, kVar.f, decelerateInterpolator, null);
                }
                return Unit.a;
            case 9:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s sVar4 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s) obj;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.y yVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.y) obj2;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.i0 i0Var = yVar.g;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b bVar2 = yVar.o;
                if (!Intrinsics.b(yVar.m, sVar4)) {
                    if (sVar4 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.o) {
                        Context context4 = yVar.getContext();
                        context4.getClass();
                        lVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.b(context4, ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.o) sVar4).a, i0Var != null ? i0Var.b : null);
                    } else if (sVar4 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q) {
                        qr5 qr5Var = yVar.j;
                        if (qr5Var == null) {
                            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "VastRendererView", "Skipping Linear rebuild: lifecycle not resolved (view detached?)", null, false, 12, null);
                        } else {
                            Context context5 = yVar.getContext();
                            context5.getClass();
                            lVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.l(context5, ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q) sVar4).a, i0Var != null ? i0Var.a : null, yVar.f1857h, qr5Var, yVar.c, yVar.d, yVar.e, yVar.f, yVar.f1858i);
                        }
                    } else {
                        if (!(sVar4 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.r) && !(sVar4 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.p) && sVar4 != null) {
                            l2c.g();
                            return null;
                        }
                        lVar = null;
                    }
                    yVar.m = sVar4;
                    if (lVar == null) {
                        lVar = yVar.p;
                    }
                    if (yVar.l != lVar) {
                        long integer = yVar.getResources().getInteger(R.integer.moloco_vast_renderer_crossfade_duration_ms);
                        Fade fade = new Fade();
                        fade.setDuration(integer);
                        TransitionManager.beginDelayedTransition(yVar, fade);
                        View view = yVar.l;
                        if (view != null) {
                            yVar.removeView(view);
                            yVar.l = null;
                        }
                        int childCount = yVar.getChildCount() - ((yVar.n != null ? 1 : 0) + (bVar2 != null ? 1 : 0));
                        if (childCount < 0) {
                            childCount = 0;
                        }
                        yVar.addView(lVar, childCount, new FrameLayout.LayoutParams(-1, -1, 1));
                        yVar.l = lVar;
                        if (yVar.getMeasuredWidth() > 0 && yVar.getMeasuredHeight() > 0) {
                            lVar.measure(View.MeasureSpec.makeMeasureSpec(yVar.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(yVar.getMeasuredHeight(), 1073741824));
                            lVar.layout(0, 0, yVar.getMeasuredWidth(), yVar.getMeasuredHeight());
                        }
                    }
                }
                if (bVar2 != null) {
                    if ((sVar4 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q) || (sVar4 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.o)) {
                        i2 = 0;
                    } else {
                        if (!(sVar4 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.r) && !(sVar4 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.p) && sVar4 != null) {
                            l2c.g();
                            return null;
                        }
                        i2 = 8;
                    }
                    bVar2.setVisibility(i2);
                }
                return Unit.a;
            default:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.b bVar3 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.b) obj2;
                if (((Boolean) obj).booleanValue()) {
                    Bitmap bitmap = bVar3.g;
                    if (bitmap != null) {
                        bVar3.setImageBitmap(bitmap);
                        bVar3.setVisibility(0);
                    } else if (!bVar3.f1873h && (uq1Var = bVar3.f) != null) {
                        bVar3.f1873h = true;
                        ki1.C(uq1Var, null, null, bVar3.new c(null), 3);
                    }
                } else {
                    int i6 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.b.f1872i;
                    bVar3.setVisibility(4);
                }
                return Unit.a;
        }
    }
}
