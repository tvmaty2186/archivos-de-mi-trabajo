package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.fullscreen;

import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.ValueCallback;
import androidx.appcompat.app.AppCompatActivity;
import com.moloco.sdk.acm.d;
import com.moloco.sdk.acm.recorder.b;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.d0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import defpackage.abc;
import defpackage.as6;
import defpackage.b46;
import defpackage.bs3;
import defpackage.cv9;
import defpackage.dv9;
import defpackage.jl5;
import defpackage.l2c;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.r34;
import defpackage.sd0;
import defpackage.uq1;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/templates/renderer/fullscreen/FullscreenWebviewActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "com/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/render/compose/c0", "moloco-sdk_release"}, k = 1, mv = {2, 0, 0})
public final class FullscreenWebviewActivity extends AppCompatActivity {
    public static as6 B;
    public static as6 C;
    public sd0 x;
    public static WeakReference y = new WeakReference(null);
    public static WeakReference z = new WeakReference(null);
    public static WeakReference A = new WeakReference(null);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class c extends AdaptedFunctionReference implements Function2<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.c, Continuation<? super Unit>, Object>, SuspendFunction {
        public c(Object obj) {
            super(2, obj, FullscreenWebviewActivity.class, "setOrientation", "setOrientation(Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/templates/ad/orientation/OrientationSettings;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.c cVar, Continuation<? super Unit> continuation) {
            FullscreenWebviewActivity fullscreenWebviewActivity = (FullscreenWebviewActivity) this.receiver;
            WeakReference weakReference = FullscreenWebviewActivity.y;
            fullscreenWebviewActivity.r(cVar);
            return Unit.a;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "FullscreenWebviewActivity", "onCreate called", null, false, 12, null);
        b bVar = (b) A.get();
        if (bVar != null) {
            ((com.moloco.sdk.acm.recorder.c) bVar).a(new d(com.moloco.sdk.internal.client_metrics_data.b.FullscreenWebviewActivityOnCreate.c()));
        }
        androidx.activity.b onBackPressedDispatcher = getOnBackPressedDispatcher();
        onBackPressedDispatcher.getClass();
        this.x = r34.g(onBackPressedDispatcher, this, new com.moloco.sdk.acm.http.b(10));
        z = new WeakReference(this);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a) y.get();
        if (aVar == null) {
            MolocoLogger.error$default(molocoLogger, "FullscreenWebviewActivity", "WebviewAd is null, something went wrong", null, false, 12, null);
            finish();
            return;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c cVar = aVar.d;
        if (cVar.getParent() != null) {
            ViewParent parent = cVar.getParent();
            parent.getClass();
            ((ViewGroup) parent).removeView(cVar);
        }
        setContentView(cVar);
        as6 as6Var = B;
        if (as6Var != null) {
            ((f0) as6Var).k(null, Boolean.TRUE);
        }
        MolocoLogger.info$default(molocoLogger, "FullscreenWebviewActivity", "WebView is not null, proceeding to notify viewReady and viewVisible", null, false, 12, null);
        final com.facebook.d dVar = aVar.e;
        dVar.getClass();
        MolocoLogger.info$default(molocoLogger, "TemplateBridgeImpl", "viewReady called, invoking notifyReadyEvent in WebView", null, false, 12, null);
        b bVar2 = (b) dVar.c;
        d dVar2 = new d(com.moloco.sdk.internal.client_metrics_data.b.TemplateBridgeNotifyReadyInvoked.c());
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c cVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.c) dVar.b;
        dVar2.a("attached", String.valueOf(cVar2.isAttachedToWindow()));
        ((com.moloco.sdk.acm.recorder.c) bVar2).a(dVar2);
        cVar2.evaluateJavascript("notifyReadyEvent()", new ValueCallback() { // from class: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.bridge.b
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                com.facebook.d dVar3 = dVar;
                com.moloco.sdk.acm.recorder.b bVar3 = (com.moloco.sdk.acm.recorder.b) dVar3.c;
                d dVar4 = new d(com.moloco.sdk.internal.client_metrics_data.b.TemplateBridgeNotifyReadyCompleted.c());
                dVar4.a("attached", String.valueOf(((c) dVar3.b).isAttachedToWindow()));
                ((com.moloco.sdk.acm.recorder.c) bVar3).a(dVar4);
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "TemplateBridgeImpl", jl5.h("notifyReadyEvent call completed, result: ", (String) obj), null, false, 12, null);
            }
        });
        d0.c(this);
        cv9 orientation$moloco_sdk_release = cVar.getOrientation$moloco_sdk_release();
        pa2 pa2Var = ow2.a;
        uq1 uq1VarB = abc.b(b46.a);
        MolocoLogger.info$default(molocoLogger, "FullscreenWebviewActivity", "Starting to listen to orientation events", null, false, 12, null);
        r((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.c) orientation$moloco_sdk_release.getValue());
        e.o(new bs3(orientation$moloco_sdk_release, new c(this), 1), uq1VarB);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "FullscreenWebviewActivity", "onDestroy called for FullscreenWebviewActivity", null, false, 12, null);
        as6 as6Var = C;
        if (as6Var != null) {
            ((f0) as6Var).k(null, Boolean.TRUE);
        }
        C = null;
        sd0 sd0Var = this.x;
        if (sd0Var != null && sd0Var.a) {
            sd0Var.e();
        }
        c0.h();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        com.facebook.d dVar;
        super.onPause();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "FullscreenWebviewActivity", "Lifecycle onPause called", null, false, 12, null);
        if (isFinishing() || isDestroyed()) {
            MolocoLogger.info$default(molocoLogger, "FullscreenWebviewActivity", "Activity is finishing or destroyed, skipping viewVisible call", null, false, 12, null);
            return;
        }
        MolocoLogger.info$default(molocoLogger, "FullscreenWebviewActivity", "Activity is not finishing or destroyed, setting viewVisible to false", null, false, 12, null);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a) y.get();
        if (aVar == null || (dVar = aVar.e) == null) {
            return;
        }
        dVar.f(false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        com.facebook.d dVar;
        super.onResume();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "FullscreenWebviewActivity", "Lifecycle onResume called", null, false, 12, null);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a aVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.a) y.get();
        if (aVar == null || (dVar = aVar.e) == null) {
            return;
        }
        dVar.f(true);
    }

    public final void r(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.c cVar) {
        Integer num;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a aVar = cVar.a;
        if (aVar == com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.orientation.a.None) {
            MolocoLogger.debug$default(MolocoLogger.INSTANCE, "FullscreenWebviewActivity", "Orientation is none, not setting requested orientation", false, 4, null);
            return;
        }
        int i2 = a.a[aVar.ordinal()];
        if (i2 == 1) {
            num = 1;
        } else if (i2 == 2) {
            num = 0;
        } else {
            if (i2 != 3) {
                l2c.g();
                return;
            }
            num = null;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "FullscreenWebviewActivity", dv9.h("Setting orientation to ", iIntValue), null, false, 12, null);
            setRequestedOrientation(iIntValue);
        }
    }
}
