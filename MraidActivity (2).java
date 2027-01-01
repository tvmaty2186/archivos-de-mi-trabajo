package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.A$b;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.A$c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.h0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import defpackage.aa;
import defpackage.abc;
import defpackage.apa;
import defpackage.b46;
import defpackage.bs3;
import defpackage.ca;
import defpackage.dpa;
import defpackage.e94;
import defpackage.gn8;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.m55;
import defpackage.nk1;
import defpackage.ow2;
import defpackage.oz;
import defpackage.pa2;
import defpackage.uq1;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/mraid/MraidActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "com/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/mraid/a", "moloco-sdk_release"}, k = 1, mv = {2, 0, 0})
public final class MraidActivity extends ComponentActivity {
    public static final kotlinx.coroutines.flow.b0 D = e94.d(0, 0, null, 7);
    public m A;
    public boolean B;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.n C;
    public final uq1 x;
    public final Lazy y;
    public com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m z;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @DebugMetadata(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidActivity$onCreate$1", f = "MraidActivity.kt", i = {0}, l = {165}, m = "invokeSuspend", n = {"it"}, s = {"L$0"})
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
            c cVar = MraidActivity.this.new c(continuation);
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
                kotlinx.coroutines.flow.b0 b0Var = MraidActivity.D;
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
            if (eVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.b) {
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.f1739i.invoke();
            } else {
                kotlinx.coroutines.flow.b0 b0Var2 = MraidActivity.D;
                if (eVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.d) {
                    MraidActivity.this.finish();
                } else if (Intrinsics.b(eVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.c.d)) {
                    MraidActivity mraidActivity = MraidActivity.this;
                    mraidActivity.B = true;
                    mraidActivity.finish();
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final /* synthetic */ class e extends AdaptedFunctionReference implements Function2<w, Continuation<? super Unit>, Object>, SuspendFunction {
        public e(Object obj) {
            super(2, obj, MraidActivity.class, "setOrientation", "setOrientation(Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/mraid/MraidJsCommand$SetOrientationProperties;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w wVar, Continuation<? super Unit> continuation) {
            MraidActivity mraidActivity = (MraidActivity) this.receiver;
            kotlinx.coroutines.flow.b0 b0Var = MraidActivity.D;
            mraidActivity.k(wVar);
            return Unit.a;
        }
    }

    public MraidActivity() {
        pa2 pa2Var = ow2.a;
        this.x = abc.b(b46.a);
        this.y = kotlin.a.b(new com.moloco.sdk.service_locator.i(5));
    }

    public final void k(w wVar) {
        p pVar;
        Integer num;
        if (wVar == null || (pVar = wVar.c) == null) {
            return;
        }
        int i2 = b.a[pVar.ordinal()];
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
            setRequestedOrientation(num.intValue());
        }
    }

    public final void m(Throwable th) {
        MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidActivity", "Compose dependency not available, cannot show fullscreen MRAID ad", th, false, 8, null);
        com.moloco.sdk.acm.recorder.b bVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.n;
        if (bVar != null) {
            ((com.moloco.sdk.acm.recorder.c) bVar).a(new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.FullscreenAdComposeViewNotAvailable.c()));
        }
        com.moloco.sdk.acm.db.b bVar2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.k;
        if (bVar2 != null) {
            bVar2.invoke(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.b.FULLSCREEN_AD_COMPOSE_VIEW_NOT_AVAILABLE);
        }
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m mVar;
        MraidActivity mraidActivity = this;
        super.onCreate(bundle);
        com.moloco.sdk.internal.publisher.w.b(mraidActivity.getApplicationContext());
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.a aVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.a.a;
        int i2 = 1;
        if (!com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.a.c) {
            ProcessLifecycleOwner.Companion.getClass();
            ProcessLifecycleOwner.newInstance.getLifecycle().a(aVar);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.a.c = true;
        }
        ca caVarRegisterForActivityResult = mraidActivity.registerForActivityResult(new aa(2), new com.facebook.b0(mraidActivity, i2));
        caVarRegisterForActivityResult.getClass();
        mraidActivity.C = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.n(mraidActivity, caVarRegisterForActivityResult, androidx.lifecycle.b.a(mraidActivity), com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.a.b);
        p0 p0VarA = com.moloco.sdk.service_locator.h.a();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.c cVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.l;
        boolean z = cVar != null ? cVar.a : false;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.b bVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.m;
        boolean z2 = bVar != null ? bVar.a : false;
        boolean z3 = bVar != null ? bVar.b : false;
        boolean z4 = bVar != null ? bVar.e : true;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.v vVar = null;
        Continuation continuation = null;
        String str = bVar != null ? bVar.d : null;
        String str2 = bVar != null ? bVar.c : null;
        com.moloco.sdk.acm.recorder.b bVar2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.n;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.n nVar = mraidActivity.C;
        if (nVar == null) {
            Intrinsics.h("storeInstallerImpl");
            throw null;
        }
        Intent intent = mraidActivity.getIntent();
        intent.getClass();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.l dVar = (z || z3 || z2) ? new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.d(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.g(nVar, intent.getStringExtra("BUNDLE_ID"), new com.facebook.q(9), com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.l, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.m, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.n), p0VarA, z, z2, z3, z4, str, str2, bVar2) : new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.e(p0VarA);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.b = new WeakReference(mraidActivity);
        Function2 function2 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.d;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.webview.b bVar3 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.c;
        if (bVar3 == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidActivity", "can't display ad: MraidRenderer is missing", null, false, 12, null);
            mraidActivity.finish();
            return;
        }
        m mVar2 = (m) com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.a.get();
        if (mVar2 == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidActivity", "can't display ad: mraid controller is missing", null, false, 12, null);
            mraidActivity.finish();
            return;
        }
        f fVar = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.f;
        if (fVar != null) {
            Intent intent2 = mraidActivity.getIntent();
            intent2.getClass();
            int intExtra = intent2.getIntExtra("DEC_DELAY_SECONDS", 0);
            com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i iVar = (com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i) mraidActivity.y.getValue();
            iVar.getClass();
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.x xVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.x(mVar2);
            h0 h0Var = fVar.a;
            if (h0Var != null) {
                if (intExtra < 0) {
                    intExtra = 0;
                }
                apa apaVar = dpa.b;
                mraidActivity = this;
                vVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.v(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a(h0Var, null, intExtra, this, iVar, p0VarA, dVar));
            }
            mVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m(oz.v(new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.y[]{xVar, vVar}), 0);
        } else {
            i2 = 1;
            continuation = null;
            mVar = null;
        }
        if (mVar == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MraidActivity", "can't display ad: mraid ad data is missing", null, false, 12, null);
            mraidActivity.finish();
            return;
        }
        mVar2.d = dVar;
        gn8 gn8Var = mVar2.f1742h;
        mraidActivity.k((w) gn8Var.a.getValue());
        boolean z5 = i2;
        bs3 bs3Var = new bs3(gn8Var, new e(mraidActivity), z5 ? 1 : 0);
        uq1 uq1Var = mraidActivity.x;
        kotlinx.coroutines.flow.e.o(bs3Var, uq1Var);
        kotlinx.coroutines.flow.e.o(new bs3(mVar.f1827i, mraidActivity.new c(continuation), z5 ? 1 : 0), uq1Var);
        try {
            nk1.a(mraidActivity, new androidx.compose.runtime.internal.a(2083734656, z5, new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.c(mraidActivity, mVar, mVar2, bVar3, function2)));
            mVar.g();
            mraidActivity.z = mVar;
            mraidActivity.A = mVar2;
        } catch (ClassNotFoundException e2) {
            mraidActivity.m(e2);
        } catch (NoClassDefFoundError e3) {
            mraidActivity.m(e3);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        A$c a$c;
        super.onDestroy();
        if (!this.B && (a$c = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.f1738h) != null) {
            a$c.invoke();
        }
        A$b a$b = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.e.e;
        if (a$b != null) {
            a$b.invoke();
        }
        a.a(this.A);
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m mVar = this.z;
        if (mVar != null) {
            mVar.destroy();
        }
        this.z = null;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.inlineInstall.n nVar = this.C;
        if (nVar == null) {
            Intrinsics.h("storeInstallerImpl");
            throw null;
        }
        nVar.b();
        abc.m(this.x, null);
    }
}
