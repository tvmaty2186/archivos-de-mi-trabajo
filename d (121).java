package com.moloco.sdk.internal.publisher.nativead.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Lifecycle$Event;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.scheduling.d$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p;
import com.newleaf.app.android.victor.R;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.px8;
import defpackage.vr9;
import defpackage.xz8;
import defpackage.y02;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"ViewConstructor"})
public final class d extends FrameLayout implements p {
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a a;
    public final com.moloco.sdk.internal.b b;
    public ComposeView c;

    public d(Context context, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVar, r rVar, com.moloco.sdk.internal.b bVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2, com.moloco.sdk.internal.publisher.nativead.b.C0324b.a aVar2) {
        super(context);
        this.a = aVar;
        this.b = bVar;
        androidx.compose.runtime.internal.a aVar3 = new androidx.compose.runtime.internal.a(1867022133, true, new j(bVar2, this, aVar2, rVar));
        ComposeView composeView = new ComposeView(context, null, 6, 0);
        composeView.setContent(new androidx.compose.runtime.internal.a(1870157091, true, new g(aVar3, 1)));
        addView(composeView, new ViewGroup.LayoutParams(-1, -1));
        this.c = composeView;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.p
    public final void destroy() {
        ((m) this.a).destroy();
        removeAllViews();
        ComposeView composeView = this.c;
        if (composeView != null) {
            composeView.c();
        }
        this.c = null;
    }

    @Nullable
    public final ComposeView getVideoView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "VideoContainer", "onAttachedToWindow", null, false, 12, null);
        com.moloco.sdk.internal.d dVar = (com.moloco.sdk.internal.d) this.b;
        dVar.getClass();
        ki1.C(com.moloco.sdk.internal.scheduling.b.a, null, null, new d$a(new vr9(25, this, dVar), null), 3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "VideoContainer", "onDetachedFromWindow", null, false, 12, null);
        com.moloco.sdk.internal.d dVar = (com.moloco.sdk.internal.d) this.b;
        dVar.getClass();
        View rootView = getRootView();
        if (rootView == null) {
            MolocoLogger.warn$default(molocoLogger, "ViewLifecycleOwner", "RootView is absent, skipping", null, false, 12, null);
            return;
        }
        if (Intrinsics.b(l8c.j(rootView), dVar)) {
            MolocoLogger.info$default(molocoLogger, "ViewLifecycleOwner", "Removing ViewTreeSavedStateRegistryOwner", null, false, 12, null);
            rootView.setTag(R.id.view_tree_saved_state_registry_owner, null);
        }
        if (Intrinsics.b(xz8.D(rootView), dVar)) {
            MolocoLogger.info$default(molocoLogger, "ViewLifecycleOwner", "Removing ViewTreeLifecycleOwner", null, false, 12, null);
            rootView.setTag(R.id.view_tree_lifecycle_owner, null);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        Object objH;
        Object objH2;
        super.onWindowFocusChanged(z);
        com.moloco.sdk.internal.b bVar = this.b;
        if (!z) {
            com.moloco.sdk.internal.d dVar = (com.moloco.sdk.internal.d) bVar;
            dVar.getClass();
            View rootView = getRootView();
            rootView.getClass();
            if (Intrinsics.b(xz8.D(rootView), dVar)) {
                try {
                    px8 px8Var = Result.Companion;
                    dVar.a.f(Lifecycle$Event.ON_PAUSE);
                    objH = Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "lifecycle pause success " + Result.m813isSuccessimpl(objH), Result.m809exceptionOrNullimpl(objH), false, 8, null);
                return;
            }
            return;
        }
        com.moloco.sdk.internal.d dVar2 = (com.moloco.sdk.internal.d) bVar;
        dVar2.getClass();
        View rootView2 = getRootView();
        rootView2.getClass();
        if (Intrinsics.b(xz8.D(rootView2), dVar2)) {
            try {
                px8 px8Var3 = Result.Companion;
                dVar2.a.f(Lifecycle$Event.ON_RESUME);
                objH2 = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th2) {
                px8 px8Var4 = Result.Companion;
                objH2 = y02.h(th2);
            }
            if (Result.m813isSuccessimpl(objH2)) {
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "lifecycle resume success", null, false, 12, null);
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH2);
            if (thM809exceptionOrNullimpl != null) {
                MolocoLogger.warn$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "lifecycle resume failure", thM809exceptionOrNullimpl, false, 8, null);
            }
        }
    }

    public final void setVideoView(@Nullable ComposeView composeView) {
        this.c = composeView;
    }

    public static /* synthetic */ void getVideoView$annotations() {
    }
}
