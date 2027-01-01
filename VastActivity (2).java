package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.w;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.P$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import defpackage.aa;
import defpackage.abc;
import defpackage.b46;
import defpackage.bs3;
import defpackage.ca;
import defpackage.e94;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.nk1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.uq1;
import defpackage.ws1;
import defpackage.yt9;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/vast/VastActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "com/facebook/l", "moloco-sdk_release"}, k = 1, mv = {2, 0, 0})
public final class VastActivity extends ComponentActivity {
    public static final b0 A = e94.d(0, 0, null, 7);
    public static WeakReference B = new WeakReference(null);
    public static com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a C;
    public static Function2 D;
    public static P$b.a E;
    public static yt9 F;
    public static com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b G;
    public static com.moloco.sdk.acm.recorder.b H;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m x;
    public final uq1 y;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.n z;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$onComposeDependencyMissing$1", f = "VastActivity.kt", i = {}, l = {198}, m = "invokeSuspend", n = {}, s = {})
    public final class b extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        public int a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((b) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                b0 b0Var = VastActivity.A;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.d dVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.d(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.b.FULLSCREEN_AD_COMPOSE_VIEW_NOT_AVAILABLE);
                this.a = 1;
                if (b0Var.emit(dVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastActivity$onCreate$1", f = "VastActivity.kt", i = {0}, l = {TTAdConstant.IMAGE_MODE_VERTICAL_IMG_173}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
    public final class c extends SuspendLambda implements Function2<com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e, Continuation<? super Unit>, Object> {
        public int a;
        public /* synthetic */ Object b;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e eVar, Continuation<? super Unit> continuation) {
            return ((c) create(eVar, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = VastActivity.this.new c(continuation);
            cVar.b = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e eVar;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.a;
            if (i2 == 0) {
                kotlin.b.b(obj);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e eVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e) this.b;
                MolocoLogger.info$default(MolocoLogger.INSTANCE, "VastActivity", "VastActivity received event: " + eVar2, null, false, 12, null);
                b0 b0Var = VastActivity.A;
                this.b = eVar2;
                this.a = 1;
                if (b0Var.emit(eVar2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                eVar = eVar2;
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                eVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.e) this.b;
                kotlin.b.b(obj);
            }
            b0 b0Var2 = VastActivity.A;
            if ((eVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.d) || Intrinsics.b(eVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.c.d)) {
                VastActivity.this.finish();
            }
            return Unit.a;
        }
    }

    public VastActivity() {
        pa2 pa2Var = ow2.a;
        this.y = abc.b(b46.a);
    }

    public final void k(Throwable th) {
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "VastActivity", "Compose dependency not available, cannot show fullscreen VAST ad", th, false, 8, null);
        com.moloco.sdk.acm.recorder.b bVar = H;
        if (bVar != null) {
            ((com.moloco.sdk.acm.recorder.c) bVar).a(new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.FullscreenAdComposeViewNotAvailable.c()));
        }
        ki1.C(this.y, null, null, new b(null), 3);
        finish();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        p0 p0Var;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l dVar;
        super.onCreate(bundle);
        w.b(getApplicationContext());
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.a aVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.a.a;
        int i2 = 1;
        if (!com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.a.c) {
            ProcessLifecycleOwner.Companion.getClass();
            ProcessLifecycleOwner.newInstance.getLifecycle().a(aVar);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.a.c = true;
        }
        int i3 = 2;
        ca caVarRegisterForActivityResult = registerForActivityResult(new aa(i3), new com.facebook.b0(this, i3));
        caVarRegisterForActivityResult.getClass();
        p0 p0VarA = com.moloco.sdk.service_locator.h.a();
        this.z = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.n(this, caVarRegisterForActivityResult, androidx.lifecycle.b.a(this), com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.a.b);
        Intent intent = getIntent();
        intent.getClass();
        boolean booleanExtra = intent.getBooleanExtra("ANDROID_INLINE_ENABLED", false);
        Intent intent2 = getIntent();
        intent2.getClass();
        boolean booleanExtra2 = intent2.getBooleanExtra("ANDROID_AUTOINLINE_ENABLED", false);
        Intent intent3 = getIntent();
        intent3.getClass();
        boolean booleanExtra3 = intent3.getBooleanExtra("ANDROID_AUTOINLINE_SKIP", false);
        Intent intent4 = getIntent();
        intent4.getClass();
        boolean booleanExtra4 = intent4.getBooleanExtra("ANDROID_AUTOINLINE_FORCE_FULLSCREEN", false);
        Intent intent5 = getIntent();
        intent5.getClass();
        String stringExtra = intent5.getStringExtra("ANDROID_AUTOINLINE_CLICKTHROUGH");
        Intent intent6 = getIntent();
        intent6.getClass();
        String stringExtra2 = intent6.getStringExtra("ANDROID_AUTOINLINE_EVENTLINK");
        com.moloco.sdk.acm.recorder.b bVar = H;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.n nVar = this.z;
        if (nVar == null) {
            Intrinsics.h("storeInstallerImpl");
            throw null;
        }
        Intent intent7 = getIntent();
        intent7.getClass();
        String stringExtra3 = intent7.getStringExtra("BUNDLE_ID");
        com.facebook.q qVar = new com.facebook.q(9);
        Intent intent8 = getIntent();
        intent8.getClass();
        boolean booleanExtra5 = intent8.getBooleanExtra("ANDROID_INLINE_ENABLED", false);
        Intent intent9 = getIntent();
        intent9.getClass();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.c cVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.c(booleanExtra5, intent9.getStringExtra("ANDROID_INLINE_URL"));
        Intent intent10 = getIntent();
        intent10.getClass();
        boolean booleanExtra6 = intent10.getBooleanExtra("ANDROID_AUTOINLINE_ENABLED", false);
        Intent intent11 = getIntent();
        intent11.getClass();
        boolean booleanExtra7 = intent11.getBooleanExtra("ANDROID_AUTOINLINE_SKIP", false);
        Intent intent12 = getIntent();
        intent12.getClass();
        String stringExtra4 = intent12.getStringExtra("ANDROID_AUTOINLINE_EVENTLINK");
        Intent intent13 = getIntent();
        intent13.getClass();
        String stringExtra5 = intent13.getStringExtra("ANDROID_AUTOINLINE_CLICKTHROUGH");
        Intent intent14 = getIntent();
        intent14.getClass();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.g gVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.g(nVar, stringExtra3, qVar, cVar, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.b(booleanExtra6, booleanExtra7, stringExtra4, stringExtra5, intent14.getBooleanExtra("ANDROID_AUTOINLINE_FORCE_FULLSCREEN", false)), H);
        if (booleanExtra || booleanExtra3 || booleanExtra2) {
            p0Var = p0VarA;
            dVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.d(gVar, p0Var, booleanExtra, booleanExtra2, booleanExtra3, booleanExtra4, stringExtra, stringExtra2, bVar);
        } else {
            dVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.e(p0VarA);
            p0Var = p0VarA;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar2 = C;
        if (aVar2 == null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "VastActivity", "ad is missing", null, false, 12, null);
            finish();
            return;
        }
        Function2 function2 = D;
        if (function2 == null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "VastActivity", "VastRenderer is missing", null, false, 12, null);
            finish();
            return;
        }
        com.moloco.sdk.internal.services.events.a aVarA = com.moloco.sdk.service_locator.l.a();
        Intent intent15 = getIntent();
        intent15.getClass();
        boolean booleanExtra8 = intent15.getBooleanExtra("START_MUTED", true);
        Intent intent16 = getIntent();
        intent16.getClass();
        Boolean boolValueOf = intent16.hasExtra("SKIP_ENABLED") ? Boolean.valueOf(intent16.getBooleanExtra("SKIP_ENABLED", false)) : null;
        Intent intent17 = getIntent();
        intent17.getClass();
        int intExtra = intent17.getIntExtra("SKIP_DELAY_SECONDS", 0);
        Intent intent18 = getIntent();
        intent18.getClass();
        int intExtra2 = intent18.getIntExtra("CLOSE_DELAY_SECONDS", 0);
        Intent intent19 = getIntent();
        intent19.getClass();
        int intExtra3 = intent19.getIntExtra("DEC_DELAY_SECONDS", 0);
        Intent intent20 = getIntent();
        intent20.getClass();
        boolean booleanExtra9 = intent20.getBooleanExtra("AUTO_STORE_ON_SKIP", false);
        Intent intent21 = getIntent();
        intent21.getClass();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m mVarF = c0.f(aVar2, p0Var, this, aVarA, booleanExtra8, boolValueOf, intExtra, intExtra2, intExtra3, booleanExtra9, intent21.getBooleanExtra("AUTO_STORE_ON_COMPLETE", false), new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l(), dVar);
        this.x = mVarF;
        B = new WeakReference(this);
        kotlinx.coroutines.flow.e.o(new bs3(mVarF.f1827i, new c(null), i2), this.y);
        try {
            nk1.a(this, new androidx.compose.runtime.internal.a(-369589045, true, new com.moloco.sdk.internal.m(this, 2, mVarF, function2)));
            mVarF.g();
        } catch (ClassNotFoundException e) {
            k(e);
        } catch (NoClassDefFoundError e2) {
            k(e2);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        P$b.a aVar = E;
        if (aVar != null) {
            aVar.invoke();
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m mVar = this.x;
        if (mVar != null) {
            mVar.destroy();
        }
        this.x = null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.n nVar = this.z;
        if (nVar == null) {
            Intrinsics.h("storeInstallerImpl");
            throw null;
        }
        nVar.b();
        abc.m(this.y, null);
        B = new WeakReference(null);
        com.facebook.l.i();
    }
}
