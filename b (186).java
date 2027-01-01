package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.os.Build;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import com.appsflyer.a;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.t;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.v;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.abc;
import defpackage.b46;
import defpackage.cv9;
import defpackage.jg8;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import defpackage.v10;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.c;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class b extends FrameLayout {
    public final String a;
    public final int b;
    public final int c;
    public final float d;
    public final t e;
    public final v f;
    public final cv9 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f1868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1869i;
    public final CoroutineContext j;
    public TextureView k;
    public k l;
    public uq1 m;
    public a n;
    public boolean o;
    public long p;
    public Boolean q;
    public boolean r;

    /* JADX INFO: renamed from: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.BlurredVideoBackgroundView$launchForegroundFollow$1", f = "BlurredVideoBackgroundView.kt", i = {}, l = {Sdk.SDKError.Reason.LINK_COMMAND_OPEN_FAILED_VALUE, Sdk.SDKError.Reason.AD_CLOSED_MISSING_HEARTBEAT_VALUE}, m = "invokeSuspend", n = {}, s = {})
    public final class C0365b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;
        public final /* synthetic */ k b;
        public final /* synthetic */ b c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0365b(k kVar, b bVar, Continuation<? super C0365b> continuation) {
            super(2, continuation);
            this.b = kVar;
            this.c = bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((C0365b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0365b(this.b, this.c, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0040, code lost:
        
            if (r1.collect(r4, r6) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r6.a
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1d
                if (r1 == r4) goto L19
                if (r1 == r3) goto L15
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r6)
                return r2
            L15:
                kotlin.b.b(r7)
                goto L43
            L19:
                kotlin.b.b(r7)
                goto L2b
            L1d:
                kotlin.b.b(r7)
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k r7 = r6.b
                r6.a = r4
                java.lang.Object r7 = r7.e(r6)
                if (r7 != r0) goto L2b
                goto L42
            L2b:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b r7 = r6.c
                r7.r = r4
                cv9 r1 = r7.g
                if (r1 == 0) goto L47
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.f r4 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.f
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.k r5 = r6.b
                r4.<init>(r7, r5, r3)
                r6.a = r3
                java.lang.Object r6 = r1.collect(r4, r6)
                if (r6 != r0) goto L43
            L42:
                return r0
            L43:
                defpackage.l57.j()
                return r2
            L47:
                r7.a()
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.blur.b.C0365b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, String str, int i2, int i3, float f, t tVar, v vVar, cv9 cv9Var) {
        super(context);
        pa2 pa2Var = ow2.a;
        yg4 yg4Var = b46.a.e;
        context.getClass();
        str.getClass();
        yg4Var.getClass();
        this.a = str;
        this.b = i2;
        this.c = i3;
        this.d = f;
        this.e = tVar;
        this.f = vVar;
        this.g = cv9Var;
        this.f1868h = 40.0f;
        this.f1869i = 2;
        this.j = yg4Var;
        this.o = true;
        setClickable(false);
        setFocusable(false);
        setImportantForAccessibility(2);
        setVisibility(4);
    }

    public static final void d(b bVar) {
        bVar.n = null;
        if (bVar.isAttachedToWindow() && bVar.l == null) {
            t tVar = bVar.e;
            k kVar = tVar != null ? (k) tVar.invoke() : null;
            if (kVar == null) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "BlurredVideoBg", "[blur] no live factory — gap stays black (API < 31?)", null, false, 12, null);
                return;
            }
            bVar.l = kVar;
            View viewC = kVar.c();
            TextureView textureView = viewC instanceof TextureView ? (TextureView) viewC : null;
            if (textureView == null) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "BlurredVideoBg", "[blur] live player has no TextureView — gap stays black", null, false, 12, null);
                textureView = null;
            } else {
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                StringBuilder sb = new StringBuilder("[blur] bringing up live layer (api=");
                int i2 = Build.VERSION.SDK_INT;
                MolocoLogger.info$default(molocoLogger, "BlurredVideoBg", v10.g(sb, i2, ')'), null, false, 12, null);
                if (i2 >= 31) {
                    float f = bVar.f1868h / bVar.f1869i;
                    textureView.setRenderEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP));
                }
                textureView.setAlpha(1.0f);
                bVar.addView(textureView, new FrameLayout.LayoutParams(-1, -1));
                bVar.c(textureView);
            }
            if (textureView == null) {
                return;
            }
            bVar.k = textureView;
            kVar.a(bVar.a);
            kVar.seekTo(bVar.p);
            bVar.a();
            uq1 uq1Var = bVar.m;
            if (uq1Var != null) {
                ki1.C(uq1Var, null, null, new C0365b(kVar, bVar, null), 3);
            }
        }
    }

    public final void a() {
        k kVar = this.l;
        if (kVar == null) {
            return;
        }
        Boolean bool = this.q;
        if ((bool != null ? bool.booleanValue() : this.o) && this.r) {
            kVar.play();
        } else {
            kVar.pause();
        }
    }

    public final void b(int i2, int i3) {
        int i4 = this.c;
        int i5 = this.b;
        if (i2 == 0 || i3 == 0 || i5 == 0 || i4 == 0) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "BlurredVideoBg", "[blur] gate skipped — dimensions not ready (view=" + i2 + 'x' + i3 + " creative=" + i5 + 'x' + i4 + ')', null, false, 12, null);
            return;
        }
        float fC = 0.0f;
        if (i5 > 0 && i4 > 0 && i2 > 0 && i3 > 0) {
            float f = i2;
            float f2 = i5;
            float f3 = i3;
            float f4 = i4;
            float fMin = Math.min(f / f2, f3 / f4);
            fC = jg8.c(1.0f - (((f4 * fMin) * (f2 * fMin)) / (f * f3)), 0.0f, 1.0f);
        }
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        StringBuilder sb = new StringBuilder("[blur] gate: view=");
        sb.append(i2);
        sb.append('x');
        sb.append(i3);
        sb.append(" creative=");
        sb.append(i5);
        sb.append('x');
        sb.append(i4);
        sb.append(" gap=");
        sb.append(fC);
        sb.append(" threshold=");
        float f5 = this.d;
        sb.append(f5);
        sb.append(" show=");
        sb.append(fC > f5);
        MolocoLogger.info$default(molocoLogger, "BlurredVideoBg", sb.toString(), null, false, 12, null);
        if (fC <= f5) {
            setVisibility(4);
            Runnable runnable = this.n;
            if (runnable != null) {
                removeCallbacks(runnable);
                this.n = null;
                return;
            }
            return;
        }
        setVisibility(0);
        if (this.l != null) {
            TextureView textureView = this.k;
            if (textureView != null) {
                c(textureView);
                return;
            }
            return;
        }
        if (this.n == null) {
            a aVar = new a(this, 10);
            this.n = aVar;
            post(aVar);
        }
    }

    public final void c(TextureView textureView) {
        int i2;
        int i3;
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        int i4 = this.f1869i;
        int i5 = width / i4;
        if (i5 < 1) {
            i5 = 1;
        }
        int i6 = height / i4;
        int i7 = i6 >= 1 ? i6 : 1;
        textureView.setPivotX(0.0f);
        textureView.setPivotY(0.0f);
        float f = i5;
        textureView.setScaleX(width / f);
        float f2 = height;
        float f3 = i7;
        textureView.setScaleY(f2 / f3);
        textureView.setLayoutParams(new FrameLayout.LayoutParams(i5, i7));
        if (i5 > 0 && i7 > 0 && (i2 = this.b) > 0 && (i3 = this.c) > 0) {
            float f4 = i2;
            float f5 = i3;
            float fMax = Math.max(f / f4, f3 / f5);
            Matrix matrix = new Matrix();
            matrix.setScale((f4 * fMax) / f, (f5 * fMax) / f3, f / 2.0f, f3 / 2.0f);
            textureView.setTransform(matrix);
        }
        textureView.measure(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), View.MeasureSpec.makeMeasureSpec(i7, 1073741824));
        textureView.layout(0, 0, i5, i7);
    }

    @Nullable
    public final k getLiveVideoPlayer$moloco_sdk_release() {
        return this.l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.m = abc.b(f.plus(c.a(), this.j));
        b(getWidth(), getHeight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.n;
        if (aVar != null) {
            removeCallbacks(aVar);
        }
        this.n = null;
        uq1 uq1Var = this.m;
        if (uq1Var != null) {
            abc.m(uq1Var, null);
        }
        this.m = null;
        k kVar = this.l;
        if (kVar != null) {
            kVar.destroy();
        }
        this.l = null;
        TextureView textureView = this.k;
        if (textureView != null) {
            removeView(textureView);
        }
        this.k = null;
        this.r = false;
        this.q = null;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        b(i2, i3);
    }

    public static /* synthetic */ void getLiveVideoPlayer$moloco_sdk_release$annotations() {
    }
}
