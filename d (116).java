package com.moloco.sdk.internal;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle$Event;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.newleaf.app.android.victor.R;
import defpackage.ds5;
import defpackage.fs5;
import defpackage.gr3;
import defpackage.js1;
import defpackage.l8c;
import defpackage.n59;
import defpackage.o59;
import defpackage.p59;
import defpackage.px8;
import defpackage.q59;
import defpackage.qr5;
import defpackage.u44;
import defpackage.u58;
import defpackage.xz8;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d implements b, ds5, q59 {
    public final fs5 a = new fs5(this);
    public final o59 b = new o59(new p59(this, new u58(this, 16)));

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class j extends FunctionReferenceImpl implements u44 {
        public static final j a = new j();

        public j() {
            super(3, h1.class, "defaultProgressBarView", "defaultProgressBarView(Landroid/content/Context;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;)Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/compose/VastProgressBarView;", 1);
        }

        @Override // defpackage.u44
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.w invoke(Context context, gr3 gr3Var, gr3 gr3Var2) {
            context.getClass();
            gr3Var.getClass();
            gr3Var2.getClass();
            return h1.s(context, gr3Var, gr3Var2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class k extends FunctionReferenceImpl implements Function2<Context, gr3, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.k> {
        public static final k a = new k();

        public k() {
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

    public static final void a(d dVar, FrameLayout frameLayout) {
        fs5 fs5Var = dVar.a;
        View rootView = frameLayout.getRootView();
        if (rootView == null) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "RootView is absent, skipping", null, false, 12, null);
            return;
        }
        if (l8c.j(rootView) == null) {
            rootView.setTag(R.id.view_tree_saved_state_registry_owner, dVar);
            try {
                px8 px8Var = Result.Companion;
                dVar.b.a(null);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "ViewTreeSavedStateRegistryOwner is absent, setting custom one", null, false, 12, null);
        }
        if (xz8.D(rootView) == null) {
            rootView.setTag(R.id.view_tree_lifecycle_owner, dVar);
            fs5Var.f(Lifecycle$Event.ON_CREATE);
            fs5Var.f(Lifecycle$Event.ON_START);
            fs5Var.f(Lifecycle$Event.ON_RESUME);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "ViewTreeLifecycleOwner is absent, setting custom one", null, false, 12, null);
        }
    }

    @Override // defpackage.ds5
    public final qr5 getLifecycle() {
        return this.a;
    }

    @Override // defpackage.q59
    public final n59 getSavedStateRegistry() {
        return this.b.b;
    }
}
