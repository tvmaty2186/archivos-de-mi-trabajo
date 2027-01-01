package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer;

import android.graphics.Bitmap;
import android.graphics.Color;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.p;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.w;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.z;
import defpackage.b46;
import defpackage.dv9;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e implements ir3 {
    public final /* synthetic */ c a;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a b;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.WebViewRenderingChecker", f = "WebViewRenderingChecker.kt", i = {0}, l = {34}, m = "isMostlyBlack", n = {"bitmap"}, s = {"L$0"})
    public final class a extends ContinuationImpl {
        public Object a;
        public /* synthetic */ Object b;
        public final /* synthetic */ i c;
        public int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(i iVar, Continuation<? super a> continuation) {
            super(continuation);
            this.c = iVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.c.a(null, 0.0f, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.WebViewRenderingChecker$isMostlyBlack$2", f = "WebViewRenderingChecker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Boolean>, Object> {
        public int a;
        public final /* synthetic */ Bitmap b;
        public final /* synthetic */ float c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Bitmap bitmap, float f, Continuation<? super b> continuation) {
            super(2, continuation);
            this.b = bitmap;
            this.c = f;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Boolean> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.b, this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            Bitmap bitmap = this.b;
            int height = bitmap.getHeight() * bitmap.getWidth();
            int[] iArr = new int[height];
            bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                if (i2 >= height) {
                    break;
                }
                int i6 = iArr[i2];
                int iAlpha = Color.alpha(i6);
                boolean z = iAlpha >= 200;
                if (z) {
                    i4++;
                } else if (iAlpha < 50) {
                    i5++;
                }
                if (z && Color.red(i6) < 10 && Color.green(i6) < 10 && Color.blue(i6) < 10) {
                    i3++;
                }
                i2++;
            }
            float f = i3 / height;
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sbM = jl5.m(height, i4, "Pixel breakdown: total=", ", opaque=", ", transparent=");
            dv9.r(i5, i3, ", opaqueBlack=", ", opaqueBlackRatio=", sbM);
            sbM.append(f);
            MolocoLogger.info$default(molocoLogger, "WebViewRenderingChecker", sbM.toString(), null, false, 12, null);
            return Boxing.boxBoolean(f >= this.c);
        }
    }

    public e(c cVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a aVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a aVar2) {
        this.a = cVar;
        this.b = aVar;
        this.c = aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    @Override // defpackage.ir3
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object emit(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.i.a aVar, Continuation continuation) {
        c$d$a$c c_d_a_c;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a aVar2;
        e eVar = this;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.i.a aVar3 = aVar;
        if (continuation instanceof c$d$a$c) {
            c_d_a_c = (c$d$a$c) continuation;
            int i2 = c_d_a_c.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c_d_a_c.e = i2 - Integer.MIN_VALUE;
            } else {
                c_d_a_c = new c$d$a$c(eVar, continuation);
            }
        } else {
            c_d_a_c = new c$d$a$c(eVar, continuation);
        }
        Object obj = c_d_a_c.c;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = c_d_a_c.e;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebView", "Playlist item displaying event received: " + aVar3, null, false, 12, null);
                pa2 pa2Var = ow2.a;
                yg4 yg4Var = b46.a;
                c$d$a$a c_d_a_a = new c$d$a$a(eVar.a, aVar3, null);
                c_d_a_c.a = eVar;
                c_d_a_c.b = aVar3;
                c_d_a_c.e = 1;
                if (ki1.S(yg4Var, c_d_a_a, c_d_a_c) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.i.a aVar4 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.i.a) c_d_a_c.b;
                e eVar2 = (e) c_d_a_c.a;
                kotlin.b.b(obj);
                aVar3 = aVar4;
                eVar = eVar2;
            }
            MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
            StringBuilder sb = new StringBuilder("Set playback: ");
            c cVar = eVar.a;
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.a aVar5 = eVar.b;
            sb.append(cVar.getSettings().getMediaPlaybackRequiresUserGesture());
            MolocoLogger.info$default(molocoLogger, "TemplateWebView", sb.toString(), null, false, 12, null);
            if (aVar3 == com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.events.handlers.i.a.MRAID) {
                MolocoLogger.info$default(molocoLogger, "TemplateWebView", "Playlist item displaying event is MRAID, setting orientation to: " + ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.b) aVar5).j.getValue(), null, false, 12, null);
                f0 f0Var = cVar.e;
                w wVar = (w) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.b) aVar5).j.getValue();
                wVar.getClass();
                p pVar = wVar.c;
                pVar.getClass();
                int i4 = z.a[pVar.ordinal()];
                if (i4 == 1) {
                    aVar2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.Portrait;
                } else if (i4 == 2) {
                    aVar2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.Landscape;
                } else {
                    if (i4 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    aVar2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.None;
                }
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.c cVar2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.c(aVar2, wVar.b);
                f0Var.getClass();
                f0Var.k(null, cVar2);
                ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.b) aVar5).a();
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a aVar6 = eVar.c;
                if (aVar6 != null) {
                    ki1.C(cVar.d, null, null, new c$d$a$b(aVar6, cVar, null), 3);
                }
            } else {
                MolocoLogger.info$default(molocoLogger, "TemplateWebView", "Playlist item displaying event is not MRAID, setting orientation to none", null, false, 12, null);
                f0 f0Var2 = cVar.e;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.c cVar3 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.c(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.None, true);
                f0Var2.getClass();
                f0Var2.k(null, cVar3);
            }
        } catch (Exception e) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateWebView", "Failed to access WebView settings", e, false, 8, null);
        }
        return Unit.a;
    }
}
