package com.moloco.sdk.internal.publisher.nativead.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle$State;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.i0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p;
import defpackage.ds5;
import defpackage.fs5;
import defpackage.gr3;
import defpackage.qr5;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class e extends FrameLayout implements ds5, p {
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a a;
    public final fs5 b;
    public View c;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class b extends FunctionReferenceImpl implements Function2<Context, gr3, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k> {
        public static final b a = new b();

        public b() {
            super(2, h1.class, "defaultVastIconView", "defaultVastIconView(Landroid/content/Context;Lkotlinx/coroutines/flow/Flow;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/compose/LinearVastIconView;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k invoke(Context context, gr3 gr3Var) {
            context.getClass();
            gr3Var.getClass();
            return h1.h(context, gr3Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {
        public c(Object obj) {
            super(0, obj, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a.class, "onReplay", "onReplay()V", 0);
        }

        public final void a() {
            m mVar = (m) ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a) this.receiver);
            mVar.g();
            mVar.i(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.c.f);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    public e(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVar, r rVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar, com.moloco.sdk.internal.publisher.nativead.b.C0324b.a aVar2) {
        super(context);
        this.a = aVar;
        fs5 fs5Var = new fs5(this);
        this.b = fs5Var;
        fs5Var.h(Lifecycle$State.CREATED);
        qr5 lifecycle = getLifecycle();
        k kVar = new k(0);
        androidx.compose.runtime.internal.a aVar3 = l.a;
        View view = (View) h1.i(lifecycle, kVar, null, new k(1), b.a, null, new i0(aVar2, aVar2, aVar2), rVar, false, new c(aVar), 1536).invoke(context, aVar);
        bVar.a(view);
        this.c = view;
        addView(view, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        ((m) this.a).destroy();
        removeAllViews();
        this.c = null;
        fs5 fs5Var = this.b;
        Lifecycle$State lifecycle$State = fs5Var.d;
        Lifecycle$State lifecycle$State2 = Lifecycle$State.DESTROYED;
        if (lifecycle$State != lifecycle$State2) {
            fs5Var.h(lifecycle$State2);
        }
    }

    @Override // defpackage.ds5
    @NotNull
    public qr5 getLifecycle() {
        return this.b;
    }

    @Nullable
    public final View getVideoView$moloco_sdk_release() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "NativeAdVideoContainerView", "onAttachedToWindow", null, false, 12, null);
        this.b.h(hasWindowFocus() ? Lifecycle$State.RESUMED : Lifecycle$State.STARTED);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "NativeAdVideoContainerView", "onDetachedFromWindow", null, false, 12, null);
        fs5 fs5Var = this.b;
        if (fs5Var.d != Lifecycle$State.DESTROYED) {
            fs5Var.h(Lifecycle$State.CREATED);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        fs5 fs5Var = this.b;
        Lifecycle$State lifecycle$State = fs5Var.d;
        Lifecycle$State lifecycle$State2 = Lifecycle$State.STARTED;
        if (lifecycle$State.isAtLeast(lifecycle$State2)) {
            if (z) {
                lifecycle$State2 = Lifecycle$State.RESUMED;
            }
            fs5Var.h(lifecycle$State2);
        }
    }

    public static /* synthetic */ void getVideoView$moloco_sdk_release$annotations() {
    }
}
